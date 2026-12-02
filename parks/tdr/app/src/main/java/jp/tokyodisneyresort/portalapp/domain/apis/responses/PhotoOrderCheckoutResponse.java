package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.V0;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentResult;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoOrderCheckoutResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\b\u0096\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006="}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "Lio/realm/c0;", "", "orderNumber", "Ljava/util/Date;", "orderDateTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "paymentResult", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "cvsResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "atmResponse", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "yamatoDeferredResponse", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setOrderNumber", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setOrderDateTime", "(Ljava/util/Date;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "dn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;", "setPaymentResult", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentResult;)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;", "setCvsResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoCvsResponse;)V", "e", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;", "setAtmResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAtmResponse;)V", "f", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "en", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;", "setYamatoDeferredResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoYamatoResponse;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderCheckoutResponse extends AbstractC1490c0 implements V0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("orderNumber")
    private String orderNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("orderDateTime")
    private Date orderDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("paymentResult")
    private PhotoPaymentResult paymentResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("cvsResponse")
    private PhotoCvsResponse cvsResponse;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("atmResponse")
    private PhotoAtmResponse atmResponse;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("yamatoDeferredResponse")
    private PhotoYamatoResponse yamatoDeferredResponse;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutResponse() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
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

    /* JADX INFO: renamed from: Ha, reason: from getter */
    public PhotoYamatoResponse getYamatoDeferredResponse() {
        return this.yamatoDeferredResponse;
    }

    /* JADX INFO: renamed from: Oi, reason: from getter */
    public PhotoAtmResponse getAtmResponse() {
        return this.atmResponse;
    }

    public void Ta(PhotoYamatoResponse photoYamatoResponse) {
        this.yamatoDeferredResponse = photoYamatoResponse;
    }

    public void Vf(PhotoPaymentResult photoPaymentResult) {
        this.paymentResult = photoPaymentResult;
    }

    /* JADX INFO: renamed from: Ya, reason: from getter */
    public PhotoCvsResponse getCvsResponse() {
        return this.cvsResponse;
    }

    public PhotoAtmResponse Zm() {
        return getAtmResponse();
    }

    public void ad(PhotoCvsResponse photoCvsResponse) {
        this.cvsResponse = photoCvsResponse;
    }

    public PhotoCvsResponse an() {
        return getCvsResponse();
    }

    public void b3(String str) {
        this.orderNumber = str;
    }

    /* JADX INFO: renamed from: ba, reason: from getter */
    public PhotoPaymentResult getPaymentResult() {
        return this.paymentResult;
    }

    public Date bn() {
        return getOrderDateTime();
    }

    public String cn() {
        return getOrderNumber();
    }

    public PhotoPaymentResult dn() {
        return getPaymentResult();
    }

    public PhotoYamatoResponse en() {
        return getYamatoDeferredResponse();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderCheckoutResponse)) {
            return false;
        }
        PhotoOrderCheckoutResponse photoOrderCheckoutResponse = (PhotoOrderCheckoutResponse) other;
        return t.a(cn(), photoOrderCheckoutResponse.cn()) && t.a(bn(), photoOrderCheckoutResponse.bn()) && t.a(dn(), photoOrderCheckoutResponse.dn()) && t.a(an(), photoOrderCheckoutResponse.an()) && t.a(Zm(), photoOrderCheckoutResponse.Zm()) && t.a(en(), photoOrderCheckoutResponse.en());
    }

    public int hashCode() {
        return ((((((((((cn() == null ? 0 : cn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (en() != null ? en().hashCode() : 0);
    }

    public void im(PhotoAtmResponse photoAtmResponse) {
        this.atmResponse = photoAtmResponse;
    }

    public String toString() {
        return "PhotoOrderCheckoutResponse(orderNumber=" + cn() + ", orderDateTime=" + bn() + ", paymentResult=" + dn() + ", cvsResponse=" + an() + ", atmResponse=" + Zm() + ", yamatoDeferredResponse=" + en() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderCheckoutResponse(String str, Date date, PhotoPaymentResult photoPaymentResult, PhotoCvsResponse photoCvsResponse, PhotoAtmResponse photoAtmResponse, PhotoYamatoResponse photoYamatoResponse, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : photoPaymentResult, (i & 8) != 0 ? null : photoCvsResponse, (i & 16) != 0 ? null : photoAtmResponse, (i & 32) != 0 ? null : photoYamatoResponse);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderCheckoutResponse(String str, Date date, PhotoPaymentResult photoPaymentResult, PhotoCvsResponse photoCvsResponse, PhotoAtmResponse photoAtmResponse, PhotoYamatoResponse photoYamatoResponse) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        b3(str);
        D3(date);
        Vf(photoPaymentResult);
        ad(photoCvsResponse);
        im(photoAtmResponse);
        Ta(photoYamatoResponse);
    }
}
