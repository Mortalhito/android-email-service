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
import com.example.emailservice.client.network.ApiService;
import com.example.emailservice.client.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ValidateFragment extends BaseFragment {

    private EditText etEmail;
    private Button btnValidate;
    private TextView tvResult;
    private ApiService apiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_validate, container, false);
        initViews(view);
        setupApiService();
        return view;
    }

    private void initViews(View view) {
        etEmail = view.findViewById(R.id.etEmail);
        btnValidate = view.findViewById(R.id.btnValidate);
        tvResult = view.findViewById(R.id.tvResult);

        btnValidate.setOnClickListener(v -> validateEmail());
    }

    private void setupApiService() {
        apiService = RetrofitClient.getApiService();
    }

    private void validateEmail() {
        String email = etEmail.getText().toString().trim();

        if (email.isEmpty()) {
            showToast("请输入邮箱地址");
            return;
        }

        showProgress("验证中...");

        Call<ApiResponse> call = apiService.validateEmail(email);

        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(@NonNull Call<ApiResponse> call,
                                   @NonNull Response<ApiResponse> response) {
                hideProgress();

                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    handleResponse(apiResponse, email);
                } else {
                    showToast("验证失败: " + response.message());
                }
            }

            @Override
            public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                hideProgress();
                showToast("网络错误: " + t.getMessage());
            }
        });
    }

    private void handleResponse(ApiResponse response, String email) {
        String result = response.getResult();

        tvResult.setVisibility(View.VISIBLE);

        if ("Y".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_success);
            tvResult.setText("✅ 邮箱地址 " + email + " 有效！");
            etEmail.setText("");
        } else if ("N".equals(result)) {
            tvResult.setBackgroundResource(R.drawable.bg_error);
            tvResult.setText("❌ 邮箱地址 " + email + " 无效");
        }
    }
}