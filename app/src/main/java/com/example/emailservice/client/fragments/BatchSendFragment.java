package com.example.emailservice.client.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.emailservice.client.R;
import com.example.emailservice.client.model.BatchApiResponse;
import com.example.emailservice.client.model.EmailBatchRequest;
import com.example.emailservice.client.network.ApiService;
import com.example.emailservice.client.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BatchSendFragment extends BaseFragment {

    private EditText etEmails, etContent;
    private Button btnSend;
    private TextView tvResult;
    private ApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_batch_send, container, false);
        initViews(view);
        setupApiService();
        return view;
    }

    private void initViews(View view) {
        etEmails = view.findViewById(R.id.etEmails);
        etContent = view.findViewById(R.id.etContent);
        btnSend = view.findViewById(R.id.btnSend);
        tvResult = view.findViewById(R.id.tvResult);

        btnSend.setOnClickListener(v -> sendBatchEmail());
    }

    private void setupApiService() {
        apiService = RetrofitClient.getApiService();
    }

    private void sendBatchEmail() {
        String emailsText = etEmails.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        if (emailsText.isEmpty()) {
            showToast("请输入邮箱地址");
            return;
        }

        if (content.isEmpty()) {
            showToast("请输入邮件内容");
            return;
        }

        String[] emails = emailsText.split("\n");
        if (emails.length == 0) {
            showToast("请输入有效的邮箱地址");
            return;
        }

        // 清理邮箱地址
        for (int i = 0; i < emails.length; i++) {
            emails[i] = emails[i].trim();
        }

        showProgress("批量发送中...");

        EmailBatchRequest request = new EmailBatchRequest(emails, content);
        Call<BatchApiResponse> call = apiService.sendEmailBatch(request);

        call.enqueue(new Callback<BatchApiResponse>() {
            @Override
            public void onResponse(@NonNull Call<BatchApiResponse> call,
                                   @NonNull Response<BatchApiResponse> response) {
                hideProgress();

                if (response.isSuccessful() && response.body() != null) {
                    BatchApiResponse apiResponse = response.body();
                    handleResponse(apiResponse, emails.length);
                } else {
                    showToast("批量发送失败: " + response.message());
                }
            }

            @Override
            public void onFailure(@NonNull Call<BatchApiResponse> call, @NonNull Throwable t) {
                hideProgress();
                showToast("网络错误: " + t.getMessage());
            }
        });
    }

    private void handleResponse(BatchApiResponse response, int totalCount) {
        String result = response.getResult();


        tvResult.setVisibility(View.VISIBLE);

        if ("Y".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_success);
            tvResult.setText("✅ 所有" + totalCount + "封邮件发送成功！");
            clearForm();
        } else if ("N".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_error);
            tvResult.setText("❌ 所有邮件发送失败");
        } else if ("P".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_warning);
            tvResult.setText("⚠️ 部分邮件发送成功");
        }
    }

    private void clearForm() {
        etEmails.setText("");
        etContent.setText("");
    }
}