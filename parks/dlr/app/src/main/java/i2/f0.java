package i2;

import androidx.compose.ui.graphics.k0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 a2\u00020\u0001:\u0001.B]\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0016BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0019B!\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0000\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0010¢\u0006\u0004\b)\u0010*J7\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0010¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\"J\u001a\u00106\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010=R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010D\u001a\u0004\bG\u0010FR\u001a\u0010J\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010FR\u001a\u0010M\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010K\u001a\u0004\b=\u0010LR#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170N8\u0006¢\u0006\f\n\u0004\b)\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010S\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010K\u001a\u0004\bR\u0010LR\u001a\u0010V\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010K\u001a\u0004\bU\u0010LR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170N8\u0006¢\u0006\f\n\u0004\bW\u0010O\u001a\u0004\b-\u0010QR\u001a\u0010Z\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010K\u001a\u0004\bY\u0010LR\u001a\u0010]\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010`\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b_\u0010\\\u001a\u0004\bC\u0010^¨\u0006b"}, d2 = {"Li2/f0;", "Li2/c;", "", "name", "", "primaries", "Li2/i0;", "whitePoint", "transform", "Li2/n;", "oetf", "eotf", "", "min", "max", "Li2/g0;", "transferParameters", "", "id", "<init>", "(Ljava/lang/String;[FLi2/i0;[FLi2/n;Li2/n;FFLi2/g0;I)V", "function", "(Ljava/lang/String;[FLi2/i0;Li2/g0;I)V", "", "gamma", "(Ljava/lang/String;[FLi2/i0;DFFI)V", "colorSpace", "(Li2/f0;[FLi2/i0;)V", "component", "f", "(I)F", "e", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "Landroidx/compose/ui/graphics/i0;", "n", "(FFFFLi2/c;)J", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Li2/i0;", "J", "()Li2/i0;", "F", "g", "h", "Li2/g0;", "H", "()Li2/g0;", "i", "[F", "G", "()[F", "I", "k", "C", "inverseTransform", "Li2/n;", "()Li2/n;", "oetfOrig", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "D", "()Lkotlin/jvm/functions/Function1;", "E", "oetfFunc", "o", "B", "eotfOrig", "p", "q", "A", "eotfFunc", "r", "Z", "isWideGamut", "()Z", "s", "isSrgb", "t", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRgb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n+ 2 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1259:1\n638#2:1260\n653#2:1261\n668#2:1265\n638#2:1266\n653#2:1267\n668#2:1268\n53#3,3:1262\n*S KotlinDebug\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n*L\n788#1:1260\n789#1:1261\n799#1:1265\n811#1:1266\n812#1:1267\n813#1:1268\n791#1:1262,3\n*E\n"})
public final class f0 extends i2.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private static final n f16023u = new n() { // from class: i2.u
        @Override // i2.n
        public final double a(double d6) {
            return f0.t(d6);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final WhitePoint whitePoint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float min;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final float max;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final TransferParameters transferParameters;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final float[] primaries;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final float[] transform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final float[] inverseTransform;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n oetfOrig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Double, Double> oetf;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n oetfFunc;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n eotfOrig;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Double, Double> eotf;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n eotfFunc;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final boolean isWideGamut;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isSrgb;

    /* JADX INFO: renamed from: i2.f0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010(R\u0014\u0010*\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Li2/f0$a;", "", "<init>", "()V", "", "primaries", "Li2/i0;", "whitePoint", "Li2/n;", "OETF", "EOTF", "", "min", "max", "", "id", "", "C", "([FLi2/i0;Li2/n;Li2/n;FFI)Z", "", "point", "a", "b", "p", "(DLi2/n;Li2/n;)Z", "D", "([FFF)Z", "o", "([F)F", "p1", "p2", "r", "([F[F)Z", "E", "([F)[F", "q", "([FLi2/i0;)[F", "Li2/g0;", "function", "x", "(Li2/g0;)Li2/n;", "s", "DoubleIdentity", "Li2/n;", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRgb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb$Companion\n*L\n1#1,1259:1\n977#1:1260\n977#1:1261\n977#1:1262\n977#1:1263\n977#1:1264\n977#1:1265\n*S KotlinDebug\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb$Companion\n*L\n1050#1:1260\n1051#1:1261\n1057#1:1262\n1058#1:1263\n1063#1:1264\n1064#1:1265\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double A(TransferParameters transferParameters, double d6) {
            return d.o(d6, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double B(TransferParameters transferParameters, double d6) {
            return d.p(d6, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean C(float[] primaries, WhitePoint whitePoint, n OETF, n EOTF, float min, float max, int id) {
            if (id == 0) {
                return true;
            }
            k kVar = k.f16050a;
            if (!d.g(primaries, kVar.H()) || !d.f(whitePoint, o.f16087a.e()) || min != 0.0f || max != 1.0f) {
                return false;
            }
            f0 f0VarG = kVar.G();
            for (double d6 = 0.0d; d6 <= 1.0d; d6 += 0.00392156862745098d) {
                if (!p(d6, OETF, f0VarG.getOetfOrig()) || !p(d6, EOTF, f0VarG.getEotfOrig())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean D(float[] primaries, float min, float max) {
            float fO = o(primaries);
            k kVar = k.f16050a;
            if (fO / o(kVar.C()) <= 0.9f || !r(primaries, kVar.H())) {
                return min < 0.0f && max > 1.0f;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] E(float[] primaries) {
            float[] fArr = new float[6];
            if (primaries.length != 9) {
                ArraysKt.copyInto$default(primaries, fArr, 0, 0, 6, 6, (Object) null);
                return fArr;
            }
            float f6 = primaries[0];
            float f7 = primaries[1];
            float f8 = f6 + f7 + primaries[2];
            fArr[0] = f6 / f8;
            fArr[1] = f7 / f8;
            float f9 = primaries[3];
            float f10 = primaries[4];
            float f11 = f9 + f10 + primaries[5];
            fArr[2] = f9 / f11;
            fArr[3] = f10 / f11;
            float f12 = primaries[6];
            float f13 = primaries[7];
            float f14 = f12 + f13 + primaries[8];
            fArr[4] = f12 / f14;
            fArr[5] = f13 / f14;
            return fArr;
        }

        private final float o(float[] primaries) {
            if (primaries.length < 6) {
                return 0.0f;
            }
            float f6 = primaries[0];
            float f7 = primaries[1];
            float f8 = primaries[2];
            float f9 = primaries[3];
            float f10 = primaries[4];
            float f11 = primaries[5];
            float f12 = ((((((f6 * f9) + (f7 * f10)) + (f8 * f11)) - (f9 * f10)) - (f7 * f8)) - (f6 * f11)) * 0.5f;
            return f12 < 0.0f ? -f12 : f12;
        }

        private final boolean p(double point, n a6, n b6) {
            return Math.abs(a6.a(point) - b6.a(point)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] q(float[] primaries, WhitePoint whitePoint) {
            float f6 = primaries[0];
            float f7 = primaries[1];
            float f8 = primaries[2];
            float f9 = primaries[3];
            float f10 = primaries[4];
            float f11 = primaries[5];
            float x5 = whitePoint.getX();
            float y5 = whitePoint.getY();
            float f12 = 1;
            float f13 = (f12 - f6) / f7;
            float f14 = (f12 - f8) / f9;
            float f15 = (f12 - f10) / f11;
            float f16 = (f12 - x5) / y5;
            float f17 = f6 / f7;
            float f18 = (f8 / f9) - f17;
            float f19 = (x5 / y5) - f17;
            float f20 = f14 - f13;
            float f21 = (f10 / f11) - f17;
            float f22 = (((f16 - f13) * f18) - (f19 * f20)) / (((f15 - f13) * f18) - (f20 * f21));
            float f23 = (f19 - (f21 * f22)) / f18;
            float f24 = (1.0f - f23) - f22;
            float f25 = f24 / f7;
            float f26 = f23 / f9;
            float f27 = f22 / f11;
            return new float[]{f25 * f6, f24, f25 * ((1.0f - f6) - f7), f26 * f8, f23, f26 * ((1.0f - f8) - f9), f27 * f10, f22, f27 * ((1.0f - f10) - f11)};
        }

        private final boolean r(float[] p6, float[] p7) {
            float f6 = p6[0];
            float f7 = p7[0];
            float f8 = p6[1];
            float f9 = p7[1];
            float f10 = p6[2];
            float f11 = p7[2];
            float f12 = p6[3];
            float f13 = p7[3];
            float f14 = p6[4];
            float f15 = p7[4];
            float f16 = p6[5];
            float f17 = p7[5];
            float[] fArr = {f6 - f7, f8 - f9, f10 - f11, f12 - f13, f14 - f15, f16 - f17};
            float f18 = fArr[0];
            float f19 = fArr[1];
            if (((f9 - f17) * f18) - ((f7 - f15) * f19) >= 0.0f && ((f7 - f11) * f19) - ((f9 - f13) * f18) >= 0.0f) {
                float f20 = fArr[2];
                float f21 = fArr[3];
                if (((f13 - f9) * f20) - ((f11 - f7) * f21) >= 0.0f && ((f11 - f15) * f21) - ((f13 - f17) * f20) >= 0.0f) {
                    float f22 = fArr[4];
                    float f23 = fArr[5];
                    if (((f17 - f13) * f22) - ((f15 - f11) * f23) >= 0.0f && ((f15 - f7) * f23) - ((f17 - f9) * f22) >= 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n s(final TransferParameters function) {
            if (function.h()) {
                return new n() { // from class: i2.x
                    @Override // i2.n
                    public final double a(double d6) {
                        return f0.Companion.t(function, d6);
                    }
                };
            }
            if (function.i()) {
                return new n() { // from class: i2.y
                    @Override // i2.n
                    public final double a(double d6) {
                        return f0.Companion.u(function, d6);
                    }
                };
            }
            return (function.getE() == 0.0d && function.getF() == 0.0d) ? new n() { // from class: i2.z
                @Override // i2.n
                public final double a(double d6) {
                    return f0.Companion.v(function, d6);
                }
            } : new n() { // from class: i2.a0
                @Override // i2.n
                public final double a(double d6) {
                    return f0.Companion.w(function, d6);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double t(TransferParameters transferParameters, double d6) {
            return k.f16050a.J(transferParameters, d6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double u(TransferParameters transferParameters, double d6) {
            return k.f16050a.L(transferParameters, d6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double v(TransferParameters transferParameters, double d6) {
            return d.q(d6, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getGamma());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double w(TransferParameters transferParameters, double d6) {
            return d.r(d6, transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n x(final TransferParameters function) {
            if (function.h()) {
                return new n() { // from class: i2.b0
                    @Override // i2.n
                    public final double a(double d6) {
                        return f0.Companion.y(function, d6);
                    }
                };
            }
            if (function.i()) {
                return new n() { // from class: i2.c0
                    @Override // i2.n
                    public final double a(double d6) {
                        return f0.Companion.z(function, d6);
                    }
                };
            }
            return (function.getE() == 0.0d && function.getF() == 0.0d) ? new n() { // from class: i2.d0
                @Override // i2.n
                public final double a(double d6) {
                    return f0.Companion.A(function, d6);
                }
            } : new n() { // from class: i2.e0
                @Override // i2.n
                public final double a(double d6) {
                    return f0.Companion.B(function, d6);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double y(TransferParameters transferParameters, double d6) {
            return k.f16050a.K(transferParameters, d6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double z(TransferParameters transferParameters, double d6) {
            return k.f16050a.M(transferParameters, d6);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "x", "a", "(D)Ljava/lang/Double;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<Double, Double> {
        b() {
            super(1);
        }

        public final Double a(double d6) {
            return Double.valueOf(f0.this.getEotfOrig().a(RangesKt.coerceIn(d6, f0.this.min, f0.this.max)));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "x", "a", "(D)Ljava/lang/Double;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<Double, Double> {
        c() {
            super(1);
        }

        public final Double a(double d6) {
            return Double.valueOf(RangesKt.coerceIn(f0.this.getOetfOrig().a(d6), f0.this.min, f0.this.max));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    public f0(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, @Nullable float[] fArr2, @NotNull n nVar, @NotNull n nVar2, float f6, float f7, @Nullable TransferParameters transferParameters, int i6) {
        super(str, i2.b.INSTANCE.b(), i6, null);
        this.whitePoint = whitePoint;
        this.min = f6;
        this.max = f7;
        this.transferParameters = transferParameters;
        this.oetfOrig = nVar;
        this.oetf = new c();
        this.oetfFunc = new n() { // from class: i2.s
            @Override // i2.n
            public final double a(double d6) {
                return f0.K(this.f16109a, d6);
            }
        };
        this.eotfOrig = nVar2;
        this.eotf = new b();
        this.eotfFunc = new n() { // from class: i2.t
            @Override // i2.n
            public final double a(double d6) {
                return f0.y(this.f16110a, d6);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f6 >= f7) {
            throw new IllegalArgumentException("Invalid range: min=" + f6 + ", max=" + f7 + "; min must be strictly < max");
        }
        Companion companion = INSTANCE;
        float[] fArrE = companion.E(fArr);
        this.primaries = fArrE;
        if (fArr2 == null) {
            this.transform = companion.q(fArrE, whitePoint);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.transform = fArr2;
        }
        this.inverseTransform = d.k(this.transform);
        this.isWideGamut = companion.D(fArrE, f6, f7);
        this.isSrgb = companion.C(fArrE, whitePoint, nVar, nVar2, f6, f7, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double K(f0 f0Var, double d6) {
        return RangesKt.coerceIn(f0Var.oetfOrig.a(d6), f0Var.min, f0Var.max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double t(double d6) {
        return d6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double u(double d6, double d7) {
        if (d7 < 0.0d) {
            d7 = 0.0d;
        }
        return Math.pow(d7, 1.0d / d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double v(double d6, double d7) {
        if (d7 < 0.0d) {
            d7 = 0.0d;
        }
        return Math.pow(d7, d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double y(f0 f0Var, double d6) {
        return f0Var.eotfOrig.a(RangesKt.coerceIn(d6, f0Var.min, f0Var.max));
    }

    @NotNull
    /* JADX INFO: renamed from: A, reason: from getter */
    public final n getEotfFunc() {
        return this.eotfFunc;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final n getEotfOrig() {
        return this.eotfOrig;
    }

    @NotNull
    /* JADX INFO: renamed from: C, reason: from getter */
    public final float[] getInverseTransform() {
        return this.inverseTransform;
    }

    @NotNull
    public final Function1<Double, Double> D() {
        return this.oetf;
    }

    @NotNull
    /* JADX INFO: renamed from: E, reason: from getter */
    public final n getOetfFunc() {
        return this.oetfFunc;
    }

    @NotNull
    /* JADX INFO: renamed from: F, reason: from getter */
    public final n getOetfOrig() {
        return this.oetfOrig;
    }

    @NotNull
    /* JADX INFO: renamed from: G, reason: from getter */
    public final float[] getPrimaries() {
        return this.primaries;
    }

    @Nullable
    /* JADX INFO: renamed from: H, reason: from getter */
    public final TransferParameters getTransferParameters() {
        return this.transferParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: I, reason: from getter */
    public final float[] getTransform() {
        return this.transform;
    }

    @NotNull
    /* JADX INFO: renamed from: J, reason: from getter */
    public final WhitePoint getWhitePoint() {
        return this.whitePoint;
    }

    @Override // i2.c
    @NotNull
    public float[] b(@NotNull float[] v5) {
        d.n(this.inverseTransform, v5);
        if (v5.length < 3) {
            return v5;
        }
        v5[0] = (float) this.oetfFunc.a(v5[0]);
        v5[1] = (float) this.oetfFunc.a(v5[1]);
        v5[2] = (float) this.oetfFunc.a(v5[2]);
        return v5;
    }

    @Override // i2.c
    public float e(int component) {
        return this.max;
    }

    @Override // i2.c
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || f0.class != other.getClass() || !super.equals(other)) {
            return false;
        }
        f0 f0Var = (f0) other;
        if (Float.compare(f0Var.min, this.min) != 0 || Float.compare(f0Var.max, this.max) != 0 || !Intrinsics.areEqual(this.whitePoint, f0Var.whitePoint) || !Arrays.equals(this.primaries, f0Var.primaries)) {
            return false;
        }
        TransferParameters transferParameters = this.transferParameters;
        if (transferParameters != null) {
            return Intrinsics.areEqual(transferParameters, f0Var.transferParameters);
        }
        if (f0Var.transferParameters == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.oetfOrig, f0Var.oetfOrig)) {
            return Intrinsics.areEqual(this.eotfOrig, f0Var.eotfOrig);
        }
        return false;
    }

    @Override // i2.c
    public float f(int component) {
        return this.min;
    }

    @Override // i2.c
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.whitePoint.hashCode()) * 31) + Arrays.hashCode(this.primaries)) * 31;
        float f6 = this.min;
        int iFloatToIntBits = (iHashCode + (f6 == 0.0f ? 0 : Float.floatToIntBits(f6))) * 31;
        float f7 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (f7 == 0.0f ? 0 : Float.floatToIntBits(f7))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        return this.transferParameters == null ? (((iHashCode2 * 31) + this.oetfOrig.hashCode()) * 31) + this.eotfOrig.hashCode() : iHashCode2;
    }

    @Override // i2.c
    /* JADX INFO: renamed from: i, reason: from getter */
    public boolean getIsSrgb() {
        return this.isSrgb;
    }

    @Override // i2.c
    public long j(float v5, float v6, float v7) {
        float fA = (float) this.eotfFunc.a(v5);
        float fA2 = (float) this.eotfFunc.a(v6);
        float fA3 = (float) this.eotfFunc.a(v7);
        float[] fArr = this.transform;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((fArr[0] * fA) + (fArr[3] * fA2)) + (fArr[6] * fA3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3))) & 4294967295L);
    }

    @Override // i2.c
    @NotNull
    public float[] l(@NotNull float[] v5) {
        if (v5.length < 3) {
            return v5;
        }
        v5[0] = (float) this.eotfFunc.a(v5[0]);
        v5[1] = (float) this.eotfFunc.a(v5[1]);
        v5[2] = (float) this.eotfFunc.a(v5[2]);
        return d.n(this.transform, v5);
    }

    @Override // i2.c
    public float m(float v5, float v6, float v7) {
        float fA = (float) this.eotfFunc.a(v5);
        float fA2 = (float) this.eotfFunc.a(v6);
        float fA3 = (float) this.eotfFunc.a(v7);
        float[] fArr = this.transform;
        return (fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3);
    }

    @Override // i2.c
    public long n(float x5, float y5, float z5, float a6, @NotNull i2.c colorSpace) {
        float[] fArr = this.inverseTransform;
        return k0.a((float) this.oetfFunc.a((fArr[0] * x5) + (fArr[3] * y5) + (fArr[6] * z5)), (float) this.oetfFunc.a((fArr[1] * x5) + (fArr[4] * y5) + (fArr[7] * z5)), (float) this.oetfFunc.a((fArr[2] * x5) + (fArr[5] * y5) + (fArr[8] * z5)), a6, colorSpace);
    }

    @NotNull
    public final Function1<Double, Double> z() {
        return this.eotf;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, @NotNull TransferParameters transferParameters, int i6) {
        Companion companion = INSTANCE;
        this(str, fArr, whitePoint, null, companion.x(transferParameters), companion.s(transferParameters), 0.0f, 1.0f, transferParameters, i6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(@NotNull String str, @NotNull float[] fArr, @NotNull WhitePoint whitePoint, final double d6, float f6, float f7, int i6) {
        n nVar;
        n nVar2;
        if (d6 == 1.0d) {
            nVar = f16023u;
        } else {
            nVar = new n() { // from class: i2.v
                @Override // i2.n
                public final double a(double d7) {
                    return f0.u(d6, d7);
                }
            };
        }
        n nVar3 = nVar;
        if (d6 == 1.0d) {
            nVar2 = f16023u;
        } else {
            nVar2 = new n() { // from class: i2.w
                @Override // i2.n
                public final double a(double d7) {
                    return f0.v(d6, d7);
                }
            };
        }
        this(str, fArr, whitePoint, null, nVar3, nVar2, f6, f7, new TransferParameters(d6, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i6);
    }

    public f0(@NotNull f0 f0Var, @NotNull float[] fArr, @NotNull WhitePoint whitePoint) {
        this(f0Var.getName(), f0Var.primaries, whitePoint, fArr, f0Var.oetfOrig, f0Var.eotfOrig, f0Var.min, f0Var.max, f0Var.transferParameters, -1);
    }
}
