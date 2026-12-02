package jp.tokyodisneyresort.portalapp.domain.data;

import O7.C0;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1553j2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FastPassStandardV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010*R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010\u0015\"\u0004\b6\u0010*R\"\u0010\f\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010*R\"\u0010\u0011\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010*R(\u0010L\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "facilityCode", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "availableFacility", "caution", "operationalDate", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "imageUrl", "standardTypeValue", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;Ljava/lang/String;Ljava/util/Date;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "O8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ge", "setEndDateTime", "c", "Ljava/lang/String;", "an", "setBookingId", "(Ljava/lang/String;)V", "d", "a4", "setFacilityCode", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "setAvailableFacility", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;)V", "f", "c4", "setCaution", "g", "dn", "setOperationalDate", "h", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "i", "cn", "setImageUrl", "j", "fn", "setStandardTypeValue", "LO7/C0;", "value", "en", "()LO7/C0;", "setStandardType", "(LO7/C0;)V", "standardType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassStandardV2 extends AbstractC1490c0 implements InterfaceC1553j2 {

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
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("availableFacility")
    private FastPassAvailableFacility availableFacility;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("operationalDate")
    private Date operationalDate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("entitlements")
    private W<FastPassStandardEntitlementV2> entitlements;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("standardType")
    private String standardTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassStandardV2() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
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

    /* JADX INFO: renamed from: K4, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    public Date O8() {
        return getStartDateTime();
    }

    public void R3(W w) {
        this.entitlements = w;
    }

    public void Y2(Date date) {
        this.endDateTime = date;
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public String getBookingId() {
        return this.bookingId;
    }

    public FastPassAvailableFacility Zm() {
        return getAvailableFacility();
    }

    /* JADX INFO: renamed from: a3, reason: from getter */
    public W getEntitlements() {
        return this.entitlements;
    }

    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getBookingId();
    }

    public void b9(FastPassAvailableFacility fastPassAvailableFacility) {
        this.availableFacility = fastPassAvailableFacility;
    }

    public W<FastPassStandardEntitlementV2> bn() {
        return getEntitlements();
    }

    public void c3(String str) {
        this.bookingId = str;
    }

    public String c4() {
        return getCaution();
    }

    public String cn() {
        return getImageUrl();
    }

    public Date dn() {
        return getOperationalDate();
    }

    public C0 en() {
        for (C0 c0 : C0.values()) {
            if (t.a(c0.getValue(), fn())) {
                return c0;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassStandardV2)) {
            return false;
        }
        FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) other;
        return t.a(O8(), fastPassStandardV2.O8()) && t.a(ge(), fastPassStandardV2.ge()) && t.a(an(), fastPassStandardV2.an()) && t.a(a4(), fastPassStandardV2.a4()) && t.a(Zm(), fastPassStandardV2.Zm()) && t.a(c4(), fastPassStandardV2.c4()) && t.a(dn(), fastPassStandardV2.dn()) && t.a(bn(), fastPassStandardV2.bn()) && t.a(cn(), fastPassStandardV2.cn()) && t.a(fn(), fastPassStandardV2.fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public String fn() {
        return getStandardTypeValue();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    public Date ge() {
        return getEndDateTime();
    }

    public int hashCode() {
        return (((((((((((((((((O8().hashCode() * 31) + ge().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + a4().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + dn().hashCode()) * 31) + bn().hashCode()) * 31) + (cn() != null ? cn().hashCode() : 0)) * 31) + fn().hashCode();
    }

    public void l4(Date date) {
        this.operationalDate = date;
    }

    /* JADX INFO: renamed from: o6, reason: from getter */
    public FastPassAvailableFacility getAvailableFacility() {
        return this.availableFacility;
    }

    public void pe(String str) {
        this.standardTypeValue = str;
    }

    public String toString() {
        return "FastPassStandardV2(startDateTime=" + O8() + ", endDateTime=" + ge() + ", bookingId=" + an() + ", facilityCode=" + a4() + ", availableFacility=" + Zm() + ", caution=" + c4() + ", operationalDate=" + dn() + ", entitlements=" + bn() + ", imageUrl=" + cn() + ", standardTypeValue=" + fn() + ")";
    }

    /* JADX INFO: renamed from: ua, reason: from getter */
    public String getStandardTypeValue() {
        return this.standardTypeValue;
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassStandardV2(Date date, Date date2, String str, String str2, FastPassAvailableFacility fastPassAvailableFacility, String str3, Date date3, W w, String str4, String str5, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? null : fastPassAvailableFacility, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? new Date() : date3, (i & 128) != 0 ? new W() : w, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? "PRIORITY_PASS" : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassStandardV2(Date date, Date date2, String str, String str2, FastPassAvailableFacility fastPassAvailableFacility, String str3, Date date3, W<FastPassStandardEntitlementV2> w, String str4, String str5) {
        t.f(date, "startDateTime");
        t.f(date2, "endDateTime");
        t.f(str2, "facilityCode");
        t.f(date3, "operationalDate");
        t.f(w, "entitlements");
        t.f(str5, "standardTypeValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        g4(date);
        Y2(date2);
        c3(str);
        g(str2);
        b9(fastPassAvailableFacility);
        G(str3);
        l4(date3);
        R3(w);
        K0(str4);
        pe(str5);
    }
}
