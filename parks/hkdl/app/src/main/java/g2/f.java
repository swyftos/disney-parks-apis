package g2;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.z0;
import e2.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.n;
import u3.r;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 I2\u00020\u0001:\u0001VJ\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jg\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001b\u0010\u001cJU\u0010!\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b!\u0010\"JU\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b#\u0010$JK\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b'\u0010(Js\u00101\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J_\u00105\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b5\u00106J_\u00107\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b7\u00108JU\u0010;\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b;\u0010<JU\u0010=\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b=\u0010>Jm\u0010C\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020A2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bC\u0010DJI\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020E2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bG\u0010HJI\u0010I\u001a\u00020\u00162\u0006\u0010F\u001a\u00020E2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020K8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010:\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010PR\u0014\u0010U\u001a\u00020R8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010Tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006WÀ\u0006\u0003"}, d2 = {"Lg2/f;", "Lu3/d;", "Le2/k;", "Le2/e;", "offset", "P1", "(JJ)J", "Landroidx/compose/ui/graphics/a0;", "brush", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/z1;", "cap", "Landroidx/compose/ui/graphics/l1;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "", "Y1", "(Landroidx/compose/ui/graphics/a0;JJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/i0;", "color", "r0", "(JJJFILandroidx/compose/ui/graphics/l1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "size", "Lg2/g;", "style", "G0", "(Landroidx/compose/ui/graphics/a0;JJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "S1", "(JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/z0;", "image", "O0", "(Landroidx/compose/ui/graphics/z0;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lu3/n;", "srcOffset", "Lu3/r;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/t0;", "filterQuality", "X1", "(Landroidx/compose/ui/graphics/z0;JJJJFLg2/g;Landroidx/compose/ui/graphics/j0;II)V", "Le2/a;", "cornerRadius", "D1", "(Landroidx/compose/ui/graphics/a0;JJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "k1", "(JJJJLg2/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "e1", "(Landroidx/compose/ui/graphics/a0;FJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "N0", "(JFJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "d0", "(JFFZJJFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/k1;", "path", "X", "(Landroidx/compose/ui/graphics/k1;JFLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "s0", "(Landroidx/compose/ui/graphics/k1;Landroidx/compose/ui/graphics/a0;FLg2/g;Landroidx/compose/ui/graphics/j0;I)V", "Lg2/d;", "E0", "()Lg2/d;", "drawContext", "H0", "()J", "b", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "layoutDirection", "a", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1008:1\n30#2:1009\n30#2:1011\n80#3:1010\n80#3:1012\n60#3:1014\n70#3:1018\n53#3,3:1021\n57#4:1013\n61#4:1017\n22#5:1015\n65#6:1016\n69#6:1019\n33#7:1020\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n*L\n521#1:1009\n558#1:1011\n521#1:1010\n558#1:1012\n920#1:1014\n920#1:1018\n920#1:1021,3\n920#1:1013\n920#1:1017\n920#1:1015\n920#1:1016\n920#1:1019\n920#1:1020\n*E\n"})
public interface f extends u3.d {

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f15658a;

    /* JADX INFO: renamed from: g2.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\r"}, d2 = {"Lg2/f$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/x;", "b", "I", "a", "()I", "DefaultBlendMode", "Landroidx/compose/ui/graphics/t0;", "c", "DefaultFilterQuality", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f15658a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final int DefaultBlendMode = x.INSTANCE.B();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final int DefaultFilterQuality = t0.INSTANCE.a();

        private Companion() {
        }

        public final int a() {
            return DefaultBlendMode;
        }

        public final int b() {
            return DefaultFilterQuality;
        }
    }

    static /* synthetic */ void F1(f fVar, a0 a0Var, long j6, long j7, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jC = (i7 & 2) != 0 ? e2.e.INSTANCE.c() : j6;
        fVar.G0(a0Var, jC, (i7 & 4) != 0 ? fVar.P1(fVar.b(), jC) : j7, (i7 & 8) != 0 ? 1.0f : f6, (i7 & 16) != 0 ? j.f15662a : gVar, (i7 & 32) != 0 ? null : j0Var, (i7 & 64) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void J1(f fVar, k1 k1Var, long j6, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i7 & 4) != 0) {
            f6 = 1.0f;
        }
        float f7 = f6;
        if ((i7 & 8) != 0) {
            gVar = j.f15662a;
        }
        g gVar2 = gVar;
        if ((i7 & 16) != 0) {
            j0Var = null;
        }
        fVar.X(k1Var, j6, f7, gVar2, j0Var, (i7 & 32) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void L1(f fVar, long j6, long j7, long j8, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jC = (i7 & 2) != 0 ? e2.e.INSTANCE.c() : j7;
        fVar.S1(j6, jC, (i7 & 4) != 0 ? fVar.P1(fVar.b(), jC) : j8, (i7 & 8) != 0 ? 1.0f : f6, (i7 & 16) != 0 ? j.f15662a : gVar, (i7 & 32) != 0 ? null : j0Var, (i7 & 64) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void O1(f fVar, a0 a0Var, float f6, long j6, float f7, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        fVar.e1(a0Var, (i7 & 2) != 0 ? e2.k.h(fVar.b()) / 2.0f : f6, (i7 & 4) != 0 ? fVar.H0() : j6, (i7 & 8) != 0 ? 1.0f : f7, (i7 & 16) != 0 ? j.f15662a : gVar, (i7 & 32) != 0 ? null : j0Var, (i7 & 64) != 0 ? INSTANCE.a() : i6);
    }

    private default long P1(long j6, long j7) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32)) - Float.intBitsToFloat((int) (j7 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j6 & 4294967295L)) - Float.intBitsToFloat((int) (j7 & 4294967295L));
        return e2.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    static /* synthetic */ void T1(f fVar, long j6, long j7, long j8, long j9, g gVar, float f6, j0 j0Var, int i6, int i7, Object obj) {
        f fVar2;
        long jP1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long jC = (i7 & 2) != 0 ? e2.e.INSTANCE.c() : j7;
        if ((i7 & 4) != 0) {
            fVar2 = fVar;
            jP1 = fVar2.P1(fVar.b(), jC);
        } else {
            fVar2 = fVar;
            jP1 = j8;
        }
        fVar2.k1(j6, jC, jP1, (i7 & 8) != 0 ? e2.a.INSTANCE.a() : j9, (i7 & 16) != 0 ? j.f15662a : gVar, (i7 & 32) != 0 ? 1.0f : f6, (i7 & 64) != 0 ? null : j0Var, (i7 & 128) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void Z0(f fVar, long j6, long j7, long j8, float f6, int i6, l1 l1Var, float f7, j0 j0Var, int i7, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        fVar.r0(j6, j7, j8, (i8 & 8) != 0 ? 0.0f : f6, (i8 & 16) != 0 ? Stroke.INSTANCE.a() : i6, (i8 & 32) != 0 ? null : l1Var, (i8 & 64) != 0 ? 1.0f : f7, (i8 & 128) != 0 ? null : j0Var, (i8 & 256) != 0 ? INSTANCE.a() : i7);
    }

    static /* synthetic */ void b1(f fVar, k1 k1Var, a0 a0Var, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i7 & 4) != 0) {
            f6 = 1.0f;
        }
        float f7 = f6;
        if ((i7 & 8) != 0) {
            gVar = j.f15662a;
        }
        g gVar2 = gVar;
        if ((i7 & 16) != 0) {
            j0Var = null;
        }
        j0 j0Var2 = j0Var;
        if ((i7 & 32) != 0) {
            i6 = INSTANCE.a();
        }
        fVar.s0(k1Var, a0Var, f7, gVar2, j0Var2, i6);
    }

    static /* synthetic */ void f2(f fVar, z0 z0Var, long j6, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        fVar.O0(z0Var, (i7 & 2) != 0 ? e2.e.INSTANCE.c() : j6, (i7 & 4) != 0 ? 1.0f : f6, (i7 & 8) != 0 ? j.f15662a : gVar, (i7 & 16) != 0 ? null : j0Var, (i7 & 32) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void g2(f fVar, long j6, float f6, long j7, float f7, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i7 & 2) != 0) {
            f6 = e2.k.h(fVar.b()) / 2.0f;
        }
        fVar.N0(j6, f6, (i7 & 4) != 0 ? fVar.H0() : j7, (i7 & 8) != 0 ? 1.0f : f7, (i7 & 16) != 0 ? j.f15662a : gVar, (i7 & 32) != 0 ? null : j0Var, (i7 & 64) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void l0(f fVar, long j6, float f6, float f7, boolean z6, long j7, long j8, float f8, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        f fVar2;
        long jP1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jC = (i7 & 16) != 0 ? e2.e.INSTANCE.c() : j7;
        if ((i7 & 32) != 0) {
            fVar2 = fVar;
            jP1 = fVar2.P1(fVar.b(), jC);
        } else {
            fVar2 = fVar;
            jP1 = j8;
        }
        fVar2.d0(j6, f6, f7, z6, jC, jP1, (i7 & 64) != 0 ? 1.0f : f8, (i7 & 128) != 0 ? j.f15662a : gVar, (i7 & 256) != 0 ? null : j0Var, (i7 & 512) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void t1(f fVar, z0 z0Var, long j6, long j7, long j8, long j9, float f6, g gVar, j0 j0Var, int i6, int i7, int i8, Object obj) {
        long jC;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jB = (i8 & 2) != 0 ? n.INSTANCE.b() : j6;
        if ((i8 & 4) != 0) {
            jC = r.c((((long) z0Var.getHeight()) & 4294967295L) | (((long) z0Var.getWidth()) << 32));
        } else {
            jC = j7;
        }
        fVar.X1(z0Var, jB, jC, (i8 & 8) != 0 ? n.INSTANCE.b() : j8, (i8 & 16) != 0 ? jC : j9, (i8 & 32) != 0 ? 1.0f : f6, (i8 & 64) != 0 ? j.f15662a : gVar, (i8 & 128) != 0 ? null : j0Var, (i8 & 256) != 0 ? INSTANCE.a() : i6, (i8 & 512) != 0 ? INSTANCE.b() : i7);
    }

    static /* synthetic */ void w1(f fVar, a0 a0Var, long j6, long j7, long j8, float f6, g gVar, j0 j0Var, int i6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jC = (i7 & 2) != 0 ? e2.e.INSTANCE.c() : j6;
        fVar.D1(a0Var, jC, (i7 & 4) != 0 ? fVar.P1(fVar.b(), jC) : j7, (i7 & 8) != 0 ? e2.a.INSTANCE.a() : j8, (i7 & 16) != 0 ? 1.0f : f6, (i7 & 32) != 0 ? j.f15662a : gVar, (i7 & 64) != 0 ? null : j0Var, (i7 & 128) != 0 ? INSTANCE.a() : i6);
    }

    static /* synthetic */ void x0(f fVar, a0 a0Var, long j6, long j7, float f6, int i6, l1 l1Var, float f7, j0 j0Var, int i7, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        fVar.Y1(a0Var, j6, j7, (i8 & 8) != 0 ? 0.0f : f6, (i8 & 16) != 0 ? Stroke.INSTANCE.a() : i6, (i8 & 32) != 0 ? null : l1Var, (i8 & 64) != 0 ? 1.0f : f7, (i8 & 128) != 0 ? null : j0Var, (i8 & 256) != 0 ? INSTANCE.a() : i7);
    }

    void D1(a0 brush, long topLeft, long size, long cornerRadius, float alpha, g style, j0 colorFilter, int blendMode);

    /* JADX INFO: renamed from: E0 */
    d getDrawContext();

    void G0(a0 brush, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode);

    default long H0() {
        return l.b(getDrawContext().b());
    }

    void N0(long color, float radius, long center, float alpha, g style, j0 colorFilter, int blendMode);

    void O0(z0 image, long topLeft, float alpha, g style, j0 colorFilter, int blendMode);

    void S1(long color, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode);

    void X(k1 path, long color, float alpha, g style, j0 colorFilter, int blendMode);

    default void X1(z0 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, g style, j0 colorFilter, int blendMode, int filterQuality) {
        t1(this, image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, 0, 512, null);
    }

    void Y1(a0 brush, long start, long end, float strokeWidth, int cap, l1 pathEffect, float alpha, j0 colorFilter, int blendMode);

    default long b() {
        return getDrawContext().b();
    }

    void d0(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, g style, j0 colorFilter, int blendMode);

    void e1(a0 brush, float radius, long center, float alpha, g style, j0 colorFilter, int blendMode);

    t getLayoutDirection();

    void k1(long color, long topLeft, long size, long cornerRadius, g style, float alpha, j0 colorFilter, int blendMode);

    void r0(long color, long start, long end, float strokeWidth, int cap, l1 pathEffect, float alpha, j0 colorFilter, int blendMode);

    void s0(k1 path, a0 brush, float alpha, g style, j0 colorFilter, int blendMode);
}
