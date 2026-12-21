package W4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ E f12665b;

    D(E e10, AbstractC2002j abstractC2002j) {
        this.f12665b = e10;
        this.f12664a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f12665b.f12667b) {
            try {
                E e10 = this.f12665b;
                if (e10.f12668c != null) {
                    e10.f12668c.onSuccess(this.f12664a.n());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
