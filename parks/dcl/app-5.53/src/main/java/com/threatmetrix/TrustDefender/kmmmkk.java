package com.threatmetrix.TrustDefender;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kmmmkk extends Thread {

    /* JADX INFO: renamed from: b044A044Aъ044A044A044A, reason: contains not printable characters */
    public static int f1866b044A044A044A044A044A = 2;

    /* JADX INFO: renamed from: b044Aъъ044A044A044A, reason: contains not printable characters */
    public static int f1867b044A044A044A044A = 0;

    /* JADX INFO: renamed from: bъ044Aъ044A044A044A, reason: contains not printable characters */
    public static int f1868b044A044A044A044A = 1;

    /* JADX INFO: renamed from: bъъъ044A044A044A, reason: contains not printable characters */
    public static int f1869b044A044A044A = 82;

    /* JADX INFO: renamed from: b044A044A044Aъ044A044A, reason: contains not printable characters */
    private final Runnable f1870b044A044A044A044A044A;

    public kmmmkk(Runnable runnable) {
        this.f1870b044A044A044A044A044A = runnable;
    }

    /* JADX INFO: renamed from: b041F041FПППП, reason: contains not printable characters */
    public static int m1788b041F041F() {
        return 2;
    }

    /* JADX INFO: renamed from: bПП041FППП, reason: contains not printable characters */
    public static int m1789b041F() {
        return 11;
    }

    public xkkkxx getHttpRunner() {
        if (!(this.f1870b044A044A044A044A044A instanceof xkkkxx)) {
            return null;
        }
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                xkkkxx xkkkxxVar = (xkkkxx) this.f1870b044A044A044A044A044A;
                if (((f1869b044A044A044A + f1868b044A044A044A044A) * f1869b044A044A044A) % f1866b044A044A044A044A044A != f1867b044A044A044A044A) {
                    f1869b044A044A044A = 80;
                    f1867b044A044A044A044A = m1789b041F();
                }
                return xkkkxxVar;
            }
        }
    }

    @Override // java.lang.Thread
    public void interrupt() {
        Runnable runnable = this.f1870b044A044A044A044A044A;
        int i = f1869b044A044A044A;
        int i2 = f1868b044A044A044A044A;
        int i3 = f1866b044A044A044A044A044A;
        if (((i + i2) * i) % i3 != f1867b044A044A044A044A) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1869b044A044A044A = 87;
                f1867b044A044A044A044A = 95;
            }
            f1869b044A044A044A = m1789b041F();
            f1867b044A044A044A044A = 97;
        }
        if (runnable instanceof xkkkxx) {
            ((xkkkxx) this.f1870b044A044A044A044A044A).abort();
        }
        super.interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Runnable runnable = this.f1870b044A044A044A044A044A;
        int i = f1869b044A044A044A;
        if (((f1868b044A044A044A044A + i) * i) % f1866b044A044A044A044A044A != f1867b044A044A044A044A) {
            f1869b044A044A044A = m1789b041F();
            f1867b044A044A044A044A = 41;
        }
        int iM1789b041F = m1789b041F();
        if ((iM1789b041F * (f1868b044A044A044A044A + iM1789b041F)) % m1788b041F041F() != 0) {
            f1869b044A044A044A = m1789b041F();
            f1867b044A044A044A044A = 66;
        }
        runnable.run();
    }
}
