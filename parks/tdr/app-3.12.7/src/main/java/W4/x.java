package W4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f12713a;

    x(y yVar) {
        this.f12713a = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f12713a.f12715b) {
            try {
                y yVar = this.f12713a;
                if (yVar.f12716c != null) {
                    yVar.f12716c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
