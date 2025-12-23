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
import com.example.emailservice.client.model.ApiResponse;
import com.example.emailservice.client.model.EmailRequest;
import com.example.emailservice.client.network.ApiService;
import com.example.emailservice.client.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SingleSendFragment extends BaseFragment {

    private EditText etEmail, etContent;
    private Button btnSend;
    private TextView tvResult;
    private ApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_single_send, container, false);
        initViews(view);
        setupApiService();
        return view;
    }

    private void initViews(View view) {
        etEmail = view.findViewById(R.id.etEmail);
        etContent = view.findViewById(R.id.etContent);
        btnSend = view.findViewById(R.id.btnSend);
        tvResult = view.findViewById(R.id.tvResult);

        btnSend.setOnClickListener(v -> sendEmail());
    }

    private void setupApiService() {
        apiService = RetrofitClient.getApiService();
    }

    private void sendEmail() {
        String email = etEmail.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        if (email.isEmpty()) {
            showToast("请输入邮箱地址");
            return;
        }

        if (content.isEmpty()) {
            showToast("请输入邮件内容");
            return;
        }

        showProgress("发送中...");

        EmailRequest request = new EmailRequest(email, content);
        Call<ApiResponse> call = apiService.sendEmail(request);

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(@NonNull Call<ApiResponse> call,
                                   @NonNull Response<ApiResponse> response) {
                hideProgress();

                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    handleResponse(apiResponse);
                } else {
                    showToast("发送失败: " + response.message());
                }
            }

            @Override
            public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                hideProgress();
                showToast("网络错误: " + t.getMessage());
            }
        });
    }

    private void handleResponse(ApiResponse response) {
        String result = response.getResult();

        tvResult.setVisibility(View.VISIBLE);

        if ("Y".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_success);
            tvResult.setText("✅ " + "发送成功");
            clearForm();
        } else if ("N".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_error);
            tvResult.setText("❌ " + "发送失败");
        } else {
            tvResult.setBackgroundResource(R.drawable.bg_warning);
            tvResult.setText("⚠️ " + "异常");
        }
    }

    private void clearForm() {
        etEmail.setText("");
        etContent.setText("");
    }
}