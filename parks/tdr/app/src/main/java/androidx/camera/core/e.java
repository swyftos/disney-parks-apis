package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p098u.H;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final n f7327b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7326a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<a> f7328c = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void b(n nVar);
    }

    protected e(n nVar) {
        this.f7327b = nVar;
    }

    @Override // androidx.camera.core.n
    public H J0() {
        return this.f7327b.J0();
    }

    @Override // androidx.camera.core.n
    public void N(Rect rect) {
        this.f7327b.N(rect);
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        return this.f7327b.Q0();
    }

    public void a(a aVar) {
        synchronized (this.f7326a) {
            this.f7328c.add(aVar);
        }
    }

    protected void c() {
        HashSet hashSet;
        synchronized (this.f7326a) {
            hashSet = new HashSet(this.f7328c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b(this);
        }
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f7327b.close();
        c();
    }

    @Override // androidx.camera.core.n
    public int e() {
        return this.f7327b.e();
    }

    @Override // androidx.camera.core.n
    public int g() {
        return this.f7327b.g();
    }

    @Override // androidx.camera.core.n
    public n.a[] g0() {
        return this.f7327b.g0();
    }

    @Override // androidx.camera.core.n
    public int j() {
        return this.f7327b.j();
    }
}
