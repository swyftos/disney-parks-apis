package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Semaphore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖχχϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0597 extends AbstractC0562 {

    /* JADX INFO: renamed from: ЖЖ0416ЖЖ0416Ж, reason: contains not printable characters */
    private static final Logger f270804160416 = LoggerFactory.getLogger((Class<?>) C0597.class);

    /* JADX INFO: renamed from: Ж04160416ЖЖ0416Ж, reason: contains not printable characters */
    private final Semaphore f2709041604160416;

    /* JADX INFO: renamed from: ЖЖЖ0416Ж0416Ж, reason: contains not printable characters */
    private final Thread f271004160416;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖχχϖϖ$ϖϖχχχϖϖ, reason: contains not printable characters */
    public private class RunnableC0598 implements Runnable {
        private RunnableC0598() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Logger unused = C0597.f270804160416;
                C0597.this.f26160416.getLooper().quit();
            } catch (Exception unused2) {
            }
        }
    }

    public C0597(String str) {
        Thread thread = new Thread() { // from class: νεββρλνλοϕγώγθθ.ϖϖϖχχϖϖ.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Looper.prepare();
                C0597.this.f26160416 = new Handler();
                C0597.this.f2709041604160416.release();
                Looper.loop();
            }
        };
        this.f271004160416 = thread;
        thread.setName(str);
        this.f2709041604160416 = new Semaphore(0);
    }

    /* JADX INFO: renamed from: хх0445х0445хх, reason: contains not printable characters */
    private InterfaceC0599 m228804450445() {
        this.f271004160416.start();
        while (this.f26160416 == null) {
            this.f2709041604160416.tryAcquire();
        }
        return this;
    }

    /* JADX INFO: renamed from: хххх0445хх, reason: contains not printable characters */
    public static final InterfaceC0599 m22890445(String str) {
        return new C0597(str).m228804450445();
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: х04450445хххх */
    public /* bridge */ /* synthetic */ boolean mo217204450445(Runnable runnable, long j) {
        return super.mo217204450445(runnable, j);
    }

    @Override // p000.AbstractC0562
    /* JADX INFO: renamed from: х0445х0445ххх */
    public void mo217304450445() {
        this.f26160416.post(new RunnableC0598());
    }

    /* JADX INFO: renamed from: х0445хх0445хх, reason: contains not printable characters */
    public boolean m229004450445() {
        return this.f271004160416.isAlive();
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: х0445ххххх */
    public /* bridge */ /* synthetic */ boolean mo21740445(Runnable runnable) {
        return super.mo21740445(runnable);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: хх0445хххх */
    public /* bridge */ /* synthetic */ boolean mo21750445(Runnable runnable) {
        return super.mo21750445(runnable);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: ххх0445ххх */
    public /* bridge */ /* synthetic */ boolean mo21760445(Runnable runnable) {
        return super.mo21760445(runnable);
    }

    @Override // p000.AbstractC0562
    /* JADX INFO: renamed from: ї045704570457ї04570457 */
    public /* bridge */ /* synthetic */ Handler mo217704570457045704570457() {
        return super.mo217704570457045704570457();
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: ї04570457ї045704570457 */
    public /* bridge */ /* synthetic */ boolean mo217804570457045704570457(Runnable runnable) {
        return super.mo217804570457045704570457(runnable);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: ї0457ї0457045704570457 */
    public /* bridge */ /* synthetic */ boolean mo217904570457045704570457() {
        return super.mo217904570457045704570457();
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: ї0457її045704570457 */
    public /* bridge */ /* synthetic */ boolean mo21800457045704570457() {
        return super.mo21800457045704570457();
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: її04570457045704570457 */
    public /* bridge */ /* synthetic */ boolean mo218104570457045704570457(Runnable runnable) {
        return super.mo218104570457045704570457(runnable);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: її0457ї045704570457 */
    public /* bridge */ /* synthetic */ boolean mo21820457045704570457(Runnable runnable) {
        return super.mo21820457045704570457(runnable);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: їїї0457045704570457 */
    public /* bridge */ /* synthetic */ boolean mo21830457045704570457(Runnable runnable, long j) {
        return super.mo21830457045704570457(runnable, j);
    }

    @Override // p000.AbstractC0562, p000.InterfaceC0599
    /* JADX INFO: renamed from: їїїї045704570457 */
    public /* bridge */ /* synthetic */ boolean mo2184045704570457() {
        return super.mo2184045704570457();
    }
}
