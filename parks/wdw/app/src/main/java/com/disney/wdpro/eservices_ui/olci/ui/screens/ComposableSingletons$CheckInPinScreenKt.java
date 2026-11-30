package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PinsContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsAlertModal;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsDetailViewCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsErrors;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinCardState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsStateUI;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PinsValidationInput;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInPinScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInPinScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInPinScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,596:1\n1282#2,6:597\n1282#2,6:603\n1282#2,6:609\n1282#2,6:615\n1282#2,6:621\n1282#2,6:627\n1282#2,6:633\n1282#2,6:639\n1282#2,6:645\n1282#2,6:651\n1282#2,6:657\n1282#2,6:663\n*S KotlinDebug\n*F\n+ 1 CheckInPinScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInPinScreenKt\n*L\n511#1:597,6\n512#1:603,6\n513#1:609,6\n515#1:615,6\n516#1:621,6\n514#1:627,6\n586#1:633,6\n587#1:639,6\n588#1:645,6\n590#1:651,6\n591#1:657,6\n589#1:663,6\n*E\n"})
public final class ComposableSingletons$CheckInPinScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInPinScreenKt INSTANCE = new ComposableSingletons$CheckInPinScreenKt();

    /* JADX INFO: renamed from: lambda$-1966054424, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f31lambda$1966054424 = v1.v.c(-1966054424, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n9
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInPinScreenKt.lambda__1966054424$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-404477988, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f32lambda$404477988 = v1.v.c(-404477988, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s9
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInPinScreenKt.lambda__404477988$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1966054424$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1966054424, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInPinScreenKt.lambda$-1966054424.<anonymous> (CheckInPinScreen.kt:438)");
            }
            PinsStateUI pinsStateUI = new PinsStateUI(false, CollectionsKt.listOf(new PinCardState[]{new PinCardState("1", "John Doe", "", "1234", "1234", true, true, false, false, new PinsValidationInput.SuccessPin("PINs Match"), Gestures.TYPE_LONG_PRESS, null), new PinCardState("2", "Jane Doe", "", "", "", false, true, false, true, new PinsValidationInput.SuccessPin("PINs Match"), Gestures.TYPE_LONG_PRESS, null), new PinCardState("3", "Bob Smith", "", "", "", false, true, false, false, null, 640, null)}), new PinsContent(new PinsDetailViewCopies("PINs", "Create a 4-digit PIN for each Guest in your party.", "Your PIN", "Enter PIN", "Confirm PIN", "Apply PIN to all Guests", "Use for everyone", "PINs Managed By You", "PIN Set", "Reset PIN", "PINs match", "Save", new PinsAlertModal("Save PINs?", "Are you sure you want to save these PINs?", "Save", "Cancel"), new PinsErrors("PIN Error", "Please fix the errors below", "Reenter the PIN to confirm it", "PINs don't match", "Invalid PIN", "Invalid confirmation", "PIN cannot be sequential", "PIN cannot have repeated digits")), null, null, 6, null), false, false, false, false, false, 224, null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u9
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposableSingletons$CheckInPinScreenKt.lambda__1966054424$lambda$0$1$0((String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                mVar.G(objN2);
            }
            Function3 function3 = (Function3) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v9
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInPinScreenKt.lambda__1966054424$lambda$0$2$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN3);
            }
            Function1 function1 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            Function0 function2 = (Function0) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN5);
            }
            Function0 function4 = (Function0) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN6);
            }
            CheckInPinScreenKt.CheckInPinScreen(pinsStateUI, function0, function3, function1, function2, function4, (Function0) objN6, mVar, 1797552);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1966054424$lambda$0$1$0(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1966054424$lambda$0$2$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__404477988$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-404477988, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInPinScreenKt.lambda$-404477988.<anonymous> (CheckInPinScreen.kt:525)");
            }
            PinsStateUI pinsStateUI = new PinsStateUI(false, CollectionsKt.listOf(new PinCardState[]{new PinCardState("1", "River Doe", "", "1234", "1234", true, true, false, false, null, 640, null), new PinCardState("2", "Jane Doe", "", "", "", false, false, false, false, null, 640, null)}), new PinsContent(new PinsDetailViewCopies("PINs", "Create a 4-digit PIN for each Guest in your party.", "Your PIN", "Enter PIN", "Confirm PIN", "Apply PIN to all Guests", "Use for everyone", "PINs Managed By You", "PIN Set", "Reset PIN", "PINs match", "Save", new PinsAlertModal("Save PINs?", "Are you sure you want to save these PINs?", "Save", "Cancel"), new PinsErrors("PIN Error", "Please fix the errors below", "Reenter the PIN to confirm it", "PINs don't match", "Invalid PIN", "Invalid confirmation", "PIN cannot be sequential", "PIN cannot have repeated digits")), null, null, 6, null), true, false, false, false, false, 224, null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.aa
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ComposableSingletons$CheckInPinScreenKt.lambda__404477988$lambda$0$1$0((String) obj, (String) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                mVar.G(objN2);
            }
            Function3 function3 = (Function3) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o9
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInPinScreenKt.lambda__404477988$lambda$0$2$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN3);
            }
            Function1 function1 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            Function0 function2 = (Function0) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN5);
            }
            Function0 function4 = (Function0) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r9
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN6);
            }
            CheckInPinScreenKt.CheckInPinScreen(pinsStateUI, function0, function3, function1, function2, function4, (Function0) objN6, mVar, 1797552);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__404477988$lambda$0$1$0(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__404477988$lambda$0$2$0(boolean z) {
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1966054424$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m239getLambda$1966054424$resort_olci_release() {
        return f31lambda$1966054424;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-404477988$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m240getLambda$404477988$resort_olci_release() {
        return f32lambda$404477988;
    }
}
