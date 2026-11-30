package d6;

import android.net.Uri;
import androidx.core.app.NotificationManagerCompat;
import c6.c0;
import c6.d0;
import c6.y;
import c6.z;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x5.a0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c implements c6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d6.a f11902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c6.g f11903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.g f11904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c6.g f11905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f11906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f11909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f11910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c6.k f11911j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c6.k f11912k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c6.g f11913l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11914m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f11915n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f11916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i f11917p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11918q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11919r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11920s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f11921t;

    public interface b {
    }

    /* JADX INFO: renamed from: d6.c$c, reason: collision with other inner class name */
    public static final class C0169c implements c6.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d6.a f11922a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c6.f.a f11924c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11926e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c6.g.a f11927f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a0 f11928g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f11929h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f11930i;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c6.g.a f11923b = new c6.q.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h f11925d = h.f11936a;

        private c d(c6.g gVar, int i6, int i7) {
            c6.f fVarA;
            d6.a aVar = (d6.a) com.google.common.base.p.s(this.f11922a);
            if (this.f11926e || gVar == null) {
                fVarA = null;
            } else {
                c6.f.a aVar2 = this.f11924c;
                fVarA = aVar2 != null ? aVar2.a() : new d6.b.C0168b().b(aVar).a();
            }
            return new c(aVar, gVar, this.f11923b.createDataSource(), fVarA, this.f11925d, i6, this.f11928g, i7, null);
        }

        @Override // c6.g.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createDataSource() {
            c6.g.a aVar = this.f11927f;
            return d(aVar != null ? aVar.createDataSource() : null, this.f11930i, this.f11929h);
        }

        public c b() {
            c6.g.a aVar = this.f11927f;
            return d(aVar != null ? aVar.createDataSource() : null, this.f11930i | 1, -4000);
        }

        public c c() {
            return d(null, this.f11930i | 1, -4000);
        }

        public d6.a e() {
            return this.f11922a;
        }

        public h f() {
            return this.f11925d;
        }

        public a0 g() {
            return this.f11928g;
        }

        public C0169c h(d6.a aVar) {
            this.f11922a = aVar;
            return this;
        }

        public C0169c i(c6.g.a aVar) {
            this.f11927f = aVar;
            return this;
        }
    }

    private void A(c6.k kVar, boolean z6) throws IOException {
        i iVarB;
        long jMin;
        c6.k kVarA;
        c6.g gVar;
        String str = (String) t0.i(kVar.f10904i);
        if (this.f11919r) {
            iVarB = null;
        } else if (this.f11907f) {
            try {
                iVarB = this.f11902a.b(str, this.f11915n, this.f11916o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            iVarB = this.f11902a.f(str, this.f11915n, this.f11916o);
        }
        if (iVarB == null) {
            gVar = this.f11905d;
            kVarA = kVar.a().h(this.f11915n).g(this.f11916o).a();
        } else if (iVarB.f11940d) {
            Uri uriFromFile = Uri.fromFile((File) t0.i(iVarB.f11941e));
            long j6 = iVarB.f11938b;
            long j7 = this.f11915n - j6;
            long jMin2 = iVarB.f11939c - j7;
            long j8 = this.f11916o;
            if (j8 != -1) {
                jMin2 = Math.min(jMin2, j8);
            }
            kVarA = kVar.a().i(uriFromFile).k(j6).h(j7).g(jMin2).a();
            gVar = this.f11903b;
        } else {
            if (iVarB.d()) {
                jMin = this.f11916o;
            } else {
                jMin = iVarB.f11939c;
                long j9 = this.f11916o;
                if (j9 != -1) {
                    jMin = Math.min(jMin, j9);
                }
            }
            kVarA = kVar.a().h(this.f11915n).g(jMin).a();
            gVar = this.f11904c;
            if (gVar == null) {
                gVar = this.f11905d;
                this.f11902a.h(iVarB);
                iVarB = null;
            }
        }
        this.f11921t = (this.f11919r || gVar != this.f11905d) ? Long.MAX_VALUE : this.f11915n + 102400;
        if (z6) {
            com.google.common.base.p.y(u());
            if (gVar == this.f11905d) {
                return;
            }
            try {
                k();
            } catch (Throwable th) {
                if (((i) t0.i(iVarB)).c()) {
                    this.f11902a.h(iVarB);
                }
                throw th;
            }
        }
        if (iVarB != null && iVarB.c()) {
            this.f11917p = iVarB;
        }
        this.f11913l = gVar;
        this.f11912k = kVarA;
        this.f11914m = 0L;
        long jOpen = gVar.open(kVarA);
        n nVar = new n();
        if (kVarA.f10903h == -1 && jOpen != -1) {
            this.f11916o = jOpen;
            n.g(nVar, this.f11915n + jOpen);
        }
        if (w()) {
            Uri uri = gVar.getUri();
            this.f11910i = uri;
            n.h(nVar, kVar.f10896a.equals(uri) ? null : this.f11910i);
        }
        if (x()) {
            this.f11902a.i(str, nVar);
        }
    }

    private void B(String str) throws IOException {
        this.f11916o = 0L;
        if (x()) {
            n nVar = new n();
            n.g(nVar, this.f11915n);
            this.f11902a.i(str, nVar);
        }
    }

    private int C(c6.k kVar) {
        if (this.f11908g && this.f11918q) {
            return 0;
        }
        return (this.f11909h && kVar.f10903h == -1) ? 1 : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k() throws IOException {
        c6.g gVar = this.f11913l;
        if (gVar == null) {
            return;
        }
        try {
            gVar.close();
        } finally {
            this.f11912k = null;
            this.f11913l = null;
            i iVar = this.f11917p;
            if (iVar != null) {
                this.f11902a.h(iVar);
                this.f11917p = null;
            }
        }
    }

    private static Uri s(d6.a aVar, String str, Uri uri) {
        Uri uriC = m.c(aVar.a(str));
        return uriC != null ? uriC : uri;
    }

    private void t(Throwable th) {
        if (v() || (th instanceof d6.a.C0167a)) {
            this.f11918q = true;
        }
    }

    private boolean u() {
        return this.f11913l == this.f11905d;
    }

    private boolean v() {
        return this.f11913l == this.f11903b;
    }

    private boolean w() {
        return !v();
    }

    private boolean x() {
        return this.f11913l == this.f11904c;
    }

    private void y() {
    }

    private void z(int i6) {
    }

    @Override // c6.g
    public void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        this.f11903b.addTransferListener(d0Var);
        this.f11905d.addTransferListener(d0Var);
    }

    @Override // c6.g
    public void close() throws IOException {
        this.f11911j = null;
        this.f11910i = null;
        this.f11915n = 0L;
        y();
        try {
            k();
        } catch (Throwable th) {
            t(th);
            throw th;
        }
    }

    @Override // c6.g
    public Map<String, List<String>> getResponseHeaders() {
        return w() ? this.f11905d.getResponseHeaders() : Collections.EMPTY_MAP;
    }

    @Override // c6.g
    public Uri getUri() {
        return this.f11910i;
    }

    @Override // c6.g
    public long open(c6.k kVar) throws IOException {
        try {
            String strB = this.f11906e.b(kVar);
            c6.k kVarA = kVar.a().f(strB).a();
            this.f11911j = kVarA;
            this.f11910i = s(this.f11902a, strB, kVarA.f10896a);
            this.f11915n = kVar.f10902g;
            int iC = C(kVar);
            boolean z6 = iC != -1;
            this.f11919r = z6;
            if (z6) {
                z(iC);
            }
            if (this.f11919r) {
                this.f11916o = -1L;
            } else {
                long jB = m.b(this.f11902a.a(strB));
                this.f11916o = jB;
                if (jB != -1) {
                    long j6 = jB - kVar.f10902g;
                    this.f11916o = j6;
                    if (j6 < 0) {
                        throw new c6.h(2008);
                    }
                }
            }
            long jMin = kVar.f10903h;
            if (jMin != -1) {
                long j7 = this.f11916o;
                if (j7 != -1) {
                    jMin = Math.min(j7, jMin);
                }
                this.f11916o = jMin;
            }
            long j8 = this.f11916o;
            if (j8 > 0 || j8 == -1) {
                A(kVarA, false);
            }
            long j9 = kVar.f10903h;
            return j9 != -1 ? j9 : this.f11916o;
        } catch (Throwable th) {
            t(th);
            throw th;
        }
    }

    public d6.a q() {
        return this.f11902a;
    }

    public h r() {
        return this.f11906e;
    }

    @Override // x5.h
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        if (i7 == 0) {
            return 0;
        }
        if (this.f11916o == 0) {
            return -1;
        }
        c6.k kVar = (c6.k) com.google.common.base.p.s(this.f11911j);
        c6.k kVar2 = (c6.k) com.google.common.base.p.s(this.f11912k);
        try {
            if (this.f11915n >= this.f11921t) {
                A(kVar, true);
            }
            int i8 = ((c6.g) com.google.common.base.p.s(this.f11913l)).read(bArr, i6, i7);
            if (i8 == -1) {
                if (w()) {
                    long j6 = kVar2.f10903h;
                    if (j6 == -1 || this.f11914m < j6) {
                        B((String) t0.i(kVar.f10904i));
                        return i8;
                    }
                }
                long j7 = this.f11916o;
                if (j7 <= 0) {
                    if (j7 == -1) {
                    }
                }
                k();
                A(kVar, false);
                return read(bArr, i6, i7);
            }
            if (v()) {
                this.f11920s += (long) i8;
            }
            long j8 = i8;
            this.f11915n += j8;
            this.f11914m += j8;
            long j9 = this.f11916o;
            if (j9 != -1) {
                this.f11916o = j9 - j8;
                return i8;
            }
            return i8;
        } catch (Throwable th) {
            t(th);
            throw th;
        }
    }

    public c(d6.a aVar, c6.g gVar, c6.g gVar2, c6.f fVar, int i6, b bVar) {
        this(aVar, gVar, gVar2, fVar, i6, bVar, null);
    }

    public c(d6.a aVar, c6.g gVar, c6.g gVar2, c6.f fVar, int i6, b bVar, h hVar) {
        this(aVar, gVar, gVar2, fVar, hVar, i6, null, NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, bVar);
    }

    private c(d6.a aVar, c6.g gVar, c6.g gVar2, c6.f fVar, h hVar, int i6, a0 a0Var, int i7, b bVar) {
        this.f11902a = aVar;
        this.f11903b = gVar2;
        this.f11906e = hVar == null ? h.f11936a : hVar;
        this.f11907f = (i6 & 1) != 0;
        this.f11908g = (i6 & 2) != 0;
        this.f11909h = (i6 & 4) != 0;
        if (gVar != null) {
            gVar = a0Var != null ? new z(gVar, a0Var, i7) : gVar;
            this.f11905d = gVar;
            this.f11904c = fVar != null ? new c0(gVar, fVar) : null;
        } else {
            this.f11905d = y.f10976a;
            this.f11904c = null;
        }
    }
}
