package X4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ F b;

    E(F f, AbstractC0766j abstractC0766j) {
        this.b = f;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                F f = this.b;
                if (f.c != null) {
                    f.c.onSuccess(this.a.n());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
