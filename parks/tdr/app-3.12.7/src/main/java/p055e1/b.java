package p055e1;

import M0.C1466a;
import M0.G;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p042d1.C3273h;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.O;
import p042d1.r;
import p042d1.u;

/* JADX INFO: compiled from: AmrExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements InterfaceC3281p {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f32967r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f32970u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f32971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f32974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f32980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f32982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private O f32983m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private J f32984n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32985o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f32965p = new u() { // from class: e1.a
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f32966q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f32968s = G.q0("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f32969t = G.q0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f32967r = iArr;
        f32970u = iArr[8];
    }

    public b() {
        this(0);
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new b()};
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void f() {
        C1466a.i(this.f32983m);
        G.h(this.f32982l);
    }

    private static int g(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private J h(long j10, boolean z10) {
        return new C3273h(j10, this.f32978h, g(this.f32979i, 20000L), this.f32979i, z10);
    }

    private int l(int i10) throws ParserException {
        if (n(i10)) {
            return this.f32973c ? f32967r[i10] : f32966q[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f32973c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw ParserException.a(sb2.toString(), null);
    }

    private boolean m(int i10) {
        if (this.f32973c) {
            return false;
        }
        return i10 < 12 || i10 > 14;
    }

    private boolean n(int i10) {
        if (i10 < 0 || i10 > 15) {
            return false;
        }
        return o(i10) || m(i10);
    }

    private boolean o(int i10) {
        if (this.f32973c) {
            return i10 < 10 || i10 > 13;
        }
        return false;
    }

    @RequiresNonNull({"trackOutput"})
    private void p() {
        if (this.f32985o) {
            return;
        }
        this.f32985o = true;
        boolean z10 = this.f32973c;
        this.f32983m.f(new J0.r.b().o0(z10 ? "audio/amr-wb" : "audio/3gpp").f0(f32970u).N(1).p0(z10 ? 16000 : 8000).K());
    }

    @RequiresNonNull({"extractorOutput"})
    private void q(long j10, int i10) {
        int i11;
        if (this.f32977g) {
            return;
        }
        int i12 = this.f32972b;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.f32979i) == -1 || i11 == this.f32975e)) {
            J.b bVar = new J.b(-9223372036854775807L);
            this.f32984n = bVar;
            this.f32982l.k(bVar);
            this.f32977g = true;
            return;
        }
        if (this.f32980j >= 20 || i10 == -1) {
            J jH = h(j10, (i12 & 2) != 0);
            this.f32984n = jH;
            this.f32982l.k(jH);
            this.f32977g = true;
        }
    }

    private static boolean r(InterfaceC3282q interfaceC3282q, byte[] bArr) throws IOException {
        interfaceC3282q.f();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC3282q.o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int s(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.f();
        interfaceC3282q.o(this.f32971a, 0, 1);
        byte b10 = this.f32971a[0];
        if ((b10 & 131) <= 0) {
            return l((b10 >> 3) & 15);
        }
        throw ParserException.a("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean t(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr = f32968s;
        if (r(interfaceC3282q, bArr)) {
            this.f32973c = false;
            interfaceC3282q.m(bArr.length);
            return true;
        }
        byte[] bArr2 = f32969t;
        if (!r(interfaceC3282q, bArr2)) {
            return false;
        }
        this.f32973c = true;
        interfaceC3282q.m(bArr2.length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    private int u(InterfaceC3282q interfaceC3282q) throws IOException {
        if (this.f32976f == 0) {
            try {
                int iS = s(interfaceC3282q);
                this.f32975e = iS;
                this.f32976f = iS;
                if (this.f32979i == -1) {
                    this.f32978h = interfaceC3282q.getPosition();
                    this.f32979i = this.f32975e;
                }
                if (this.f32979i == this.f32975e) {
                    this.f32980j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iE = this.f32983m.e(interfaceC3282q, this.f32976f, true);
        if (iE == -1) {
            return -1;
        }
        int i10 = this.f32976f - iE;
        this.f32976f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f32983m.c(this.f32981k + this.f32974d, 1, this.f32975e, 0, null);
        this.f32974d += 20000;
        return 0;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f32974d = 0L;
        this.f32975e = 0;
        this.f32976f = 0;
        if (j10 != 0) {
            J j12 = this.f32984n;
            if (j12 instanceof C3273h) {
                this.f32981k = ((C3273h) j12).b(j10);
                return;
            }
        }
        this.f32981k = 0L;
    }

    @Override // p042d1.InterfaceC3281p
    public void c(r rVar) {
        this.f32982l = rVar;
        this.f32983m = rVar.s(0, 1);
        rVar.n();
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        f();
        if (interfaceC3282q.getPosition() == 0 && !t(interfaceC3282q)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        p();
        int iU = u(interfaceC3282q);
        q(interfaceC3282q.b(), iU);
        return iU;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return t(interfaceC3282q);
    }

    public b(int i10) {
        this.f32972b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f32971a = new byte[1];
        this.f32979i = -1;
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
    }
}
