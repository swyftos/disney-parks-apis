package p000;

import android.os.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχϖχϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0562 implements InterfaceC0599 {

    /* JADX INFO: renamed from: Ж0416041604160416ЖЖ, reason: contains not printable characters */
    private static final String f26130416041604160416 = C0441.m1559040F040F040F("'A13B<sIIzHHQS{O71.\"(3)", (char) (C0419.m1520046D046D046D() ^ 402053494), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)));

    /* JADX INFO: renamed from: ЖЖ041604160416ЖЖ, reason: contains not printable characters */
    private static final Logger f2614041604160416 = LoggerFactory.getLogger((Class<?>) C0597.class);

    /* JADX INFO: renamed from: Ж0416ЖЖЖ0416Ж, reason: contains not printable characters */
    private boolean f261504160416 = false;

    /* JADX INFO: renamed from: ЖЖЖЖЖ0416Ж, reason: contains not printable characters */
    public Handler f26160416;

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: х04450445хххх, reason: contains not printable characters */
    public boolean mo217204450445(Runnable runnable, long j) {
        return mo21830457045704570457(runnable, j) & mo21740445(runnable);
    }

    /* JADX INFO: renamed from: х0445х0445ххх, reason: contains not printable characters */
    public void mo217304450445() {
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: х0445ххххх, reason: contains not printable characters */
    public boolean mo21740445(Runnable runnable) {
        try {
            if (this.f261504160416) {
                return false;
            }
            this.f26160416.removeCallbacks(runnable);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: хх0445хххх, reason: contains not printable characters */
    public boolean mo21750445(Runnable runnable) {
        return mo217804570457045704570457(runnable) & mo21740445(runnable);
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: ххх0445ххх, reason: contains not printable characters */
    public boolean mo21760445(Runnable runnable) {
        return mo217804570457045704570457(runnable) & mo21740445(runnable);
    }

    /* JADX INFO: renamed from: ї045704570457ї04570457, reason: contains not printable characters */
    public Handler mo217704570457045704570457() {
        return this.f26160416;
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: ї04570457ї045704570457, reason: contains not printable characters */
    public boolean mo217804570457045704570457(Runnable runnable) {
        try {
            if (this.f261504160416) {
                return false;
            }
            if (mo2184045704570457()) {
                runnable.run();
                return true;
            }
            this.f26160416.postAtFrontOfQueue(runnable);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: ї0457ї0457045704570457, reason: contains not printable characters */
    public boolean mo217904570457045704570457() {
        return mo218104570457045704570457(null);
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: ї0457її045704570457, reason: contains not printable characters */
    public boolean mo21800457045704570457() {
        return this.f261504160416;
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: її04570457045704570457, reason: contains not printable characters */
    public boolean mo218104570457045704570457(Runnable runnable) {
        try {
            if (this.f261504160416) {
                return false;
            }
            this.f261504160416 = true;
            this.f26160416.removeCallbacks(null);
            if (runnable != null) {
                this.f26160416.post(runnable);
            }
            mo217304450445();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: її0457ї045704570457, reason: contains not printable characters */
    public boolean mo21820457045704570457(Runnable runnable) {
        try {
            if (this.f261504160416) {
                return false;
            }
            this.f26160416.post(runnable);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: їїї0457045704570457, reason: contains not printable characters */
    public boolean mo21830457045704570457(Runnable runnable, long j) {
        try {
            if (this.f261504160416) {
                return false;
            }
            this.f26160416.postDelayed(runnable, j);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC0599
    /* JADX INFO: renamed from: їїїї045704570457, reason: contains not printable characters */
    public boolean mo2184045704570457() {
        return Thread.currentThread().equals(this.f26160416.getLooper().getThread());
    }
}
