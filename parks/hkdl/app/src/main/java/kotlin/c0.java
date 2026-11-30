package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a[\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "Landroidx/compose/foundation/t;", "border", "Lu3/h;", "elevation", "Lkotlin/Function0;", "", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/foundation/t;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,130:1\n113#2:131\n113#2:132\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n*L\n62#1:131\n113#1:132\n*E\n"})
public final class c0 {
    public static final void a(Modifier modifier, x1 x1Var, long j6, long j7, BorderStroke borderStroke, float f6, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        if ((i7 & 2) != 0) {
            x1Var = s2.f9692a.b(composer, 6).getMedium();
        }
        x1 x1Var2 = x1Var;
        long jN = (i7 & 4) != 0 ? s2.f9692a.a(composer, 6).n() : j6;
        long jD = (i7 & 8) != 0 ? f0.d(jN, composer, (i6 >> 6) & 14) : j7;
        BorderStroke borderStroke2 = (i7 & 16) != 0 ? null : borderStroke;
        float fH = (i7 & 32) != 0 ? h.h(1) : f6;
        if (d.P()) {
            d.Y(-574573525, i6, -1, "androidx.compose.material.Card (Card.kt:63)");
        }
        z4.c(modifier, x1Var2, jN, jD, borderStroke2, fH, function2, composer, i6 & 4194302, 0);
        if (d.P()) {
            d.X();
        }
    }
}
