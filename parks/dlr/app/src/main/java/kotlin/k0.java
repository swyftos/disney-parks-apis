package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Landroidx/compose/foundation/t;", "border", "Lx3/h;", "elevation", "Lkotlin/Function0;", "", "content", "a", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Ln1/m;II)V", "onClick", "", "enabled", "Lf0/m;", "interactionSource", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;ZLandroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLf0/m;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,130:1\n113#2:131\n113#2:132\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n*L\n62#1:131\n113#1:132\n*E\n"})
public final class k0 {
    public static final void a(@Nullable e eVar, @Nullable x1 x1Var, long j6, long j7, @Nullable BorderStroke borderStroke, float f6, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            eVar = e.INSTANCE;
        }
        if ((i7 & 2) != 0) {
            x1Var = z3.f10204a.b(mVar, 6).getMedium();
        }
        x1 x1Var2 = x1Var;
        long jN = (i7 & 4) != 0 ? z3.f10204a.a(mVar, 6).n() : j6;
        long jD = (i7 & 8) != 0 ? n0.d(jN, mVar, (i6 >> 6) & 14) : j7;
        BorderStroke borderStroke2 = (i7 & 16) != 0 ? null : borderStroke;
        float fH = (i7 & 32) != 0 ? h.h(1) : f6;
        if (w.P()) {
            w.Y(-574573525, i6, -1, "androidx.compose.material.Card (Card.kt:63)");
        }
        v7.c(eVar, x1Var2, jN, jD, borderStroke2, fH, function2, mVar, i6 & 4194302, 0);
        if (w.P()) {
            w.X();
        }
    }

    public static final void b(@NotNull Function0<Unit> function0, @Nullable e eVar, boolean z5, @Nullable x1 x1Var, long j6, long j7, @Nullable BorderStroke borderStroke, float f6, @Nullable f0.m mVar, @NotNull Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar2, int i6, int i7) {
        e eVar2 = (i7 & 2) != 0 ? e.INSTANCE : eVar;
        boolean z6 = (i7 & 4) != 0 ? true : z5;
        x1 medium = (i7 & 8) != 0 ? z3.f10204a.b(mVar2, 6).getMedium() : x1Var;
        long jN = (i7 & 16) != 0 ? z3.f10204a.a(mVar2, 6).n() : j6;
        long jD = (i7 & 32) != 0 ? n0.d(jN, mVar2, (i6 >> 12) & 14) : j7;
        BorderStroke borderStroke2 = (i7 & 64) != 0 ? null : borderStroke;
        float fH = (i7 & 128) != 0 ? h.h(1) : f6;
        f0.m mVar3 = (i7 & 256) == 0 ? mVar : null;
        if (w.P()) {
            w.Y(-103820906, i6, -1, "androidx.compose.material.Card (Card.kt:115)");
        }
        float f7 = fH;
        v7.d(function0, eVar2, z6, medium, jN, jD, borderStroke2, f7, mVar3, function2, mVar2, i6 & 2147483646, 0);
        if (w.P()) {
            w.X();
        }
    }
}
