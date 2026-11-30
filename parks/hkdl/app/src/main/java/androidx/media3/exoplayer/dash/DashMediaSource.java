package androidx.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.exoplayer.upstream.k;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.upstream.n;
import androidx.media3.exoplayer.upstream.o;
import b8.s;
import c6.d0;
import com.google.common.base.p;
import com.google.common.base.w;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l6.l;
import l6.u;
import x5.r;
import z5.t0;
import z5.v;
import z6.b0;
import z6.c0;
import z6.j;
import z6.l0;
import z6.m0;
import z6.y;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class DashMediaSource extends z6.a {
    private c6.g A;
    private m B;
    private d0 C;
    private IOException D;
    private Handler E;
    private Uri F;
    private Uri G;
    private j6.c H;
    private boolean I;
    private long J;
    private long K;
    private long L;
    private int M;
    private long N;
    private int O;
    private r P;
    private r.g Q;
    private final boolean h;
    private final c6.g.a i;
    private final androidx.media3.exoplayer.dash.a.InterfaceC0016a j;
    private final j k;
    private final u l;
    private final k m;
    private final i6.b n;
    private final long o;
    private final long p;
    private final l0.a q;
    private final o.a<? extends j6.c> r;
    private final e s;
    private final Object t;
    private final SparseArray<androidx.media3.exoplayer.dash.c> u;
    private final Runnable v;
    private final Runnable w;
    private final androidx.media3.exoplayer.dash.f.b x;
    private final n y;
    private final w<androidx.media3.exoplayer.util.b> z;

    public static final class Factory implements m0 {
        public static final /* synthetic */ int m = 0;
        private final androidx.media3.exoplayer.dash.a.InterfaceC0016a c;
        private final c6.g.a d;
        private androidx.media3.exoplayer.upstream.e.a e;
        private l6.w f;
        private j g;
        private k h;
        private long i;
        private long j;
        private o.a<? extends j6.c> k;
        private w<androidx.media3.exoplayer.util.b> l;

        public Factory(c6.g.a aVar) {
            this(new androidx.media3.exoplayer.dash.d.a(aVar), aVar);
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public DashMediaSource g(r rVar) {
            p.s(rVar.b);
            o.a dVar = this.k;
            if (dVar == null) {
                dVar = new j6.d();
            }
            List list = rVar.b.d;
            o.a nVar = !list.isEmpty() ? new s6.n(dVar, list) : dVar;
            androidx.media3.exoplayer.upstream.e.a aVar = this.e;
            if (aVar != null) {
                aVar.a(rVar);
            }
            return new DashMediaSource(rVar, null, this.d, nVar, this.c, this.g, null, this.f.get(rVar), this.h, this.i, this.j, this.l, null);
        }

        @Override // z6.d0.a
        @Deprecated
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z) {
            this.c.b(z);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory c(int i) {
            this.c.c(i);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory f(androidx.media3.exoplayer.upstream.e.a aVar) {
            this.e = (androidx.media3.exoplayer.upstream.e.a) p.s(aVar);
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Factory h(w<androidx.media3.exoplayer.util.b> wVar) {
            this.l = wVar;
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Factory d(l6.w wVar) {
            this.f = (l6.w) p.t(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Factory e(k kVar) {
            this.h = (k) p.t(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // z6.d0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.c.a((s.a) p.s(aVar));
            return this;
        }

        public Factory(androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, c6.g.a aVar) {
            this.c = (androidx.media3.exoplayer.dash.a.InterfaceC0016a) p.s(interfaceC0016a);
            this.d = aVar;
            this.f = new l();
            this.h = new androidx.media3.exoplayer.upstream.j();
            this.i = 30000L;
            this.j = 5000000L;
            this.g = new z6.k();
            b(true);
            this.l = null;
        }
    }

    class a implements androidx.media3.exoplayer.util.c.b {
        a() {
        }

        @Override // androidx.media3.exoplayer.util.c.b
        public void a(IOException iOException) {
            DashMediaSource.this.c0(iOException);
        }

        @Override // androidx.media3.exoplayer.util.c.b
        public void b() {
            DashMediaSource.this.d0(androidx.media3.exoplayer.util.c.i());
        }
    }

    private static final class b extends x5.d0 {
        private final long e;
        private final long f;
        private final long g;
        private final int h;
        private final long i;
        private final long j;
        private final long k;
        private final j6.c l;
        private final r m;
        private final r.g n;

        public b(long j, long j2, long j3, int i, long j4, long j5, long j10, j6.c cVar, r rVar, r.g gVar) {
            p.y(cVar.d == (gVar != null));
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = i;
            this.i = j4;
            this.j = j5;
            this.k = j10;
            this.l = cVar;
            this.m = rVar;
            this.n = gVar;
        }

        private long s(long j) {
            i6.f fVarL;
            long j2 = this.k;
            if (!t(this.l)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.j) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.i + j2;
            long jG = this.l.g(0);
            int i = 0;
            while (i < this.l.e() - 1 && j3 >= jG) {
                j3 -= jG;
                i++;
                jG = this.l.g(i);
            }
            j6.g gVarD = this.l.d(i);
            int iA = gVarD.a(2);
            return (iA == -1 || (fVarL = gVarD.c.get(iA).c.get(0).l()) == null || fVarL.g(jG) == 0) ? j2 : (j2 + fVarL.a(fVarL.f(j3, jG))) - j3;
        }

        private static boolean t(j6.c cVar) {
            return cVar.d && cVar.e != -9223372036854775807L && cVar.b == -9223372036854775807L;
        }

        public int b(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.h) >= 0 && iIntValue < i()) {
                return iIntValue;
            }
            return -1;
        }

        public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
            p.q(i, i());
            return bVar.t(z ? this.l.d(i).a : null, z ? Integer.valueOf(this.h + i) : null, 0, this.l.g(i), t0.U0(this.l.d(i).b - this.l.d(0).b) - this.i);
        }

        public int i() {
            return this.l.e();
        }

        public Object m(int i) {
            p.q(i, i());
            return Integer.valueOf(this.h + i);
        }

        public x5.d0.c o(int i, x5.d0.c cVar, long j) {
            p.q(i, 1);
            long jS = s(j);
            Object obj = x5.d0.c.q;
            r rVar = this.m;
            j6.c cVar2 = this.l;
            return cVar.g(obj, rVar, cVar2, this.e, this.f, this.g, true, t(cVar2), this.n, jS, this.j, 0, i() - 1, this.i);
        }

        public int p() {
            return 1;
        }
    }

    private final class c implements androidx.media3.exoplayer.dash.f.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void a(long j) {
            DashMediaSource.this.U(j);
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void b() {
            DashMediaSource.this.V();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements o.a<Long> {
        private static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // androidx.media3.exoplayer.upstream.o.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long parse(Uri uri, InputStream inputStream) throws x5.w, IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();
            try {
                Matcher matcher = a.matcher(line);
                if (!matcher.matches()) {
                    throw x5.w.c("Couldn't parse timestamp: " + line, (Throwable) null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j2 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j * (((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw x5.w.c((String) null, e);
            }
        }
    }

    private final class e implements m.b<o<j6.c>> {
        private e() {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void r(o<j6.c> oVar, long j, long j2, boolean z) {
            DashMediaSource.this.W(oVar, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void v(o<j6.c> oVar, long j, long j2) {
            DashMediaSource.this.X(oVar, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m.c i(o<j6.c> oVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.Y(oVar, j, j2, iOException, i);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void o(o<j6.c> oVar, long j, long j2, int i) {
            DashMediaSource.this.Z(oVar, j, j2, i);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements n {
        f() {
        }

        private void b() throws IOException {
            if (DashMediaSource.this.D != null) {
                throw DashMediaSource.this.D;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.n
        public void a() throws IOException {
            DashMediaSource.this.B.a();
            b();
        }
    }

    private final class g implements m.b<o<Long>> {
        private g() {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void r(o<Long> oVar, long j, long j2, boolean z) {
            DashMediaSource.this.W(oVar, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void v(o<Long> oVar, long j, long j2) {
            DashMediaSource.this.a0(oVar, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m.c i(o<Long> oVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.b0(oVar, j, j2, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements o.a<Long> {
        private h() {
        }

        @Override // androidx.media3.exoplayer.upstream.o.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long parse(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(t0.c1(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        x5.s.a("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(r rVar, j6.c cVar, c6.g.a aVar, o.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, j jVar, androidx.media3.exoplayer.upstream.e eVar, u uVar, k kVar, long j, long j2, w wVar, a aVar3) {
        this(rVar, cVar, aVar, aVar2, interfaceC0016a, jVar, eVar, uVar, kVar, j, j2, wVar);
    }

    private static long M(j6.g gVar, long j, long j2) {
        long jU0 = t0.U0(gVar.b);
        boolean zR = R(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < gVar.c.size(); i++) {
            j6.a aVar = gVar.c.get(i);
            List<j6.j> list = aVar.c;
            int i2 = aVar.b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zR || !z) && !list.isEmpty()) {
                i6.f fVarL = list.get(0).l();
                if (fVarL == null) {
                    return jU0 + j;
                }
                long j3 = fVarL.j(j, j2);
                if (j3 == 0) {
                    return jU0;
                }
                long jD = (fVarL.d(j, j2) + j3) - 1;
                jMin = Math.min(jMin, fVarL.c(jD, j) + fVarL.a(jD) + jU0);
            }
        }
        return jMin;
    }

    private static long N(j6.g gVar, long j, long j2) {
        long jU0 = t0.U0(gVar.b);
        boolean zR = R(gVar);
        long jMax = jU0;
        for (int i = 0; i < gVar.c.size(); i++) {
            j6.a aVar = gVar.c.get(i);
            List<j6.j> list = aVar.c;
            int i2 = aVar.b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zR || !z) && !list.isEmpty()) {
                i6.f fVarL = list.get(0).l();
                if (fVarL == null || fVarL.j(j, j2) == 0) {
                    return jU0;
                }
                jMax = Math.max(jMax, fVarL.a(fVarL.d(j, j2)) + jU0);
            }
        }
        return jMax;
    }

    private static long O(j6.c cVar, long j) {
        i6.f fVarL;
        int iE = cVar.e() - 1;
        j6.g gVarD = cVar.d(iE);
        long jU0 = t0.U0(gVarD.b);
        long jG = cVar.g(iE);
        long jU1 = t0.U0(j);
        long jU2 = t0.U0(cVar.a);
        long jU3 = t0.U0(cVar.e);
        if (jU3 == -9223372036854775807L || jU3 >= 5000000) {
            jU3 = 5000000;
        }
        for (int i = 0; i < gVarD.c.size(); i++) {
            List<j6.j> list = gVarD.c.get(i).c;
            if (!list.isEmpty() && (fVarL = list.get(0).l()) != null) {
                long jE = ((jU2 + jU0) + fVarL.e(jG, jU1)) - jU1;
                if (jE > 0 && (jE < jU3 - 100000 || (jE > jU3 && jE < jU3 + 100000))) {
                    jU3 = jE;
                }
            }
        }
        return lb0.e.b(jU3, 1000L, RoundingMode.CEILING);
    }

    private synchronized r.g P() {
        return this.Q;
    }

    private long Q() {
        return Math.min((this.M - 1) * 1000, 5000);
    }

    private static boolean R(j6.g gVar) {
        for (int i = 0; i < gVar.c.size(); i++) {
            int i2 = gVar.c.get(i).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean S(j6.g gVar) {
        for (int i = 0; i < gVar.c.size(); i++) {
            i6.f fVarL = gVar.c.get(i).c.get(0).l();
            if (fVarL == null || fVarL.b()) {
                return true;
            }
        }
        return false;
    }

    private void T() {
        androidx.media3.exoplayer.util.c.l(this.B, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(IOException iOException) {
        v.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.L = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        e0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(long j) {
        this.L = j;
        e0(true);
    }

    private void e0(boolean z) {
        long j;
        long j2;
        long j3;
        for (int i = 0; i < this.u.size(); i++) {
            int iKeyAt = this.u.keyAt(i);
            if (iKeyAt >= this.O) {
                this.u.valueAt(i).Q(this.H, iKeyAt - this.O);
            }
        }
        j6.g gVarD = this.H.d(0);
        int iE = this.H.e() - 1;
        j6.g gVarD2 = this.H.d(iE);
        long jG = this.H.g(iE);
        long jU0 = t0.U0(t0.j0(this.L));
        long jN = N(gVarD, this.H.g(0), jU0);
        long jM = M(gVarD2, jG, jU0);
        boolean z2 = this.H.d && !S(gVarD2);
        if (z2) {
            long j4 = this.H.f;
            if (j4 != -9223372036854775807L) {
                jN = Math.max(jN, jM - t0.U0(j4));
            }
        }
        long j5 = jM - jN;
        j6.c cVar = this.H;
        if (cVar.d) {
            p.y(cVar.a != -9223372036854775807L);
            long jU1 = (jU0 - t0.U0(this.H.a)) - jN;
            n0(jU1, j5);
            long jF1 = this.H.a + t0.F1(jN);
            long jU2 = jU1 - t0.U0(P().a);
            j = 0;
            long jMin = Math.min(this.p, j5 / 2);
            j2 = jF1;
            j3 = jU2 < jMin ? jMin : jU2;
        } else {
            j = 0;
            j2 = -9223372036854775807L;
            j3 = 0;
        }
        long jU3 = jN - t0.U0(gVarD.b);
        j6.c cVar2 = this.H;
        E(new b(cVar2.a, j2, this.L, this.O, jU3, j5, j3, cVar2, a(), this.H.d ? P() : null));
        if (this.h) {
            return;
        }
        this.E.removeCallbacks(this.w);
        if (z2) {
            this.E.postDelayed(this.w, O(this.H, t0.j0(this.L)));
        }
        if (this.I) {
            m0();
            return;
        }
        if (z) {
            j6.c cVar3 = this.H;
            if (cVar3.d) {
                long j10 = cVar3.e;
                if (j10 != -9223372036854775807L) {
                    if (j10 == j) {
                        j10 = 5000;
                    }
                    i0(Math.max(j, (this.J + j10) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void f0(j6.o oVar) {
        String str = oVar.a;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            g0(oVar);
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            h0(oVar, new d());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            h0(oVar, new h(null));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            T();
        } else {
            c0(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void g0(j6.o oVar) {
        try {
            d0(t0.c1(oVar.b) - this.K);
        } catch (x5.w e2) {
            c0(e2);
        }
    }

    private void h0(j6.o oVar, o.a<Long> aVar) {
        l0(new o(this.A, Uri.parse(oVar.b), 5, aVar), new g(this, null), 1);
    }

    private void i0(long j) {
        this.E.postDelayed(this.v, j);
    }

    private synchronized void j0(r.g gVar) {
        this.Q = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        try {
            e0(false);
        } catch (Exception e2) {
            this.D = new IOException(e2);
        }
    }

    private <T> void l0(o<T> oVar, m.b<o<T>> bVar, int i) {
        this.B.n(oVar, bVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        Uri uri;
        this.E.removeCallbacks(this.v);
        if (this.B.i()) {
            return;
        }
        if (this.B.j()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        l0(new o(this.A, new c6.k.b().i(uri).b(1).a(), 4, this.r), this.s, this.m.getMinimumLoadableRetryCount(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00de  */
    private void n0(long j, long j2) {
        long j3;
        long jMin;
        long jF1;
        long j4;
        long jP;
        long j5;
        j6.l lVar;
        long j10;
        long j11;
        long j12;
        long jP2;
        float f2;
        float f3;
        j6.l lVar2;
        j6.l lVar3;
        j6.l lVar4;
        j6.c cVar;
        j6.l lVar5;
        long j13;
        r.g gVar = a().d;
        long jF2 = t0.F1(j);
        long j14 = gVar.c;
        if (j14 == -9223372036854775807L) {
            j6.l lVar6 = this.H.j;
            if (lVar6 != null) {
                long j15 = lVar6.c;
                if (j15 != -9223372036854775807L) {
                    jMin = Math.min(jF2, j15);
                }
                jF1 = t0.F1(j - j2);
                if (jF1 < 0 && j3 > 0) {
                    jF1 = 0;
                }
                j4 = this.H.c;
                if (j4 != -9223372036854775807L) {
                    jF1 = Math.min(jF1 + j4, jF2);
                }
                jP = jF1;
                j5 = gVar.b;
                if (j5 != -9223372036854775807L) {
                    jP = t0.p(j5, jP, jF2);
                } else {
                    lVar = this.H.j;
                    if (lVar != null) {
                        j10 = lVar.b;
                        if (j10 != -9223372036854775807L) {
                            jP = t0.p(j10, jP, jF2);
                        }
                    }
                }
                j11 = jP;
                if (j11 > j3) {
                    j12 = j11;
                } else {
                    j12 = j3;
                }
                jP2 = P().a;
                if (jP2 == -9223372036854775807L) {
                    cVar = this.H;
                    lVar5 = cVar.j;
                    if (lVar5 != null) {
                        j13 = lVar5.a;
                        if (j13 != -9223372036854775807L) {
                            jP2 = j13;
                        } else {
                            jP2 = cVar.g;
                            if (jP2 == -9223372036854775807L) {
                                jP2 = this.o;
                            }
                        }
                    } else {
                        jP2 = cVar.g;
                        if (jP2 == -9223372036854775807L) {
                            jP2 = this.o;
                        }
                    }
                }
                if (jP2 < j11) {
                    jP2 = j11;
                }
                if (jP2 > j12) {
                    jP2 = t0.p(t0.F1(j - Math.min(this.p, j2 / 2)), j11, j12);
                }
                long j16 = j12;
                f2 = gVar.d;
                if (f2 == -3.4028235E38f) {
                    lVar4 = this.H.j;
                    if (lVar4 != null) {
                        f2 = lVar4.d;
                    } else {
                        f2 = -3.4028235E38f;
                    }
                }
                f3 = gVar.e;
                if (f3 == -3.4028235E38f) {
                    lVar3 = this.H.j;
                    if (lVar3 != null) {
                        f3 = lVar3.e;
                    } else {
                        f3 = -3.4028235E38f;
                    }
                }
                if (f2 == -3.4028235E38f && f3 == -3.4028235E38f && ((lVar2 = this.H.j) == null || lVar2.a == -9223372036854775807L)) {
                    f2 = 1.0f;
                    f3 = 1.0f;
                }
                j0(new r.g.a().k(jP2).i(j11).g(j16).j(f2).h(f3).f());
            }
            j3 = jF2;
            jF1 = t0.F1(j - j2);
            if (jF1 < 0) {
                jF1 = 0;
            }
            j4 = this.H.c;
            if (j4 != -9223372036854775807L) {
                jF1 = Math.min(jF1 + j4, jF2);
            }
            jP = jF1;
            j5 = gVar.b;
            if (j5 != -9223372036854775807L) {
                jP = t0.p(j5, jP, jF2);
            } else {
                lVar = this.H.j;
                if (lVar != null) {
                    j10 = lVar.b;
                    if (j10 != -9223372036854775807L) {
                        jP = t0.p(j10, jP, jF2);
                    }
                }
            }
            j11 = jP;
            if (j11 > j3) {
                j12 = j11;
            } else {
                j12 = j3;
            }
            jP2 = P().a;
            if (jP2 == -9223372036854775807L) {
                cVar = this.H;
                lVar5 = cVar.j;
                if (lVar5 != null) {
                    j13 = lVar5.a;
                    if (j13 != -9223372036854775807L) {
                        jP2 = j13;
                    } else {
                        jP2 = cVar.g;
                        if (jP2 == -9223372036854775807L) {
                            jP2 = this.o;
                        }
                    }
                } else {
                    jP2 = cVar.g;
                    if (jP2 == -9223372036854775807L) {
                        jP2 = this.o;
                    }
                }
            }
            if (jP2 < j11) {
                jP2 = j11;
            }
            if (jP2 > j12) {
                jP2 = t0.p(t0.F1(j - Math.min(this.p, j2 / 2)), j11, j12);
            }
            long j17 = j12;
            f2 = gVar.d;
            if (f2 == -3.4028235E38f) {
                lVar4 = this.H.j;
                if (lVar4 != null) {
                    f2 = lVar4.d;
                } else {
                    f2 = -3.4028235E38f;
                }
            }
            f3 = gVar.e;
            if (f3 == -3.4028235E38f) {
                lVar3 = this.H.j;
                if (lVar3 != null) {
                    f3 = lVar3.e;
                } else {
                    f3 = -3.4028235E38f;
                }
            }
            if (f2 == -3.4028235E38f) {
                f2 = 1.0f;
                f3 = 1.0f;
            }
            j0(new r.g.a().k(jP2).i(j11).g(j17).j(f2).h(f3).f());
        }
        jMin = Math.min(jF2, j14);
        j3 = jMin;
        jF1 = t0.F1(j - j2);
        if (jF1 < 0) {
            jF1 = 0;
        }
        j4 = this.H.c;
        if (j4 != -9223372036854775807L) {
            jF1 = Math.min(jF1 + j4, jF2);
        }
        jP = jF1;
        j5 = gVar.b;
        if (j5 != -9223372036854775807L) {
            jP = t0.p(j5, jP, jF2);
        } else {
            lVar = this.H.j;
            if (lVar != null) {
                j10 = lVar.b;
                if (j10 != -9223372036854775807L) {
                    jP = t0.p(j10, jP, jF2);
                }
            }
        }
        j11 = jP;
        if (j11 > j3) {
            j12 = j11;
        } else {
            j12 = j3;
        }
        jP2 = P().a;
        if (jP2 == -9223372036854775807L) {
            cVar = this.H;
            lVar5 = cVar.j;
            if (lVar5 != null) {
                j13 = lVar5.a;
                if (j13 != -9223372036854775807L) {
                    jP2 = j13;
                } else {
                    jP2 = cVar.g;
                    if (jP2 == -9223372036854775807L) {
                        jP2 = this.o;
                    }
                }
            } else {
                jP2 = cVar.g;
                if (jP2 == -9223372036854775807L) {
                    jP2 = this.o;
                }
            }
        }
        if (jP2 < j11) {
            jP2 = j11;
        }
        if (jP2 > j12) {
            jP2 = t0.p(t0.F1(j - Math.min(this.p, j2 / 2)), j11, j12);
        }
        long j18 = j12;
        f2 = gVar.d;
        if (f2 == -3.4028235E38f) {
            lVar4 = this.H.j;
            if (lVar4 != null) {
                f2 = lVar4.d;
            } else {
                f2 = -3.4028235E38f;
            }
        }
        f3 = gVar.e;
        if (f3 == -3.4028235E38f) {
            lVar3 = this.H.j;
            if (lVar3 != null) {
                f3 = lVar3.e;
            } else {
                f3 = -3.4028235E38f;
            }
        }
        if (f2 == -3.4028235E38f) {
            f2 = 1.0f;
            f3 = 1.0f;
        }
        j0(new r.g.a().k(jP2).i(j11).g(j18).j(f2).h(f3).f());
    }

    @Override // z6.a
    protected void D(d0 d0Var) {
        this.C = d0Var;
        this.l.j(Looper.myLooper(), B());
        this.l.f();
        if (this.h) {
            e0(false);
            return;
        }
        this.A = this.i.createDataSource();
        this.B = this.z != null ? new m((androidx.media3.exoplayer.util.b) this.z.get()) : new m("DashMediaSource");
        this.E = t0.z();
        m0();
    }

    @Override // z6.a
    protected void F() {
        this.I = false;
        this.A = null;
        m mVar = this.B;
        if (mVar != null) {
            mVar.l();
            this.B = null;
        }
        j0(a().d);
        this.J = 0L;
        this.K = 0L;
        this.F = this.G;
        this.D = null;
        Handler handler = this.E;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.E = null;
        }
        this.L = -9223372036854775807L;
        this.M = 0;
        this.N = -9223372036854775807L;
        this.u.clear();
        this.n.i();
        this.l.release();
    }

    void U(long j) {
        long j2 = this.N;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.N = j;
        }
    }

    void V() {
        this.E.removeCallbacks(this.w);
        m0();
    }

    void W(o<?> oVar, long j, long j2) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.m.onLoadTaskConcluded(oVar.a);
        this.q.l(yVar, oVar.c);
    }

    void X(o<j6.c> oVar, long j, long j2) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.m.onLoadTaskConcluded(oVar.a);
        this.q.o(yVar, oVar.c);
        j6.c cVarE = oVar.e();
        j6.c cVar = this.H;
        int iE = cVar == null ? 0 : cVar.e();
        long j3 = cVarE.d(0).b;
        int i = 0;
        while (i < iE && this.H.d(i).b < j3) {
            i++;
        }
        if (cVarE.d) {
            if (iE - i > cVarE.e()) {
                v.h("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.N;
                if (j4 == -9223372036854775807L || cVarE.h * 1000 > j4) {
                    this.M = 0;
                } else {
                    v.h("DashMediaSource", "Loaded stale dynamic manifest: " + cVarE.h + ", " + this.N);
                }
            }
            int i2 = this.M;
            this.M = i2 + 1;
            if (i2 < this.m.getMinimumLoadableRetryCount(oVar.c)) {
                i0(Q());
                return;
            } else {
                this.D = new i6.c();
                return;
            }
        }
        this.H = cVarE;
        this.I = cVarE.d & this.I;
        this.J = j - j2;
        this.K = j;
        this.O += i;
        synchronized (this.t) {
            if (oVar.b.a.equals(this.F)) {
                Uri uriB = this.H.k;
                if (uriB == null) {
                    uriB = androidx.media3.exoplayer.upstream.f.b(oVar.f());
                }
                this.F = uriB;
            }
        }
        j6.c cVar2 = this.H;
        if (!cVar2.d || this.L != -9223372036854775807L) {
            e0(true);
            return;
        }
        j6.o oVar2 = cVar2.i;
        if (oVar2 != null) {
            f0(oVar2);
        } else {
            T();
        }
    }

    m.c Y(o<j6.c> oVar, long j, long j2, IOException iOException, int i) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        long retryDelayMsFor = this.m.getRetryDelayMsFor(new k.c(yVar, new b0(oVar.c), iOException, i));
        m.c cVarH = retryDelayMsFor == -9223372036854775807L ? m.g : m.h(false, retryDelayMsFor);
        boolean zC = cVarH.c();
        this.q.s(yVar, oVar.c, iOException, !zC);
        if (!zC) {
            this.m.onLoadTaskConcluded(oVar.a);
        }
        return cVarH;
    }

    void Z(o<j6.c> oVar, long j, long j2, int i) {
        this.q.u(i == 0 ? new y(oVar.a, oVar.b, j) : new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b()), oVar.c, i);
    }

    @Override // z6.d0
    public synchronized r a() {
        return this.P;
    }

    void a0(o<Long> oVar, long j, long j2) {
        y yVar = new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b());
        this.m.onLoadTaskConcluded(oVar.a);
        this.q.o(yVar, oVar.c);
        d0(oVar.e().longValue() - j);
    }

    @Override // z6.d0
    public void b(c0 c0Var) {
        androidx.media3.exoplayer.dash.c cVar = (androidx.media3.exoplayer.dash.c) c0Var;
        cVar.M();
        this.u.remove(cVar.a);
    }

    m.c b0(o<Long> oVar, long j, long j2, IOException iOException) {
        this.q.s(new y(oVar.a, oVar.b, oVar.f(), oVar.d(), j, j2, oVar.b()), oVar.c, iOException, true);
        this.m.onLoadTaskConcluded(oVar.a);
        c0(iOException);
        return m.f;
    }

    @Override // z6.d0
    public c0 c(z6.d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        int iIntValue = ((Integer) bVar.a).intValue() - this.O;
        l0.a aVarY = y(bVar);
        androidx.media3.exoplayer.dash.c cVar = new androidx.media3.exoplayer.dash.c(this.O + iIntValue, this.H, this.n, iIntValue, this.j, this.C, null, this.l, w(bVar), this.m, aVarY, this.L, this.y, bVar2, this.k, this.x, B(), this.z);
        this.u.put(cVar.a, cVar);
        return cVar;
    }

    @Override // z6.d0
    public synchronized void d(r rVar) {
        this.P = rVar;
        this.Q = rVar.d;
    }

    @Override // z6.d0
    public void g() throws IOException {
        this.y.a();
    }

    private DashMediaSource(r rVar, j6.c cVar, c6.g.a aVar, o.a<? extends j6.c> aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, j jVar, androidx.media3.exoplayer.upstream.e eVar, u uVar, k kVar, long j, long j2, w<androidx.media3.exoplayer.util.b> wVar) {
        this.P = rVar;
        this.Q = rVar.d;
        this.F = ((r.h) p.s(rVar.b)).a;
        this.G = rVar.b.a;
        this.H = cVar;
        this.i = aVar;
        this.r = aVar2;
        this.j = interfaceC0016a;
        this.l = uVar;
        this.m = kVar;
        this.o = j;
        this.p = j2;
        this.k = jVar;
        this.z = wVar;
        this.n = new i6.b();
        boolean z = cVar != null;
        this.h = z;
        a aVar3 = null;
        this.q = y(null);
        this.t = new Object();
        this.u = new SparseArray<>();
        this.x = new c(this, aVar3);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        if (!z) {
            this.s = new e(this, aVar3);
            this.y = new f();
            this.v = new Runnable() { // from class: i6.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.m0();
                }
            };
            this.w = new Runnable() { // from class: i6.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k0();
                }
            };
            return;
        }
        p.y(true ^ cVar.d);
        this.s = null;
        this.v = null;
        this.w = null;
        this.y = new n.a();
    }
}
