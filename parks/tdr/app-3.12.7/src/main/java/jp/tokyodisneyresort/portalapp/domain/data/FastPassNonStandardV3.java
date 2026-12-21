package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1456p;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3497h2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FastPassNonStandardV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B³\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010/R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010=R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010?\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010,\u001a\u0004\bK\u0010\u001c\"\u0004\bL\u0010/R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010,\u001a\u0004\bN\u0010\u001c\"\u0004\bO\u0010/R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010,\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010/R(\u0010_\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006`"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "returnStartDate", "returnEndDate", "fastPassNonStandardTypeValue", "", "usesAllowed", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "entitlements", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "availableFacilityCodeList", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardAvailableFacility;", "availableFacilityList", "caution", "imageUrl", "", "isShowStartTime", "refundHtmlText", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ILio/realm/W;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ue", "setEndDateTime", "c", "Ljava/lang/String;", "Hn", "setBookingId", "(Ljava/lang/String;)V", "d", "Nn", "setReturnStartDate", "e", "Mn", "setReturnEndDate", "f", "Jn", "setFastPassNonStandardTypeValue", "g", "I", "Pn", "setUsesAllowed", "(I)V", "h", "Lio/realm/W;", "In", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "i", "Fn", "setAvailableFacilityCodeList", "j", "Gn", "setAvailableFacilityList", "k", "c4", "setCaution", "l", "Kn", "setImageUrl", "m", "Ljava/lang/Boolean;", "Qn", "()Ljava/lang/Boolean;", "setShowStartTime", "(Ljava/lang/Boolean;)V", "n", "Ln", "setRefundHtmlText", "LL7/p;", "value", "On", "()LL7/p;", "setType", "(LL7/p;)V", "type", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardV3 extends AbstractC3465c0 implements InterfaceC3497h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startDateTime")
    private Date startDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endDateTime")
    private Date endDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("bookingId")
    private String bookingId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("returnStartDate")
    private Date returnStartDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("returnEndDate")
    private Date returnEndDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String fastPassNonStandardTypeValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("usesAllowed")
    private int usesAllowed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("entitlements")
    private W<FastPassNonStandardEntitlementV3> entitlements;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("availableFacilityCodeList")
    private W<RealmString> availableFacilityCodeList;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("availableFacilityList")
    private W<FastPassNonStandardAvailableFacility> availableFacilityList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("isShowStartTime")
    private Boolean isShowStartTime;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("refundHtmlText")
    private String refundHtmlText;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardV3() {
        this(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 16383, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: C7, reason: from getter */
    public W getAvailableFacilityList() {
        return this.availableFacilityList;
    }

    /* JADX INFO: renamed from: Fk, reason: from getter */
    public W getAvailableFacilityCodeList() {
        return this.availableFacilityCodeList;
    }

    public void Fm(Date date) {
        this.returnEndDate = date;
    }

    public W<RealmString> Fn() {
        return getAvailableFacilityCodeList();
    }

    public void G(String str) {
        this.caution = str;
    }

    public W<FastPassNonStandardAvailableFacility> Gn() {
        return getAvailableFacilityList();
    }

    /* JADX INFO: renamed from: H8, reason: from getter */
    public Date getReturnStartDate() {
        return this.returnStartDate;
    }

    public void Hk(Date date) {
        this.returnStartDate = date;
    }

    public String Hn() {
        return getBookingId();
    }

    public void Ie(Boolean bool) {
        this.isShowStartTime = bool;
    }

    public W<FastPassNonStandardEntitlementV3> In() {
        return getEntitlements();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public String Jn() {
        return getFastPassNonStandardTypeValue();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public String Kn() {
        return getImageUrl();
    }

    /* JADX INFO: renamed from: Lc, reason: from getter */
    public String getFastPassNonStandardTypeValue() {
        return this.fastPassNonStandardTypeValue;
    }

    public String Ln() {
        return getRefundHtmlText();
    }

    public Date Mn() {
        return getReturnEndDate();
    }

    public Date Nn() {
        return getReturnStartDate();
    }

    public EnumC1456p On() {
        for (EnumC1456p enumC1456p : EnumC1456p.values()) {
            if (C4448t.a(enumC1456p.getValue(), Jn())) {
                return enumC1456p;
            }
        }
        return null;
    }

    public int Pn() {
        return getUsesAllowed();
    }

    public Boolean Qn() {
        return getIsShowStartTime();
    }

    public void R3(W w10) {
        this.entitlements = w10;
    }

    public Date S8() {
        return getStartDateTime();
    }

    public void Y2(Date date) {
        this.endDateTime = date;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public String getBookingId() {
        return this.bookingId;
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public W getEntitlements() {
        return this.entitlements;
    }

    public void c3(String str) {
        this.bookingId = str;
    }

    public String c4() {
        return getCaution();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardV3)) {
            return false;
        }
        FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) other;
        return C4448t.a(S8(), fastPassNonStandardV3.S8()) && C4448t.a(ue(), fastPassNonStandardV3.ue()) && C4448t.a(Hn(), fastPassNonStandardV3.Hn()) && C4448t.a(Nn(), fastPassNonStandardV3.Nn()) && C4448t.a(Mn(), fastPassNonStandardV3.Mn()) && C4448t.a(Jn(), fastPassNonStandardV3.Jn()) && Pn() == fastPassNonStandardV3.Pn() && C4448t.a(In(), fastPassNonStandardV3.In()) && C4448t.a(Fn(), fastPassNonStandardV3.Fn()) && C4448t.a(Gn(), fastPassNonStandardV3.Gn()) && C4448t.a(c4(), fastPassNonStandardV3.c4()) && C4448t.a(Kn(), fastPassNonStandardV3.Kn()) && C4448t.a(Qn(), fastPassNonStandardV3.Qn()) && C4448t.a(Ln(), fastPassNonStandardV3.Ln());
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: fn, reason: from getter */
    public Date getReturnEndDate() {
        return this.returnEndDate;
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    /* JADX INFO: renamed from: gd, reason: from getter */
    public int getUsesAllowed() {
        return this.usesAllowed;
    }

    public void gf(String str) {
        this.fastPassNonStandardTypeValue = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((S8().hashCode() * 31) + ue().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Jn().hashCode()) * 31) + Integer.hashCode(Pn())) * 31) + In().hashCode()) * 31) + Fn().hashCode()) * 31) + Gn().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (Ln() != null ? Ln().hashCode() : 0);
    }

    /* JADX INFO: renamed from: jh, reason: from getter */
    public String getRefundHtmlText() {
        return this.refundHtmlText;
    }

    /* JADX INFO: renamed from: nb, reason: from getter */
    public Boolean getIsShowStartTime() {
        return this.isShowStartTime;
    }

    public void p7(String str) {
        this.refundHtmlText = str;
    }

    public void qe(W w10) {
        this.availableFacilityCodeList = w10;
    }

    public void qg(int i10) {
        this.usesAllowed = i10;
    }

    public void ri(W w10) {
        this.availableFacilityList = w10;
    }

    public String toString() {
        return "FastPassNonStandardV3(startDateTime=" + S8() + ", endDateTime=" + ue() + ", bookingId=" + Hn() + ", returnStartDate=" + Nn() + ", returnEndDate=" + Mn() + ", fastPassNonStandardTypeValue=" + Jn() + ", usesAllowed=" + Pn() + ", entitlements=" + In() + ", availableFacilityCodeList=" + Fn() + ", availableFacilityList=" + Gn() + ", caution=" + c4() + ", imageUrl=" + Kn() + ", isShowStartTime=" + Qn() + ", refundHtmlText=" + Ln() + ")";
    }

    public Date ue() {
        return getEndDateTime();
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardV3(Date date, Date date2, String str, Date date3, Date date4, String str2, int i10, W w10, W w11, W w12, String str3, String str4, Boolean bool, String str5, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? new Date() : date, (i11 & 2) != 0 ? new Date() : date2, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : date3, (i11 & 16) != 0 ? null : date4, (i11 & 32) != 0 ? "TODAY_FASTPASS" : str2, (i11 & 64) != 0 ? 0 : i10, (i11 & 128) != 0 ? new W() : w10, (i11 & 256) != 0 ? new W() : w11, (i11 & 512) != 0 ? new W() : w12, (i11 & 1024) != 0 ? null : str3, (i11 & 2048) != 0 ? null : str4, (i11 & 4096) != 0 ? null : bool, (i11 & 8192) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardV3(Date startDateTime, Date endDateTime, String str, Date date, Date date2, String fastPassNonStandardTypeValue, int i10, W<FastPassNonStandardEntitlementV3> entitlements, W<RealmString> availableFacilityCodeList, W<FastPassNonStandardAvailableFacility> availableFacilityList, String str2, String str3, Boolean bool, String str4) {
        C4448t.f(startDateTime, "startDateTime");
        C4448t.f(endDateTime, "endDateTime");
        C4448t.f(fastPassNonStandardTypeValue, "fastPassNonStandardTypeValue");
        C4448t.f(entitlements, "entitlements");
        C4448t.f(availableFacilityCodeList, "availableFacilityCodeList");
        C4448t.f(availableFacilityList, "availableFacilityList");
        if (this instanceof o) {
            ((o) this).jj();
        }
        g4(startDateTime);
        Y2(endDateTime);
        c3(str);
        Hk(date);
        Fm(date2);
        gf(fastPassNonStandardTypeValue);
        qg(i10);
        R3(entitlements);
        qe(availableFacilityCodeList);
        ri(availableFacilityList);
        G(str2);
        K0(str3);
        Ie(bool);
        p7(str4);
    }
}
