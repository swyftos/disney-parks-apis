package W4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2002j f12717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ A f12718b;

    z(A a10, AbstractC2002j abstractC2002j) {
        this.f12718b = a10;
        this.f12717a = abstractC2002j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f12718b.f12657b) {
            try {
                A a10 = this.f12718b;
                if (a10.f12658c != null) {
                    a10.f12658c.a(this.f12717a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
