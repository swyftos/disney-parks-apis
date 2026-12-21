package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p261u.H;

/* JADX INFO: compiled from: ForwardingImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final n f16679b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16678a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<a> f16680c = new HashSet();

    /* JADX INFO: compiled from: ForwardingImageProxy.java */
    public interface a {
        void b(n nVar);
    }

    protected e(n nVar) {
        this.f16679b = nVar;
    }

    @Override // androidx.camera.core.n
    public H K0() {
        return this.f16679b.K0();
    }

    @Override // androidx.camera.core.n
    public void Q(Rect rect) {
        this.f16679b.Q(rect);
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        return this.f16679b.Q0();
    }

    public void a(a aVar) {
        synchronized (this.f16678a) {
            this.f16680c.add(aVar);
        }
    }

    protected void c() {
        HashSet hashSet;
        synchronized (this.f16678a) {
            hashSet = new HashSet(this.f16680c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b(this);
        }
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f16679b.close();
        c();
    }

    @Override // androidx.camera.core.n
    public int e() {
        return this.f16679b.e();
    }

    @Override // androidx.camera.core.n
    public int g() {
        return this.f16679b.g();
    }

    @Override // androidx.camera.core.n
    public int j() {
        return this.f16679b.j();
    }

    @Override // androidx.camera.core.n
    public n.a[] j0() {
        return this.f16679b.j0();
    }
}
