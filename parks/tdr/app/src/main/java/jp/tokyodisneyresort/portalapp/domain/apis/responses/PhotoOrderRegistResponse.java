package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.W0;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoOrderRegistResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0096\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u0010\"\u0004\b1\u0010\u001f¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "Lio/realm/c0;", "", "orderUniqueId", "", "paymentFee", "shippingFee", "subTotal", "totalAmount", "numberOfCd", "totalAmountLimit", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;ILjava/lang/Integer;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setOrderUniqueId", "(Ljava/lang/String;)V", "b", "I", "bn", "setPaymentFee", "(I)V", "c", "cn", "setShippingFee", "d", "Ljava/lang/Integer;", "dn", "()Ljava/lang/Integer;", "setSubTotal", "(Ljava/lang/Integer;)V", "e", "en", "setTotalAmount", "f", "Zm", "setNumberOfCd", "g", "fn", "setTotalAmountLimit", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderRegistResponse extends AbstractC1490c0 implements W0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("orderUniqueId")
    private String orderUniqueId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("paymentFee")
    private int paymentFee;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("shippingFee")
    private int shippingFee;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("subTotal")
    private Integer subTotal;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("totalAmount")
    private int totalAmount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("numberOfCd")
    private Integer numberOfCd;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("totalAmountLimit")
    private int totalAmountLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderRegistResponse() {
        this(null, 0, 0, null, 0, null, 0, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ad(int i) {
        this.paymentFee = i;
    }

    public void D6(Integer num) {
        this.numberOfCd = num;
    }

    /* JADX INFO: renamed from: Fk, reason: from getter */
    public String getOrderUniqueId() {
        return this.orderUniqueId;
    }

    public void Ih(String str) {
        this.orderUniqueId = str;
    }

    /* JADX INFO: renamed from: J4, reason: from getter */
    public int getShippingFee() {
        return this.shippingFee;
    }

    /* JADX INFO: renamed from: R5, reason: from getter */
    public int getPaymentFee() {
        return this.paymentFee;
    }

    public void Sf(int i) {
        this.shippingFee = i;
    }

    public void T4(Integer num) {
        this.subTotal = num;
    }

    /* JADX INFO: renamed from: U4, reason: from getter */
    public Integer getNumberOfCd() {
        return this.numberOfCd;
    }

    public Integer Zm() {
        return getNumberOfCd();
    }

    public String an() {
        return getOrderUniqueId();
    }

    public void bf(int i) {
        this.totalAmountLimit = i;
    }

    public int bn() {
        return getPaymentFee();
    }

    public int cn() {
        return getShippingFee();
    }

    public Integer dn() {
        return getSubTotal();
    }

    public int en() {
        return getTotalAmount();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderRegistResponse)) {
            return false;
        }
        PhotoOrderRegistResponse photoOrderRegistResponse = (PhotoOrderRegistResponse) other;
        return t.a(an(), photoOrderRegistResponse.an()) && bn() == photoOrderRegistResponse.bn() && cn() == photoOrderRegistResponse.cn() && t.a(dn(), photoOrderRegistResponse.dn()) && en() == photoOrderRegistResponse.en() && t.a(Zm(), photoOrderRegistResponse.Zm()) && fn() == photoOrderRegistResponse.fn();
    }

    public int fn() {
        return getTotalAmountLimit();
    }

    /* JADX INFO: renamed from: gm, reason: from getter */
    public int getTotalAmountLimit() {
        return this.totalAmountLimit;
    }

    public int hashCode() {
        return (((((((((((an().hashCode() * 31) + Integer.hashCode(bn())) * 31) + Integer.hashCode(cn())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + Integer.hashCode(en())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + Integer.hashCode(fn());
    }

    public void kh(int i) {
        this.totalAmount = i;
    }

    /* JADX INFO: renamed from: m4, reason: from getter */
    public Integer getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: t6, reason: from getter */
    public int getTotalAmount() {
        return this.totalAmount;
    }

    public String toString() {
        return "PhotoOrderRegistResponse(orderUniqueId=" + an() + ", paymentFee=" + bn() + ", shippingFee=" + cn() + ", subTotal=" + dn() + ", totalAmount=" + en() + ", numberOfCd=" + Zm() + ", totalAmountLimit=" + fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderRegistResponse(String str, int i, int i2, Integer num, int i3, Integer num2, int i4, int i9, k kVar) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? 0 : i, (i9 & 4) != 0 ? 0 : i2, (i9 & 8) != 0 ? null : num, (i9 & 16) != 0 ? 0 : i3, (i9 & 32) != 0 ? null : num2, (i9 & 64) != 0 ? 0 : i4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderRegistResponse(String str, int i, int i2, Integer num, int i3, Integer num2, int i4) {
        t.f(str, "orderUniqueId");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Ih(str);
        Ad(i);
        Sf(i2);
        T4(num);
        kh(i3);
        D6(num2);
        bf(i4);
    }
}
