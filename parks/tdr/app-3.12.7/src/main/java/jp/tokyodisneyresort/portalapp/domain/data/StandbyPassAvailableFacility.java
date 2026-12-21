package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3499h4;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: StandbyPassAvailableFacility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassAvailableFacility;", "Lio/realm/c0;", "", "facilityCode", "", "available", "caution", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "conflicts", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "b", "Z", "Fn", "()Z", "setAvailable", "(Z)V", "c", "c4", "setCaution", "d", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setConflicts", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassAvailableFacility extends AbstractC3465c0 implements InterfaceC3499h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("available")
    private boolean available;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("conflicts")
    private W<RealmString> conflicts;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableFacility() {
        this(null, false, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void A4(boolean z10) {
        this.available = z10;
    }

    public boolean Fn() {
        return getAvailable();
    }

    public void G(String str) {
        this.caution = str;
    }

    public W<RealmString> Gn() {
        return getConflicts();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: R4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    public String a4() {
        return getFacilityCode();
    }

    public String c4() {
        return getCaution();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassAvailableFacility)) {
            return false;
        }
        StandbyPassAvailableFacility standbyPassAvailableFacility = (StandbyPassAvailableFacility) other;
        return C4448t.a(a4(), standbyPassAvailableFacility.a4()) && Fn() == standbyPassAvailableFacility.Fn() && C4448t.a(c4(), standbyPassAvailableFacility.c4()) && C4448t.a(Gn(), standbyPassAvailableFacility.Gn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((a4().hashCode() * 31) + Boolean.hashCode(Fn())) * 31) + c4().hashCode()) * 31) + Gn().hashCode();
    }

    public void t2(W w10) {
        this.conflicts = w10;
    }

    public String toString() {
        return "StandbyPassAvailableFacility(facilityCode=" + a4() + ", available=" + Fn() + ", caution=" + c4() + ", conflicts=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public W getConflicts() {
        return this.conflicts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassAvailableFacility(String str, boolean z10, String str2, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassAvailableFacility(String facilityCode, boolean z10, String caution, W<RealmString> conflicts) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(caution, "caution");
        C4448t.f(conflicts, "conflicts");
        if (this instanceof o) {
            ((o) this).jj();
        }
        g(facilityCode);
        A4(z10);
        G(caution);
        t2(conflicts);
    }
}
