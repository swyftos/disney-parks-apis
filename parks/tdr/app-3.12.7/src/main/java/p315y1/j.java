package p315y1;

import J0.r;
import M0.C1466a;
import M0.v;
import androidx.media3.common.ParserException;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p042d1.S;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: VorbisReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f60872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f60873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f60874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private S.c f60875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private S.a f60876r;

    /* JADX INFO: compiled from: VorbisReader.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.c f60877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S.a f60878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f60879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final S.b[] f60880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f60881e;

        public a(S.c cVar, S.a aVar, byte[] bArr, S.b[] bVarArr, int i10) {
            this.f60877a = cVar;
            this.f60878b = aVar;
            this.f60879c = bArr;
            this.f60880d = bVarArr;
            this.f60881e = i10;
        }
    }

    j() {
    }

    static void n(v vVar, long j10) {
        if (vVar.b() < vVar.g() + 4) {
            vVar.R(Arrays.copyOf(vVar.e(), vVar.g() + 4));
        } else {
            vVar.T(vVar.g() + 4);
        }
        byte[] bArrE = vVar.e();
        bArrE[vVar.g() - 4] = (byte) (j10 & 255);
        bArrE[vVar.g() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrE[vVar.g() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrE[vVar.g() - 1] = (byte) ((j10 >>> 24) & 255);
    }

    private static int o(byte b10, a aVar) {
        return !aVar.f60880d[p(b10, aVar.f60881e, 1)].f32536a ? aVar.f60877a.f32546g : aVar.f60877a.f32547h;
    }

    static int p(byte b10, int i10, int i11) {
        return (b10 >> i11) & (255 >>> (8 - i10));
    }

    public static boolean r(v vVar) {
        try {
            return S.o(1, vVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p315y1.i
    protected void e(long j10) {
        super.e(j10);
        this.f60874p = j10 != 0;
        S.c cVar = this.f60875q;
        this.f60873o = cVar != null ? cVar.f32546g : 0;
    }

    @Override // p315y1.i
    protected long f(v vVar) {
        if ((vVar.e()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(vVar.e()[0], (a) C1466a.i(this.f60872n));
        long j10 = this.f60874p ? (this.f60873o + iO) / 4 : 0;
        n(vVar, j10);
        this.f60874p = true;
        this.f60873o = iO;
        return j10;
    }

    @Override // p315y1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j10, i.b bVar) throws IOException {
        if (this.f60872n != null) {
            C1466a.e(bVar.f60870a);
            return false;
        }
        a aVarQ = q(vVar);
        this.f60872n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        S.c cVar = aVarQ.f60877a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f32549j);
        arrayList.add(aVarQ.f60879c);
        bVar.f60870a = new r.b().o0("audio/vorbis").M(cVar.f32544e).j0(cVar.f32543d).N(cVar.f32541b).p0(cVar.f32542c).b0(arrayList).h0(S.d(AbstractC5173t.w(aVarQ.f60878b.f32534b))).K();
        return true;
    }

    @Override // p315y1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f60872n = null;
            this.f60875q = null;
            this.f60876r = null;
        }
        this.f60873o = 0;
        this.f60874p = false;
    }

    a q(v vVar) throws IOException {
        S.c cVar = this.f60875q;
        if (cVar == null) {
            this.f60875q = S.l(vVar);
            return null;
        }
        S.a aVar = this.f60876r;
        if (aVar == null) {
            this.f60876r = S.j(vVar);
            return null;
        }
        byte[] bArr = new byte[vVar.g()];
        System.arraycopy(vVar.e(), 0, bArr, 0, vVar.g());
        S.b[] bVarArrM = S.m(vVar, cVar.f32541b);
        return new a(cVar, aVar, bArr, bVarArrM, S.b(bVarArrM.length - 1));
    }
}
