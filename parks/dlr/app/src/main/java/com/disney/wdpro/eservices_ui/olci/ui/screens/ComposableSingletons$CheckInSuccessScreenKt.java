package com.disney.wdpro.eservices_ui.olci.ui.screens;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInSuccessScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInSuccessScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInSuccessScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,130:1\n1282#2,6:131\n1282#2,6:137\n*S KotlinDebug\n*F\n+ 1 CheckInSuccessScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInSuccessScreenKt\n*L\n113#1:131,6\n126#1:137,6\n*E\n"})
public final class ComposableSingletons$CheckInSuccessScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInSuccessScreenKt INSTANCE = new ComposableSingletons$CheckInSuccessScreenKt();

    /* JADX INFO: renamed from: lambda$-543957208, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f38lambda$543957208 = v1.v.c(-543957208, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.eb
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInSuccessScreenKt.lambda__543957208$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-378002882, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f37lambda$378002882 = v1.v.c(-378002882, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.fb
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInSuccessScreenKt.lambda__378002882$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__378002882$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-378002882, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInSuccessScreenKt.lambda$-378002882.<anonymous> (CheckInSuccessScreen.kt:121)");
            }
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.db
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            CheckInSuccessScreenKt.CheckInSuccessScreen("You've been checked in! Large Title...", "Stacy", "Ok", null, null, (Function0) objN, mVar, 197046, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__543957208$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-543957208, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInSuccessScreenKt.lambda$-543957208.<anonymous> (CheckInSuccessScreen.kt:107)");
            }
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.gb
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            CheckInSuccessScreenKt.CheckInSuccessScreen("You are all checked in!", "Stacy", "My Reservation", null, "Enjoy a simplified arrival at your Disney Resort hotel. We'll provide your room number on arrival day. Then use the app or your MagicBand to unlock your door.", (Function0) objN, mVar, 221622, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-378002882$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m343getLambda$378002882$resort_olci_release() {
        return f37lambda$378002882;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-543957208$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m344getLambda$543957208$resort_olci_release() {
        return f38lambda$543957208;
    }
}
