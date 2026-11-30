package oi0;

import com.salesforce.android.smi.remote.internal.dto.request.RevokeTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.UnauthenticatedRenewTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.UnauthenticatedTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.request.userVerification.UserVerificationAuthTokenRequest;
import com.salesforce.android.smi.remote.internal.dto.response.AuthenticatedTokenResponse;
import com.salesforce.android.smi.remote.internal.dto.response.UnauthenticatedTokenResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JV\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0004H§@¢\u0006\u0004\b\f\u0010\rJV\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0010\u0010\u0011JV\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a2\b\b\u0001\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Loi0/a;", "", "Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedTokenRequest;", "unauthenticatedTokenPost", "", "appName", "deviceType", "os", "osVersion", "clientVersion", "clientName", "Lcom/salesforce/android/smi/remote/internal/dto/response/UnauthenticatedTokenResponse;", "c", "(Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedTokenRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedRenewTokenRequest;", "unauthenticatedRenewPost", "b", "(Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedRenewTokenRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "authenticatedTokenPost", "Lcom/salesforce/android/smi/remote/internal/dto/response/AuthenticatedTokenResponse;", "a", "(Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/remote/internal/dto/request/RevokeTokenRequest;", "revokeTokenRequest", "authHeader", "Lretrofit2/Response;", "", "d", "(Lcom/salesforce/android/smi/remote/internal/dto/request/RevokeTokenRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {
    @POST("iamessage/v1/authorization/authenticated/accessToken")
    @Nullable
    Object a(@Body @NotNull UserVerificationAuthTokenRequest userVerificationAuthTokenRequest, @NotNull @Query("AppName") String str, @NotNull @Query("DeviceType") String str2, @NotNull @Query("Os") String str3, @NotNull @Query("OsVersion") String str4, @NotNull @Query("ClientVersion") String str5, @NotNull @Query("ClientName") String str6, @NotNull Continuation<? super AuthenticatedTokenResponse> continuation);

    @POST("iamessage/v1/authorization/renewToken")
    @Nullable
    Object b(@Body @NotNull UnauthenticatedRenewTokenRequest unauthenticatedRenewTokenRequest, @NotNull @Query("AppName") String str, @NotNull @Query("DeviceType") String str2, @NotNull @Query("Os") String str3, @NotNull @Query("OsVersion") String str4, @NotNull @Query("ClientVersion") String str5, @NotNull @Query("ClientName") String str6, @NotNull Continuation<? super UnauthenticatedTokenResponse> continuation);

    @POST("iamessage/v1/authorization/unauthenticated/persistedToken")
    @Nullable
    Object c(@Body @NotNull UnauthenticatedTokenRequest unauthenticatedTokenRequest, @NotNull @Query("AppName") String str, @NotNull @Query("DeviceType") String str2, @NotNull @Query("Os") String str3, @NotNull @Query("OsVersion") String str4, @NotNull @Query("ClientVersion") String str5, @NotNull @Query("ClientName") String str6, @NotNull Continuation<? super UnauthenticatedTokenResponse> continuation);

    @POST("iamessage/v1/authorization/revokeToken")
    @Nullable
    Object d(@Body @NotNull RevokeTokenRequest revokeTokenRequest, @Header("Authorization") @NotNull String str, @NotNull Continuation<? super Response<Unit>> continuation);
}
