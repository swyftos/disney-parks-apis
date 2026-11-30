package com.salesforce.android.smi.ui.internal.screens.chatfeed;

import i1.p7;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import l2.C0077v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class b0 {

    @NotNull
    public static final b0 a = new b0();

    @NotNull
    private static Function2<n1.m, Integer, Unit> b = v1.v.c(890520555, false, new Function2() { // from class: com.salesforce.android.smi.ui.internal.screens.chatfeed.a0
        public final Object invoke(Object obj, Object obj2) {
            return b0.c((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(890520555, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.ComposableSingletons$ChatFeedScreenKt.lambda$890520555.<anonymous> (ChatFeedScreen.kt:308)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            p7.d(sl0.k.k(z7Var, mVar, i2).z(mVar, 0), e3.h.a(nk0.h.smi_participant_client_menu_title_accessibility, mVar, 0), (androidx.compose.ui.e) null, C0077v.b(sl0.k.j(z7Var, mVar, i2).getOptions().getParticipantClientMenuItemIcon(), sl0.k.k(z7Var, mVar, i2).z(mVar, 0)), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> b() {
        return b;
    }
}
