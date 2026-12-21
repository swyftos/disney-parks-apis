package W4;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class r<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12694a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f12696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Exception f12700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12701h;

    public r(int i10, N n10) {
        this.f12695b = i10;
        this.f12696c = n10;
    }

    private final void c() {
        if (this.f12697d + this.f12698e + this.f12699f == this.f12695b) {
            if (this.f12700g == null) {
                if (this.f12701h) {
                    this.f12696c.w();
                    return;
                } else {
                    this.f12696c.v(null);
                    return;
                }
            }
            this.f12696c.u(new ExecutionException(this.f12698e + " out of " + this.f12695b + " underlying tasks failed", this.f12700g));
        }
    }

    @Override // W4.InterfaceC1996d
    public final void a() {
        synchronized (this.f12694a) {
            this.f12699f++;
            this.f12701h = true;
            c();
        }
    }

    @Override // W4.InterfaceC1998f
    public final void b(Exception exc) {
        synchronized (this.f12694a) {
            this.f12698e++;
            this.f12700g = exc;
            c();
        }
    }

    @Override // W4.InterfaceC1999g
    public final void onSuccess(T t10) {
        synchronized (this.f12694a) {
            this.f12697d++;
            c();
        }
    }
}
