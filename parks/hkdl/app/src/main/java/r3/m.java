package r3;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import g3.l2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lr3/p;", "start", "stop", "", "fraction", "b", "(Lr3/p;Lr3/p;F)Lr3/p;", "Landroidx/compose/ui/graphics/i0;", "alpha", "c", "(JF)J", "Lkotlin/Function0;", "block", "d", "(FLkotlin/jvm/functions/Function0;)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "TextDrawStyleKt")
public final class m {
    public static final p b(p pVar, p pVar2, float f6) {
        boolean z6 = pVar instanceof BrushStyle;
        if (!z6 && !(pVar2 instanceof BrushStyle)) {
            return p.INSTANCE.b(k0.i(pVar.getValue(), pVar2.getValue(), f6));
        }
        if (!z6 || !(pVar2 instanceof BrushStyle)) {
            return (p) l2.d(pVar, pVar2, f6);
        }
        BrushStyle cVar = (BrushStyle) pVar;
        BrushStyle cVar2 = (BrushStyle) pVar2;
        return p.INSTANCE.a((a0) l2.d(cVar.i(), cVar2.i(), f6), w3.c.b(cVar.getAlpha(), cVar2.getAlpha(), f6));
    }

    public static final long c(long j6, float f6) {
        return (Float.isNaN(f6) || f6 >= 1.0f) ? j6 : i0.p(j6, i0.s(j6) * f6, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(float f6, Function0<Float> function0) {
        return Float.isNaN(f6) ? ((Number) function0.invoke()).floatValue() : f6;
    }
}
