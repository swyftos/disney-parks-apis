package com.disney.wdpro.photopasslib.ui.compose.entry;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.t;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopasslib.ui.compose.entry.ComposeScreenEntryPointKt;
import i1.gf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "", "screen", "ComposeEntryPoint", "(Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ComposeScreenEntryPointKt {
    public static final void ComposeEntryPoint(@NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function2, "screen");
        m mVarA = mVar.A(2004808402);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(2004808402, i2, -1, "com.disney.wdpro.photopasslib.ui.compose.entry.ComposeEntryPoint (ComposeScreenEntryPoint.kt:12)");
            }
            gf.c(i3.f(e.a, 0.0f, 1, (Object) null), (x1) null, 0L, 0L, 0.0f, 0.0f, (t) null, function2, mVarA, ((i2 << 21) & 29360128) | 6, 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: x40.a
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeScreenEntryPointKt.ComposeEntryPoint$lambda$0(function2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeEntryPoint$lambda$0(Function2 function2, int i, m mVar, int i2) {
        ComposeEntryPoint(function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
