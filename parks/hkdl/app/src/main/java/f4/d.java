package f4;

import android.annotation.SuppressLint;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a> f12420a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<Object> f12421b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<b> f12422c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f12423d = false;

    public interface a {
        void a(d dVar);

        void b(d dVar);

        default void c(d dVar, boolean z6) {
            b(dVar);
        }

        void d(d dVar);

        default void e(d dVar, boolean z6) {
            d(dVar);
        }

        void f(d dVar);
    }

    public interface b {
        void a(d dVar);
    }

    static void b(c.b bVar) {
        c.g().a(bVar);
    }

    static void r(c.b bVar) {
        c.g().k(bVar);
    }

    public void c(a aVar) {
        if (this.f12420a == null) {
            this.f12420a = new ArrayList<>();
        }
        this.f12420a.add(aVar);
    }

    public void cancel() {
    }

    public void d(b bVar) {
        if (this.f12422c == null) {
            this.f12422c = new ArrayList<>();
        }
        this.f12422c.add(bVar);
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            if (this.f12420a != null) {
                dVar.f12420a = new ArrayList<>(this.f12420a);
            }
            if (this.f12421b != null) {
                dVar.f12421b = new ArrayList<>(this.f12421b);
            }
            return dVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void g() {
    }

    public abstract long h();

    public abstract long j();

    public long k() {
        long jH = h();
        if (jH == -1) {
            return -1L;
        }
        return j() + jH;
    }

    boolean l() {
        return true;
    }

    public abstract boolean m();

    public boolean n() {
        return m();
    }

    boolean o(long j6) {
        return false;
    }

    public void p() {
        ArrayList<a> arrayList = this.f12420a;
        if (arrayList != null) {
            arrayList.clear();
            this.f12420a = null;
        }
        ArrayList<Object> arrayList2 = this.f12421b;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f12421b = null;
        }
    }

    public void s(a aVar) {
        ArrayList<a> arrayList = this.f12420a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(aVar);
        if (this.f12420a.size() == 0) {
            this.f12420a = null;
        }
    }

    void t() {
        throw new IllegalStateException("Reverse is not supported");
    }

    public abstract d u(long j6);

    public abstract void v(m mVar);

    void w(boolean z6) {
    }

    public void x() {
    }

    void y(boolean z6) {
        if (z6) {
            t();
        } else {
            x();
        }
    }
}
