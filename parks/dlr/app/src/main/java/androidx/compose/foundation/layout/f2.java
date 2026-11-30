package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "Lx3/h;", "x", "y", "e", "(Landroidx/compose/ui/e;FF)Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Lx3/d;", "Lx3/n;", "Lkotlin/ExtensionFunctionType;", "offset", "c", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,273:1\n113#2:274\n113#2:275\n*S KotlinDebug\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n*L\n50#1:274\n78#1:275\n*E\n"})
public final class f2 {
    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, @NotNull final Function1<? super x3.d, x3.n> function1) {
        return eVar.then(new OffsetPxModifier(function1, true, new Function1() { // from class: androidx.compose.foundation.layout.d2
            public final Object invoke(Object obj) {
                return f2.d(function1, (androidx.compose.ui.platform.y1) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function1 function1, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("offset");
        y1Var.getProperties().a("offset", function1);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, final float f6, final float f7) {
        return eVar.then(new OffsetModifierElement(f6, f7, true, new Function1() { // from class: androidx.compose.foundation.layout.e2
            public final Object invoke(Object obj) {
                return f2.g(f6, f7, (androidx.compose.ui.platform.y1) obj);
            }
        }, null));
    }

    public static /* synthetic */ androidx.compose.ui.e f(androidx.compose.ui.e eVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.h(0);
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.h(0);
        }
        return e(eVar, f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(float f6, float f7, androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("offset");
        y1Var.getProperties().a("x", x3.h.e(f6));
        y1Var.getProperties().a("y", x3.h.e(f7));
        return Unit.INSTANCE;
    }
}
