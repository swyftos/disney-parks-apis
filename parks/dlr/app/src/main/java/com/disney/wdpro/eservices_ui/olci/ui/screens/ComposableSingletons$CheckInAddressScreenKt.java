package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.AddressUIState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.FormType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInAddressScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAddressScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInAddressScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,691:1\n1282#2,6:692\n1282#2,6:698\n1282#2,6:704\n1282#2,6:710\n1282#2,6:716\n1282#2,6:722\n1282#2,6:728\n1282#2,6:734\n1282#2,6:740\n1282#2,6:746\n1282#2,6:752\n*S KotlinDebug\n*F\n+ 1 CheckInAddressScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInAddressScreenKt\n*L\n678#1:692,6\n679#1:698,6\n680#1:704,6\n681#1:710,6\n682#1:716,6\n683#1:722,6\n684#1:728,6\n685#1:734,6\n686#1:740,6\n687#1:746,6\n688#1:752,6\n*E\n"})
public final class ComposableSingletons$CheckInAddressScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInAddressScreenKt INSTANCE = new ComposableSingletons$CheckInAddressScreenKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1174899307 = v1.v.c(1174899307, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k8
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1174899307, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInAddressScreenKt.lambda$1174899307.<anonymous> (CheckInAddressScreen.kt:649)");
            }
            AddressUIState addressUIState = new AddressUIState(new AddressDetailView("Address", "Country", "Address Line 1", "Add Address Line 2", "Address Line 2 (optional)", "Zip Code", "Postal Code", "Postcode", "City", "Town/City", "State", "State/Territory", "Province", "Save", null), null, CollectionsKt.listOf(new String[]{"FL", Constants.ISO_CODE_CA, "NY", "TX"}), null, false, false, false, false, false, FormType.US, null, null, Constants.ISO_CODE_US, null, "123 Main St", null, "Orlando", null, "32819", "FL", null, null, 3321338, null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$1$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$2$0((String) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$3$0((String) obj);
                    }
                };
                mVar.G(objN4);
            }
            Function1 function3 = (Function1) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$4$0((String) obj);
                    }
                };
                mVar.G(objN5);
            }
            Function1 function4 = (Function1) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$5$0((String) obj);
                    }
                };
                mVar.G(objN6);
            }
            Function1 function5 = (Function1) objN6;
            Object objN7 = mVar.N();
            if (objN7 == aVar.a()) {
                objN7 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.u8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$6$0((String) obj);
                    }
                };
                mVar.G(objN7);
            }
            Function1 function6 = (Function1) objN7;
            Object objN8 = mVar.N();
            if (objN8 == aVar.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.v8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$7$0((String) obj);
                    }
                };
                mVar.G(objN8);
            }
            Function1 function7 = (Function1) objN8;
            Object objN9 = mVar.N();
            if (objN9 == aVar.a()) {
                objN9 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInAddressScreenKt.lambda_1174899307$lambda$0$8$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN9);
            }
            Function1 function8 = (Function1) objN9;
            Object objN10 = mVar.N();
            if (objN10 == aVar.a()) {
                objN10 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN10);
            }
            Function0 function9 = (Function0) objN10;
            Object objN11 = mVar.N();
            if (objN11 == aVar.a()) {
                objN11 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN11);
            }
            CheckInAddressScreenKt.AddressScreenContent(addressUIState, false, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, (Function0) objN11, mVar, 920350128, 438);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$1$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$3$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$4$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$5$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$6$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$7$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1174899307$lambda$0$8$0(boolean z) {
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1174899307$resort_olci_release() {
        return lambda$1174899307;
    }
}
