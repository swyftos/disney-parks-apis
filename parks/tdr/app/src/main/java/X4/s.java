package X4;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class s<T> implements r<T> {
    private final Object a = new Object();
    private final int b;
    private final O c;
    private int d;
    private int e;
    private int f;
    private Exception g;
    private boolean h;

    public s(int i, O o) {
        this.b = i;
        this.c = o;
    }

    private final void c() {
        if (this.d + this.e + this.f == this.b) {
            if (this.g == null) {
                if (this.h) {
                    this.c.w();
                    return;
                } else {
                    this.c.v(null);
                    return;
                }
            }
            this.c.u(new ExecutionException(this.e + " out of " + this.b + " underlying tasks failed", this.g));
        }
    }

    @Override // X4.InterfaceC0760d
    public final void a() {
        synchronized (this.a) {
            this.f++;
            this.h = true;
            c();
        }
    }

    @Override // X4.InterfaceC0762f
    public final void b(Exception exc) {
        synchronized (this.a) {
            this.e++;
            this.g = exc;
            c();
        }
    }

    @Override // X4.InterfaceC0763g
    public final void onSuccess(T t) {
        synchronized (this.a) {
            this.d++;
            c();
        }
    }
}
