package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorSnackBarKt;
import i1.ie;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$CheckInCreditCardScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInCreditCardScreenKt INSTANCE = new ComposableSingletons$CheckInCreditCardScreenKt();

    /* JADX INFO: renamed from: lambda$-286049815, reason: not valid java name */
    @NotNull
    private static Function3<ie, n1.m, Integer, Unit> f25lambda$286049815 = v1.v.c(-286049815, false, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.a9
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CheckInCreditCardScreenKt.lambda__286049815$lambda$0((ie) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__286049815$lambda$0(ie ieVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(ieVar, "snackbarData");
        if ((i & 6) == 0) {
            i |= mVar.changed(ieVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-286049815, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInCreditCardScreenKt.lambda$-286049815.<anonymous> (CheckInCreditCardScreen.kt:97)");
            }
            CheckInErrorSnackBarKt.CheckInErrorSnackBar(ieVar, mVar, i & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-286049815$resort_olci_release, reason: not valid java name */
    public final Function3<ie, n1.m, Integer, Unit> m331getLambda$286049815$resort_olci_release() {
        return f25lambda$286049815;
    }
}
