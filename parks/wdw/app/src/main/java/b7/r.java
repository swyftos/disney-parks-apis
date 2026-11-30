package b7;

import android.content.Context;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.preference.Preference;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class r implements m0 {
    private final a c;
    private j6.f.a d;
    private g8.s.a e;
    private d0.a f;
    private t g;
    private f7.k h;
    private long i;
    private long j;
    private long k;
    private float l;
    private float m;
    private boolean n;
    private boolean o;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        private final j7.v a;
        private j6.f.a d;
        private g8.s.a f;
        private int g;
        private boolean h;
        private f7.e.a i;
        private q6.w j;
        private f7.k k;
        private com.google.common.base.z<g7.a> l;
        private final Map<Integer, com.google.common.base.z<d0.a>> b = new HashMap();
        private final Map<Integer, d0.a> c = new HashMap();
        private boolean e = true;

        public a(j7.v vVar, g8.s.a aVar) {
            this.a = vVar;
            this.f = aVar;
        }

        public static /* synthetic */ d0.a c(a aVar, j6.f.a aVar2) {
            aVar.getClass();
            return new w0.b(aVar2, aVar.a).n(aVar.h);
        }

        private com.google.common.base.z<d0.a> h(int i) throws ClassNotFoundException {
            com.google.common.base.z<d0.a> zVar;
            com.google.common.base.z<d0.a> zVar2;
            com.google.common.base.z<d0.a> zVar3 = this.b.get(Integer.valueOf(i));
            if (zVar3 != null) {
                return zVar3;
            }
            final j6.f.a aVar = (j6.f.a) com.google.common.base.s.s(this.d);
            if (i == 0) {
                int i2 = DashMediaSource.Factory.m;
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(d0.a.class);
                zVar = new com.google.common.base.z() { // from class: b7.m
                    public final Object get() {
                        return r.q(clsAsSubclass, aVar);
                    }
                };
            } else {
                if (i != 1) {
                    if (i == 2) {
                        int i3 = HlsMediaSource.Factory.t;
                        final Class clsAsSubclass2 = HlsMediaSource.Factory.class.asSubclass(d0.a.class);
                        zVar = new com.google.common.base.z() { // from class: b7.o
                            public final Object get() {
                                return r.q(clsAsSubclass2, aVar);
                            }
                        };
                    } else if (i == 3) {
                        int i4 = RtspMediaSource.Factory.h;
                        final Class clsAsSubclass3 = RtspMediaSource.Factory.class.asSubclass(d0.a.class);
                        zVar2 = new com.google.common.base.z() { // from class: b7.p
                            public final Object get() {
                                return r.p(clsAsSubclass3);
                            }
                        };
                    } else {
                        if (i != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i);
                        }
                        zVar2 = new com.google.common.base.z() { // from class: b7.q
                            public final Object get() {
                                return r.a.c(this.a, aVar);
                            }
                        };
                    }
                    this.b.put(Integer.valueOf(i), zVar2);
                    return zVar2;
                }
                int i5 = SsMediaSource.Factory.l;
                final Class clsAsSubclass4 = SsMediaSource.Factory.class.asSubclass(d0.a.class);
                zVar = new com.google.common.base.z() { // from class: b7.n
                    public final Object get() {
                        return r.q(clsAsSubclass4, aVar);
                    }
                };
            }
            zVar2 = zVar;
            this.b.put(Integer.valueOf(i), zVar2);
            return zVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(int i) {
            j7.v vVar = this.a;
            if (vVar instanceof j7.n) {
                ((j7.n) vVar).l(i);
            }
        }

        public d0.a g(int i) throws ClassNotFoundException {
            d0.a aVar = this.c.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar;
            }
            d0.a aVar2 = (d0.a) h(i).get();
            f7.e.a aVar3 = this.i;
            if (aVar3 != null) {
                aVar2.d(aVar3);
            }
            q6.w wVar = this.j;
            if (wVar != null) {
                aVar2.e(wVar);
            }
            f7.k kVar = this.k;
            if (kVar != null) {
                aVar2.f(kVar);
            }
            com.google.common.base.z<g7.a> zVar = this.l;
            if (zVar != null) {
                aVar2.h(zVar);
            }
            aVar2.a(this.f);
            aVar2.b(this.e);
            aVar2.c(this.g);
            this.c.put(Integer.valueOf(i), aVar2);
            return aVar2;
        }

        public void i(f7.e.a aVar) {
            this.i = aVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().d(aVar);
            }
        }

        public void j(int i) {
            this.g = i;
            this.a.c(i);
        }

        public void k(j6.f.a aVar) {
            if (aVar != this.d) {
                this.d = aVar;
                this.b.clear();
                this.c.clear();
            }
        }

        public void l(com.google.common.base.z<g7.a> zVar) {
            this.l = zVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().h(zVar);
            }
        }

        public void m(q6.w wVar) {
            this.j = wVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().e(wVar);
            }
        }

        public void o(int i) {
            j7.v vVar = this.a;
            if (vVar instanceof j7.n) {
                ((j7.n) vVar).m(i);
            }
        }

        public void p(f7.k kVar) {
            this.k = kVar;
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().f(kVar);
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

        public void r(g8.s.a aVar) {
            this.f = aVar;
            this.a.a(aVar);
            Iterator<d0.a> it = this.c.values().iterator();
            while (it.hasNext()) {
                it.next().a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements j7.q {
        private final androidx.media3.common.a a;

        public b(androidx.media3.common.a aVar) {
            this.a = aVar;
        }

        @Override // j7.q
        public void b(j7.s sVar) {
            j7.u0 u0VarTrack = sVar.track(0, 3);
            sVar.e(new j7.n0.b(-9223372036854775807L));
            sVar.endTracks();
            u0VarTrack.d(this.a.b().y0("text/x-unknown").U(this.a.o).P());
        }

        @Override // j7.q
        public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
            return rVar.skip(Preference.DEFAULT_ORDER) == -1 ? -1 : 0;
        }

        @Override // j7.q
        public boolean f(j7.r rVar) {
            return true;
        }

        @Override // j7.q
        public void release() {
        }

        @Override // j7.q
        public void seek(long j, long j2) {
        }
    }

    public r(Context context) {
        this(new j6.k.a(context));
    }

    public static /* synthetic */ j7.q[] i(r rVar, androidx.media3.common.a aVar) {
        return new j7.q[]{rVar.e.a(aVar) ? new g8.o(rVar.e.c(aVar), null) : new b(aVar)};
    }

    private static d0 n(e6.r rVar, d0 d0Var) {
        e6.r.d dVar = rVar.f;
        return (dVar.b == 0 && dVar.d == Long.MIN_VALUE && !dVar.f) ? d0Var : new f.b(d0Var).n(rVar.f.b).l(rVar.f.d).k(!rVar.f.g).i(rVar.f.e).m(rVar.f.f).j(rVar.f.h).h();
    }

    private d0 o(e6.r rVar, d0 d0Var) {
        com.google.common.base.s.s(rVar.b);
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
    public static d0.a q(Class<? extends d0.a> cls, j6.f.a aVar) {
        try {
            return cls.getConstructor(j6.f.a.class).newInstance(aVar);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // b7.d0.a
    public d0 g(e6.r rVar) {
        com.google.common.base.s.s(rVar.b);
        String scheme = rVar.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((d0.a) com.google.common.base.s.s(this.f)).g(rVar);
        }
        if (Objects.equals(rVar.b.b, "application/x-image-uri")) {
            return new v.b(h6.q0.U0(rVar.b.i), (t) com.google.common.base.s.s(this.g)).g(rVar);
        }
        e6.r.h hVar = rVar.b;
        int iD0 = h6.q0.D0(hVar.a, hVar.b);
        if (rVar.b.i != -9223372036854775807L) {
            this.c.o(1);
            this.c.n(1);
        }
        try {
            d0.a aVarG = this.c.g(iD0);
            e6.r.g.a aVarA = rVar.d.a();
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
            e6.r.g gVarF = aVarA.f();
            if (!gVarF.equals(rVar.d)) {
                rVar = rVar.a().b(gVarF).a();
            }
            d0 d0VarG = aVarG.g(rVar);
            com.google.common.collect.y0<e6.r.k> y0Var = ((e6.r.h) h6.q0.i(rVar.b)).f;
            if (!y0Var.isEmpty()) {
                d0[] d0VarArr = new d0[y0Var.size() + 1];
                d0VarArr[0] = d0VarG;
                for (int i = 0; i < y0Var.size(); i++) {
                    if (this.n) {
                        final androidx.media3.common.a aVarP = new androidx.media3.common.a.b().y0(((e6.r.k) y0Var.get(i)).b).n0(((e6.r.k) y0Var.get(i)).c).A0(((e6.r.k) y0Var.get(i)).d).w0(((e6.r.k) y0Var.get(i)).e).l0(((e6.r.k) y0Var.get(i)).f).j0(((e6.r.k) y0Var.get(i)).g).P();
                        w0.b bVar = new w0.b(this.d, new j7.v() { // from class: b7.l
                            @Override // j7.v
                            public final j7.q[] createExtractors() {
                                return r.i(this.b, aVarP);
                            }
                        });
                        if (this.e.a(aVarP)) {
                            aVarP = aVarP.b().y0("application/x-media3-cues").U(aVarP.o).Y(this.e.b(aVarP)).P();
                        }
                        w0.b bVarN = bVar.k(0, aVarP).n(this.o);
                        f7.k kVar = this.h;
                        if (kVar != null) {
                            bVarN.f(kVar);
                        }
                        d0VarArr[i + 1] = bVarN.g(e6.r.c(((e6.r.k) y0Var.get(i)).a.toString()));
                    } else {
                        g1.b bVar2 = new g1.b(this.d);
                        f7.k kVar2 = this.h;
                        if (kVar2 != null) {
                            bVar2.b(kVar2);
                        }
                        d0VarArr[i + 1] = bVar2.a((e6.r.k) y0Var.get(i), -9223372036854775807L);
                    }
                }
                d0VarG = new p0(d0VarArr);
            }
            return o(rVar, n(rVar, d0VarG));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // b7.d0.a
    public d0.a h(com.google.common.base.z<g7.a> zVar) {
        this.c.l(zVar);
        return this;
    }

    @Override // b7.d0.a
    @Deprecated
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public r b(boolean z) {
        this.n = z;
        this.c.q(z);
        return this;
    }

    @Override // b7.d0.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public r c(int i) {
        this.c.j(i);
        return this;
    }

    @Override // b7.d0.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public r d(f7.e.a aVar) {
        this.c.i((f7.e.a) com.google.common.base.s.s(aVar));
        return this;
    }

    public r s(j6.f.a aVar) {
        this.d = aVar;
        this.c.k(aVar);
        return this;
    }

    @Override // b7.d0.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public r e(q6.w wVar) {
        this.c.m((q6.w) com.google.common.base.s.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // b7.d0.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public r f(f7.k kVar) {
        this.h = (f7.k) com.google.common.base.s.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.c.p(kVar);
        return this;
    }

    @Override // b7.d0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public r a(g8.s.a aVar) {
        this.e = (g8.s.a) com.google.common.base.s.s(aVar);
        this.c.r(aVar);
        return this;
    }

    public r(Context context, j7.v vVar) {
        this(new j6.k.a(context), vVar);
    }

    public r(j6.f.a aVar) {
        this(aVar, new j7.n());
    }

    public r(j6.f.a aVar, j7.v vVar) {
        this.d = aVar;
        g8.h hVar = new g8.h();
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
