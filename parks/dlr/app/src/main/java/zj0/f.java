package zj0;

import i1.bb;
import i1.ya;
import i1.z7;
import i1.za;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.h0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "color", "Li1/ya;", "d", "(JLn1/m;I)Li1/ya;", "Lkotlin/Function0;", "", "content", "b", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    public static final void b(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "content");
        m mVarA = mVar.A(331858332);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(331858332, i2, -1, "com.salesforce.android.smi.ui.internal.theme.DefaultRippleThemeProvider (SMIRippleTheme.kt:26)");
            }
            h0.c(bb.c().d(d(k.j(z7.a, mVarA, z7.b).getCommon().getButtonFocusBackground(), mVarA, 0)), function2, mVarA, ((i2 << 3) & 112) | x2.i);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: zj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return f.c(function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function2 function2, int i, m mVar, int i2) {
        b(function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final ya d(long j, @Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-147455139, i, -1, "com.salesforce.android.smi.ui.internal.theme.createRippleConfiguration (SMIRippleTheme.kt:15)");
        }
        ya yaVar = new ya(j, za.a.a(), (DefaultConstructorMarker) null);
        if (w.P()) {
            w.X();
        }
        return yaVar;
    }
}
