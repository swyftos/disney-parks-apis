package kotlin;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.w;
import p008n1.w3;

/* JADX INFO: renamed from: c1.d4, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "", "content", "b", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class C0298d4 {
    public static final void b(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-1677843913);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(-1677843913, i7, -1, "androidx.compose.material.PlatformMaterialTheme (MaterialTheme.android.kt:21)");
            }
            function2.invoke(mVarA, Integer.valueOf(i7 & 14));
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.c4
                public final Object invoke(Object obj, Object obj2) {
                    return C0298d4.c(function2, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function2 function2, int i6, m mVar, int i7) {
        b(function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
