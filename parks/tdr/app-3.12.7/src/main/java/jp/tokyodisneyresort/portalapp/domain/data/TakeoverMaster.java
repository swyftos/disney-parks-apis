package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3583s4;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p177n6.c;

/* JADX INFO: compiled from: TakeoverMaster.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;", "Lio/realm/c0;", "", "takeoverEnabled", "showTds25", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Gn", "()Z", "setTakeoverEnabled", "(Z)V", "b", "Fn", "setShowTds25", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class TakeoverMaster extends AbstractC3465c0 implements InterfaceC3583s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("takeoverEnabled")
    private boolean takeoverEnabled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("showTds25")
    private boolean showTds25;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public TakeoverMaster() {
        boolean z10 = false;
        this(z10, z10, 3, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Ae(boolean z10) {
        this.takeoverEnabled = z10;
    }

    /* JADX INFO: renamed from: Fg, reason: from getter */
    public boolean getShowTds25() {
        return this.showTds25;
    }

    public boolean Fn() {
        return getShowTds25();
    }

    public boolean Gn() {
        return getTakeoverEnabled();
    }

    public void Xk(boolean z10) {
        this.showTds25 = z10;
    }

    /* JADX INFO: renamed from: b7, reason: from getter */
    public boolean getTakeoverEnabled() {
        return this.takeoverEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TakeoverMaster)) {
            return false;
        }
        TakeoverMaster takeoverMaster = (TakeoverMaster) other;
        return Gn() == takeoverMaster.Gn() && Fn() == takeoverMaster.Fn();
    }

    public int hashCode() {
        return (Boolean.hashCode(Gn()) * 31) + Boolean.hashCode(Fn());
    }

    public String toString() {
        return "TakeoverMaster(takeoverEnabled=" + Gn() + ", showTds25=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ TakeoverMaster(boolean z10, boolean z11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakeoverMaster(boolean z10, boolean z11) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        Ae(z10);
        Xk(z11);
    }
}
