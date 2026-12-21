package p315y1;

import J0.r;
import J0.x;
import M0.C1466a;
import M0.v;
import androidx.media3.common.ParserException;
import com.densowave.qrdecodelib.BuildConfig;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p042d1.H;
import p042d1.S;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class h extends i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f60854o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f60855p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f60856n;

    h() {
    }

    private static boolean n(v vVar, byte[] bArr) {
        if (vVar.a() < bArr.length) {
            return false;
        }
        int iF = vVar.f();
        byte[] bArr2 = new byte[bArr.length];
        vVar.l(bArr2, 0, bArr.length);
        vVar.U(iF);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(v vVar) {
        return n(vVar, f60854o);
    }

    @Override // p315y1.i
    protected long f(v vVar) {
        return c(H.e(vVar.e()));
    }

    @Override // p315y1.i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = BuildConfig.DEBUG)
    protected boolean h(v vVar, long j10, i.b bVar) throws ParserException {
        if (n(vVar, f60854o)) {
            byte[] bArrCopyOf = Arrays.copyOf(vVar.e(), vVar.g());
            int iC = H.c(bArrCopyOf);
            List<byte[]> listA = H.a(bArrCopyOf);
            if (bVar.f60870a != null) {
                return true;
            }
            bVar.f60870a = new r.b().o0("audio/opus").N(iC).p0(48000).b0(listA).K();
            return true;
        }
        byte[] bArr = f60855p;
        if (!n(vVar, bArr)) {
            C1466a.i(bVar.f60870a);
            return false;
        }
        C1466a.i(bVar.f60870a);
        if (this.f60856n) {
            return true;
        }
        this.f60856n = true;
        vVar.V(bArr.length);
        x xVarD = S.d(AbstractC5173t.w(S.k(vVar, false, false).f32534b));
        if (xVarD == null) {
            return true;
        }
        bVar.f60870a = bVar.f60870a.a().h0(xVarD.b(bVar.f60870a.f3460k)).K();
        return true;
    }

    @Override // p315y1.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f60856n = false;
        }
    }
}
