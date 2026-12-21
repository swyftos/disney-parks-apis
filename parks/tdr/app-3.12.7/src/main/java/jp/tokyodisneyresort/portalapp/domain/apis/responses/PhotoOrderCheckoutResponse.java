package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.V0;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderCheckoutResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0096\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "Lio/realm/c0;", "", "orderNumber", "Ljava/util/Date;", "orderDateTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "paymentResult", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "cvsResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "atmResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "yamatoDeferredResponse", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setOrderNumber", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setOrderDateTime", "(Ljava/util/Date;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "Jn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "setPaymentResult", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "setCvsResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;)V", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "setAtmResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;)V", "f", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "Kn", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "setYamatoDeferredResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderCheckoutResponse extends AbstractC3465c0 implements V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("orderNumber")
    private String orderNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("orderDateTime")
    private Date orderDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("paymentResult")
    private PhotoPaymentResult paymentResult;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("cvsResponse")
    private PhotoCvsResponse cvsResponse;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("atmResponse")
    private PhotoAtmResponse atmResponse;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("yamatoDeferredResponse")
    private PhotoYamatoResponse yamatoDeferredResponse;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutResponse() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A3, reason: from getter */
    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void D3(Date date) {
        this.orderDateTime = date;
    }

    /* JADX INFO: renamed from: F3, reason: from getter */
    public Date getOrderDateTime() {
        return this.orderDateTime;
    }

    public PhotoAtmResponse Fn() {
        return getAtmResponse();
    }

    public PhotoCvsResponse Gn() {
        return getCvsResponse();
    }

    public Date Hn() {
        return getOrderDateTime();
    }

    public String In() {
        return getOrderNumber();
    }

    public PhotoPaymentResult Jn() {
        return getPaymentResult();
    }

    public PhotoYamatoResponse Kn() {
        return getYamatoDeferredResponse();
    }

    public void Mm(PhotoAtmResponse photoAtmResponse) {
        this.atmResponse = photoAtmResponse;
    }

    /* JADX INFO: renamed from: Qa, reason: from getter */
    public PhotoYamatoResponse getYamatoDeferredResponse() {
        return this.yamatoDeferredResponse;
    }

    public void b3(String str) {
        this.orderNumber = str;
    }

    public void db(PhotoYamatoResponse photoYamatoResponse) {
        this.yamatoDeferredResponse = photoYamatoResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderCheckoutResponse)) {
            return false;
        }
        PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) other;
        return C4448t.a(In(), photoOrderCheckoutResponse.In()) && C4448t.a(Hn(), photoOrderCheckoutResponse.Hn()) && C4448t.a(Jn(), photoOrderCheckoutResponse.Jn()) && C4448t.a(Gn(), photoOrderCheckoutResponse.Gn()) && C4448t.a(Fn(), photoOrderCheckoutResponse.Fn()) && C4448t.a(Kn(), photoOrderCheckoutResponse.Kn());
    }

    public int hashCode() {
        return ((((((((((In() == null ? 0 : In().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Kn() != null ? Kn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: ia, reason: from getter */
    public PhotoPaymentResult getPaymentResult() {
        return this.paymentResult;
    }

    /* JADX INFO: renamed from: ib, reason: from getter */
    public PhotoCvsResponse getCvsResponse() {
        return this.cvsResponse;
    }

    public void mg(PhotoPaymentResult photoPaymentResult) {
        this.paymentResult = photoPaymentResult;
    }

    public void nd(PhotoCvsResponse photoCvsResponse) {
        this.cvsResponse = photoCvsResponse;
    }

    /* JADX INFO: renamed from: nj, reason: from getter */
    public PhotoAtmResponse getAtmResponse() {
        return this.atmResponse;
    }

    public String toString() {
        return "PhotoOrderCheckoutResponse(orderNumber=" + In() + ", orderDateTime=" + Hn() + ", paymentResult=" + Jn() + ", cvsResponse=" + Gn() + ", atmResponse=" + Fn() + ", yamatoDeferredResponse=" + Kn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderCheckoutResponse(String str, Date date, PhotoPaymentResult photoPaymentResult, PhotoCvsResponse photoCvsResponse, PhotoAtmResponse photoAtmResponse, PhotoYamatoResponse photoYamatoResponse, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : date, (i10 & 4) != 0 ? null : photoPaymentResult, (i10 & 8) != 0 ? null : photoCvsResponse, (i10 & 16) != 0 ? null : photoAtmResponse, (i10 & 32) != 0 ? null : photoYamatoResponse);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutResponse(String str, Date date, PhotoPaymentResult photoPaymentResult, PhotoCvsResponse photoCvsResponse, PhotoAtmResponse photoAtmResponse, PhotoYamatoResponse photoYamatoResponse) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        b3(str);
        D3(date);
        mg(photoPaymentResult);
        nd(photoCvsResponse);
        Mm(photoAtmResponse);
        db(photoYamatoResponse);
    }
}
