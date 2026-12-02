package jp.tokyodisneyresort.portalapp.domain.apis;

import D7.CreditCardForm;
import G7.GetCreditCardEmailResponse;
import O7.EnumC0699b;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* JADX INFO: compiled from: PaymentService.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H'¢\u0006\u0004\b\f\u0010\u0005J\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\b\b\u0001\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/PaymentService;", "", "Lretrofit2/Call;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "requestCreditCardInfo", "()Lretrofit2/Call;", "LD7/c;", "creditCardForm", "addCreditCard", "(LD7/c;)Lretrofit2/Call;", "editCreditCardInfo", "Ljava/lang/Void;", "deleteCreditCardInfo", "LO7/b;", "scene", "LG7/c;", "requestCreditCardEmail", "(LO7/b;)Lretrofit2/Call;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaymentService {
    @Headers({"Content-Type: application/json"})
    @POST("rest/v1/payments/creditcards")
    Call<CreditCardResponse> addCreditCard(@Body CreditCardForm creditCardForm);

    @DELETE("rest/v1/payments/creditcards")
    Call<Void> deleteCreditCardInfo();

    @Headers({"Content-Type: application/json"})
    @PUT("rest/v1/payments/creditcards")
    Call<CreditCardResponse> editCreditCardInfo(@Body CreditCardForm creditCardForm);

    @GET("rest/v1/payments/creditcard-email")
    Call<GetCreditCardEmailResponse> requestCreditCardEmail(@Query("scene") EnumC0699b scene);

    @GET("rest/v1/payments/creditcards")
    Call<CreditCardResponse> requestCreditCardInfo();
}
