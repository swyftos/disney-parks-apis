package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1493c3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoOrderHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\bD\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u00108R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u00108R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010GR$\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010C\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u00105\u001a\u0004\bR\u0010\u001b\"\u0004\bS\u00108R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u00105\u001a\u0004\bU\u0010\u001b\"\u0004\bV\u00108R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010C\u001a\u0004\b^\u0010E\"\u0004\b_\u0010GR$\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010X\u001a\u0004\ba\u0010Z\"\u0004\bb\u0010\\R(\u0010i\u001a\u0004\u0018\u00010c2\b\u0010d\u001a\u0004\u0018\u00010c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006j"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "item", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "billingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "shippingAddress", "", "orderNumber", "Ljava/util/Date;", "orderDateTime", "photoPaymentMethodEnumValue", "", "paymentFee", "shippingFee", "subTotal", "totalAmount", "deliveryTimeBandName", "creditCardNumber", "", "reorderEnabled", "numberOfCd", "downloadExpiration", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "dn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;", "setItem", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderItem;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;", "setBillingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryBillingAddress;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;", "setShippingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoHistoryShippingAddress;)V", "d", "Ljava/lang/String;", "gn", "setOrderNumber", "(Ljava/lang/String;)V", "e", "Ljava/util/Date;", "fn", "()Ljava/util/Date;", "setOrderDateTime", "(Ljava/util/Date;)V", "f", "jn", "setPhotoPaymentMethodEnumValue", "g", "Ljava/lang/Integer;", "hn", "()Ljava/lang/Integer;", "setPaymentFee", "(Ljava/lang/Integer;)V", "h", "mn", "setShippingFee", "i", "nn", "setSubTotal", "j", "on", "setTotalAmount", "k", "bn", "setDeliveryTimeBandName", "l", "an", "setCreditCardNumber", "m", "Ljava/lang/Boolean;", "kn", "()Ljava/lang/Boolean;", "setReorderEnabled", "(Ljava/lang/Boolean;)V", "n", "en", "setNumberOfCd", "o", "cn", "setDownloadExpiration", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "value", "in", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "setPaymentMethod", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "paymentMethod", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoOrderHistory extends AbstractC1490c0 implements InterfaceC1493c3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("item")
    private PhotoOrderItem item;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("billingAddress")
    private PhotoHistoryBillingAddress billingAddress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("shippingAddress")
    private PhotoHistoryShippingAddress shippingAddress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("orderNumber")
    private String orderNumber;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("orderDateTime")
    private Date orderDateTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("paymentMethod")
    private String photoPaymentMethodEnumValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("paymentFee")
    private Integer paymentFee;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("shippingFee")
    private Integer shippingFee;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("subTotal")
    private Integer subTotal;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("totalAmount")
    private Integer totalAmount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("deliveryTimeBandName")
    private String deliveryTimeBandName;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("creditCardNumber")
    private String creditCardNumber;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("reorderEnabled")
    private Boolean reorderEnabled;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("numberOfCd")
    private Integer numberOfCd;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("downloadExpiration")
    private Boolean downloadExpiration;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderHistory() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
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

    public void D6(Integer num) {
        this.numberOfCd = num;
    }

    /* JADX INFO: renamed from: F3, reason: from getter */
    public Date getOrderDateTime() {
        return this.orderDateTime;
    }

    /* JADX INFO: renamed from: H8, reason: from getter */
    public Boolean getReorderEnabled() {
        return this.reorderEnabled;
    }

    /* JADX INFO: renamed from: Ib, reason: from getter */
    public String getCreditCardNumber() {
        return this.creditCardNumber;
    }

    public void Ic(String str) {
        this.photoPaymentMethodEnumValue = str;
    }

    /* JADX INFO: renamed from: J4, reason: from getter */
    public Integer getShippingFee() {
        return this.shippingFee;
    }

    public void Jf(PhotoHistoryBillingAddress photoHistoryBillingAddress) {
        this.billingAddress = photoHistoryBillingAddress;
    }

    /* JADX INFO: renamed from: M8, reason: from getter */
    public String getPhotoPaymentMethodEnumValue() {
        return this.photoPaymentMethodEnumValue;
    }

    public void Pb(String str) {
        this.deliveryTimeBandName = str;
    }

    /* JADX INFO: renamed from: R5, reason: from getter */
    public Integer getPaymentFee() {
        return this.paymentFee;
    }

    public void T4(Integer num) {
        this.subTotal = num;
    }

    /* JADX INFO: renamed from: U4, reason: from getter */
    public Integer getNumberOfCd() {
        return this.numberOfCd;
    }

    public void Vk(Integer num) {
        this.shippingFee = num;
    }

    public void Y6(Integer num) {
        this.paymentFee = num;
    }

    public PhotoHistoryBillingAddress Zm() {
        return getBillingAddress();
    }

    public String an() {
        return getCreditCardNumber();
    }

    public void b3(String str) {
        this.orderNumber = str;
    }

    public void bc(String str) {
        this.creditCardNumber = str;
    }

    public String bn() {
        return getDeliveryTimeBandName();
    }

    public Boolean cn() {
        return getDownloadExpiration();
    }

    public PhotoOrderItem dn() {
        return getItem();
    }

    public Integer en() {
        return getNumberOfCd();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderHistory)) {
            return false;
        }
        PhotoOrderHistory photoOrderHistory = (PhotoOrderHistory) other;
        return t.a(dn(), photoOrderHistory.dn()) && t.a(Zm(), photoOrderHistory.Zm()) && t.a(ln(), photoOrderHistory.ln()) && t.a(gn(), photoOrderHistory.gn()) && t.a(fn(), photoOrderHistory.fn()) && t.a(jn(), photoOrderHistory.jn()) && t.a(hn(), photoOrderHistory.hn()) && t.a(mn(), photoOrderHistory.mn()) && t.a(nn(), photoOrderHistory.nn()) && t.a(on(), photoOrderHistory.on()) && t.a(bn(), photoOrderHistory.bn()) && t.a(an(), photoOrderHistory.an()) && t.a(kn(), photoOrderHistory.kn()) && t.a(en(), photoOrderHistory.en()) && t.a(cn(), photoOrderHistory.cn());
    }

    public Date fn() {
        return getOrderDateTime();
    }

    public String gn() {
        return getOrderNumber();
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((dn() == null ? 0 : dn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (cn() != null ? cn().hashCode() : 0);
    }

    public void he(PhotoOrderItem photoOrderItem) {
        this.item = photoOrderItem;
    }

    public Integer hn() {
        return getPaymentFee();
    }

    public PhotoPaymentMethodEnum in() {
        for (PhotoPaymentMethodEnum photoPaymentMethodEnum : PhotoPaymentMethodEnum.values()) {
            if (t.a(photoPaymentMethodEnum.getValue(), jn())) {
                return photoPaymentMethodEnum;
            }
        }
        return null;
    }

    public String jn() {
        return getPhotoPaymentMethodEnumValue();
    }

    public void kc(PhotoHistoryShippingAddress photoHistoryShippingAddress) {
        this.shippingAddress = photoHistoryShippingAddress;
    }

    public void ki(Integer num) {
        this.totalAmount = num;
    }

    public Boolean kn() {
        return getReorderEnabled();
    }

    public PhotoHistoryShippingAddress ln() {
        return getShippingAddress();
    }

    /* JADX INFO: renamed from: m4, reason: from getter */
    public Integer getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: md, reason: from getter */
    public PhotoHistoryBillingAddress getBillingAddress() {
        return this.billingAddress;
    }

    /* JADX INFO: renamed from: mk, reason: from getter */
    public PhotoOrderItem getItem() {
        return this.item;
    }

    public Integer mn() {
        return getShippingFee();
    }

    public Integer nn() {
        return getSubTotal();
    }

    /* JADX INFO: renamed from: ok, reason: from getter */
    public String getDeliveryTimeBandName() {
        return this.deliveryTimeBandName;
    }

    public Integer on() {
        return getTotalAmount();
    }

    /* JADX INFO: renamed from: t6, reason: from getter */
    public Integer getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: tk, reason: from getter */
    public PhotoHistoryShippingAddress getShippingAddress() {
        return this.shippingAddress;
    }

    public void tm(Boolean bool) {
        this.reorderEnabled = bool;
    }

    public String toString() {
        return "PhotoOrderHistory(item=" + dn() + ", billingAddress=" + Zm() + ", shippingAddress=" + ln() + ", orderNumber=" + gn() + ", orderDateTime=" + fn() + ", photoPaymentMethodEnumValue=" + jn() + ", paymentFee=" + hn() + ", shippingFee=" + mn() + ", subTotal=" + nn() + ", totalAmount=" + on() + ", deliveryTimeBandName=" + bn() + ", creditCardNumber=" + an() + ", reorderEnabled=" + kn() + ", numberOfCd=" + en() + ", downloadExpiration=" + cn() + ")";
    }

    /* JADX INFO: renamed from: v6, reason: from getter */
    public Boolean getDownloadExpiration() {
        return this.downloadExpiration;
    }

    public void z5(Boolean bool) {
        this.downloadExpiration = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoOrderHistory(PhotoOrderItem photoOrderItem, PhotoHistoryBillingAddress photoHistoryBillingAddress, PhotoHistoryShippingAddress photoHistoryShippingAddress, String str, Date date, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, String str4, Boolean bool, Integer num5, Boolean bool2, int i, k kVar) {
        this((i & 1) != 0 ? null : photoOrderItem, (i & 2) != 0 ? null : photoHistoryBillingAddress, (i & 4) != 0 ? null : photoHistoryShippingAddress, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : date, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? null : num4, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : bool, (i & 8192) != 0 ? null : num5, (i & 16384) != 0 ? null : bool2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoOrderHistory(PhotoOrderItem photoOrderItem, PhotoHistoryBillingAddress photoHistoryBillingAddress, PhotoHistoryShippingAddress photoHistoryShippingAddress, String str, Date date, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, String str4, Boolean bool, Integer num5, Boolean bool2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        he(photoOrderItem);
        Jf(photoHistoryBillingAddress);
        kc(photoHistoryShippingAddress);
        b3(str);
        D3(date);
        Ic(str2);
        Y6(num);
        Vk(num2);
        T4(num3);
        ki(num4);
        Pb(str3);
        bc(str4);
        tm(bool);
        D6(num5);
        z5(bool2);
    }
}
