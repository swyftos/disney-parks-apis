package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import i1.gf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInConfirmationAlertView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInConfirmationAlertView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInConfirmationAlertViewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,101:1\n1282#2,6:102\n1282#2,6:108\n*S KotlinDebug\n*F\n+ 1 CheckInConfirmationAlertView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInConfirmationAlertViewKt\n*L\n94#1:102,6\n96#1:108,6\n*E\n"})
public final class ComposableSingletons$CheckInConfirmationAlertViewKt {

    @NotNull
    public static final ComposableSingletons$CheckInConfirmationAlertViewKt INSTANCE = new ComposableSingletons$CheckInConfirmationAlertViewKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$531742409 = v1.v.c(531742409, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInConfirmationAlertViewKt.lambda_531742409$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$656487364 = v1.v.c(656487364, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInConfirmationAlertViewKt.lambda_656487364$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_531742409$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(531742409, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInConfirmationAlertViewKt.lambda$531742409.<anonymous> (CheckInConfirmationAlertView.kt:89)");
            }
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c6
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d6
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            CheckInConfirmationAlertViewKt.CheckInConfirmationAlertView("Are You Sure?", "Any progress won't be saved if you leave Online Check-In", "No, Don't Leave", function0, "Yes, Leave", (Function0) objN2, mVar, 224694);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_656487364$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(656487364, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInConfirmationAlertViewKt.lambda$656487364.<anonymous> (CheckInConfirmationAlertView.kt:88)");
            }
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, lambda$531742409, mVar, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$531742409$resort_olci_release() {
        return lambda$531742409;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$656487364$resort_olci_release() {
        return lambda$656487364;
    }
}
