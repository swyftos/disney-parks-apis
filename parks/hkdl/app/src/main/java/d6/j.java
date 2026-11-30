package d6;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f11943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d6.a f11944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c6.k f11945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f11946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f11947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f11948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11951i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f11952j;

    public interface a {
        void a(long j6, long j7, long j8);
    }

    public j(c cVar, c6.k kVar, byte[] bArr, a aVar) {
        this.f11943a = cVar;
        this.f11944b = cVar.q();
        this.f11945c = kVar;
        this.f11947e = bArr == null ? new byte[131072] : bArr;
        this.f11948f = aVar;
        this.f11946d = cVar.r().b(kVar);
        this.f11949g = kVar.f10902g;
    }

    private long c() {
        long j6 = this.f11950h;
        if (j6 == -1) {
            return -1L;
        }
        return j6 - this.f11945c.f10902g;
    }

    private void d(long j6) {
        this.f11951i += j6;
        a aVar = this.f11948f;
        if (aVar != null) {
            aVar.a(c(), this.f11951i, j6);
        }
    }

    private void e(long j6) {
        if (this.f11950h == j6) {
            return;
        }
        this.f11950h = j6;
        a aVar = this.f11948f;
        if (aVar != null) {
            aVar.a(c(), this.f11951i, 0L);
        }
    }

    private long f(long j6, long j7) throws Exception {
        long jOpen;
        boolean z6 = true;
        boolean z7 = j6 + j7 == this.f11950h || j7 == -1;
        if (j7 != -1) {
            try {
                jOpen = this.f11943a.open(this.f11945c.a().h(j6).g(j7).a());
            } catch (Exception unused) {
                c6.j.a(this.f11943a);
                z6 = false;
                jOpen = -1;
            }
        } else {
            z6 = false;
            jOpen = -1;
        }
        if (!z6) {
            g();
            try {
                jOpen = this.f11943a.open(this.f11945c.a().h(j6).g(-1L).a());
            } catch (Exception e7) {
                c6.j.a(this.f11943a);
                throw e7;
            }
        }
        if (z7 && jOpen != -1) {
            try {
                e(jOpen + j6);
            } catch (Exception e8) {
                c6.j.a(this.f11943a);
                throw e8;
            }
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 != -1) {
            g();
            c cVar = this.f11943a;
            byte[] bArr = this.f11947e;
            i6 = cVar.read(bArr, 0, bArr.length);
            if (i6 != -1) {
                d(i6);
                i7 += i6;
            }
        }
        if (z7) {
            e(j6 + ((long) i7));
        }
        this.f11943a.close();
        return i7;
    }

    private void g() throws InterruptedIOException {
        if (this.f11952j) {
            throw new InterruptedIOException();
        }
    }

    public void a() throws IOException {
        g();
        d6.a aVar = this.f11944b;
        String str = this.f11946d;
        c6.k kVar = this.f11945c;
        this.f11951i = aVar.e(str, kVar.f10902g, kVar.f10903h);
        c6.k kVar2 = this.f11945c;
        long j6 = kVar2.f10903h;
        if (j6 != -1) {
            this.f11950h = kVar2.f10902g + j6;
        } else {
            long jB = m.b(this.f11944b.a(this.f11946d));
            if (jB == -1) {
                jB = -1;
            }
            this.f11950h = jB;
        }
        a aVar2 = this.f11948f;
        if (aVar2 != null) {
            aVar2.a(c(), this.f11951i, 0L);
        }
        while (true) {
            long j7 = this.f11950h;
            if (j7 != -1 && this.f11949g >= j7) {
                return;
            }
            g();
            long j8 = this.f11950h;
            long jG = this.f11944b.g(this.f11946d, this.f11949g, j8 == -1 ? Long.MAX_VALUE : j8 - this.f11949g);
            if (jG > 0) {
                this.f11949g += jG;
            } else {
                long j9 = -jG;
                if (j9 == Long.MAX_VALUE) {
                    j9 = -1;
                }
                long j10 = this.f11949g;
                this.f11949g = j10 + f(j10, j9);
            }
        }
    }

    public void b() {
        this.f11952j = true;
    }
}
