package jp.tokyodisneyresort.portalapp.domain.apis;

import A7.PhotoAddPhotokeyRequest;
import A7.PhotoDetermineQrCodeRequest;
import A7.PhotoDownloadCountForm;
import A7.PhotoOrderAuthorizeRequest;
import A7.PhotoOrderCheckoutRequest;
import A7.PhotoOrderRegistForm;
import A7.PhotoRegisterOrderPendingPaymentRequest;
import A7.PhotoRideCancelAutoLinkRequest;
import A7.PhotoRideConfirmRequest;
import A7.PhotoRideForm;
import D7.PhotoDetermineQrCodeResponse;
import D7.PhotoGetOrderPendingPaymentResponse;
import D7.PhotoGooglePlayBillingPurchaseProductTokenResponse;
import D7.PhotoRideConfirmResponseV2;
import D7.PhotoRideDecideResponseV2;
import L7.EnumC1431b;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoGetKeyResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoNewImageResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import p144kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: CtokenOnlinePhotoService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u0010\u001d\u001a\u00020\u001cH'¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002H'¢\u0006\u0004\b\"\u0010\u0005J)\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00022\b\b\u0001\u0010$\u001a\u00020#2\b\b\u0001\u0010&\u001a\u00020%H'¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00022\b\b\u0001\u0010&\u001a\u00020*H'¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u0010&\u001a\u00020*H'¢\u0006\u0004\b.\u0010-J\u001f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u00100\u001a\u00020/H'¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0002H'¢\u0006\u0004\b4\u0010\u0005J)\u00107\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u00106\u001a\u000205H'¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00022\b\b\u0001\u00109\u001a\u00020\u000bH'¢\u0006\u0004\b;\u0010\u0016J)\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00022\b\b\u0001\u0010<\u001a\u00020\u000b2\b\b\u0001\u00109\u001a\u00020\u000bH'¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00022\b\b\u0001\u0010A\u001a\u00020@H'¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u0010F\u001a\u00020EH'¢\u0006\u0004\bG\u0010H¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "requestOrderHistories", "()Lretrofit2/Call;", "LA7/A;", "photoOrderRegistForm", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "requestOrderRegister", "(LA7/A;)Lretrofit2/Call;", "", "orderUniqueId", "requestOrderUpdate", "(Ljava/lang/String;LA7/A;)Lretrofit2/Call;", "LA7/y;", "photoOrderAuthorizeRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "requestOrderAuthorize", "(Ljava/lang/String;LA7/y;)Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "requestOrderCheckoutAuthorized", "(Ljava/lang/String;)Lretrofit2/Call;", "LA7/z;", "photoOrderCheckoutRequest", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "requestOrderCheckout", "(Ljava/lang/String;LA7/z;)Lretrofit2/Call;", "LA7/x;", "photoDownloadCountForm", "Ljava/lang/Void;", "requestPhotoDownloadCount", "(LA7/x;)Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoGetKeyResponse;", "requestPhotoKeys", "LL7/b;", "scene", "LA7/D;", "photoRideForm", "LD7/w;", "requestPhotoRideConfirm", "(LL7/b;LA7/D;)Lretrofit2/Call;", "LA7/E;", "LD7/x;", "requestPhotoRideDecide", "(LA7/E;)Lretrofit2/Call;", "requestPhotoRideCancel", "LA7/C;", "request", "requestPhotoRideCancelAutoLink", "(LA7/C;)Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoNewImageResponse;", "requestPhotosNew", "LA7/B;", "photoRegisterOrderPendingPaymentRequest", "requestRegistPhotoPendingPayment", "(Ljava/lang/String;LA7/B;)Lretrofit2/Call;", "purchaseToken", "LD7/u;", "requestPhotoPendingPayment", "productId", "LD7/v;", "requestPhotoPurchaseTokenInfo", "(Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;", "LA7/w;", "photoDetermineQrCodeRequest", "LD7/t;", "requestPhotoDetermineQR", "(LA7/w;)Lretrofit2/Call;", "LA7/v;", "photoAddPhotoKeyRequest", "requestAddPhotoKey", "(LA7/v;)Lretrofit2/Call;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CtokenOnlinePhotoService {
    @POST("/rest/v1/photo/photokeys")
    Call<Void> requestAddPhotoKey(@Body PhotoAddPhotokeyRequest photoAddPhotoKeyRequest);

    @POST("rest/v2/photo/orders/{orderUniqueId}/authorize")
    Call<PhotoOrderAuthorizeResponse> requestOrderAuthorize(@Path("orderUniqueId") String orderUniqueId, @Body PhotoOrderAuthorizeRequest photoOrderAuthorizeRequest);

    @POST("rest/v2/photo/orders/{orderUniqueId}/checkout")
    Call<PhotoOrderCheckoutResponse> requestOrderCheckout(@Path("orderUniqueId") String orderUniqueId, @Body PhotoOrderCheckoutRequest photoOrderCheckoutRequest);

    @POST("rest/v1/photo/orders/{orderUniqueId}/checkout-authorized")
    Call<PhotoOrderCheckoutAuthorizeResponse> requestOrderCheckoutAuthorized(@Path("orderUniqueId") String orderUniqueId);

    @GET("rest/v1/photo/orders")
    Call<PhotoOrderResponse> requestOrderHistories();

    @POST("rest/v1/photo/orders")
    Call<PhotoOrderRegistResponse> requestOrderRegister(@Body PhotoOrderRegistForm photoOrderRegistForm);

    @PUT("rest/v1/photo/orders/{orderUniqueId}")
    Call<PhotoOrderRegistResponse> requestOrderUpdate(@Path("orderUniqueId") String orderUniqueId, @Body PhotoOrderRegistForm photoOrderRegistForm);

    @POST("/rest/v1/photo/determine-qr")
    Call<PhotoDetermineQrCodeResponse> requestPhotoDetermineQR(@Body PhotoDetermineQrCodeRequest photoDetermineQrCodeRequest);

    @POST("rest/v1/photo/photos/increase-download-count")
    Call<Void> requestPhotoDownloadCount(@Body PhotoDownloadCountForm photoDownloadCountForm);

    @GET("rest/v1/photo/photokeys")
    Call<PhotoGetKeyResponse> requestPhotoKeys();

    @GET("/rest/v1/photo/orders/pending-payment")
    Call<PhotoGetOrderPendingPaymentResponse> requestPhotoPendingPayment(@Query("purchaseToken") String purchaseToken);

    @GET("/rest/v1/photo/google-play-billing/purchases/products/tokens")
    Call<PhotoGooglePlayBillingPurchaseProductTokenResponse> requestPhotoPurchaseTokenInfo(@Query("productId") String productId, @Query("purchaseToken") String purchaseToken);

    @POST("rest/v1/photo/ride-photo-link/cancel")
    Call<Void> requestPhotoRideCancel(@Body PhotoRideForm photoRideForm);

    @POST("rest/v1/photo/ride-photo-link/cancel-auto-link")
    Call<Void> requestPhotoRideCancelAutoLink(@Body PhotoRideCancelAutoLinkRequest request);

    @POST("rest/v2/photo/ride-photo-link/confirm")
    Call<PhotoRideConfirmResponseV2> requestPhotoRideConfirm(@Query("scene") EnumC1431b scene, @Body PhotoRideConfirmRequest photoRideForm);

    @POST("rest/v2/photo/ride-photo-link/decide")
    Call<PhotoRideDecideResponseV2> requestPhotoRideDecide(@Body PhotoRideForm photoRideForm);

    @GET("rest/v1/photo/photos/new")
    Call<PhotoNewImageResponse> requestPhotosNew();

    @POST("/rest/v1/photo/orders/{orderUniqueId}/pending-payment")
    Call<Void> requestRegistPhotoPendingPayment(@Path("orderUniqueId") String orderUniqueId, @Body PhotoRegisterOrderPendingPaymentRequest photoRegisterOrderPendingPaymentRequest);
}
