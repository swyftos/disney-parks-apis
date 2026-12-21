package I3;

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
import p291w3.l;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p278v3.a f2747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f2748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f2749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final k f2750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p330z3.d f2751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.j<Bitmap> f2755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f2756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f2758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f2759m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l<Bitmap> f2760n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f2761o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2764r;

    /* JADX INFO: compiled from: GifFrameLoader.java */
    static class a extends N3.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f2765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f2766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f2767f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f2768g;

        a(Handler handler, int i10, long j10) {
            this.f2765d = handler;
            this.f2766e = i10;
            this.f2767f = j10;
        }

        Bitmap b() {
            return this.f2768g;
        }

        @Override // N3.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(Bitmap bitmap, O3.d<? super Bitmap> dVar) {
            this.f2768g = bitmap;
            this.f2765d.sendMessageAtTime(this.f2765d.obtainMessage(1, this), this.f2767f);
        }

        @Override // N3.i
        public void g(Drawable drawable) {
            this.f2768g = null;
        }
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: GifFrameLoader.java */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f2750d.l((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, p278v3.a aVar, int i10, int i11, l<Bitmap> lVar, Bitmap bitmap) {
        this(cVar.g(), com.bumptech.glide.c.u(cVar.i()), aVar, null, i(com.bumptech.glide.c.u(cVar.i()), i10, i11), lVar, bitmap);
    }

    private static p291w3.e g() {
        return new P3.d(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.j<Bitmap> i(k kVar, int i10, int i11) {
        return kVar.d().b(M3.i.D0(p317y3.a.f60914b).B0(true).t0(true).j0(i10, i11));
    }

    private void l() {
        if (!this.f2752f || this.f2753g) {
            return;
        }
        if (this.f2754h) {
            Q3.k.a(this.f2761o == null, "Pending target must be null when starting from the first frame");
            this.f2747a.f();
            this.f2754h = false;
        }
        a aVar = this.f2761o;
        if (aVar != null) {
            this.f2761o = null;
            m(aVar);
            return;
        }
        this.f2753g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f2747a.e());
        this.f2747a.b();
        this.f2758l = new a(this.f2748b, this.f2747a.g(), jUptimeMillis);
        this.f2755i.b(M3.i.E0(g())).S0(this.f2747a).L0(this.f2758l);
    }

    private void n() {
        Bitmap bitmap = this.f2759m;
        if (bitmap != null) {
            this.f2751e.c(bitmap);
            this.f2759m = null;
        }
    }

    private void p() {
        if (this.f2752f) {
            return;
        }
        this.f2752f = true;
        this.f2757k = false;
        l();
    }

    private void q() {
        this.f2752f = false;
    }

    void a() {
        this.f2749c.clear();
        n();
        q();
        a aVar = this.f2756j;
        if (aVar != null) {
            this.f2750d.l(aVar);
            this.f2756j = null;
        }
        a aVar2 = this.f2758l;
        if (aVar2 != null) {
            this.f2750d.l(aVar2);
            this.f2758l = null;
        }
        a aVar3 = this.f2761o;
        if (aVar3 != null) {
            this.f2750d.l(aVar3);
            this.f2761o = null;
        }
        this.f2747a.clear();
        this.f2757k = true;
    }

    ByteBuffer b() {
        return this.f2747a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f2756j;
        return aVar != null ? aVar.b() : this.f2759m;
    }

    int d() {
        a aVar = this.f2756j;
        if (aVar != null) {
            return aVar.f2766e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f2759m;
    }

    int f() {
        return this.f2747a.c();
    }

    int h() {
        return this.f2764r;
    }

    int j() {
        return this.f2747a.h() + this.f2762p;
    }

    int k() {
        return this.f2763q;
    }

    void m(a aVar) {
        this.f2753g = false;
        if (this.f2757k) {
            this.f2748b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f2752f) {
            if (this.f2754h) {
                this.f2748b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f2761o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            n();
            a aVar2 = this.f2756j;
            this.f2756j = aVar;
            for (int size = this.f2749c.size() - 1; size >= 0; size--) {
                this.f2749c.get(size).a();
            }
            if (aVar2 != null) {
                this.f2748b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(l<Bitmap> lVar, Bitmap bitmap) {
        this.f2760n = (l) Q3.k.d(lVar);
        this.f2759m = (Bitmap) Q3.k.d(bitmap);
        this.f2755i = this.f2755i.b(new M3.i().y0(lVar));
        this.f2762p = Q3.l.i(bitmap);
        this.f2763q = bitmap.getWidth();
        this.f2764r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f2757k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f2749c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f2749c.isEmpty();
        this.f2749c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f2749c.remove(bVar);
        if (this.f2749c.isEmpty()) {
            q();
        }
    }

    g(p330z3.d dVar, k kVar, p278v3.a aVar, Handler handler, com.bumptech.glide.j<Bitmap> jVar, l<Bitmap> lVar, Bitmap bitmap) {
        this.f2749c = new ArrayList();
        this.f2750d = kVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f2751e = dVar;
        this.f2748b = handler;
        this.f2755i = jVar;
        this.f2747a = aVar;
        o(lVar, bitmap);
    }
}
