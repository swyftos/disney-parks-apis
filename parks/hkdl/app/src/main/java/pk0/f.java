package pk0;

import androidx.compose.runtime.Composer;
import g1.ta;
import g1.u7;
import g1.ua;
import g1.wa;
import k1.b0;
import k1.d3;
import k1.h2;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "color", "Lg1/ta;", "d", "(JLandroidx/compose/runtime/Composer;I)Lg1/ta;", "Lkotlin/Function0;", "", "content", "b", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    public static final void b(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerD = composer.D(331858332);
        if ((i & 6) == 0) {
            i2 = (composerD.R(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(331858332, i2, -1, "com.salesforce.android.smi.ui.internal.theme.DefaultRippleThemeProvider (SMIRippleTheme.kt:26)");
            }
            b0.c(wa.c().d(d(k.j(u7.a, composerD, u7.b).getCommon().getButtonFocusBackground(), composerD, 0)), function2, composerD, ((i2 << 3) & 112) | h2.i);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.c(function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function2 function2, int i, Composer composer, int i2) {
        b(function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final ta d(long j, Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-147455139, i, -1, "com.salesforce.android.smi.ui.internal.theme.createRippleConfiguration (SMIRippleTheme.kt:15)");
        }
        ta taVar = new ta(j, ua.a.a(), (DefaultConstructorMarker) null);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return taVar;
    }
}
