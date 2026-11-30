package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDetailView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInPetPolicyScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInPetPolicyScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInPetPolicyScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,271:1\n1282#2,6:272\n1282#2,6:278\n1282#2,6:284\n1282#2,6:290\n*S KotlinDebug\n*F\n+ 1 CheckInPetPolicyScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInPetPolicyScreenKt\n*L\n264#1:272,6\n266#1:278,6\n267#1:284,6\n265#1:290,6\n*E\n"})
public final class ComposableSingletons$CheckInPetPolicyScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInPetPolicyScreenKt INSTANCE = new ComposableSingletons$CheckInPetPolicyScreenKt();

    /* JADX INFO: renamed from: lambda$-2033625727, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f30lambda$2033625727 = v1.v.c(-2033625727, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i9
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInPetPolicyScreenKt.lambda__2033625727$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2033625727$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2033625727, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInPetPolicyScreenKt.lambda$-2033625727.<anonymous> (CheckInPetPolicyScreen.kt:243)");
            }
            PetPolicyDetailView petPolicyDetailView = new PetPolicyDetailView("Pets", "If you’d like to bring your dog(s) to your Disney Resort hotel, please register them by adding the number of dogs you’ll bring below.", "Number of Dogs", "Number of Dogs", "(maximum of 2 dogs)", "Fee Title", "Fee Description", "Agreement Title", "Agreement Description Lorem ipsum dolor sit amet consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut .", "Agreement Link", Constants.EMAIL_COMMUNICATION_PREFERENCE, "2", "Save");
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l9
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInPetPolicyScreenKt.lambda__2033625727$lambda$0$2$0(((Integer) obj).intValue());
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m9
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInPetPolicyScreenKt.lambda__2033625727$lambda$0$3$0(((Integer) obj).intValue());
                    }
                };
                mVar.G(objN4);
            }
            CheckInPetPolicyScreenKt.PetPolicyScreen(function0, function1, petPolicyDetailView, function2, (Function1) objN4, 2, mVar, 224310, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2033625727$lambda$0$2$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2033625727$lambda$0$3$0(int i) {
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-2033625727$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m336getLambda$2033625727$resort_olci_release() {
        return f30lambda$2033625727;
    }
}
