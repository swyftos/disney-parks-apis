package jp.tokyodisneyresort.portalapp.domain.data;

import L7.C0;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3534k2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FastPassStandardV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010*R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010\u0015\"\u0004\b6\u0010*R\"\u0010\f\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010*R\"\u0010\u0011\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010*R(\u0010L\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "Lio/realm/c0;", "", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "bookingId", "facilityCode", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "availableFacility", "caution", "operationalDate", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "entitlements", "imageUrl", "standardTypeValue", "<init>", "(Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;Ljava/lang/String;Ljava/util/Date;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "S8", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "b", "ue", "setEndDateTime", "c", "Ljava/lang/String;", "Gn", "setBookingId", "(Ljava/lang/String;)V", "d", "a4", "setFacilityCode", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;", "setAvailableFacility", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassAvailableFacility;)V", "f", "c4", "setCaution", "g", "Jn", "setOperationalDate", "h", "Lio/realm/W;", "Hn", "()Lio/realm/W;", "setEntitlements", "(Lio/realm/W;)V", "i", "In", "setImageUrl", "j", "Ln", "setStandardTypeValue", "LL7/C0;", "value", "Kn", "()LL7/C0;", "setStandardType", "(LL7/C0;)V", "standardType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassStandardV2 extends AbstractC3465c0 implements InterfaceC3534k2 {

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
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("availableFacility")
    private FastPassAvailableFacility availableFacility;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("operationalDate")
    private Date operationalDate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("entitlements")
    private W<FastPassStandardEntitlementV2> entitlements;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("standardType")
    private String standardTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassStandardV2() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: Da, reason: from getter */
    public String getStandardTypeValue() {
        return this.standardTypeValue;
    }

    public void Ee(String str) {
        this.standardTypeValue = str;
    }

    public FastPassAvailableFacility Fn() {
        return getAvailableFacility();
    }

    public void G(String str) {
        this.caution = str;
    }

    public String Gn() {
        return getBookingId();
    }

    public W<FastPassStandardEntitlementV2> Hn() {
        return getEntitlements();
    }

    public String In() {
        return getImageUrl();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public Date Jn() {
        return getOperationalDate();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    /* JADX INFO: renamed from: K4, reason: from getter */
    public Date getOperationalDate() {
        return this.operationalDate;
    }

    public C0 Kn() {
        for (C0 c10 : C0.values()) {
            if (C4448t.a(c10.getValue(), Ln())) {
                return c10;
            }
        }
        return null;
    }

    public String Ln() {
        return getStandardTypeValue();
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

    public String a4() {
        return getFacilityCode();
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
        if (!(other instanceof FastPassStandardV2)) {
            return false;
        }
        FastPassStandardV2 fastPassStandardV2 = (FastPassStandardV2) other;
        return C4448t.a(S8(), fastPassStandardV2.S8()) && C4448t.a(ue(), fastPassStandardV2.ue()) && C4448t.a(Gn(), fastPassStandardV2.Gn()) && C4448t.a(a4(), fastPassStandardV2.a4()) && C4448t.a(Fn(), fastPassStandardV2.Fn()) && C4448t.a(c4(), fastPassStandardV2.c4()) && C4448t.a(Jn(), fastPassStandardV2.Jn()) && C4448t.a(Hn(), fastPassStandardV2.Hn()) && C4448t.a(In(), fastPassStandardV2.In()) && C4448t.a(Ln(), fastPassStandardV2.Ln());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    /* JADX INFO: renamed from: f4, reason: from getter */
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public void f9(FastPassAvailableFacility fastPassAvailableFacility) {
        this.availableFacility = fastPassAvailableFacility;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public void g4(Date date) {
        this.startDateTime = date;
    }

    public int hashCode() {
        return (((((((((((((((((S8().hashCode() * 31) + ue().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + a4().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + Jn().hashCode()) * 31) + Hn().hashCode()) * 31) + (In() != null ? In().hashCode() : 0)) * 31) + Ln().hashCode();
    }

    public void l4(Date date) {
        this.operationalDate = date;
    }

    /* JADX INFO: renamed from: o6, reason: from getter */
    public FastPassAvailableFacility getAvailableFacility() {
        return this.availableFacility;
    }

    public String toString() {
        return "FastPassStandardV2(startDateTime=" + S8() + ", endDateTime=" + ue() + ", bookingId=" + Gn() + ", facilityCode=" + a4() + ", availableFacility=" + Fn() + ", caution=" + c4() + ", operationalDate=" + Jn() + ", entitlements=" + Hn() + ", imageUrl=" + In() + ", standardTypeValue=" + Ln() + ")";
    }

    public Date ue() {
        return getEndDateTime();
    }

    /* JADX INFO: renamed from: y3, reason: from getter */
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassStandardV2(Date date, Date date2, String str, String str2, FastPassAvailableFacility fastPassAvailableFacility, String str3, Date date3, W w10, String str4, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? "" : str2, (i10 & 16) != 0 ? null : fastPassAvailableFacility, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? new Date() : date3, (i10 & 128) != 0 ? new W() : w10, (i10 & 256) != 0 ? null : str4, (i10 & 512) != 0 ? "PRIORITY_PASS" : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassStandardV2(Date startDateTime, Date endDateTime, String str, String facilityCode, FastPassAvailableFacility fastPassAvailableFacility, String str2, Date operationalDate, W<FastPassStandardEntitlementV2> entitlements, String str3, String standardTypeValue) {
        C4448t.f(startDateTime, "startDateTime");
        C4448t.f(endDateTime, "endDateTime");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(operationalDate, "operationalDate");
        C4448t.f(entitlements, "entitlements");
        C4448t.f(standardTypeValue, "standardTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        g4(startDateTime);
        Y2(endDateTime);
        c3(str);
        g(facilityCode);
        f9(fastPassAvailableFacility);
        G(str2);
        l4(operationalDate);
        R3(entitlements);
        K0(str3);
        Ee(standardTypeValue);
    }
}
