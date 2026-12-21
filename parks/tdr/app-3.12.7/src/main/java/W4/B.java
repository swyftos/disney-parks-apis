package W4;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C f12660b;

    B(C c10, AbstractC2002j abstractC2002j) {
        this.f12660b = c10;
        this.f12659a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f12660b.f12662b) {
            try {
                C c10 = this.f12660b;
                if (c10.f12663c != null) {
                    c10.f12663c.b((Exception) C2608m.l(this.f12659a.m()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
