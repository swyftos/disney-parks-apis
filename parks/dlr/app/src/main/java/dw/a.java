package dw;

import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import h2.g;
import h2.k;
import h2.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ldw/a;", "Landroidx/compose/ui/graphics/x1;", "<init>", "()V", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPCarouselBackgroundShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPCarouselBackgroundShape.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/shapes/HawkeyeMBPCarouselBackgroundShape\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,36:1\n57#2:37\n61#2:40\n61#2:46\n57#2:49\n61#2:52\n60#3:38\n70#3:41\n53#3,3:43\n70#3:47\n60#3:50\n70#3:53\n22#4:39\n22#4:48\n22#4:51\n22#4:54\n33#5:42\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPCarouselBackgroundShape.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/shapes/HawkeyeMBPCarouselBackgroundShape\n*L\n19#1:37\n19#1:40\n25#1:46\n26#1:49\n27#1:52\n19#1:38\n19#1:41\n19#1:43,3\n25#1:47\n26#1:50\n27#1:53\n19#1:39\n25#1:48\n26#1:51\n27#1:54\n19#1:42\n*E\n"})
public final class a implements x1 {
    public static final int $stable = 0;

    @NotNull
    public g1 a(long size, @NotNull t layoutDirection, @NotNull d density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        int i = (int) (size >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        int i2 = (int) (size & 4294967295L);
        g gVarC = l.c(k.d((4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) - 40))) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)));
        k1 k1VarA = s.a();
        k1.e(k1VarA, gVarC, (k1.b) null, 2, (Object) null);
        k1VarA.t(new g(0.0f, Float.intBitsToFloat(i2) - 80, Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), -180.0f, -180.0f);
        return new g1.a(k1VarA);
    }
}
