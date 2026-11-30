package ak0;

import androidx.compose.runtime.Composer;
import k1.d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "b", "(Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f1 {
    public static final void b(Composer composer, final int i) {
        Composer composerD = composer.D(890228521);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(890228521, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.PreChatBubbleEntry (PreChatEntry.kt:24)");
            }
            w wVar = w.a;
            p003zj0.y0.h(null, true, "PRE_CHAT_SUBMISSION", null, wVar.d(), null, 0.0f, false, null, wVar.e(), composerD, 805331376, 489);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return f1.c(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i, Composer composer, int i2) {
        b(composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
