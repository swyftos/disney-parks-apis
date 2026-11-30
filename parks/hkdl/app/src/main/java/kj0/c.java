package kj0;

import androidx.compose.runtime.Composer;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/salesforce/android/smi/ui/a;", "uiClient", "Lkotlin/Function0;", "", "onExit", "b", "(Lcom/salesforce/android/smi/ui/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final void b(com.salesforce.android.smi.ui.a aVar, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final com.salesforce.android.smi.ui.a aVar2;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(aVar, "uiClient");
        Intrinsics.checkNotNullParameter(function0, "onExit");
        Composer composerD = composer.D(-123940751);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(aVar) : composerD.R(aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function0) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-123940751, i2, -1, "com.salesforce.android.smi.ui.MessagingInAppUI (MessagingInAppUI.kt:15)");
            }
            aVar2 = aVar;
            function1 = function0;
            lj0.g.f(aVar2, function1, (lj0.l) null, composerD, i2 & 126, 4);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            aVar2 = aVar;
            function1 = function0;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: kj0.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.c(aVar2, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(com.salesforce.android.smi.ui.a aVar, Function0 function0, int i, Composer composer, int i2) {
        b(aVar, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
