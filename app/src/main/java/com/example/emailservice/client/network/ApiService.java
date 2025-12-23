package com.example.emailservice.client.network;

import com.example.emailservice.client.model.ApiResponse;
import com.example.emailservice.client.model.BatchApiResponse;
import com.example.emailservice.client.model.EmailBatchRequest;
import com.example.emailservice.client.model.EmailRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // 发送单个邮件
    @POST("api/email/send")
    Call<ApiResponse> sendEmail(@Body EmailRequest request);

    // 批量发送邮件
    @POST("api/email/sendBatch")
    Call<BatchApiResponse> sendEmailBatch(@Body EmailBatchRequest request);

    // 验证邮箱地址
    @GET("api/email/validate")
    Call<ApiResponse> validateEmail(@Query("emailAddress") String emailAddress);
}