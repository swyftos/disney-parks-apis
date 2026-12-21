package W4;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ N f12686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f12687b;

    O(N n10, Callable callable) {
        this.f12686a = n10;
        this.f12687b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12686a.v(this.f12687b.call());
        } catch (Exception e10) {
            this.f12686a.u(e10);
        } catch (Throwable th) {
            this.f12686a.u(new RuntimeException(th));
        }
    }
}
