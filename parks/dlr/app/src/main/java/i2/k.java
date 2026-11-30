package i2;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\tR\u001a\u0010\u0013\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u001e\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u001a\u0010#\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u001a\u0010&\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\u0017\u00102\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u0017\u00105\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u0017\u00108\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+R\u0017\u0010;\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b9\u0010)\u001a\u0004\b:\u0010+R\u0017\u0010>\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b=\u0010+R\u0017\u0010?\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b:\u0010)\u001a\u0004\b\u0007\u0010+R\u0017\u0010B\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010+R\u0017\u0010E\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bC\u0010)\u001a\u0004\bD\u0010+R\u0017\u0010F\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b<\u0010+R\u0017\u0010I\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bG\u0010)\u001a\u0004\bH\u0010+R\u0017\u0010K\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bJ\u0010)\u001a\u0004\b6\u0010+R\u0017\u0010M\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bL\u0010)\u001a\u0004\b9\u0010+R\u0017\u0010Q\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b=\u0010O\u001a\u0004\bJ\u0010PR\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b\u0007\u0010O\u001a\u0004\bG\u0010PR\u001a\u0010T\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\bS\u0010+R\u0017\u0010U\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b@\u0010+R\u0017\u0010V\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\bC\u0010+R\u0017\u0010X\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bA\u0010O\u001a\u0004\bW\u0010PR \u0010\\\u001a\b\u0012\u0004\u0012\u00020N0Y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010Z\u001a\u0004\bL\u0010[¨\u0006]"}, d2 = {"Li2/k;", "", "<init>", "()V", "Li2/g0;", "params", "", "x", "K", "(Li2/g0;D)D", "J", "M", "pq", "L", "", "b", "[F", "H", "()[F", "SrgbPrimaries", "c", "C", "Ntsc1953Primaries", "d", "getBt2020Primaries$ui_graphics_release", "Bt2020Primaries", "e", "Li2/g0;", "getSrgbTransferParameters$ui_graphics_release", "()Li2/g0;", "SrgbTransferParameters", "f", "NoneTransferParameters", "g", "getBt2020HlgTransferParameters$ui_graphics_release", "Bt2020HlgTransferParameters", "h", "getBt2020PqTransferParameters$ui_graphics_release", "Bt2020PqTransferParameters", "Li2/f0;", "i", "Li2/f0;", "G", "()Li2/f0;", "Srgb", "j", "A", "LinearSrgb", "k", "y", "ExtendedSrgb", "l", "z", "LinearExtendedSrgb", "m", "s", "Bt709", "n", "p", "Bt2020", "o", "w", "DciP3", "DisplayP3", "q", "B", "Ntsc1953", "r", "F", "SmpteC", "AdobeRgb", "t", "E", "ProPhotoRgb", "u", "Aces", "v", "Acescg", "Li2/c;", "Li2/c;", "()Li2/c;", "CieXyz", "CieLab", "I", "Unspecified", "Bt2020Hlg", "Bt2020Pq", "D", "Oklab", "", "[Li2/c;", "()[Li2/c;", "ColorSpacesArray", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final f0 Bt2020Pq;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final c Oklab;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final c[] ColorSpacesArray;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f16050a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final float[] SrgbPrimaries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final float[] Ntsc1953Primaries;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final float[] Bt2020Primaries;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TransferParameters SrgbTransferParameters;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TransferParameters NoneTransferParameters;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TransferParameters Bt2020HlgTransferParameters;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TransferParameters Bt2020PqTransferParameters;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Srgb;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 LinearSrgb;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 ExtendedSrgb;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 LinearExtendedSrgb;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Bt709;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Bt2020;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 DciP3;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 DisplayP3;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Ntsc1953;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 SmpteC;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 AdobeRgb;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 ProPhotoRgb;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Aces;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Acescg;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final c CieXyz;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final c CieLab;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Unspecified;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final f0 Bt2020Hlg;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        SrgbPrimaries = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        Ntsc1953Primaries = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        Bt2020Primaries = fArr3;
        TransferParameters transferParameters = new TransferParameters(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        SrgbTransferParameters = transferParameters;
        TransferParameters transferParameters2 = new TransferParameters(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        NoneTransferParameters = transferParameters2;
        TransferParameters transferParameters3 = new TransferParameters(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        Bt2020HlgTransferParameters = transferParameters3;
        TransferParameters transferParameters4 = new TransferParameters(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        Bt2020PqTransferParameters = transferParameters4;
        o oVar = o.f16087a;
        f0 f0Var = new f0("sRGB IEC61966-2.1", fArr, oVar.e(), transferParameters, 0);
        Srgb = f0Var;
        f0 f0Var2 = new f0("sRGB IEC61966-2.1 (Linear)", fArr, oVar.e(), 1.0d, 0.0f, 1.0f, 1);
        LinearSrgb = f0Var2;
        f0 f0Var3 = new f0("scRGB-nl IEC 61966-2-2:2003", fArr, oVar.e(), null, new n() { // from class: i2.e
            @Override // i2.n
            public final double a(double d6) {
                return k.k(d6);
            }
        }, new n() { // from class: i2.f
            @Override // i2.n
            public final double a(double d6) {
                return k.l(d6);
            }
        }, -0.799f, 2.399f, transferParameters, 2);
        ExtendedSrgb = f0Var3;
        f0 f0Var4 = new f0("scRGB IEC 61966-2-2:2003", fArr, oVar.e(), 1.0d, -0.5f, 7.499f, 3);
        LinearExtendedSrgb = f0Var4;
        f0 f0Var5 = new f0("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, oVar.e(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        Bt709 = f0Var5;
        f0 f0Var6 = new f0("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, oVar.e(), new TransferParameters(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        Bt2020 = f0Var6;
        f0 f0Var7 = new f0("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new WhitePoint(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        DciP3 = f0Var7;
        f0 f0Var8 = new f0("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, oVar.e(), transferParameters, 7);
        DisplayP3 = f0Var8;
        f0 f0Var9 = new f0("NTSC (1953)", fArr2, oVar.a(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        Ntsc1953 = f0Var9;
        f0 f0Var10 = new f0("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, oVar.e(), new TransferParameters(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        SmpteC = f0Var10;
        f0 f0Var11 = new f0("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, oVar.e(), 2.2d, 0.0f, 1.0f, 10);
        AdobeRgb = f0Var11;
        f0 f0Var12 = new f0("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, oVar.b(), new TransferParameters(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        ProPhotoRgb = f0Var12;
        f0 f0Var13 = new f0("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 12);
        Aces = f0Var13;
        f0 f0Var14 = new f0("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 13);
        Acescg = f0Var14;
        j0 j0Var = new j0("Generic XYZ", 14);
        CieXyz = j0Var;
        p pVar = new p("Generic L*a*b*", 15);
        CieLab = pVar;
        f0 f0Var15 = new f0("None", fArr, oVar.e(), transferParameters2, 16);
        Unspecified = f0Var15;
        f0 f0Var16 = new f0("Hybrid Log Gamma encoding", fArr3, oVar.e(), null, new n() { // from class: i2.g
            @Override // i2.n
            public final double a(double d6) {
                return k.g(d6);
            }
        }, new n() { // from class: i2.h
            @Override // i2.n
            public final double a(double d6) {
                return k.h(d6);
            }
        }, 0.0f, 1.0f, transferParameters3, 17);
        Bt2020Hlg = f0Var16;
        f0 f0Var17 = new f0("Perceptual Quantizer encoding", fArr3, oVar.e(), null, new n() { // from class: i2.i
            @Override // i2.n
            public final double a(double d6) {
                return k.i(d6);
            }
        }, new n() { // from class: i2.j
            @Override // i2.n
            public final double a(double d6) {
                return k.j(d6);
            }
        }, 0.0f, 1.0f, transferParameters4, 18);
        Bt2020Pq = f0Var17;
        q qVar = new q("Oklab", 19);
        Oklab = qVar;
        ColorSpacesArray = new c[]{f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6, f0Var7, f0Var8, f0Var9, f0Var10, f0Var11, f0Var12, f0Var13, f0Var14, j0Var, pVar, f0Var15, f0Var16, f0Var17, qVar};
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double g(double d6) {
        return f16050a.K(Bt2020HlgTransferParameters, d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double h(double d6) {
        return f16050a.J(Bt2020HlgTransferParameters, d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double i(double d6) {
        return f16050a.M(Bt2020PqTransferParameters, d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double j(double d6) {
        return f16050a.L(Bt2020PqTransferParameters, d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double k(double d6) {
        return d.a(d6, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double l(double d6) {
        return d.b(d6, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    @NotNull
    public final f0 A() {
        return LinearSrgb;
    }

    @NotNull
    public final f0 B() {
        return Ntsc1953;
    }

    @NotNull
    public final float[] C() {
        return Ntsc1953Primaries;
    }

    @NotNull
    public final c D() {
        return Oklab;
    }

    @NotNull
    public final f0 E() {
        return ProPhotoRgb;
    }

    @NotNull
    public final f0 F() {
        return SmpteC;
    }

    @NotNull
    public final f0 G() {
        return Srgb;
    }

    @NotNull
    public final float[] H() {
        return SrgbPrimaries;
    }

    @NotNull
    public final f0 I() {
        return Unspecified;
    }

    public final double J(@NotNull TransferParameters params, double x5) {
        double d6 = x5 < 0.0d ? -1.0d : 1.0d;
        double d7 = x5 * d6;
        double a6 = params.getA();
        double b6 = params.getB();
        double c6 = params.getC();
        double d8 = params.getD();
        double e6 = params.getE();
        double d9 = a6 * d7;
        return (params.getF() + 1.0d) * d6 * (d9 <= 1.0d ? Math.pow(d9, b6) : Math.exp((d7 - e6) * c6) + d8);
    }

    public final double K(@NotNull TransferParameters params, double x5) {
        double d6 = x5 < 0.0d ? -1.0d : 1.0d;
        double a6 = 1.0d / params.getA();
        double b6 = 1.0d / params.getB();
        double c6 = 1.0d / params.getC();
        double d7 = params.getD();
        double e6 = params.getE();
        double f6 = (x5 * d6) / (params.getF() + 1.0d);
        return d6 * (f6 <= 1.0d ? a6 * Math.pow(f6, b6) : (c6 * Math.log(f6 - d7)) + e6);
    }

    public final double L(@NotNull TransferParameters pq, double x5) {
        double d6 = x5 < 0.0d ? -1.0d : 1.0d;
        double d7 = x5 * d6;
        return d6 * Math.pow(RangesKt.coerceAtLeast(pq.getA() + (pq.getB() * Math.pow(d7, pq.getC())), 0.0d) / (pq.getD() + (pq.getE() * Math.pow(d7, pq.getC()))), pq.getF());
    }

    public final double M(@NotNull TransferParameters params, double x5) {
        double d6 = x5 < 0.0d ? -1.0d : 1.0d;
        double d7 = x5 * d6;
        double d8 = -params.getA();
        double d9 = params.getD();
        double f6 = 1.0d / params.getF();
        return d6 * Math.pow(Math.max(d8 + (d9 * Math.pow(d7, f6)), 0.0d) / (params.getB() + ((-params.getE()) * Math.pow(d7, f6))), 1.0d / params.getC());
    }

    @NotNull
    public final f0 m() {
        return Aces;
    }

    @NotNull
    public final f0 n() {
        return Acescg;
    }

    @NotNull
    public final f0 o() {
        return AdobeRgb;
    }

    @NotNull
    public final f0 p() {
        return Bt2020;
    }

    @NotNull
    public final f0 q() {
        return Bt2020Hlg;
    }

    @NotNull
    public final f0 r() {
        return Bt2020Pq;
    }

    @NotNull
    public final f0 s() {
        return Bt709;
    }

    @NotNull
    public final c t() {
        return CieLab;
    }

    @NotNull
    public final c u() {
        return CieXyz;
    }

    @NotNull
    public final c[] v() {
        return ColorSpacesArray;
    }

    @NotNull
    public final f0 w() {
        return DciP3;
    }

    @NotNull
    public final f0 x() {
        return DisplayP3;
    }

    @NotNull
    public final f0 y() {
        return ExtendedSrgb;
    }

    @NotNull
    public final f0 z() {
        return LinearExtendedSrgb;
    }
}
