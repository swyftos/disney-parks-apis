package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import io.realm.AbstractC1490c0;
import io.realm.S2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ParkScheduleV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR(\u0010*\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkScheduleV2;", "Lio/realm/c0;", "", "parkTypeValue", "", "open", "earlyEntryFlg", "allNightDay", "<init>", "(Ljava/lang/String;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setParkTypeValue", "(Ljava/lang/String;)V", "b", "Z", "bn", "()Z", "setOpen", "(Z)V", "c", "an", "setEarlyEntryFlg", "d", "Zm", "setAllNightDay", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkScheduleV2 extends AbstractC1490c0 implements S2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("open")
    private boolean open;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("earlyEntryFlg")
    private boolean earlyEntryFlg;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("allNightDay")
    private boolean allNightDay;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkScheduleV2() {
        this(null, false, false, false, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Cg, reason: from getter */
    public boolean getOpen() {
        return this.open;
    }

    public void Dd(boolean z) {
        this.earlyEntryFlg = z;
    }

    public void Ik(boolean z) {
        this.open = z;
    }

    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), cn())) {
                return n;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Nm, reason: from getter */
    public boolean getAllNightDay() {
        return this.allNightDay;
    }

    public void Xl(boolean z) {
        this.allNightDay = z;
    }

    public boolean Zm() {
        return getAllNightDay();
    }

    public boolean an() {
        return getEarlyEntryFlg();
    }

    public boolean bn() {
        return getOpen();
    }

    public String cn() {
        return getParkTypeValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkScheduleV2)) {
            return false;
        }
        ParkScheduleV2 parkScheduleV2 = (ParkScheduleV2) other;
        return t.a(cn(), parkScheduleV2.cn()) && bn() == parkScheduleV2.bn() && an() == parkScheduleV2.an() && Zm() == parkScheduleV2.Zm();
    }

    public int hashCode() {
        return (((((cn().hashCode() * 31) + Boolean.hashCode(bn())) * 31) + Boolean.hashCode(an())) * 31) + Boolean.hashCode(Zm());
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public String toString() {
        return "ParkScheduleV2(parkTypeValue=" + cn() + ", open=" + bn() + ", earlyEntryFlg=" + an() + ", allNightDay=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: u9, reason: from getter */
    public boolean getEarlyEntryFlg() {
        return this.earlyEntryFlg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkScheduleV2(String str, boolean z, boolean z2, boolean z3, int i, k kVar) {
        this((i & 1) != 0 ? "TDL" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkScheduleV2(String str, boolean z, boolean z2, boolean z3) {
        t.f(str, "parkTypeValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        l(str);
        Ik(z);
        Dd(z2);
        Xl(z3);
    }
}
