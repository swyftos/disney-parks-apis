package j1;

import androidx.compose.material3.internal.ChildSemanticsNodeElement;
import androidx.compose.material3.internal.ParentSemanticsNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a.\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a,\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Lg3/g0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "b", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "e", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y0 {
    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, @NotNull Function1<? super p002g3.g0, Unit> function1) {
        return eVar.then(new ChildSemanticsNodeElement(function1));
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = new Function1() { // from class: j1.x0
                public final Object invoke(Object obj2) {
                    return y0.d((p002g3.g0) obj2);
                }
            };
        }
        return b(eVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(p002g3.g0 g0Var) {
        return Unit.INSTANCE;
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @NotNull Function1<? super p002g3.g0, Unit> function1) {
        return eVar.then(new ParentSemanticsNodeElement(function1));
    }
}
