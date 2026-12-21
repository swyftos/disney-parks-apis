package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3492g3;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoOrderHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u00108R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u00108R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010GR$\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010C\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u00105\u001a\u0004\bR\u0010\u001b\"\u0004\bS\u00108R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u00105\u001a\u0004\bU\u0010\u001b\"\u0004\bV\u00108R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010C\u001a\u0004\b^\u0010E\"\u0004\b_\u0010GR$\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010X\u001a\u0004\ba\u0010Z\"\u0004\bb\u0010\\R(\u0010i\u001a\u0004\u0018\u00010c2\b\u0010d\u001a\u0004\u0018\u00010c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006j"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "item", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "billingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "shippingAddress", "", "orderNumber", "Ljava/util/Date;", "orderDateTime", "photoPaymentMethodEnumValue", "", "paymentFee", "shippingFee", "subTotal", "totalAmount", "deliveryTimeBandName", "creditCardNumber", "", "reorderEnabled", "numberOfCd", "downloadExpiration", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "Jn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "setItem", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "setBillingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "Rn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "setShippingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;)V", "d", "Ljava/lang/String;", "Mn", "setOrderNumber", "(Ljava/lang/String;)V", "e", "Ljava/util/Date;", "Ln", "()Ljava/util/Date;", "setOrderDateTime", "(Ljava/util/Date;)V", "f", "Pn", "setPhotoPaymentMethodEnumValue", "g", "Ljava/lang/Integer;", "Nn", "()Ljava/lang/Integer;", "setPaymentFee", "(Ljava/lang/Integer;)V", "h", "Sn", "setShippingFee", "i", "Tn", "setSubTotal", "j", "Un", "setTotalAmount", "k", "Hn", "setDeliveryTimeBandName", "l", "Gn", "setCreditCardNumber", "m", "Ljava/lang/Boolean;", "Qn", "()Ljava/lang/Boolean;", "setReorderEnabled", "(Ljava/lang/Boolean;)V", "n", "Kn", "setNumberOfCd", "o", "In", "setDownloadExpiration", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "value", "On", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "setPaymentMethod", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "paymentMethod", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderHistory extends AbstractC3465c0 implements InterfaceC3492g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("item")
    private PhotoOrderItem item;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("billingAddress")
    private PhotoHistoryBillingAddress billingAddress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("shippingAddress")
    private PhotoHistoryShippingAddress shippingAddress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("orderNumber")
    private String orderNumber;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("orderDateTime")
    private Date orderDateTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("paymentMethod")
    private String photoPaymentMethodEnumValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("paymentFee")
    private Integer paymentFee;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("shippingFee")
    private Integer shippingFee;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("subTotal")
    private Integer subTotal;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("totalAmount")
    private Integer totalAmount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("deliveryTimeBandName")
    private String deliveryTimeBandName;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("creditCardNumber")
    private String creditCardNumber;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("reorderEnabled")
    private Boolean reorderEnabled;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("numberOfCd")
    private Integer numberOfCd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("downloadExpiration")
    private Boolean downloadExpiration;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderHistory() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A3, reason: from getter */
    public String getOrderNumber() {
        return this.orderNumber;
    }

    /* JADX INFO: renamed from: Ad, reason: from getter */
    public PhotoHistoryBillingAddress getBillingAddress() {
        return this.billingAddress;
    }

    public void D3(Date date) {
        this.orderDateTime = date;
    }

    public void D6(Integer num) {
        this.numberOfCd = num;
    }

    /* JADX INFO: renamed from: F3, reason: from getter */
    public Date getOrderDateTime() {
        return this.orderDateTime;
    }

    public PhotoHistoryBillingAddress Fn() {
        return getBillingAddress();
    }

    public void Gi(Integer num) {
        this.totalAmount = num;
    }

    public String Gn() {
        return getCreditCardNumber();
    }

    public String Hn() {
        return getDeliveryTimeBandName();
    }

    public Boolean In() {
        return getDownloadExpiration();
    }

    /* JADX INFO: renamed from: J4, reason: from getter */
    public Integer getShippingFee() {
        return this.shippingFee;
    }

    public PhotoOrderItem Jn() {
        return getItem();
    }

    public Integer Kn() {
        return getNumberOfCd();
    }

    /* JADX INFO: renamed from: L8, reason: from getter */
    public Boolean getReorderEnabled() {
        return this.reorderEnabled;
    }

    public Date Ln() {
        return getOrderDateTime();
    }

    /* JADX INFO: renamed from: Mk, reason: from getter */
    public PhotoOrderItem getItem() {
        return this.item;
    }

    public String Mn() {
        return getOrderNumber();
    }

    public Integer Nn() {
        return getPaymentFee();
    }

    /* JADX INFO: renamed from: Ok, reason: from getter */
    public String getDeliveryTimeBandName() {
        return this.deliveryTimeBandName;
    }

    public PhotoPaymentMethodEnum On() {
        for (PhotoPaymentMethodEnum photoPaymentMethodEnum : PhotoPaymentMethodEnum.values()) {
            if (C4448t.a(photoPaymentMethodEnum.getValue(), Pn())) {
                return photoPaymentMethodEnum;
            }
        }
        return null;
    }

    public String Pn() {
        return getPhotoPaymentMethodEnumValue();
    }

    /* JADX INFO: renamed from: Q8, reason: from getter */
    public String getPhotoPaymentMethodEnumValue() {
        return this.photoPaymentMethodEnumValue;
    }

    public Boolean Qn() {
        return getReorderEnabled();
    }

    /* JADX INFO: renamed from: R5, reason: from getter */
    public Integer getPaymentFee() {
        return this.paymentFee;
    }

    public PhotoHistoryShippingAddress Rn() {
        return getShippingAddress();
    }

    public Integer Sn() {
        return getShippingFee();
    }

    public void T4(Integer num) {
        this.subTotal = num;
    }

    /* JADX INFO: renamed from: Tb, reason: from getter */
    public String getCreditCardNumber() {
        return this.creditCardNumber;
    }

    /* JADX INFO: renamed from: Tk, reason: from getter */
    public PhotoHistoryShippingAddress getShippingAddress() {
        return this.shippingAddress;
    }

    public Integer Tn() {
        return getSubTotal();
    }

    /* JADX INFO: renamed from: U4, reason: from getter */
    public Integer getNumberOfCd() {
        return this.numberOfCd;
    }

    public Integer Un() {
        return getTotalAmount();
    }

    public void Vc(String str) {
        this.photoPaymentMethodEnumValue = str;
    }

    public void Xm(Boolean bool) {
        this.reorderEnabled = bool;
    }

    public void Y6(Integer num) {
        this.paymentFee = num;
    }

    public void ac(String str) {
        this.deliveryTimeBandName = str;
    }

    public void ag(PhotoHistoryBillingAddress photoHistoryBillingAddress) {
        this.billingAddress = photoHistoryBillingAddress;
    }

    public void b3(String str) {
        this.orderNumber = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderHistory)) {
            return false;
        }
        PhotoOrderHistory photoOrderHistory = (PhotoOrderHistory) other;
        return C4448t.a(Jn(), photoOrderHistory.Jn()) && C4448t.a(Fn(), photoOrderHistory.Fn()) && C4448t.a(Rn(), photoOrderHistory.Rn()) && C4448t.a(Mn(), photoOrderHistory.Mn()) && C4448t.a(Ln(), photoOrderHistory.Ln()) && C4448t.a(Pn(), photoOrderHistory.Pn()) && C4448t.a(Nn(), photoOrderHistory.Nn()) && C4448t.a(Sn(), photoOrderHistory.Sn()) && C4448t.a(Tn(), photoOrderHistory.Tn()) && C4448t.a(Un(), photoOrderHistory.Un()) && C4448t.a(Hn(), photoOrderHistory.Hn()) && C4448t.a(Gn(), photoOrderHistory.Gn()) && C4448t.a(Qn(), photoOrderHistory.Qn()) && C4448t.a(Kn(), photoOrderHistory.Kn()) && C4448t.a(In(), photoOrderHistory.In());
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((Jn() == null ? 0 : Jn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (In() != null ? In().hashCode() : 0);
    }

    /* JADX INFO: renamed from: m4, reason: from getter */
    public Integer getSubTotal() {
        return this.subTotal;
    }

    public void nc(String str) {
        this.creditCardNumber = str;
    }

    /* JADX INFO: renamed from: t6, reason: from getter */
    public Integer getTotalAmount() {
        return this.totalAmount;
    }

    public String toString() {
        return "PhotoOrderHistory(item=" + Jn() + ", billingAddress=" + Fn() + ", shippingAddress=" + Rn() + ", orderNumber=" + Mn() + ", orderDateTime=" + Ln() + ", photoPaymentMethodEnumValue=" + Pn() + ", paymentFee=" + Nn() + ", shippingFee=" + Sn() + ", subTotal=" + Tn() + ", totalAmount=" + Un() + ", deliveryTimeBandName=" + Hn() + ", creditCardNumber=" + Gn() + ", reorderEnabled=" + Qn() + ", numberOfCd=" + Kn() + ", downloadExpiration=" + In() + ")";
    }

    /* JADX INFO: renamed from: v6, reason: from getter */
    public Boolean getDownloadExpiration() {
        return this.downloadExpiration;
    }

    public void ve(PhotoOrderItem photoOrderItem) {
        this.item = photoOrderItem;
    }

    public void wc(PhotoHistoryShippingAddress photoHistoryShippingAddress) {
        this.shippingAddress = photoHistoryShippingAddress;
    }

    public void xl(Integer num) {
        this.shippingFee = num;
    }

    public void z5(Boolean bool) {
        this.downloadExpiration = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderHistory(PhotoOrderItem photoOrderItem, PhotoHistoryBillingAddress photoHistoryBillingAddress, PhotoHistoryShippingAddress photoHistoryShippingAddress, String str, Date date, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, String str4, Boolean bool, Integer num5, Boolean bool2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : photoOrderItem, (i10 & 2) != 0 ? null : photoHistoryBillingAddress, (i10 & 4) != 0 ? null : photoHistoryShippingAddress, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : date, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : num, (i10 & 128) != 0 ? null : num2, (i10 & 256) != 0 ? null : num3, (i10 & 512) != 0 ? null : num4, (i10 & 1024) != 0 ? null : str3, (i10 & 2048) != 0 ? null : str4, (i10 & 4096) != 0 ? null : bool, (i10 & 8192) != 0 ? null : num5, (i10 & 16384) != 0 ? null : bool2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderHistory(PhotoOrderItem photoOrderItem, PhotoHistoryBillingAddress photoHistoryBillingAddress, PhotoHistoryShippingAddress photoHistoryShippingAddress, String str, Date date, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, String str4, Boolean bool, Integer num5, Boolean bool2) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        ve(photoOrderItem);
        ag(photoHistoryBillingAddress);
        wc(photoHistoryShippingAddress);
        b3(str);
        D3(date);
        Vc(str2);
        Y6(num);
        xl(num2);
        T4(num3);
        Gi(num4);
        ac(str3);
        nc(str4);
        Xm(bool);
        D6(num5);
        z5(bool2);
    }
}
