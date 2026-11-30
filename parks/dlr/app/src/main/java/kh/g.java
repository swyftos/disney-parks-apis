package kh;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import xg.l;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class g {
    private final vg.a a;
    private final Handler b;
    private final List<b> c;
    final k d;
    private final ah.d e;
    private boolean f;
    private boolean g;
    private boolean h;
    private com.bumptech.glide.j<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private l<Bitmap> n;
    private a o;
    private int p;
    private int q;
    private int r;

    static class a extends ph.c<Bitmap> {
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

        @Override // ph.j
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, qh.b<? super Bitmap> bVar) {
            this.d = bitmap;
            this.a.sendMessageAtTime(this.a.obtainMessage(1, this), this.c);
        }

        @Override // ph.j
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

    g(com.bumptech.glide.b bVar, vg.a aVar, int i, int i2, l<Bitmap> lVar, Bitmap bitmap) {
        this(bVar.f(), com.bumptech.glide.b.t(bVar.h()), aVar, null, j(com.bumptech.glide.b.t(bVar.h()), i, i2), lVar, bitmap);
    }

    private static xg.f g() {
        return new rh.d(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.j<Bitmap> j(k kVar, int i, int i2) {
        return kVar.b().a(com.bumptech.glide.request.i.t0(zg.j.b).r0(true).i0(true).X(i, i2));
    }

    private void m() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            sh.k.a(this.o == null, "Pending target must be null when starting from the first frame");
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
        this.i.a(com.bumptech.glide.request.i.u0(g())).J0(this.a).A0(this.l);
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

    void p(l<Bitmap> lVar, Bitmap bitmap) {
        this.n = (l) sh.k.d(lVar);
        this.m = (Bitmap) sh.k.d(bitmap);
        this.i = this.i.a(new com.bumptech.glide.request.i().p0(lVar));
        this.p = sh.l.h(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    void q() {
        sh.k.a(!this.f, "Can't restart a running animation");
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

    g(ah.d dVar, k kVar, vg.a aVar, Handler handler, com.bumptech.glide.j<Bitmap> jVar, l<Bitmap> lVar, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = kVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = dVar;
        this.b = handler;
        this.i = jVar;
        this.a = aVar;
        p(lVar, bitmap);
    }
}
