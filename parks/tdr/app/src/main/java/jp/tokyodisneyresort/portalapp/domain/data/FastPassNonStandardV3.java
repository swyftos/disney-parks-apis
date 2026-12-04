package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0724p;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1516g2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FastPassNonStandardV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B³\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010/R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R\"\u0010\n\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010/R\"\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010=R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010?\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010,\u001a\u0004\bK\u0010\u001c\"\u0004\bL\u0010/R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010,\u001a\u0004\bN\u0010\u001c\"\u0004\bO\u0010/R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010,\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010/R(\u0010_\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010Y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006`"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "returnStartDate", "returnEndDate", "fastPassNonStandardTypeValue", "", "usesAllowed", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "entitlements", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "availableFacilityCodeList", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardAvailableFacility;", "availableFacilityList", "caution", "imageUrl", "", "isShowStartTime", "refundHtmlText", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ILio/realm/W;Lio/realm/W;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ge", "setEndDateTime", "c", "Ljava/lang/String;", "bn", "setBookingId", "(Ljava/lang/String;)V", "d", "hn", "setReturnStartDate", "e", "gn", "setReturnEndDate", "f", "dn", "setFastPassNonStandardTypeValue", "g", "I", "jn", "setUsesAllowed", "(I)V", "h", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "i", "Zm", "setAvailableFacilityCodeList", "j", "an", "setAvailableFacilityList", "k", "c4", "setCaution", "l", "en", "setImageUrl", "m", "Ljava/lang/Boolean;", "kn", "()Ljava/lang/Boolean;", "setShowStartTime", "(Ljava/lang/Boolean;)V", "n", "fn", "setRefundHtmlText", "LO7/p;", "value", "in", "()LO7/p;", "setType", "(LO7/p;)V", "type", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassNonStandardV3 extends AbstractC1490c0 implements InterfaceC1516g2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startDateTime")
    private Date startDateTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("endDateTime")
    private Date endDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("bookingId")
    private String bookingId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("returnStartDate")
    private Date returnStartDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("returnEndDate")
    private Date returnEndDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("type")
    private String fastPassNonStandardTypeValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("usesAllowed")
    private int usesAllowed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("entitlements")
    private W<FastPassNonStandardEntitlementV3> entitlements;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("availableFacilityCodeList")
    private W<RealmString> availableFacilityCodeList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("availableFacilityList")
    private W<FastPassNonStandardAvailableFacility> availableFacilityList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("isShowStartTime")
    private Boolean isShowStartTime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("refundHtmlText")
    private String refundHtmlText;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardV3() {
        this(null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 16383, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: A7, reason: from getter */
    public W getAvailableFacilityList() {
        return this.availableFacilityList;
    }

    /* JADX INFO: renamed from: Bm, reason: from getter */
    public Date getReturnEndDate() {
        return this.returnEndDate;
    }

    /* JADX INFO: renamed from: D8, reason: from getter */
    public Date getReturnStartDate() {
        return this.returnStartDate;
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public Date O8() {
        return getStartDateTime();
    }

    public void Qe(String str) {
        this.fastPassNonStandardTypeValue = str;
    }

    /* JADX INFO: renamed from: Qg, reason: from getter */
    public String getRefundHtmlText() {
        return this.refundHtmlText;
    }

    public void R3(W w) {
        this.entitlements = w;
    }

    /* JADX INFO: renamed from: Tc, reason: from getter */
    public int getUsesAllowed() {
        return this.usesAllowed;
    }

    public void Vh(W w) {
        this.availableFacilityList = w;
    }

    public void Y2(Date date) {
        this.endDateTime = date;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public String getBookingId() {
        return this.bookingId;
    }

    public void Zf(int i) {
        this.usesAllowed = i;
    }

    public W<RealmString> Zm() {
        return getAvailableFacilityCodeList();
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public W getEntitlements() {
        return this.entitlements;
    }

    public W<FastPassNonStandardAvailableFacility> an() {
        return getAvailableFacilityList();
    }

    public void bm(Date date) {
        this.returnEndDate = date;
    }

    public String bn() {
        return getBookingId();
    }

    public void c3(String str) {
        this.bookingId = str;
    }

    public String c4() {
        return getCaution();
    }

    public void ce(W w) {
        this.availableFacilityCodeList = w;
    }

    public W<FastPassNonStandardEntitlementV3> cn() {
        return getEntitlements();
    }

    /* JADX INFO: renamed from: db, reason: from getter */
    public Boolean getIsShowStartTime() {
        return this.isShowStartTime;
    }

    public String dn() {
        return getFastPassNonStandardTypeValue();
    }

    public String en() {
        return getImageUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardV3)) {
            return false;
        }
        FastPassNonStandardV3 fastPassNonStandardV3 = (FastPassNonStandardV3) other;
        return t.a(O8(), fastPassNonStandardV3.O8()) && t.a(ge(), fastPassNonStandardV3.ge()) && t.a(bn(), fastPassNonStandardV3.bn()) && t.a(hn(), fastPassNonStandardV3.hn()) && t.a(gn(), fastPassNonStandardV3.gn()) && t.a(dn(), fastPassNonStandardV3.dn()) && jn() == fastPassNonStandardV3.jn() && t.a(cn(), fastPassNonStandardV3.cn()) && t.a(Zm(), fastPassNonStandardV3.Zm()) && t.a(an(), fastPassNonStandardV3.an()) && t.a(c4(), fastPassNonStandardV3.c4()) && t.a(en(), fastPassNonStandardV3.en()) && t.a(kn(), fastPassNonStandardV3.kn()) && t.a(fn(), fastPassNonStandardV3.fn());
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: fk, reason: from getter */
    public W getAvailableFacilityCodeList() {
        return this.availableFacilityCodeList;
    }

    public String fn() {
        return getRefundHtmlText();
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    public Date ge() {
        return getEndDateTime();
    }

    public Date gn() {
        return getReturnEndDate();
    }

    public int hashCode() {
        return (((((((((((((((((((((((((O8().hashCode() * 31) + ge().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + dn().hashCode()) * 31) + Integer.hashCode(jn())) * 31) + cn().hashCode()) * 31) + Zm().hashCode()) * 31) + an().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0);
    }

    public void hk(Date date) {
        this.returnStartDate = date;
    }

    public Date hn() {
        return getReturnStartDate();
    }

    public EnumC0724p in() {
        for (EnumC0724p enumC0724p : EnumC0724p.values()) {
            if (t.a(enumC0724p.getValue(), dn())) {
                return enumC0724p;
            }
        }
        return null;
    }

    public int jn() {
        return getUsesAllowed();
    }

    public Boolean kn() {
        return getIsShowStartTime();
    }

    public void o7(String str) {
        this.refundHtmlText = str;
    }

    public void te(Boolean bool) {
        this.isShowStartTime = bool;
    }

    public String toString() {
        return "FastPassNonStandardV3(startDateTime=" + O8() + ", endDateTime=" + ge() + ", bookingId=" + bn() + ", returnStartDate=" + hn() + ", returnEndDate=" + gn() + ", fastPassNonStandardTypeValue=" + dn() + ", usesAllowed=" + jn() + ", entitlements=" + cn() + ", availableFacilityCodeList=" + Zm() + ", availableFacilityList=" + an() + ", caution=" + c4() + ", imageUrl=" + en() + ", isShowStartTime=" + kn() + ", refundHtmlText=" + fn() + ")";
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: yc, reason: from getter */
    public String getFastPassNonStandardTypeValue() {
        return this.fastPassNonStandardTypeValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassNonStandardV3(Date date, Date date2, String str, Date date3, Date date4, String str2, int i, W w, W w2, W w3, String str3, String str4, Boolean bool, String str5, int i2, k kVar) {
        this((i2 & 1) != 0 ? new Date() : date, (i2 & 2) != 0 ? new Date() : date2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : date3, (i2 & 16) != 0 ? null : date4, (i2 & 32) != 0 ? "TODAY_FASTPASS" : str2, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? new W() : w, (i2 & 256) != 0 ? new W() : w2, (i2 & 512) != 0 ? new W() : w3, (i2 & 1024) != 0 ? null : str3, (i2 & 2048) != 0 ? null : str4, (i2 & 4096) != 0 ? null : bool, (i2 & 8192) != 0 ? null : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassNonStandardV3(Date date, Date date2, String str, Date date3, Date date4, String str2, int i, W<FastPassNonStandardEntitlementV3> w, W<RealmString> w2, W<FastPassNonStandardAvailableFacility> w3, String str3, String str4, Boolean bool, String str5) {
        t.f(date, "startDateTime");
        t.f(date2, "endDateTime");
        t.f(str2, "fastPassNonStandardTypeValue");
        t.f(w, "entitlements");
        t.f(w2, "availableFacilityCodeList");
        t.f(w3, "availableFacilityList");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        g4(date);
        Y2(date2);
        c3(str);
        hk(date3);
        bm(date4);
        Qe(str2);
        Zf(i);
        R3(w);
        ce(w2);
        Vh(w3);
        G(str3);
        K0(str4);
        te(bool);
        o7(str5);
    }
}
