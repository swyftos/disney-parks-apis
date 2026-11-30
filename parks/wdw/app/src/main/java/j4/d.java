package j4;

import android.annotation.SuppressLint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a> f16463a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<Object> f16464b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<b> f16465c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f16466d = false;

    public interface a {
        void onAnimationCancel(d dVar);

        void onAnimationEnd(d dVar);

        default void onAnimationEnd(d dVar, boolean z5) {
            onAnimationEnd(dVar);
        }

        void onAnimationRepeat(d dVar);

        void onAnimationStart(d dVar);

        default void onAnimationStart(d dVar, boolean z5) {
            onAnimationStart(dVar);
        }
    }

    public interface b {
        void a(d dVar);
    }

    static void b(c.b bVar) {
        c.g().a(bVar);
    }

    static void p(c.b bVar) {
        c.g().k(bVar);
    }

    public void c(a aVar) {
        if (this.f16463a == null) {
            this.f16463a = new ArrayList<>();
        }
        this.f16463a.add(aVar);
    }

    public void cancel() {
    }

    public void d(b bVar) {
        if (this.f16465c == null) {
            this.f16465c = new ArrayList<>();
        }
        this.f16465c.add(bVar);
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            if (this.f16463a != null) {
                dVar.f16463a = new ArrayList<>(this.f16463a);
            }
            if (this.f16464b != null) {
                dVar.f16464b = new ArrayList<>(this.f16464b);
            }
            return dVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void f() {
    }

    public abstract long g();

    public abstract long h();

    public long i() {
        long jG = g();
        if (jG == -1) {
            return -1L;
        }
        return h() + jG;
    }

    boolean j() {
        return true;
    }

    public abstract boolean k();

    public boolean m() {
        return k();
    }

    boolean n(long j6) {
        return false;
    }

    public void o() {
        ArrayList<a> arrayList = this.f16463a;
        if (arrayList != null) {
            arrayList.clear();
            this.f16463a = null;
        }
        ArrayList<Object> arrayList2 = this.f16464b;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f16464b = null;
        }
    }

    public void r(a aVar) {
        ArrayList<a> arrayList = this.f16463a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(aVar);
        if (this.f16463a.size() == 0) {
            this.f16463a = null;
        }
    }

    void s() {
        throw new IllegalStateException("Reverse is not supported");
    }

    public abstract d t(long j6);

    public abstract void u(m mVar);

    void v(boolean z5) {
    }

    public void w() {
    }

    void x(boolean z5) {
        if (z5) {
            s();
        } else {
            w();
        }
    }
}
