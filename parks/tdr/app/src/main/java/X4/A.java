package X4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class A implements Runnable {
    final /* synthetic */ AbstractC0766j a;
    final /* synthetic */ B b;

    A(B b, AbstractC0766j abstractC0766j) {
        this.b = b;
        this.a = abstractC0766j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                B b = this.b;
                if (b.c != null) {
                    b.c.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
