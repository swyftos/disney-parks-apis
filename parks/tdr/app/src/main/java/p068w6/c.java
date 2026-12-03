package p068w6;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.maps.model.C1312f;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p068w6.b;

/* JADX INFO: compiled from: ClusterManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c<T extends p068w6.b> implements com.google.android.gms.maps.c.InterfaceC0056c, com.google.android.gms.maps.c.g, com.google.android.gms.maps.c.d {
    private final p080z6.b a;
    private final z6.b.a b;
    private final z6.b.a c;
    private p072x6.e<T> d;
    private p076y6.a<T> e;
    private com.google.android.gms.maps.c f;
    private CameraPosition g;
    private c<T>.b h;
    private final ReadWriteLock i;
    private f<T> j;
    private InterfaceC0122c<T> k;

    /* JADX INFO: compiled from: ClusterManager.java */
    private class b extends AsyncTask<Float, Void, Set<? extends p068w6.a<T>>> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<? extends p068w6.a<T>> doInBackground(Float... fArr) {
            p072x6.b<T> bVarH = c.this.h();
            bVarH.lock();
            try {
                return bVarH.f(fArr[0].floatValue());
            } finally {
                bVarH.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Set<? extends p068w6.a<T>> set) {
            c.this.e.i(set);
        }
    }

    /* JADX INFO: renamed from: w6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClusterManager.java */
    public interface InterfaceC0122c<T extends p068w6.b> {
        boolean a(p068w6.a<T> aVar);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface d<T extends p068w6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface e<T extends p068w6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface f<T extends p068w6.b> {
        boolean c(T t);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface g<T extends p068w6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface h<T extends p068w6.b> {
    }

    public c(Context context, com.google.android.gms.maps.c cVar) {
        this(context, cVar, new p080z6.b(cVar));
    }

    @Override // com.google.android.gms.maps.c.d
    public void a(C1312f c1312f) {
        k().a(c1312f);
    }

    @Override // com.google.android.gms.maps.c.InterfaceC0056c
    public void b() {
        p076y6.a<T> aVar = this.e;
        if (aVar instanceof com.google.android.gms.maps.c.InterfaceC0056c) {
            ((com.google.android.gms.maps.c.InterfaceC0056c) aVar).b();
        }
        this.d.b(this.f.e());
        if (this.d.e()) {
            g();
            return;
        }
        CameraPosition cameraPosition = this.g;
        if (cameraPosition == null || cameraPosition.b != this.f.e().b) {
            this.g = this.f.e();
            g();
        }
    }

    public boolean d(Collection<T> collection) {
        p072x6.b<T> bVarH = h();
        bVarH.lock();
        try {
            return bVarH.c(collection);
        } finally {
            bVarH.unlock();
        }
    }

    public void e() {
        p072x6.b<T> bVarH = h();
        bVarH.lock();
        try {
            bVarH.d();
        } finally {
            bVarH.unlock();
        }
    }

    @Override // com.google.android.gms.maps.c.g
    public boolean f(C1312f c1312f) {
        return k().f(c1312f);
    }

    public void g() {
        this.i.writeLock().lock();
        try {
            this.h.cancel(true);
            c<T>.b bVar = new b();
            this.h = bVar;
            bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f.e().b));
        } finally {
            this.i.writeLock().unlock();
        }
    }

    public p072x6.b<T> h() {
        return this.d;
    }

    public z6.b.a i() {
        return this.c;
    }

    public z6.b.a j() {
        return this.b;
    }

    public p080z6.b k() {
        return this.a;
    }

    public p076y6.a<T> l() {
        return this.e;
    }

    public void m(p072x6.b<T> bVar) {
        if (bVar instanceof p072x6.e) {
            n((p072x6.e) bVar);
        } else {
            n(new p072x6.f(bVar));
        }
    }

    public void n(p072x6.e<T> eVar) {
        eVar.lock();
        try {
            p072x6.b<T> bVarH = h();
            this.d = eVar;
            if (bVarH != null) {
                bVarH.lock();
                try {
                    eVar.c(bVarH.a());
                    bVarH.unlock();
                } catch (Throwable th) {
                    bVarH.unlock();
                    throw th;
                }
            }
            eVar.unlock();
            if (this.d.e()) {
                this.d.b(this.f.e());
            }
            g();
        } catch (Throwable th2) {
            eVar.unlock();
            throw th2;
        }
    }

    public void o(InterfaceC0122c<T> interfaceC0122c) {
        this.k = interfaceC0122c;
        this.e.h(interfaceC0122c);
    }

    public void p(f<T> fVar) {
        this.j = fVar;
        this.e.a(fVar);
    }

    public void q(p076y6.a<T> aVar) {
        this.e.h(null);
        this.e.a(null);
        this.c.b();
        this.b.b();
        this.e.g();
        this.e = aVar;
        aVar.d();
        this.e.h(this.k);
        this.e.f(null);
        this.e.c(null);
        this.e.a(this.j);
        this.e.e(null);
        this.e.j(null);
        g();
    }

    public c(Context context, com.google.android.gms.maps.c cVar, p080z6.b bVar) {
        this.i = new ReentrantReadWriteLock();
        this.f = cVar;
        this.a = bVar;
        this.c = bVar.l();
        this.b = bVar.l();
        this.e = new p076y6.f(context, cVar, this);
        this.d = new p072x6.f(new p072x6.d(new p072x6.c()));
        this.h = new b();
        this.e.d();
    }
}
