package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.jvm.functions.Function2;
import p008k1.d3;
import p008k1.k2;

/* JADX INFO: renamed from: b1.w2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "", "content", "b", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C0332w2 {
    public static final void b(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1677843913);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (d.P()) {
                d.Y(-1677843913, i7, -1, "androidx.compose.material.PlatformMaterialTheme (MaterialTheme.android.kt:21)");
            }
            function2.invoke(composerD, Integer.valueOf(i7 & 14));
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.v2
                public final Object invoke(Object obj, Object obj2) {
                    return C0332w2.c(function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function2 function2, int i6, Composer composer, int i7) {
        b(function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
