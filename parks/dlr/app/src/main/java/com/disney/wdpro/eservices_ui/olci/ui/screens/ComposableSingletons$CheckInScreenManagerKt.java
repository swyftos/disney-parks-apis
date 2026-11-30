package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AlreadyCheckedInScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ConfirmationScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInErrorViewState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInScreenManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInScreenManager.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInScreenManagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,161:1\n1282#2,6:162\n1282#2,6:168\n1282#2,6:174\n*S KotlinDebug\n*F\n+ 1 CheckInScreenManager.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInScreenManagerKt\n*L\n156#1:162,6\n157#1:168,6\n158#1:174,6\n*E\n"})
public final class ComposableSingletons$CheckInScreenManagerKt {

    @NotNull
    public static final ComposableSingletons$CheckInScreenManagerKt INSTANCE = new ComposableSingletons$CheckInScreenManagerKt();

    /* JADX INFO: renamed from: lambda$-867398977, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f36lambda$867398977 = v1.v.c(-867398977, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.cb
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInScreenManagerKt.lambda__867398977$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__867398977$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-867398977, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInScreenManagerKt.lambda$-867398977.<anonymous> (CheckInScreenManager.kt:123)");
            }
            CheckInMainState checkInMainState = new CheckInMainState(false, null, false, true, false, null, null, null, null, "Mickey Mouse", null, null, "Check-In", 3574, null);
            CheckInErrorViewState checkInErrorViewState = new CheckInErrorViewState(new ErrorScreen("Trouble Loading", "We're having trouble loading your information.", "Try Again", "Guest Not Found", "We couldn't find your reservation.", "Go to Disney", "https://disneyworld.disney.go.com"), new AlreadyCheckedInScreen("Already Checked In", "Got It"), new ConfirmationScreen("Your check-in is complete. Have a magical stay!", "Your check-in is complete. Have a magical stay!", "View My Reservation"));
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.za
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ab
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInScreenManagerKt.lambda__867398977$lambda$0$1$0((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.bb
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            CheckInScreenManagerKt.CheckInScreenStateManager(checkInMainState, checkInErrorViewState, function0, function1, (Function0) objN3, mVar, 28032);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__867398977$lambda$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-867398977$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m342getLambda$867398977$resort_olci_release() {
        return f36lambda$867398977;
    }
}
