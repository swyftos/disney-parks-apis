package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import io.realm.AbstractC3465c0;
import io.realm.W2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ParkScheduleV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR(\u0010*\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ParkScheduleV2;", "Lio/realm/c0;", "", "parkTypeValue", "", "open", "earlyEntryFlg", "allNightDay", "<init>", "(Ljava/lang/String;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setParkTypeValue", "(Ljava/lang/String;)V", "b", "Z", "Hn", "()Z", "setOpen", "(Z)V", "c", "Gn", "setEarlyEntryFlg", "d", "Fn", "setAllNightDay", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ParkScheduleV2 extends AbstractC3465c0 implements W2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("open")
    private boolean open;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("earlyEntryFlg")
    private boolean earlyEntryFlg;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("allNightDay")
    private boolean allNightDay;

    /* JADX WARN: Multi-variable type inference failed */
    public ParkScheduleV2() {
        this(null, false, false, false, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Am(boolean z10) {
        this.allNightDay = z10;
    }

    public boolean Fn() {
        return getAllNightDay();
    }

    public boolean Gn() {
        return getEarlyEntryFlg();
    }

    public boolean Hn() {
        return getOpen();
    }

    public String In() {
        return getParkTypeValue();
    }

    public N K6() {
        for (N n10 : N.values()) {
            if (C4448t.a(n10.getValue(), In())) {
                return n10;
            }
        }
        return null;
    }

    public void Rd(boolean z10) {
        this.earlyEntryFlg = z10;
    }

    /* JADX INFO: renamed from: Vg, reason: from getter */
    public boolean getOpen() {
        return this.open;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkScheduleV2)) {
            return false;
        }
        ParkScheduleV2 parkScheduleV2 = (ParkScheduleV2) other;
        return C4448t.a(In(), parkScheduleV2.In()) && Hn() == parkScheduleV2.Hn() && Gn() == parkScheduleV2.Gn() && Fn() == parkScheduleV2.Fn();
    }

    public int hashCode() {
        return (((((In().hashCode() * 31) + Boolean.hashCode(Hn())) * 31) + Boolean.hashCode(Gn())) * 31) + Boolean.hashCode(Fn());
    }

    public void jl(boolean z10) {
        this.open = z10;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: tn, reason: from getter */
    public boolean getAllNightDay() {
        return this.allNightDay;
    }

    public String toString() {
        return "ParkScheduleV2(parkTypeValue=" + In() + ", open=" + Hn() + ", earlyEntryFlg=" + Gn() + ", allNightDay=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: z9, reason: from getter */
    public boolean getEarlyEntryFlg() {
        return this.earlyEntryFlg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ParkScheduleV2(String str, boolean z10, boolean z11, boolean z12, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "TDL" : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParkScheduleV2(String parkTypeValue, boolean z10, boolean z11, boolean z12) {
        C4448t.f(parkTypeValue, "parkTypeValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        l(parkTypeValue);
        jl(z10);
        Rd(z11);
        Am(z12);
    }
}
