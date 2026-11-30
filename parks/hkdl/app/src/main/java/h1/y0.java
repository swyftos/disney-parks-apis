package h1;

import androidx.compose.material3.internal.ChildSemanticsNodeElement;
import androidx.compose.material3.internal.ParentSemanticsNodeElement;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a.\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a,\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Ld3/f0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "e", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y0 {
    public static final Modifier b(Modifier modifier, Function1<? super p004d3.f0, Unit> function1) {
        return modifier.then(new ChildSemanticsNodeElement(function1));
    }

    public static /* synthetic */ Modifier c(Modifier modifier, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = new Function1() { // from class: h1.x0
                public final Object invoke(Object obj2) {
                    return y0.d((p004d3.f0) obj2);
                }
            };
        }
        return b(modifier, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(p004d3.f0 f0Var) {
        return Unit.INSTANCE;
    }

    public static final Modifier e(Modifier modifier, Function1<? super p004d3.f0, Unit> function1) {
        return modifier.then(new ParentSemanticsNodeElement(function1));
    }
}
