package com.disney.id.android.services;

import Z3.c;
import java.util.Map;
import p144kotlin.Metadata;
import p165m6.k;
import p165m6.m;
import p314y0.e;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: GCService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b`\u0018\u00002\u00020\u0001JO\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006H'¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\f2\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006H'¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b\u0016\u0010\u0017JE\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006H'¢\u0006\u0004\b\u0018\u0010\u0019JE\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006H'¢\u0006\u0004\b\u001a\u0010\u0019J9\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b\u001b\u0010\u0017JE\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u00132\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\fH'¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b\u001f\u0010\u0017J9\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b \u0010\u0017J9\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0013H'¢\u0006\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lcom/disney/id/android/services/GCService;", "", "", "eventId", "actionName", "swid", "", "bodyJSON", "LZ3/c;", "Lcom/disney/id/android/services/BaseGCResponse;", "logout", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)LZ3/c;", "", "isJwtEnabled", "Lm6/k;", "refreshAuth", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)LZ3/c;", "getGuest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LZ3/c;", "Lm6/m;", "updateGuest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm6/m;)LZ3/c;", "updateMarketing", "(Ljava/lang/String;Ljava/lang/String;Lm6/m;)LZ3/c;", "getGuestflow", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)LZ3/c;", "login", "loginRecoveryToken", "autogenerateUsername", "register", "(Ljava/lang/String;Ljava/lang/String;Lm6/m;Ljava/lang/Boolean;)LZ3/c;", "notificationOtpRecovery", "otpRedeem", "changePassword", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface GCService {
    @Headers({"Authorization: replaceWithRecoveryToken"})
    @POST("clickback-token/change-password")
    c<BaseGCResponse<k>> changePassword(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON);

    @GET("guest/{swid}")
    c<BaseGCResponse<k>> getGuest(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Path("swid") String swid);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest-flow")
    c<BaseGCResponse<k>> getGuestflow(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body Map<String, Object> bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest/login")
    c<BaseGCResponse<k>> login(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body Map<String, Object> bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest/login/recoveryToken")
    c<BaseGCResponse<k>> loginRecoveryToken(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest/{swid}/logout")
    c<BaseGCResponse<String>> logout(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Path("swid") String swid, @Body Map<String, Object> bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("notification/otp/recovery")
    c<BaseGCResponse<k>> notificationOtpRecovery(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("otp/redeem")
    c<BaseGCResponse<k>> otpRedeem(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON);

    @POST("guest/refresh-auth")
    c<BaseGCResponse<k>> refreshAuth(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Header("X-Feature-Flag-Return-Jwt-Allowed") boolean isJwtEnabled, @Body Map<String, Object> bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("guest/register")
    c<BaseGCResponse<k>> register(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON, @Query("autogenerateUsername") Boolean autogenerateUsername);

    @POST("guest/{swid}")
    c<BaseGCResponse<k>> updateGuest(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Path("swid") String swid, @Body m bodyJSON);

    @Headers({"Authorization: replaceWithApiKey"})
    @POST("marketing")
    c<BaseGCResponse<k>> updateMarketing(@Header("replaceWithConversationId") String eventId, @Header("deleteMe") String actionName, @Body m bodyJSON);
}
