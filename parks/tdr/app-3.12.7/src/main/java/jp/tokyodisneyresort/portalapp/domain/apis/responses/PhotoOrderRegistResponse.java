package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.W0;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderRegistResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0096\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010\u001f¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "Lio/realm/c0;", "", "orderUniqueId", "", "paymentFee", "shippingFee", "subTotal", "totalAmount", "numberOfCd", "totalAmountLimit", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;ILjava/lang/Integer;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setOrderUniqueId", "(Ljava/lang/String;)V", "b", "I", "Hn", "setPaymentFee", "(I)V", "c", "In", "setShippingFee", "d", "Ljava/lang/Integer;", "Jn", "()Ljava/lang/Integer;", "setSubTotal", "(Ljava/lang/Integer;)V", "e", "Kn", "setTotalAmount", "f", "Fn", "setNumberOfCd", "g", "Ln", "setTotalAmountLimit", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderRegistResponse extends AbstractC3465c0 implements W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("orderUniqueId")
    private String orderUniqueId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("paymentFee")
    private int paymentFee;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("shippingFee")
    private int shippingFee;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("subTotal")
    private Integer subTotal;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("totalAmount")
    private int totalAmount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("numberOfCd")
    private Integer numberOfCd;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("totalAmountLimit")
    private int totalAmountLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderRegistResponse() {
        this(null, 0, 0, null, 0, null, 0, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void D6(Integer num) {
        this.numberOfCd = num;
    }

    public void Fh(int i10) {
        this.totalAmount = i10;
    }

    public Integer Fn() {
        return getNumberOfCd();
    }

    public String Gn() {
        return getOrderUniqueId();
    }

    public int Hn() {
        return getPaymentFee();
    }

    public int In() {
        return getShippingFee();
    }

    /* JADX INFO: renamed from: J4, reason: from getter */
    public int getShippingFee() {
        return this.shippingFee;
    }

    public Integer Jn() {
        return getSubTotal();
    }

    /* JADX INFO: renamed from: Km, reason: from getter */
    public int getTotalAmountLimit() {
        return this.totalAmountLimit;
    }

    public int Kn() {
        return getTotalAmount();
    }

    public int Ln() {
        return getTotalAmountLimit();
    }

    public void Od(int i10) {
        this.paymentFee = i10;
    }

    /* JADX INFO: renamed from: R5, reason: from getter */
    public int getPaymentFee() {
        return this.paymentFee;
    }

    public void T4(Integer num) {
        this.subTotal = num;
    }

    /* JADX INFO: renamed from: U4, reason: from getter */
    public Integer getNumberOfCd() {
        return this.numberOfCd;
    }

    public void ei(String str) {
        this.orderUniqueId = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderRegistResponse)) {
            return false;
        }
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) other;
        return C4448t.a(Gn(), photoOrderRegistResponse.Gn()) && Hn() == photoOrderRegistResponse.Hn() && In() == photoOrderRegistResponse.In() && C4448t.a(Jn(), photoOrderRegistResponse.Jn()) && Kn() == photoOrderRegistResponse.Kn() && C4448t.a(Fn(), photoOrderRegistResponse.Fn()) && Ln() == photoOrderRegistResponse.Ln();
    }

    /* JADX INFO: renamed from: gl, reason: from getter */
    public String getOrderUniqueId() {
        return this.orderUniqueId;
    }

    public int hashCode() {
        return (((((((((((Gn().hashCode() * 31) + Integer.hashCode(Hn())) * 31) + Integer.hashCode(In())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Integer.hashCode(Kn())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + Integer.hashCode(Ln());
    }

    public void jg(int i10) {
        this.shippingFee = i10;
    }

    /* JADX INFO: renamed from: m4, reason: from getter */
    public Integer getSubTotal() {
        return this.subTotal;
    }

    public void rf(int i10) {
        this.totalAmountLimit = i10;
    }

    /* JADX INFO: renamed from: t6, reason: from getter */
    public int getTotalAmount() {
        return this.totalAmount;
    }

    public String toString() {
        return "PhotoOrderRegistResponse(orderUniqueId=" + Gn() + ", paymentFee=" + Hn() + ", shippingFee=" + In() + ", subTotal=" + Jn() + ", totalAmount=" + Kn() + ", numberOfCd=" + Fn() + ", totalAmountLimit=" + Ln() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderRegistResponse(String str, int i10, int i11, Integer num, int i12, Integer num2, int i13, int i14, C4440k c4440k) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? 0 : i10, (i14 & 4) != 0 ? 0 : i11, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? null : num2, (i14 & 64) != 0 ? 0 : i13);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderRegistResponse(String orderUniqueId, int i10, int i11, Integer num, int i12, Integer num2, int i13) {
        C4448t.f(orderUniqueId, "orderUniqueId");
        if (this instanceof o) {
            ((o) this).jj();
        }
        ei(orderUniqueId);
        Od(i10);
        jg(i11);
        T4(num);
        Fh(i12);
        D6(num2);
        rf(i13);
    }
}
