package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0719l;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1554j3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PremierAccessAvailableFacility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0016R(\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessAvailableFacility;", "Lio/realm/c0;", "", "facilityCode", "facilityCategoryValue", "originalFacilityCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "b", "Zm", "setFacilityCategoryValue", "c", "an", "setOriginalFacilityCode", "LO7/l;", "value", "a6", "()LO7/l;", "setFacilityCategory", "(LO7/l;)V", "facilityCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PremierAccessAvailableFacility extends AbstractC1490c0 implements InterfaceC1554j3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityCategory")
    private String facilityCategoryValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("originalFacilityCode")
    private String originalFacilityCode;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessAvailableFacility() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void E6(String str) {
        this.originalFacilityCode = str;
    }

    /* JADX INFO: renamed from: O5, reason: from getter */
    public String getOriginalFacilityCode() {
        return this.originalFacilityCode;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public String getFacilityCategoryValue() {
        return this.facilityCategoryValue;
    }

    public void V0(String str) {
        this.facilityCategoryValue = str;
    }

    public String Zm() {
        return getFacilityCategoryValue();
    }

    public String a4() {
        return getFacilityCode();
    }

    public EnumC0719l a6() {
        for (EnumC0719l enumC0719l : EnumC0719l.values()) {
            if (t.a(enumC0719l.getValue(), Zm())) {
                return enumC0719l;
            }
        }
        return null;
    }

    public String an() {
        return getOriginalFacilityCode();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailableFacility)) {
            return false;
        }
        PremierAccessAvailableFacility premierAccessAvailableFacility = (PremierAccessAvailableFacility) other;
        return t.a(a4(), premierAccessAvailableFacility.a4()) && t.a(Zm(), premierAccessAvailableFacility.Zm()) && t.a(an(), premierAccessAvailableFacility.an());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((a4().hashCode() * 31) + Zm().hashCode()) * 31) + an().hashCode();
    }

    public String toString() {
        return "PremierAccessAvailableFacility(facilityCode=" + a4() + ", facilityCategoryValue=" + Zm() + ", originalFacilityCode=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PremierAccessAvailableFacility(String str, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "ATTRACTION" : str2, (i & 4) != 0 ? "" : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessAvailableFacility(String str, String str2, String str3) {
        t.f(str, "facilityCode");
        t.f(str2, "facilityCategoryValue");
        t.f(str3, "originalFacilityCode");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        g(str);
        V0(str2);
        E6(str3);
    }
}
