package p242s6;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p242s6.b;

/* JADX INFO: compiled from: ClusterManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c<T extends p242s6.b> implements com.google.android.gms.maps.c.InterfaceC0290c, com.google.android.gms.maps.c.g, com.google.android.gms.maps.c.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p281v6.b f51345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v6.b.a f51346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v6.b.a f51347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p255t6.e<T> f51348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p268u6.a<T> f51349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.gms.maps.c f51350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraPosition f51351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c<T>.b f51352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ReadWriteLock f51353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f<T> f51354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private InterfaceC0489c<T> f51355k;

    /* JADX INFO: compiled from: ClusterManager.java */
    private class b extends AsyncTask<Float, Void, Set<? extends p242s6.a<T>>> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<? extends p242s6.a<T>> doInBackground(Float... fArr) {
            p255t6.b<T> bVarH = c.this.h();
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
        public void onPostExecute(Set<? extends p242s6.a<T>> set) {
            c.this.f51349e.i(set);
        }
    }

    /* JADX INFO: renamed from: s6.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClusterManager.java */
    public interface InterfaceC0489c<T extends p242s6.b> {
        boolean a(p242s6.a<T> aVar);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface d<T extends p242s6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface e<T extends p242s6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface f<T extends p242s6.b> {
        boolean d(T t10);
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface g<T extends p242s6.b> {
    }

    /* JADX INFO: compiled from: ClusterManager.java */
    public interface h<T extends p242s6.b> {
    }

    public c(Context context, com.google.android.gms.maps.c cVar) {
        this(context, cVar, new p281v6.b(cVar));
    }

    @Override // com.google.android.gms.maps.c.d
    public void a(C3101f c3101f) {
        k().a(c3101f);
    }

    @Override // com.google.android.gms.maps.c.InterfaceC0290c
    public void b() {
        p268u6.a<T> aVar = this.f51349e;
        if (aVar instanceof com.google.android.gms.maps.c.InterfaceC0290c) {
            ((com.google.android.gms.maps.c.InterfaceC0290c) aVar).b();
        }
        this.f51348d.b(this.f51350f.e());
        if (this.f51348d.e()) {
            g();
            return;
        }
        CameraPosition cameraPosition = this.f51351g;
        if (cameraPosition == null || cameraPosition.f29382b != this.f51350f.e().f29382b) {
            this.f51351g = this.f51350f.e();
            g();
        }
    }

    public boolean d(Collection<T> collection) {
        p255t6.b<T> bVarH = h();
        bVarH.lock();
        try {
            return bVarH.c(collection);
        } finally {
            bVarH.unlock();
        }
    }

    public void e() {
        p255t6.b<T> bVarH = h();
        bVarH.lock();
        try {
            bVarH.d();
        } finally {
            bVarH.unlock();
        }
    }

    @Override // com.google.android.gms.maps.c.g
    public boolean f(C3101f c3101f) {
        return k().f(c3101f);
    }

    public void g() {
        this.f51353i.writeLock().lock();
        try {
            this.f51352h.cancel(true);
            c<T>.b bVar = new b();
            this.f51352h = bVar;
            bVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, Float.valueOf(this.f51350f.e().f29382b));
        } finally {
            this.f51353i.writeLock().unlock();
        }
    }

    public p255t6.b<T> h() {
        return this.f51348d;
    }

    public v6.b.a i() {
        return this.f51347c;
    }

    public v6.b.a j() {
        return this.f51346b;
    }

    public p281v6.b k() {
        return this.f51345a;
    }

    public p268u6.a<T> l() {
        return this.f51349e;
    }

    public void m(p255t6.b<T> bVar) {
        if (bVar instanceof p255t6.e) {
            n((p255t6.e) bVar);
        } else {
            n(new p255t6.f(bVar));
        }
    }

    public void n(p255t6.e<T> eVar) {
        eVar.lock();
        try {
            p255t6.b<T> bVarH = h();
            this.f51348d = eVar;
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
            if (this.f51348d.e()) {
                this.f51348d.b(this.f51350f.e());
            }
            g();
        } catch (Throwable th2) {
            eVar.unlock();
            throw th2;
        }
    }

    public void o(InterfaceC0489c<T> interfaceC0489c) {
        this.f51355k = interfaceC0489c;
        this.f51349e.d(interfaceC0489c);
    }

    public void p(f<T> fVar) {
        this.f51354j = fVar;
        this.f51349e.h(fVar);
    }

    public void q(p268u6.a<T> aVar) {
        this.f51349e.d(null);
        this.f51349e.h(null);
        this.f51347c.b();
        this.f51346b.b();
        this.f51349e.f();
        this.f51349e = aVar;
        aVar.e();
        this.f51349e.d(this.f51355k);
        this.f51349e.g(null);
        this.f51349e.j(null);
        this.f51349e.h(this.f51354j);
        this.f51349e.b(null);
        this.f51349e.a(null);
        g();
    }

    public c(Context context, com.google.android.gms.maps.c cVar, p281v6.b bVar) {
        this.f51353i = new ReentrantReadWriteLock();
        this.f51350f = cVar;
        this.f51345a = bVar;
        this.f51347c = bVar.l();
        this.f51346b = bVar.l();
        this.f51349e = new p268u6.f(context, cVar, this);
        this.f51348d = new p255t6.f(new p255t6.d(new p255t6.c()));
        this.f51352h = new b();
        this.f51349e.e();
    }
}
