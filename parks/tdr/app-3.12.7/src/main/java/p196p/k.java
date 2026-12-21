package p196p;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49813a;

    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    interface a {
        Surface a();

        void b(long j10);

        void c(Surface surface);

        void d(long j10);

        void e(String str);

        void f();

        void g(int i10);

        Object h();
    }

    public k(int i10, Surface surface) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f49813a = new o(i10, surface);
        } else {
            this.f49813a = new n(i10, surface);
        }
    }

    public static k i(Object obj) {
        if (obj == null) {
            return null;
        }
        a aVarK = Build.VERSION.SDK_INT >= 33 ? o.k((OutputConfiguration) obj) : n.j((OutputConfiguration) obj);
        if (aVarK == null) {
            return null;
        }
        return new k(aVarK);
    }

    public void a(Surface surface) {
        this.f49813a.c(surface);
    }

    public void b() {
        this.f49813a.f();
    }

    public Surface c() {
        return this.f49813a.a();
    }

    public void d(long j10) {
        this.f49813a.d(j10);
    }

    public void e(int i10) {
        this.f49813a.g(i10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f49813a.equals(((k) obj).f49813a);
        }
        return false;
    }

    public void f(String str) {
        this.f49813a.e(str);
    }

    public void g(long j10) {
        this.f49813a.b(j10);
    }

    public Object h() {
        return this.f49813a.h();
    }

    public int hashCode() {
        return this.f49813a.hashCode();
    }

    public k(OutputConfiguration outputConfiguration) {
        this.f49813a = o.k(outputConfiguration);
    }

    private k(a aVar) {
        this.f49813a = aVar;
    }
}
