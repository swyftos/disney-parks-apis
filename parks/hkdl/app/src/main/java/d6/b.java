package d6;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b implements c6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d6.a f11889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c6.k f11892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f11894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f11895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q f11898j;

    public static final class a extends d6.a.C0167a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: renamed from: d6.b$b, reason: collision with other inner class name */
    public static final class C0168b implements c6.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d6.a f11899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f11900b = 5242880;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11901c = 20480;

        @Override // c6.f.a
        public c6.f a() {
            return new b((d6.a) com.google.common.base.p.s(this.f11899a), this.f11900b, this.f11901c);
        }

        public C0168b b(d6.a aVar) {
            this.f11899a = aVar;
            return this;
        }
    }

    public b(d6.a aVar, long j6) {
        this(aVar, j6, 20480);
    }

    private void a() throws IOException {
        OutputStream outputStream = this.f11895g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            t0.m(this.f11895g);
            this.f11895g = null;
            File file = (File) t0.i(this.f11894f);
            this.f11894f = null;
            this.f11889a.j(file, this.f11896h);
        } catch (Throwable th) {
            t0.m(this.f11895g);
            this.f11895g = null;
            File file2 = (File) t0.i(this.f11894f);
            this.f11894f = null;
            file2.delete();
            throw th;
        }
    }

    private void b(c6.k kVar) throws IOException {
        long j6 = kVar.f10903h;
        this.f11894f = this.f11889a.d((String) t0.i(kVar.f10904i), kVar.f10902g + this.f11897i, j6 != -1 ? Math.min(j6 - this.f11897i, this.f11893e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f11894f);
        if (this.f11891c > 0) {
            q qVar = this.f11898j;
            if (qVar == null) {
                this.f11898j = new q(fileOutputStream, this.f11891c);
            } else {
                qVar.a(fileOutputStream);
            }
            this.f11895g = this.f11898j;
        } else {
            this.f11895g = fileOutputStream;
        }
        this.f11896h = 0L;
    }

    @Override // c6.f
    public void close() throws a {
        if (this.f11892d == null) {
            return;
        }
        try {
            a();
        } catch (IOException e7) {
            throw new a(e7);
        }
    }

    @Override // c6.f
    public void open(c6.k kVar) throws a {
        com.google.common.base.p.s(kVar.f10904i);
        if (kVar.f10903h == -1 && kVar.d(2)) {
            this.f11892d = null;
            return;
        }
        this.f11892d = kVar;
        this.f11893e = kVar.d(4) ? this.f11890b : Long.MAX_VALUE;
        this.f11897i = 0L;
        try {
            b(kVar);
        } catch (IOException e7) {
            throw new a(e7);
        }
    }

    @Override // c6.f
    public void write(byte[] bArr, int i6, int i7) throws a {
        c6.k kVar = this.f11892d;
        if (kVar == null) {
            return;
        }
        int i8 = 0;
        while (i8 < i7) {
            try {
                if (this.f11896h == this.f11893e) {
                    a();
                    b(kVar);
                }
                int iMin = (int) Math.min(i7 - i8, this.f11893e - this.f11896h);
                ((OutputStream) t0.i(this.f11895g)).write(bArr, i6 + i8, iMin);
                i8 += iMin;
                long j6 = iMin;
                this.f11896h += j6;
                this.f11897i += j6;
            } catch (IOException e7) {
                throw new a(e7);
            }
        }
    }

    public b(d6.a aVar, long j6, int i6) {
        com.google.common.base.p.z(j6 > 0 || j6 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j6 != -1 && j6 < 2097152) {
            v.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f11889a = (d6.a) com.google.common.base.p.s(aVar);
        this.f11890b = j6 == -1 ? Long.MAX_VALUE : j6;
        this.f11891c = i6;
    }
}
