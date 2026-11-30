package z6;

import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r implements m0 {
    private final a c;
    private c6.g.a d;
    private b8.s.a e;
    private d0.a f;
    private t g;
    private androidx.media3.exoplayer.upstream.k h;
    private long i;
    private long j;
    private long k;
    private float l;
    private float m;
    private boolean n;
    private boolean o;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private final e7.v a;
        private c6.g.a d;
        private b8.s.a f;
        private int g;
        private boolean h;
        private androidx.media3.exoplayer.upstream.e.a i;
        private l6.w j;
        private androidx.media3.exoplayer.upstream.k k;
        private com.google.common.base.w<androidx.media3.exoplayer.util.b> l;
        private final Map<Integer, com.google.common.base.w<d0.a>> b = new HashMap();
        private final Map<Integer, d0.a> c = new HashMap();
        private boolean e = true;

        public a(e7.v vVar, b8.s.a aVar) {
            this.a = vVar;
            this.f = aVar;
        }

        public static /* synthetic */ d0.a c(a aVar, c6.g.a aVar2) {
            aVar.getClass();
            return new w0.b(aVar2, aVar.a).n(aVar.h);
        }

        private com.google.common.base.w<d0.a> h(int i) throws ClassNotFoundException {
            com.google.common.base.w<d0.a> wVar;
            com.google.common.base.w<d0.a> wVar2;
            com.google.common.base.w<d0.a> wVar3 = this.b.get(Integer.valueOf(i));
            if (wVar3 != null) {
                return wVar3;
            }
            final c6.g.a aVar = (c6.g.a) com.google.common.base.p.s(this.d);
            if (i == 0) {
                int i2 = DashMediaSource.Factory.m;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(d0.a.class);
                wVar = new com.google.common.base.w() { // from class: z6.m
                    public final Object get() {
                        return r.q(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i != 1) {
                    if (i == 2) {
                        int i3 = HlsMediaSource.Factory.t;
                        final Class clsAsSubclass2 = HlsMediaSource.Factory.class.asSubclass(d0.a.class);
                        wVar = new com.google.common.base.w() { // from class: z6.o
                            public final Object get() {
                                return r.q(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i == 3) {
                        int i4 = RtspMediaSource.Factory.h;
                        final Class clsAsSubclass3 = RtspMediaSource.Factory.class.asSubclass(d0.a.class);
                        wVar2 = new com.google.common.base.w() { // from class: z6.p
                            public final Object get() {
                                return r.p(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i);
                        }
                        wVar2 = new com.google.common.base.w() { // from class: z6.q
                            public final Object get() {
                                return r.a.c(this.a, aVar);
                            }
                        };
                    }
                    this.b.put(Integer.valueOf(i), wVar2);
                    return wVar2;
                }
                int i5 = SsMediaSource.Factory.l;
                final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(d0.a.class);
                wVar = new com.google.common.base.w() { // from class: z6.n
                    public final Object get() {
                        return r.q(clsAsSubclass4, aVar);
                    }
                };
            }
            wVar2 = wVar;
            this.b.put(Integer.valueOf(i), wVar2);
            return wVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(int i) {
            e7.v vVar = this.a;
            if (vVar instanceof e7.n) {
                ((e7.n) vVar).n(i);
            }
        }

        public d0.a g(int i) throws ClassNotFoundException {
            d0.a aVar = this.c.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar;
            }
            d0.a aVar2 = (d0.a) h(i).get();
            androidx.media3.exoplayer.upstream.e.a aVar3 = this.i;
            if (aVar3 != null) {
                aVar2.f(aVar3);
            }
            l6.w wVar = this.j;
            if (wVar != null) {
                aVar2.d(wVar);
            }
            androidx.media3.exoplayer.upstream.k kVar = this.k;
            if (kVar != null) {
                aVar2.e(kVar);
            }
            com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar2 = this.l;
            if (wVar2 != null) {
                aVar2.h(wVar2);
            }
            aVar2.a(this.f);
            aVar2.b(this.e);
            aVar2.c(this.g);
            this.c.put(Integer.valueOf(i), aVar2);
            return aVar2;
        }

        public void i(androidx.media3.exoplayer.upstream.e.a aVar) {
            this.i = aVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().f(aVar);
            }
        }

        public void j(int i) {
            this.g = i;
            this.a.c(i);
        }

        public void k(c6.g.a aVar) {
            if (aVar != this.d) {
                this.d = aVar;
                this.b.clear();
                this.c.clear();
            }
        }

        public void l(com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
            this.l = wVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(wVar);
            }
        }

        public void m(l6.w wVar) {
            this.j = wVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().d(wVar);
            }
        }

        public void o(int i) {
            e7.v vVar = this.a;
            if (vVar instanceof e7.n) {
                ((e7.n) vVar).o(i);
            }
        }

        public void p(androidx.media3.exoplayer.upstream.k kVar) {
            this.k = kVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().e(kVar);
            }
        }

        public void q(boolean z) {
            this.e = z;
            this.a.b(z);
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().b(z);
            }
        }

        public void r(b8.s.a aVar) {
            this.f = aVar;
            this.a.a(aVar);
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements e7.q {
        private final androidx.media3.common.a a;

        public b(androidx.media3.common.a aVar) {
            this.a = aVar;
        }

        @Override // e7.q
        public void a(long j, long j2) {
        }

        @Override // e7.q
        public void b(e7.s sVar) {
            e7.u0 u0VarD = sVar.d(0, 3);
            sVar.k(new e7.n0.b(-9223372036854775807L));
            sVar.p();
            u0VarD.g(this.a.b().y0("text/x-unknown").U(this.a.o).P());
        }

        @Override // e7.q
        public int c(e7.r rVar, e7.m0 m0Var) throws IOException {
            return rVar.a(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // e7.q
        public boolean f(e7.r rVar) {
            return true;
        }

        @Override // e7.q
        public void release() {
        }
    }

    public r(Context context) {
        this((c6.g.a) new c6.l.a(context));
    }

    public static /* synthetic */ e7.q[] i(r rVar, androidx.media3.common.a aVar) {
        return new e7.q[]{rVar.e.a(aVar) ? new b8.o(rVar.e.c(aVar), null) : new b(aVar)};
    }

    private static d0 n(x5.r rVar, d0 d0Var) {
        x5.r.d dVar = rVar.f;
        return (dVar.b == 0 && dVar.d == Long.MIN_VALUE && !dVar.f) ? d0Var : new f.b(d0Var).n(rVar.f.b).l(rVar.f.d).k(!rVar.f.g).i(rVar.f.e).m(rVar.f.f).j(rVar.f.h).h();
    }

    private d0 o(x5.r rVar, d0 d0Var) {
        com.google.common.base.p.s(rVar.b);
        rVar.b.getClass();
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d0.a p(Class<? extends d0.a> cls) {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d0.a q(Class<? extends d0.a> cls, c6.g.a aVar) {
        try {
            return cls.getConstructor(c6.g.a.class).newInstance(aVar);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // z6.d0.a
    public d0 g(x5.r rVar) {
        com.google.common.base.p.s(rVar.b);
        String scheme = rVar.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((d0.a) com.google.common.base.p.s(this.f)).g(rVar);
        }
        if (Objects.equals(rVar.b.b, "application/x-image-uri")) {
            return new v.b(z5.t0.U0(rVar.b.i), (t) com.google.common.base.p.s(this.g)).g(rVar);
        }
        x5.r.h hVar = rVar.b;
        int iD0 = z5.t0.D0(hVar.a, hVar.b);
        if (rVar.b.i != -9223372036854775807L) {
            this.c.o(1);
            this.c.n(1);
        }
        try {
            d0.a aVarG = this.c.g(iD0);
            x5.r.g.a aVarA = rVar.d.a();
            if (rVar.d.a == -9223372036854775807L) {
                aVarA.k(this.i);
            }
            if (rVar.d.d == -3.4028235E38f) {
                aVarA.j(this.l);
            }
            if (rVar.d.e == -3.4028235E38f) {
                aVarA.h(this.m);
            }
            if (rVar.d.b == -9223372036854775807L) {
                aVarA.i(this.j);
            }
            if (rVar.d.c == -9223372036854775807L) {
                aVarA.g(this.k);
            }
            x5.r.g gVarF = aVarA.f();
            if (!gVarF.equals(rVar.d)) {
                rVar = rVar.a().c(gVarF).a();
            }
            d0 d0VarG = aVarG.g(rVar);
            com.google.common.collect.j0 j0Var = ((x5.r.h) z5.t0.i(rVar.b)).f;
            if (!j0Var.isEmpty()) {
                d0[] d0VarArr = new d0[j0Var.size() + 1];
                d0VarArr[0] = d0VarG;
                for (int i = 0; i < j0Var.size(); i++) {
                    if (this.n) {
                        final androidx.media3.common.a aVarP = new androidx.media3.common.a.b().y0(((x5.r.k) j0Var.get(i)).b).n0(((x5.r.k) j0Var.get(i)).c).A0(((x5.r.k) j0Var.get(i)).d).w0(((x5.r.k) j0Var.get(i)).e).l0(((x5.r.k) j0Var.get(i)).f).j0(((x5.r.k) j0Var.get(i)).g).P();
                        w0.b bVar = new w0.b(this.d, new e7.v() { // from class: z6.l
                            @Override // e7.v
                            public final e7.q[] e() {
                                return r.i(this.b, aVarP);
                            }
                        });
                        if (this.e.a(aVarP)) {
                            aVarP = aVarP.b().y0("application/x-media3-cues").U(aVarP.o).Y(this.e.b(aVarP)).P();
                        }
                        w0.b bVarN = bVar.k(0, aVarP).n(this.o);
                        androidx.media3.exoplayer.upstream.k kVar = this.h;
                        if (kVar != null) {
                            bVarN.e(kVar);
                        }
                        d0VarArr[i + 1] = bVarN.g(x5.r.c(((x5.r.k) j0Var.get(i)).a.toString()));
                    } else {
                        g1.b bVar2 = new g1.b(this.d);
                        androidx.media3.exoplayer.upstream.k kVar2 = this.h;
                        if (kVar2 != null) {
                            bVar2.b(kVar2);
                        }
                        d0VarArr[i + 1] = bVar2.a((x5.r.k) j0Var.get(i), -9223372036854775807L);
                    }
                }
                d0VarG = new p0(d0VarArr);
            }
            return o(rVar, n(rVar, d0VarG));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // z6.d0.a
    public d0.a h(com.google.common.base.w<androidx.media3.exoplayer.util.b> wVar) {
        this.c.l(wVar);
        return this;
    }

    @Override // z6.d0.a
    @Deprecated
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public r b(boolean z) {
        this.n = z;
        this.c.q(z);
        return this;
    }

    @Override // z6.d0.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public r c(int i) {
        this.c.j(i);
        return this;
    }

    @Override // z6.d0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public r f(androidx.media3.exoplayer.upstream.e.a aVar) {
        this.c.i((androidx.media3.exoplayer.upstream.e.a) com.google.common.base.p.s(aVar));
        return this;
    }

    public r s(c6.g.a aVar) {
        this.d = aVar;
        this.c.k(aVar);
        return this;
    }

    @Override // z6.d0.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public r d(l6.w wVar) {
        this.c.m((l6.w) com.google.common.base.p.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // z6.d0.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public r e(androidx.media3.exoplayer.upstream.k kVar) {
        this.h = (androidx.media3.exoplayer.upstream.k) com.google.common.base.p.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.c.p(kVar);
        return this;
    }

    @Override // z6.d0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public r a(b8.s.a aVar) {
        this.e = (b8.s.a) com.google.common.base.p.s(aVar);
        this.c.r(aVar);
        return this;
    }

    public r(Context context, e7.v vVar) {
        this((c6.g.a) new c6.l.a(context), vVar);
    }

    public r(c6.g.a aVar) {
        this(aVar, new e7.n());
    }

    public r(c6.g.a aVar, e7.v vVar) {
        this.d = aVar;
        b8.h hVar = new b8.h();
        this.e = hVar;
        a aVar2 = new a(vVar, hVar);
        this.c = aVar2;
        aVar2.k(aVar);
        this.i = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -3.4028235E38f;
        this.m = -3.4028235E38f;
        this.n = true;
    }
}
