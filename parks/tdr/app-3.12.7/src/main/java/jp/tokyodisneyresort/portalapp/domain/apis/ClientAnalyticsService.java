package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.ClientAnalyticsForm;
import A7.RecordClientGeneralLogRequest;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: ClientAnalyticsService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "", "LA7/b;", "clientAnalyticsForm", "Lretrofit2/Call;", "Ljava/lang/Void;", "requestClientAnalytics", "(LA7/b;)Lretrofit2/Call;", "LA7/T;", "recordClientGeneralLogRequest", "requestClientGeneralLogs", "(LA7/T;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ClientAnalyticsService {
    @POST("rest/v1/analytics")
    Call<Void> requestClientAnalytics(@Body ClientAnalyticsForm clientAnalyticsForm);

    @POST("rest/v1/client/general-logs")
    Call<Void> requestClientGeneralLogs(@Body RecordClientGeneralLogRequest recordClientGeneralLogRequest);
}
