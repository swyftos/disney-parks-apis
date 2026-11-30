package k1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001\u000eBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b$\u0010\u0019¨\u0006&"}, d2 = {"Lk1/a;", "", "", "hue", "chroma", "j", "m", "s", "jstar", "astar", "bstar", "<init>", "(FFFFFFFF)V", "other", "a", "(Lk1/a;)F", "", "f", "()I", "Lk1/c;", "frame", "e", "(Lk1/c;)I", "F", "c", "()F", "b", "d", "getM", "getS", "getJstar", "setJstar", "(F)V", "g", "getAstar", "h", "getBstar", "i", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f17445j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float hue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float chroma;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float j;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float m;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float s;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float jstar;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float astar;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float bstar;

    /* JADX INFO: renamed from: k1.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ%\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001d¨\u0006!"}, d2 = {"Lk1/a$a;", "", "<init>", "()V", "", "argb", "Lk1/c;", "frame", "Lk1/a;", "c", "(ILk1/c;)Lk1/a;", "", "j", "h", "d", "(FFF)Lk1/a;", "e", "(FFFLk1/c;)Lk1/a;", "hue", "chroma", "lstar", "g", "(FFFLk1/c;)I", "a", "f", "(FFF)I", "b", "(I)Lk1/a;", "DL_MAX", "F", "DE_MAX", "CHROMA_SEARCH_ENDPOINT", "LIGHTNESS_SEARCH_ENDPOINT", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final a a(float hue, float chroma, float lstar) {
            float f6 = 100.0f;
            float f7 = 1000.0f;
            float f8 = 0.0f;
            a aVar = null;
            float f9 = 1000.0f;
            while (Math.abs(f8 - f6) > 0.009999999776482582d) {
                float f10 = ((f6 - f8) / 2) + f8;
                int iF = d(f10, chroma, hue).f();
                float fL = b.f17454a.l(iF);
                float fAbs = (float) Math.abs(lstar - fL);
                if (fAbs < 0.2f) {
                    a aVarB = b(iF);
                    float fA = aVarB.a(d(aVarB.getJ(), aVarB.getChroma(), hue));
                    if (fA <= 1.0f) {
                        aVar = aVarB;
                        f7 = fAbs;
                        f9 = fA;
                    }
                }
                if (f7 == 0.0f && f9 == 0.0f) {
                    return aVar;
                }
                if (fL < lstar) {
                    f8 = f10;
                } else {
                    f6 = f10;
                }
            }
            return aVar;
        }

        private final a c(int argb, c frame) {
            b bVar = b.f17454a;
            float[] fArrO = bVar.o(argb);
            float[][] fArrI = bVar.i();
            float f6 = fArrO[0];
            float[] fArr = fArrI[0];
            float f7 = fArr[0] * f6;
            float f8 = fArrO[1];
            float f9 = f7 + (fArr[1] * f8);
            float f10 = fArrO[2];
            float f11 = f9 + (fArr[2] * f10);
            float[] fArr2 = fArrI[1];
            float f12 = (fArr2[0] * f6) + (fArr2[1] * f8) + (fArr2[2] * f10);
            float[] fArr3 = fArrI[2];
            float f13 = (f6 * fArr3[0]) + (f8 * fArr3[1]) + (f10 * fArr3[2]);
            float f14 = frame.getRgbD()[0] * f11;
            float f15 = frame.getRgbD()[1] * f12;
            float f16 = frame.getRgbD()[2] * f13;
            double d6 = 0.42f;
            float fPow = (float) Math.pow((frame.getFl() * Math.abs(f14)) / 100.0f, d6);
            float fPow2 = (float) Math.pow((frame.getFl() * Math.abs(f15)) / 100.0f, d6);
            float fPow3 = (float) Math.pow((frame.getFl() * Math.abs(f16)) / 100.0f, d6);
            float fSignum = ((Math.signum(f14) * 400.0f) * fPow) / (fPow + 27.13f);
            float fSignum2 = ((Math.signum(f15) * 400.0f) * fPow2) / (fPow2 + 27.13f);
            float fSignum3 = ((Math.signum(f16) * 400.0f) * fPow3) / (fPow3 + 27.13f);
            float f17 = (((fSignum * 11.0f) + ((-12.0f) * fSignum2)) + fSignum3) / 11.0f;
            float f18 = ((fSignum + fSignum2) - (fSignum3 * 2.0f)) / 9.0f;
            float f19 = fSignum2 * 20.0f;
            float f20 = (((fSignum * 20.0f) + f19) + (21.0f * fSignum3)) / 20.0f;
            float f21 = (((fSignum * 40.0f) + f19) + fSignum3) / 20.0f;
            float fAtan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
            if (fAtan2 < 0.0f) {
                fAtan2 += 360.0f;
            } else if (fAtan2 >= 360.0f) {
                fAtan2 -= 360.0f;
            }
            float f22 = fAtan2;
            float f23 = (f22 * 3.1415927f) / 180.0f;
            float fPow4 = ((float) Math.pow((f21 * frame.getNbb()) / frame.getAw(), frame.getC() * frame.getZ())) * 100.0f;
            float fPow5 = ((float) Math.pow(((((((((float) Math.cos((((((double) f22) < 20.14d ? 360 + f22 : f22) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f) * frame.getNc()) * frame.getNcb()) * ((float) Math.sqrt((f17 * f17) + (f18 * f18)))) / (f20 + 0.305f), 0.9f)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.29f, frame.getN())), 0.73f));
            float fSqrt = fPow5 * ((float) Math.sqrt(fPow4 / 100.0f));
            float flRoot = fSqrt * frame.getFlRoot();
            float fSqrt2 = ((float) Math.sqrt((fPow5 * frame.getC()) / (frame.getAw() + 4.0f))) * 50.0f;
            float f24 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
            float fLog = ((float) Math.log((0.0228f * flRoot) + 1.0f)) * 43.85965f;
            double d7 = f23;
            return new a(f22, fSqrt, fPow4, flRoot, fSqrt2, f24, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
        }

        private final a d(float j6, float c6, float h6) {
            return e(j6, c6, h6, c.INSTANCE.a());
        }

        private final a e(float j6, float c6, float h6, c frame) {
            float flRoot = c6 * frame.getFlRoot();
            float fSqrt = ((float) Math.sqrt(((c6 / ((float) Math.sqrt(((double) j6) / 100.0d))) * frame.getC()) / (frame.getAw() + 4.0f))) * 50.0f;
            float f6 = (1.7f * j6) / ((0.007f * j6) + 1.0f);
            float fLog = ((float) Math.log((((double) flRoot) * 0.0228d) + 1.0d)) * 43.85965f;
            double d6 = (3.1415927f * h6) / 180.0f;
            return new a(h6, c6, j6, flRoot, fSqrt, f6, fLog * ((float) Math.cos(d6)), fLog * ((float) Math.sin(d6)));
        }

        private final int g(float hue, float chroma, float lstar, c frame) {
            if (Intrinsics.areEqual(frame, c.INSTANCE.a())) {
                return e.f17474a.q(hue, chroma, lstar);
            }
            if (chroma < 1.0d || Math.round(lstar) <= 0.0d || Math.round(lstar) >= 100.0d) {
                return b.f17454a.j(lstar);
            }
            float fMin = hue < 0.0f ? 0.0f : Math.min(360.0f, hue);
            a aVar = null;
            boolean z5 = true;
            float f6 = 0.0f;
            float f7 = chroma;
            while (Math.abs(f6 - chroma) >= 0.4000000059604645d) {
                a aVarA = a(fMin, f7, lstar);
                if (!z5) {
                    if (aVarA == null) {
                        chroma = f7;
                    } else {
                        f6 = f7;
                        aVar = aVarA;
                    }
                    f7 = ((chroma - f6) / 2.0f) + f6;
                } else {
                    if (aVarA != null) {
                        return aVarA.e(frame);
                    }
                    f7 = ((chroma - f6) / 2.0f) + f6;
                    z5 = false;
                }
            }
            return aVar == null ? b.f17454a.j(lstar) : aVar.e(frame);
        }

        @NotNull
        public final a b(int argb) {
            return c(argb, c.INSTANCE.a());
        }

        public final int f(float hue, float chroma, float lstar) {
            return g(hue, chroma, lstar, c.INSTANCE.a());
        }

        private Companion() {
        }
    }

    public a(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        this.hue = f6;
        this.chroma = f7;
        this.j = f8;
        this.m = f9;
        this.s = f10;
        this.jstar = f11;
        this.astar = f12;
        this.bstar = f13;
    }

    public final float a(@NotNull a other) {
        float f6 = this.jstar - other.jstar;
        float f7 = this.astar - other.astar;
        float f8 = this.bstar - other.bstar;
        return (float) (Math.pow(Math.sqrt((f6 * f6) + (f7 * f7) + (f8 * f8)), 0.63d) * 1.41d);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getChroma() {
        return this.chroma;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getHue() {
        return this.hue;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getJ() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0010  */
    public final int e(@NotNull c frame) {
        float fSqrt;
        float f6 = this.chroma;
        if (f6 == 0.0f) {
            fSqrt = 0.0f;
        } else {
            float f7 = this.j;
            if (f7 == 0.0f) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f6 / ((float) Math.sqrt(f7 / 100.0f));
            }
        }
        float fPow = fSqrt / ((float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.29f, frame.getN()), 0.73f)), 1.1111112f));
        float f8 = (this.hue * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(2.0f + f8)) + 3.8f) * 0.25f;
        float aw = frame.getAw() * ((float) Math.pow(this.j / 100.0f, (1.0f / frame.getC()) / frame.getZ()));
        float nc = fCos * 3846.1538f * frame.getNc() * frame.getNcb();
        float nbb = aw / frame.getNbb();
        double d6 = f8;
        float fSin = (float) Math.sin(d6);
        float fCos2 = (float) Math.cos(d6);
        float f9 = (((0.305f + nbb) * 23.0f) * fPow) / (((nc * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f10 = fCos2 * f9;
        float f11 = f9 * fSin;
        float f12 = nbb * 460.0f;
        float f13 = (((451.0f * f10) + f12) + (288.0f * f11)) / 1403.0f;
        float f14 = ((f12 - (891.0f * f10)) - (261.0f * f11)) / 1403.0f;
        float f15 = ((f12 - (f10 * 220.0f)) - (f11 * 6300.0f)) / 1403.0f;
        double d7 = 2.3809524f;
        float fSignum = Math.signum(f13) * (100.0f / frame.getFl()) * ((float) Math.pow(Math.max(0.0f, (Math.abs(f13) * 27.13f) / (400.0f - Math.abs(f13))), d7));
        float fSignum2 = Math.signum(f14) * (100.0f / frame.getFl()) * ((float) Math.pow(Math.max(0.0f, (Math.abs(f14) * 27.13f) / (400.0f - Math.abs(f14))), d7));
        float fSignum3 = Math.signum(f15) * (100.0f / frame.getFl()) * ((float) Math.pow(Math.max(0.0f, (Math.abs(f15) * 27.13f) / (400.0f - Math.abs(f15))), d7));
        float f16 = fSignum / frame.getRgbD()[0];
        float f17 = fSignum2 / frame.getRgbD()[1];
        float f18 = fSignum3 / frame.getRgbD()[2];
        float[][] fArrG = b.f17454a.g();
        float[] fArr = fArrG[0];
        float f19 = (fArr[0] * f16) + (fArr[1] * f17) + (fArr[2] * f18);
        float[] fArr2 = fArrG[1];
        float f20 = (fArr2[0] * f16) + (fArr2[1] * f17) + (fArr2[2] * f18);
        float[] fArr3 = fArrG[2];
        return m4.d.b(f19, f20, (f16 * fArr3[0]) + (f17 * fArr3[1]) + (f18 * fArr3[2]));
    }

    public final int f() {
        return e(c.INSTANCE.a());
    }
}
