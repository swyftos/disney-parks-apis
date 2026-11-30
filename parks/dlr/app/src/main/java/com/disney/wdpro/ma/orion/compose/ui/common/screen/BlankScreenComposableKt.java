package com.disney.wdpro.ma.orion.compose.ui.common.screen;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.t;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.v7;
import com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "BlankScreenComposable", "(Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlankScreenComposableKt {
    public static final void BlankScreenComposable(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(569969777);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(569969777, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.screen.BlankScreenComposable (BlankScreenComposable.kt:10)");
            }
            v7.c(h.d(i3.f(e.a, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null), (x1) null, 0L, 0L, (t) null, 0.0f, ComposableSingletons$BlankScreenComposableKt.INSTANCE.m265getLambda$980126027$orion_compose_ui_release(), mVarA, 1572870, 62);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: oz.a
                public final Object invoke(Object obj, Object obj2) {
                    return BlankScreenComposableKt.BlankScreenComposable$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BlankScreenComposable$lambda$0(int i, m mVar, int i2) {
        BlankScreenComposable(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
