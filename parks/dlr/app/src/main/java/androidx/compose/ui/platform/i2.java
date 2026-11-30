package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\u0002\u001a\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001a\u001a\u00020\u0004*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"", "e", "(F)F", "offset", "", "f", "(F)I", "i", "(I)F", "l", "", "consumed", "Lh2/e;", "available", "j", "([IJ)J", "Ls2/e;", "k", "(I)I", "Landroid/view/View;", "hostView", "Ls2/a;", "h", "(Landroid/view/View;Ln1/m;II)Ls2/a;", "g", "(J)I", "scrollAxes", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "NestedScrollInteropConnectionKt")
@SourceDebugExtension({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,365:1\n65#2:366\n65#2:369\n65#2:372\n69#2:375\n69#2:378\n69#2:381\n65#2:388\n69#2:391\n60#3:367\n60#3:370\n60#3:373\n70#3:376\n70#3:379\n70#3:382\n53#3,3:385\n60#3:389\n70#3:392\n22#4:368\n22#4:371\n22#4:374\n22#4:377\n22#4:380\n22#4:383\n22#4:390\n22#4:393\n30#5:384\n75#6:394\n75#6:395\n1282#7,6:396\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n281#1:366\n282#1:369\n284#1:372\n288#1:375\n289#1:378\n291#1:381\n313#1:388\n316#1:391\n281#1:367\n282#1:370\n284#1:373\n288#1:376\n289#1:379\n291#1:382\n294#1:385,3\n313#1:389\n316#1:392\n281#1:368\n282#1:371\n284#1:374\n288#1:377\n289#1:380\n291#1:383\n313#1:390\n316#1:393\n294#1:384\n354#1:394\n356#1:395\n357#1:396,6\n*E\n"})
public final class i2 {
    private static final float e(float f6) {
        return (float) (f6 >= 0.0f ? Math.ceil(f6) : Math.floor(f6));
    }

    public static final int f(float f6) {
        return ((int) e(f6)) * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(long j6) {
        int i6 = Math.abs(Float.intBitsToFloat((int) (j6 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j6 & 4294967295L))) >= 0.5f ? i6 | 2 : i6;
    }

    @NotNull
    public static final s2.a h(@Nullable View view, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            view = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(1075877987, i6, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:354)");
        }
        j3 j3Var = (j3) mVar.l(g1.s());
        boolean zChanged = mVar.changed(view) | mVar.changed(j3Var);
        Object objN = mVar.N();
        if (zChanged || objN == p008n1.m.INSTANCE.a()) {
            objN = b2.h.isNestedScrollInteropPostFlingFixEnabled ? new h2(view, j3Var.g()) : new e2(view);
            mVar.G(objN);
        }
        s2.a aVar = (s2.a) objN;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return aVar;
    }

    private static final float i(int i6) {
        return i6 * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(int[] iArr, long j6) {
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        return h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i6) >= 0.0f ? RangesKt.coerceAtMost(i(iArr[0]), Float.intBitsToFloat(i6)) : RangesKt.coerceAtLeast(i(iArr[0]), Float.intBitsToFloat(i6)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i7) >= 0.0f ? RangesKt.coerceAtMost(i(iArr[1]), Float.intBitsToFloat(i7)) : RangesKt.coerceAtLeast(i(iArr[1]), Float.intBitsToFloat(i7)))) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(int i6) {
        return !s2.e.e(i6, s2.e.INSTANCE.c()) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(float f6) {
        return f6 * (-1.0f);
    }
}
