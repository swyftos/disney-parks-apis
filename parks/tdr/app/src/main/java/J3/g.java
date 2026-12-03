package J3;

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
import p116x3.l;

/* JADX INFO: compiled from: GifFrameLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p111w3.a f1444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f1446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final k f1447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final A3.d f1448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.j<Bitmap> f1452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f1453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f1455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f1456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l<Bitmap> f1457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f1458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1461r;

    /* JADX INFO: compiled from: GifFrameLoader.java */
    static class a extends O3.c<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f1462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f1463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f1464f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f1465g;

        a(Handler handler, int i5, long j5) {
            this.f1462d = handler;
            this.f1463e = i5;
            this.f1464f = j5;
        }

        Bitmap b() {
            return this.f1465g;
        }

        @Override // O3.i
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(Bitmap bitmap, P3.d<? super Bitmap> dVar) {
            this.f1465g = bitmap;
            this.f1462d.sendMessageAtTime(this.f1462d.obtainMessage(1, this), this.f1464f);
        }

        @Override // O3.i
        public void i(Drawable drawable) {
            this.f1465g = null;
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
            int i5 = message.what;
            if (i5 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i5 != 2) {
                return false;
            }
            g.this.f1447d.l((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, p111w3.a aVar, int i5, int i6, l<Bitmap> lVar, Bitmap bitmap) {
        this(cVar.g(), com.bumptech.glide.c.u(cVar.i()), aVar, null, i(com.bumptech.glide.c.u(cVar.i()), i5, i6), lVar, bitmap);
    }

    private static p116x3.e g() {
        return new Q3.d(Double.valueOf(Math.random()));
    }

    private static com.bumptech.glide.j<Bitmap> i(k kVar, int i5, int i6) {
        return kVar.f().b(N3.i.D0(p126z3.a.f21895b).B0(true).t0(true).j0(i5, i6));
    }

    private void l() {
        if (!this.f1449f || this.f1450g) {
            return;
        }
        if (this.f1451h) {
            R3.k.a(this.f1458o == null, "Pending target must be null when starting from the first frame");
            this.f1444a.f();
            this.f1451h = false;
        }
        a aVar = this.f1458o;
        if (aVar != null) {
            this.f1458o = null;
            m(aVar);
            return;
        }
        this.f1450g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f1444a.e());
        this.f1444a.b();
        this.f1455l = new a(this.f1445b, this.f1444a.g(), jUptimeMillis);
        this.f1452i.b(N3.i.E0(g())).S0(this.f1444a).L0(this.f1455l);
    }

    private void n() {
        Bitmap bitmap = this.f1456m;
        if (bitmap != null) {
            this.f1448e.c(bitmap);
            this.f1456m = null;
        }
    }

    private void p() {
        if (this.f1449f) {
            return;
        }
        this.f1449f = true;
        this.f1454k = false;
        l();
    }

    private void q() {
        this.f1449f = false;
    }

    void a() {
        this.f1446c.clear();
        n();
        q();
        a aVar = this.f1453j;
        if (aVar != null) {
            this.f1447d.l(aVar);
            this.f1453j = null;
        }
        a aVar2 = this.f1455l;
        if (aVar2 != null) {
            this.f1447d.l(aVar2);
            this.f1455l = null;
        }
        a aVar3 = this.f1458o;
        if (aVar3 != null) {
            this.f1447d.l(aVar3);
            this.f1458o = null;
        }
        this.f1444a.clear();
        this.f1454k = true;
    }

    ByteBuffer b() {
        return this.f1444a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f1453j;
        return aVar != null ? aVar.b() : this.f1456m;
    }

    int d() {
        a aVar = this.f1453j;
        if (aVar != null) {
            return aVar.f1463e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f1456m;
    }

    int f() {
        return this.f1444a.c();
    }

    int h() {
        return this.f1461r;
    }

    int j() {
        return this.f1444a.h() + this.f1459p;
    }

    int k() {
        return this.f1460q;
    }

    void m(a aVar) {
        this.f1450g = false;
        if (this.f1454k) {
            this.f1445b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f1449f) {
            if (this.f1451h) {
                this.f1445b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f1458o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            n();
            a aVar2 = this.f1453j;
            this.f1453j = aVar;
            for (int size = this.f1446c.size() - 1; size >= 0; size--) {
                this.f1446c.get(size).a();
            }
            if (aVar2 != null) {
                this.f1445b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(l<Bitmap> lVar, Bitmap bitmap) {
        this.f1457n = (l) R3.k.d(lVar);
        this.f1456m = (Bitmap) R3.k.d(bitmap);
        this.f1452i = this.f1452i.b(new N3.i().y0(lVar));
        this.f1459p = R3.l.i(bitmap);
        this.f1460q = bitmap.getWidth();
        this.f1461r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f1454k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f1446c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f1446c.isEmpty();
        this.f1446c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f1446c.remove(bVar);
        if (this.f1446c.isEmpty()) {
            q();
        }
    }

    g(A3.d dVar, k kVar, p111w3.a aVar, Handler handler, com.bumptech.glide.j<Bitmap> jVar, l<Bitmap> lVar, Bitmap bitmap) {
        this.f1446c = new ArrayList();
        this.f1447d = kVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f1448e = dVar;
        this.f1445b = handler;
        this.f1452i = jVar;
        this.f1444a = aVar;
        o(lVar, bitmap);
    }
}
