package p315y1;

import M0.C1466a;
import M0.G;
import M0.v;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.w;
import p042d1.x;
import p042d1.y;

/* JADX INFO: compiled from: FlacReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f60828n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f60829o;

    /* JADX INFO: compiled from: FlacReader.java */
    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f60830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y.a f60831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f60832c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f60833d = -1;

        public a(y yVar, y.a aVar) {
            this.f60830a = yVar;
            this.f60831b = aVar;
        }

        @Override // p315y1.g
        public long a(InterfaceC3282q interfaceC3282q) {
            long j10 = this.f60833d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f60833d = -1L;
            return j11;
        }

        @Override // p315y1.g
        public J b() {
            C1466a.g(this.f60832c != -1);
            return new x(this.f60830a, this.f60832c);
        }

        @Override // p315y1.g
        public void c(long j10) {
            long[] jArr = this.f60831b.f32688a;
            this.f60833d = jArr[G.g(jArr, j10, true, true)];
        }

        public void d(long j10) {
            this.f60832c = j10;
        }
    }

    b() {
    }

    private int n(v vVar) {
        int i10 = (vVar.e()[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            vVar.V(4);
            vVar.O();
        }
        int iJ = p042d1.v.j(vVar, i10);
        vVar.U(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(v vVar) {
        return vVar.a() >= 5 && vVar.H() == 127 && vVar.J() == 1179402563;
    }

    @Override // p315y1.i
    protected long f(v vVar) {
        if (o(vVar.e())) {
            return n(vVar);
        }
        return -1L;
    }

    @Override // p315y1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j10, i.b bVar) {
        byte[] bArrE = vVar.e();
        y yVar = this.f60828n;
        if (yVar == null) {
            y yVar2 = new y(bArrE, 17);
            this.f60828n = yVar2;
            bVar.f60870a = yVar2.g(Arrays.copyOfRange(bArrE, 9, vVar.g()), null);
            return true;
        }
        if ((bArrE[0] & 127) == 3) {
            y.a aVarF = w.f(vVar);
            y yVarB = yVar.b(aVarF);
            this.f60828n = yVarB;
            this.f60829o = new a(yVarB, aVarF);
            return true;
        }
        if (!o(bArrE)) {
            return true;
        }
        a aVar = this.f60829o;
        if (aVar != null) {
            aVar.d(j10);
            bVar.f60871b = this.f60829o;
        }
        C1466a.e(bVar.f60870a);
        return false;
    }

    @Override // p315y1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f60828n = null;
            this.f60829o = null;
        }
    }
}
