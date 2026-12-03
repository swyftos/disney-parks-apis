package f8;

import D7.PhotoRegisterOrderPendingPaymentRequest;
import G7.PhotoGetOrderPendingPaymentResponse;
import G7.PhotoGooglePlayBillingPurchaseProductTokenResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.CtokenOnlinePhotoService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoBillingLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lf8/j;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "ctokenOnlinePhotoService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;)V", "", "orderUniqueId", "purchaseToken", "Lza/G;", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;)Ljava/lang/String;", "productId", "LG7/v;", "b", "(Ljava/lang/String;Ljava/lang/String;)LG7/v;", "Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "getCtokenOnlinePhotoService", "()Ljp/tokyodisneyresort/portalapp/domain/apis/CtokenOnlinePhotoService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CtokenOnlinePhotoService ctokenOnlinePhotoService;

    @p042o7.a
    public j(CtokenOnlinePhotoService ctokenOnlinePhotoService) {
        kotlin.jvm.internal.t.f(ctokenOnlinePhotoService, "ctokenOnlinePhotoService");
        this.ctokenOnlinePhotoService = ctokenOnlinePhotoService;
    }

    public final String a(String purchaseToken) throws ServerErrorException {
        kotlin.jvm.internal.t.f(purchaseToken, "purchaseToken");
        PhotoGetOrderPendingPaymentResponse photoGetOrderPendingPaymentResponse = (PhotoGetOrderPendingPaymentResponse) this.ctokenOnlinePhotoService.requestPhotoPendingPayment(purchaseToken).execute().body();
        if (photoGetOrderPendingPaymentResponse != null) {
            return photoGetOrderPendingPaymentResponse.getOrderUniqueId();
        }
        throw new ServerErrorException();
    }

    public final PhotoGooglePlayBillingPurchaseProductTokenResponse b(String productId, String purchaseToken) throws ServerErrorException {
        kotlin.jvm.internal.t.f(productId, "productId");
        kotlin.jvm.internal.t.f(purchaseToken, "purchaseToken");
        PhotoGooglePlayBillingPurchaseProductTokenResponse photoGooglePlayBillingPurchaseProductTokenResponse = (PhotoGooglePlayBillingPurchaseProductTokenResponse) this.ctokenOnlinePhotoService.requestPhotoPurchaseTokenInfo(productId, purchaseToken).execute().body();
        if (photoGooglePlayBillingPurchaseProductTokenResponse != null) {
            return photoGooglePlayBillingPurchaseProductTokenResponse;
        }
        throw new ServerErrorException();
    }

    public final void c(String orderUniqueId, String purchaseToken) {
        kotlin.jvm.internal.t.f(orderUniqueId, "orderUniqueId");
        kotlin.jvm.internal.t.f(purchaseToken, "purchaseToken");
        this.ctokenOnlinePhotoService.requestRegistPhotoPendingPayment(orderUniqueId, new PhotoRegisterOrderPendingPaymentRequest(purchaseToken)).execute();
    }
}
