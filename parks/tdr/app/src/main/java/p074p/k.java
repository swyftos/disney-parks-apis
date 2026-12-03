package p074p;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19262a;

    /* JADX INFO: compiled from: OutputConfigurationCompat.java */
    interface a {
        Surface a();

        void b(long j5);

        void c(Surface surface);

        void d(long j5);

        void e(String str);

        void f();

        void g(int i5);

        Object h();
    }

    public k(int i5, Surface surface) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f19262a = new o(i5, surface);
        } else {
            this.f19262a = new n(i5, surface);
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
        this.f19262a.c(surface);
    }

    public void b() {
        this.f19262a.f();
    }

    public Surface c() {
        return this.f19262a.a();
    }

    public void d(long j5) {
        this.f19262a.d(j5);
    }

    public void e(int i5) {
        this.f19262a.g(i5);
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f19262a.equals(((k) obj).f19262a);
        }
        return false;
    }

    public void f(String str) {
        this.f19262a.e(str);
    }

    public void g(long j5) {
        this.f19262a.b(j5);
    }

    public Object h() {
        return this.f19262a.h();
    }

    public int hashCode() {
        return this.f19262a.hashCode();
    }

    public k(OutputConfiguration outputConfiguration) {
        this.f19262a = o.k(outputConfiguration);
    }

    private k(a aVar) {
        this.f19262a = aVar;
    }
}
