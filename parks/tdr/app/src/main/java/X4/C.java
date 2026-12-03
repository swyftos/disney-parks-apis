package X4;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ D b;

    C(D d, AbstractC0766j abstractC0766j) {
        this.b = d;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                D d = this.b;
                if (d.c != null) {
                    d.c.b((Exception) C0819m.l(this.a.m()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
