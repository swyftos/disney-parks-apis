package p062e8;

import A7.PhotoRegisterOrderPendingPaymentRequest;
import D7.PhotoGetOrderPendingPaymentResponse;
import D7.PhotoGooglePlayBillingPurchaseProductTokenResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PhotoBillingLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Le8/j;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "ctokenOnlinePhotoService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;)V", "", "orderUniqueId", "purchaseToken", "Lza/G;", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)Ljava/lang/String;", "productId", "LD7/v;", "b", "(Ljava/lang/String;Ljava/lang/String;)LD7/v;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "getCtokenOnlinePhotoService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CtokenOnlinePhotoService ctokenOnlinePhotoService;

    @a
    public j(CtokenOnlinePhotoService ctokenOnlinePhotoService) {
        C4448t.f(ctokenOnlinePhotoService, "ctokenOnlinePhotoService");
        this.ctokenOnlinePhotoService = ctokenOnlinePhotoService;
    }

    public final String a(String purchaseToken) throws ServerErrorException {
        C4448t.f(purchaseToken, "purchaseToken");
        PhotoGetOrderPendingPaymentResponse photoGetOrderPendingPaymentResponseBody = this.ctokenOnlinePhotoService.requestPhotoPendingPayment(purchaseToken).execute().body();
        if (photoGetOrderPendingPaymentResponseBody != null) {
            return photoGetOrderPendingPaymentResponseBody.getOrderUniqueId();
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final PhotoGooglePlayBillingPurchaseProductTokenResponse b(String productId, String purchaseToken) throws ServerErrorException {
        C4448t.f(productId, "productId");
        C4448t.f(purchaseToken, "purchaseToken");
        PhotoGooglePlayBillingPurchaseProductTokenResponse photoGooglePlayBillingPurchaseProductTokenResponseBody = this.ctokenOnlinePhotoService.requestPhotoPurchaseTokenInfo(productId, purchaseToken).execute().body();
        if (photoGooglePlayBillingPurchaseProductTokenResponseBody != null) {
            return photoGooglePlayBillingPurchaseProductTokenResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void c(String orderUniqueId, String purchaseToken) {
        C4448t.f(orderUniqueId, "orderUniqueId");
        C4448t.f(purchaseToken, "purchaseToken");
        this.ctokenOnlinePhotoService.requestRegistPhotoPendingPayment(orderUniqueId, new PhotoRegisterOrderPendingPaymentRequest(purchaseToken)).execute();
    }
}
