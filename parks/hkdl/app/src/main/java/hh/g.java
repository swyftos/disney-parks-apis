package hh;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.n;
import com.bumptech.glide.o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import ph.k;
import ph.l;
import ug.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class g {
    private final qg.a a;
    private final Handler b;
    private final List<b> c;
    final o d;
    private final xg.d e;
    private boolean f;
    private boolean g;
    private boolean h;
    private n<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private m<Bitmap> n;
    private a o;
    private int p;
    private int q;
    private int r;

    static class a extends mh.c<Bitmap> {
        private final Handler a;
        final int b;
        private final long c;
        private Bitmap d;

        a(Handler handler, int i, long j) {
            this.a = handler;
            this.b = i;
            this.c = j;
        }

        Bitmap a() {
            return this.d;
        }

        @Override // mh.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, nh.b<? super Bitmap> bVar) {
            this.d = bitmap;
            this.a.sendMessageAtTime(this.a.obtainMessage(1, this), this.c);
        }

        @Override // mh.i
        public void onLoadCleared(Drawable drawable) {
            this.d = null;
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.n((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            g.this.d.f((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.b bVar, qg.a aVar, int i, int i2, m<Bitmap> mVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.t(bVar.h()), aVar, null, j(com.bumptech.glide.b.t(bVar.h()), i, i2), mVar, bitmap);
    }

    private static ug.f g() {
        return new oh.d(Double.valueOf(Math.random()));
    }

    private static n<Bitmap> j(o oVar, int i, int i2) {
        return oVar.b().a(com.bumptech.glide.request.g.B0(wg.j.b).z0(true).r0(true).d0(i, i2));
    }

    private void m() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            k.b(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.c();
            this.h = false;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.o = null;
            n(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.i());
        this.a.a();
        this.l = new a(this.b, this.a.d(), jUptimeMillis);
        this.i.a(com.bumptech.glide.request.g.C0(g())).U0(this.a).L0(this.l);
    }

    private void o() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    private void r() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        m();
    }

    private void s() {
        this.f = false;
    }

    void a() {
        this.c.clear();
        o();
        s();
        a aVar = this.j;
        if (aVar != null) {
            this.d.f(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.d.f(aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.d.f(aVar3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.j;
        return aVar != null ? aVar.a() : this.m;
    }

    int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.b;
        }
        return -1;
    }

    Bitmap e() {
        return this.m;
    }

    int f() {
        return this.a.g();
    }

    int h() {
        return this.r;
    }

    int i() {
        return this.a.h();
    }

    int k() {
        return this.a.e() + this.p;
    }

    int l() {
        return this.q;
    }

    void n(a aVar) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.o = aVar;
                return;
            }
        }
        if (aVar.a() != null) {
            o();
            a aVar2 = this.j;
            this.j = aVar;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                this.c.get(size).a();
            }
            if (aVar2 != null) {
                this.b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m();
    }

    void p(m<Bitmap> mVar, Bitmap bitmap) {
        this.n = (m) k.e(mVar);
        this.m = (Bitmap) k.e(bitmap);
        this.i = this.i.a(new com.bumptech.glide.request.g().w0(mVar));
        this.p = l.h(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    void q() {
        k.b(!this.f, "Can't restart a running animation");
        this.h = true;
        a aVar = this.o;
        if (aVar != null) {
            this.d.f(aVar);
            this.o = null;
        }
    }

    void t(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(bVar);
        if (zIsEmpty) {
            r();
        }
    }

    void u(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            s();
        }
    }

    g(xg.d dVar, o oVar, qg.a aVar, Handler handler, n<Bitmap> nVar, m<Bitmap> mVar, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = oVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = dVar;
        this.b = handler;
        this.i = nVar;
        this.a = aVar;
        p(mVar, bitmap);
    }
}
