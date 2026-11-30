package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p004d3.ProgressBarRangeInfo;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g2 {
    public static final Modifier b(Modifier modifier) {
        return p004d3.u.e(modifier, true, new Function1() { // from class: androidx.compose.foundation.f2
            public final Object invoke(Object obj) {
                return g2.c((p004d3.f0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(p004d3.f0 f0Var) {
        p004d3.d0.l0(f0Var, ProgressBarRangeInfo.INSTANCE.a());
        return Unit.INSTANCE;
    }
}
