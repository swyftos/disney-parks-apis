package wi0;

import a0.g0;
import a0.g1;
import a0.l;
import a0.o0;
import a0.q0;
import a0.v0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import o0.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a[\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/x1;", "shape", "", "", "gradientScale", "La0/g1;", "repeatMode", "", "shimmerWidth", "shimmerAngle", "durationMillis", "b", "(Landroidx/compose/ui/e;JLandroidx/compose/ui/graphics/x1;Ljava/util/List;La0/g1;IFI)Landroidx/compose/ui/e;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationModifierExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifierExt.kt\ncom/salesforce/android/smi/ui/internal/animation/AnimationModifierExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,57:1\n1563#2:58\n1634#2,3:59\n30#3:62\n30#3:66\n53#4,3:63\n53#4,3:67\n*S KotlinDebug\n*F\n+ 1 AnimationModifierExt.kt\ncom/salesforce/android/smi/ui/internal/animation/AnimationModifierExtKt\n*L\n50#1:58\n50#1:59,3\n51#1:62\n52#1:66\n51#1:63,3\n52#1:67,3\n*E\n"})
public final class b {
    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, final long j, @NotNull final x1 x1Var, @NotNull final List<Float> list, @NotNull final g1 g1Var, final int i, final float f, final int i2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$shimmerBackground");
        Intrinsics.checkNotNullParameter(x1Var, "shape");
        Intrinsics.checkNotNullParameter(list, "gradientScale");
        Intrinsics.checkNotNullParameter(g1Var, "repeatMode");
        return androidx.compose.ui.c.c(eVar, (Function1) null, new Function3() { // from class: wi0.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return b.d(i2, i, g1Var, list, f, x1Var, j, (androidx.compose.ui.e) obj, (m) obj2, ((Integer) obj3).intValue());
            }
        }, 1, (Object) null);
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, long j, x1 x1Var, List list, g1 g1Var, int i, float f, int i2, int i3, Object obj) {
        Float fValueOf = Float.valueOf(0.5f);
        Float fValueOf2 = Float.valueOf(1.0f);
        if ((i3 & 2) != 0) {
            x1Var = h.d(zj0.a.d.a.a());
        }
        return b(eVar, j, x1Var, (i3 & 4) != 0 ? CollectionsKt.listOf(new Float[]{fValueOf2, fValueOf, Float.valueOf(0.3f), fValueOf, fValueOf2}) : list, (i3 & 8) != 0 ? g1.Restart : g1Var, (i3 & 16) != 0 ? 500 : i, (i3 & 32) != 0 ? 45.0f : f, (i3 & 64) != 0 ? 1000 : i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e d(int i, int i2, g1 g1Var, List list, float f, x1 x1Var, long j, androidx.compose.ui.e eVar, m mVar, int i3) {
        Intrinsics.checkNotNullParameter(eVar, "$this$composed");
        mVar.s(-89228386);
        if (w.P()) {
            w.Y(-89228386, i3, -1, "com.salesforce.android.smi.ui.internal.animation.shimmerBackground.<anonymous> (AnimationModifierExt.kt:28)");
        }
        v4 v4VarC = v0.c(v0.g("ShimmerEffectAnimation", mVar, 6, 0), 0.0f, i + i2, l.e(l.l(i, 0, g0.e(), 2, (Object) null), g1Var, 0L, 4, (Object) null), "ShimmerEffectAnimation", mVar, q0.f | 24624 | (o0.d << 9), 0);
        a0.a aVar = a0.b;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(i0.m(i0.q(j, ((Number) it.next()).floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null)));
        }
        androidx.compose.ui.e eVarB = androidx.compose.foundation.h.b(eVar, a0.a.e(aVar, arrayList, h2.e.e((((long) Float.floatToRawIntBits(((Number) v4VarC.getValue()).floatValue() - i2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), h2.e.e((((long) Float.floatToRawIntBits(((Number) v4VarC.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)), 0, 8, (Object) null), x1Var, 0.0f, 4, (Object) null);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return eVarB;
    }
}
