package com.disney.wdpro.eservices_ui.olci.ui.screens;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorScreen;
import com.disney.wdpro.eservices_ui.olci.domain.PaymentSession;
import com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInLottieLoaderKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardState;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import i1.gf;
import i1.jb;
import i1.se;
import i1.te;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\u000b\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onBack", "CreditCardScreen", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;", "paymentSession", "", "incidentalExpensesTitle", "incidentalExpensesDescription", "disclaimer", "PaymentFragmentContainer", "(Lcom/disney/wdpro/eservices_ui/olci/domain/PaymentSession;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "CreditCardScreenHeaderDisclaimer", "(Ljava/lang/String;Ln1/m;I)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardState;", "creditCardState", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInCreditCardScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInCreditCardScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInCreditCardScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,289:1\n75#2:290\n75#2:291\n75#2:300\n75#2:327\n68#3:292\n60#3,7:293\n607#4:301\n604#4,6:302\n1282#5,3:308\n1285#5,3:312\n1282#5,6:315\n1282#5,6:321\n1282#5,6:366\n1282#5,6:372\n1282#5,6:389\n1282#5,6:434\n1282#5,6:444\n605#6:311\n87#7:328\n83#7,10:329\n94#7:381\n80#8,6:339\n87#8,3:354\n90#8,2:363\n94#8:380\n80#8,6:407\n87#8,3:422\n90#8,2:431\n94#8:442\n391#9,9:345\n400#9:365\n401#9,2:378\n391#9,9:413\n400#9:433\n401#9,2:440\n4360#10,6:357\n4360#10,6:425\n113#11:382\n113#11:383\n113#11:384\n113#11:385\n113#11:387\n113#11:388\n113#11:395\n113#11:396\n85#12:386\n70#13:397\n67#13,9:398\n77#13:443\n*S KotlinDebug\n*F\n+ 1 CheckInCreditCardScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/CheckInCreditCardScreenKt\n*L\n74#1:290\n75#1:291\n77#1:300\n214#1:327\n73#1:292\n73#1:293,7\n78#1:301\n78#1:302,6\n78#1:308,3\n78#1:312,3\n80#1:315,6\n82#1:321,6\n224#1:366,6\n229#1:372,6\n118#1:389,6\n176#1:434,6\n155#1:444,6\n78#1:311\n216#1:328\n216#1:329,10\n216#1:381\n216#1:339,6\n216#1:354,3\n216#1:363,2\n216#1:380\n135#1:407,6\n135#1:422,3\n135#1:431,2\n135#1:442\n216#1:345,9\n216#1:365\n216#1:378,2\n135#1:413,9\n135#1:433\n135#1:440,2\n216#1:357,6\n135#1:425,6\n279#1:382\n280#1:383\n281#1:384\n282#1:385\n111#1:387\n115#1:388\n128#1:395\n129#1:396\n79#1:386\n135#1:397\n135#1:398,9\n135#1:443\n*E\n"})
public final class CheckInCreditCardScreenKt {
    public static final void CreditCardScreen(@NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        n1.m mVarA = mVar.A(1345742422);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1345742422, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen (CheckInCreditCardScreen.kt:71)");
            }
            androidx.lifecycle.s sVar = (androidx.lifecycle.x1) mVarA.l(LocalViewModelFactoryKt.getLocalFragmentActivity());
            final CreditCardViewModel creditCardViewModel = (CreditCardViewModel) a6.d.c(Reflection.getOrCreateKotlinClass(CreditCardViewModel.class), sVar, (String) null, (androidx.lifecycle.u1.c) mVarA.l(LocalViewModelFactoryKt.getLocalOlciViewModelFactory()), sVar instanceof androidx.lifecycle.s ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
            final DPayProcessBridge dPayProcessBridge = (DPayProcessBridge) mVarA.l(LocalViewModelFactoryKt.getLocalPaymentBridge());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN);
            }
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
            final n1.v4 v4VarA = w5.a.a(creditCardViewModel.getCreditCardState(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new te();
                mVarA.G(objN2);
            }
            final te teVar = (te) objN2;
            androidx.lifecycle.u.a aVar2 = androidx.lifecycle.u.a.ON_RESUME;
            boolean zP = mVarA.P(creditCardViewModel) | mVarA.P(dPayProcessBridge);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.p1
                    public final Object invoke() {
                        return CheckInCreditCardScreenKt.CreditCardScreen$lambda$2$0(creditCardViewModel, dPayProcessBridge);
                    }
                };
                mVarA.G(objN3);
            }
            w5.m.l(aVar2, (androidx.lifecycle.e0) null, (Function0) objN3, mVarA, 6, 2);
            jb.f((androidx.compose.ui.e) null, v1.v.e(-87637734, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.q1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.CreditCardScreen$lambda$3(function0, v4VarA, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(94095515, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.r1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.CreditCardScreen$lambda$4(v4VarA, creditCardViewModel, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(275828764, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.s1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.CreditCardScreen$lambda$5(teVar, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, 0, 0L, 0L, androidx.compose.foundation.layout.c4.f(androidx.compose.foundation.layout.u3.a, mVarA, 6), v1.v.e(-639027099, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.t1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInCreditCardScreenKt.CreditCardScreen$lambda$6(v4VarA, p0Var, creditCardViewModel, dPayProcessBridge, teVar, (androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 805309872, 241);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.g1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.CreditCardScreen$lambda$7(function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OlciAddCreditCardState CreditCardScreen$lambda$0(n1.v4<OlciAddCreditCardState> v4Var) {
        return (OlciAddCreditCardState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$2$0(CreditCardViewModel creditCardViewModel, DPayProcessBridge dPayProcessBridge) {
        creditCardViewModel.startDPayFlow(dPayProcessBridge);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$3(Function0 function0, n1.v4 v4Var, n1.m mVar, int i) {
        CreditCardDetailView paymentStaticContent;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-87637734, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous> (CheckInCreditCardScreen.kt:87)");
            }
            DpayScreenData dPayScreenData = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
            String title = (dPayScreenData == null || (paymentStaticContent = dPayScreenData.getPaymentStaticContent()) == null) ? null : paymentStaticContent.getTitle();
            if (title == null) {
                title = "";
            }
            CheckInTopBarKt.CheckInDetailTopBar(title, function0, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$4(final n1.v4 v4Var, final CreditCardViewModel creditCardViewModel, final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(94095515, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous> (CheckInCreditCardScreen.kt:103)");
            }
            if (androidx.compose.foundation.layout.c4.h(androidx.compose.foundation.layout.u3.a, mVar, 6) || (CreditCardScreen$lambda$0(v4Var).getDPayErrors() instanceof OlciAddCreditCardError.GeneralError)) {
                mVar.s(-1419167513);
            } else {
                mVar.s(-1413959482);
                gf.c(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(88)), (androidx.compose.ui.graphics.x1) null, androidx.compose.ui.graphics.i0.b.k(), 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-277044655, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.l1
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCreditCardScreenKt.CreditCardScreen$lambda$4$0(creditCardViewModel, v4Var, function0, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 12583302, 122);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$4$0(final CreditCardViewModel creditCardViewModel, final n1.v4 v4Var, final Function0 function0, n1.m mVar, int i) {
        CreditCardDetailView paymentStaticContent;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-277044655, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous>.<anonymous> (CheckInCreditCardScreen.kt:112)");
            }
            i1.f6.c((androidx.compose.ui.e) null, x3.h.h(1), e3.a.a(R.color.vista_divider_over_save_button, mVar, 0), mVar, 48, 1);
            boolean zP = mVar.P(creditCardViewModel) | mVar.changed(v4Var) | mVar.changed(function0);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.f1
                    public final Object invoke() {
                        return CheckInCreditCardScreenKt.CreditCardScreen$lambda$4$0$0$0(creditCardViewModel, v4Var, function0);
                    }
                };
                mVar.G(objN);
            }
            Function0 function1 = (Function0) objN;
            DpayScreenData dPayScreenData = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
            String primaryButtonText = (dPayScreenData == null || (paymentStaticContent = dPayScreenData.getPaymentStaticContent()) == null) ? null : paymentStaticContent.getPrimaryButtonText();
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInButtonKt.CheckInButton(function1, primaryButtonText, androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(56)), x3.h.h(16)), null, mVar, 384, 8);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$4$0$0$0(CreditCardViewModel creditCardViewModel, n1.v4 v4Var, final Function0 function0) {
        PaymentManagerImpl.PaymentEvent.OnReadyToProcess readyToProcess = CreditCardScreen$lambda$0(v4Var).getReadyToProcess();
        boolean ready = readyToProcess != null ? readyToProcess.getReady() : false;
        PaymentManagerImpl.PaymentEvent.OnReadyToProcess readyToProcess2 = CreditCardScreen$lambda$0(v4Var).getReadyToProcess();
        List<BasicCardDetails> cards = readyToProcess2 != null ? readyToProcess2.getCards() : null;
        if (cards == null) {
            cards = CollectionsKt.emptyList();
        }
        creditCardViewModel.onPaymentSave(ready, cards, new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.m1
            public final Object invoke() {
                return CheckInCreditCardScreenKt.CreditCardScreen$lambda$4$0$0$0$0(function0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$4$0$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$5(te teVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(275828764, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous> (CheckInCreditCardScreen.kt:94)");
            }
            se.f(teVar, (androidx.compose.ui.e) null, ComposableSingletons$CheckInCreditCardScreenKt.INSTANCE.m331getLambda$286049815$resort_olci_release(), mVar, 390, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x01a0  */
    public static final Unit CreditCardScreen$lambda$6(final n1.v4 v4Var, kotlinx.coroutines.p0 p0Var, final CreditCardViewModel creditCardViewModel, final DPayProcessBridge dPayProcessBridge, te teVar, androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        String incidentalExpensesDescription;
        CreditCardDetailView paymentStaticContent;
        CreditCardDetailView paymentStaticContent2;
        CreditCardDetailView paymentStaticContent3;
        CreditCardDetailView paymentStaticContent4;
        ErrorScreen paymentScreenErrors;
        ErrorScreen paymentScreenErrors2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-639027099, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous> (CheckInCreditCardScreen.kt:134)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            String incidentalExpensesTitle = null;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(aVar, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarI, aVar3.e());
            n1.z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (CreditCardScreen$lambda$0(v4Var).isLoading()) {
                mVar.s(-1114663996);
                CheckInLottieLoaderKt.LottieLoader(wVar.h(aVar, aVar2.e()), null, mVar, 0, 2);
                mVar.q();
            } else {
                if (CreditCardScreen$lambda$0(v4Var).getDPayErrors() instanceof OlciAddCreditCardError.GeneralError) {
                    mVar.s(-1114441168);
                    DpayScreenData dPayScreenData = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    String troubleLoadingTitle = (dPayScreenData == null || (paymentScreenErrors2 = dPayScreenData.getPaymentScreenErrors()) == null) ? null : paymentScreenErrors2.getTroubleLoadingTitle();
                    if (troubleLoadingTitle == null) {
                        troubleLoadingTitle = "";
                    }
                    DpayScreenData dPayScreenData2 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    if (dPayScreenData2 != null && (paymentScreenErrors = dPayScreenData2.getPaymentScreenErrors()) != null) {
                        incidentalExpensesTitle = paymentScreenErrors.getTroubleLoadingDescription();
                    }
                    CheckInErrorScreenKt.CheckInErrorScreen(troubleLoadingTitle, incidentalExpensesTitle != null ? incidentalExpensesTitle : "", v1.v.e(-219227835, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.o1
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCreditCardScreenKt.CreditCardScreen$lambda$6$0$0(creditCardViewModel, dPayProcessBridge, v4Var, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar, 54), null, mVar, 384, 8);
                    mVar.q();
                } else {
                    mVar.s(-1113610151);
                    DpayScreenData dPayScreenData3 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    PaymentSession paymentSession = dPayScreenData3 != null ? dPayScreenData3.getPaymentSession() : null;
                    DpayScreenData dPayScreenData4 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    if (dPayScreenData4 != null ? Intrinsics.areEqual(dPayScreenData4.getHaveSettlementMethod(), Boolean.TRUE) : false) {
                        DpayScreenData dPayScreenData5 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                        incidentalExpensesDescription = (dPayScreenData5 == null || (paymentStaticContent4 = dPayScreenData5.getPaymentStaticContent()) == null) ? null : paymentStaticContent4.getIncidentalExpensesDescriptionReview();
                        if (incidentalExpensesDescription == null) {
                            incidentalExpensesDescription = "";
                        }
                    } else {
                        DpayScreenData dPayScreenData6 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                        incidentalExpensesDescription = (dPayScreenData6 == null || (paymentStaticContent = dPayScreenData6.getPaymentStaticContent()) == null) ? null : paymentStaticContent.getIncidentalExpensesDescription();
                        if (incidentalExpensesDescription == null) {
                            incidentalExpensesDescription = "";
                        }
                    }
                    DpayScreenData dPayScreenData7 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    String informationalText = (dPayScreenData7 == null || (paymentStaticContent3 = dPayScreenData7.getPaymentStaticContent()) == null) ? null : paymentStaticContent3.getInformationalText();
                    String str = informationalText == null ? "" : informationalText;
                    DpayScreenData dPayScreenData8 = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
                    if (dPayScreenData8 != null && (paymentStaticContent2 = dPayScreenData8.getPaymentStaticContent()) != null) {
                        incidentalExpensesTitle = paymentStaticContent2.getIncidentalExpensesTitle();
                    }
                    PaymentFragmentContainer(paymentSession, incidentalExpensesTitle == null ? "" : incidentalExpensesTitle, incidentalExpensesDescription, str, mVar, 0);
                    OlciAddCreditCardError dPayErrors = CreditCardScreen$lambda$0(v4Var).getDPayErrors();
                    boolean zChanged = mVar.changed(v4Var) | mVar.P(p0Var) | mVar.P(creditCardViewModel);
                    Object objN = mVar.N();
                    if (zChanged || objN == n1.m.a.a()) {
                        CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1 checkInCreditCardScreenKt$CreditCardScreen$5$1$2$1 = new CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1(p0Var, creditCardViewModel, v4Var, teVar, null);
                        mVar.G(checkInCreditCardScreenKt$CreditCardScreen$5$1$2$1);
                        objN = checkInCreditCardScreenKt$CreditCardScreen$5$1$2$1;
                    }
                    n1.z0.g(dPayErrors, (Function2) objN, mVar, 0);
                    mVar.q();
                }
            }
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$6$0$0(final CreditCardViewModel creditCardViewModel, final DPayProcessBridge dPayProcessBridge, n1.v4 v4Var, n1.m mVar, int i) {
        ErrorScreen paymentScreenErrors;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-219227835, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreen.<anonymous>.<anonymous>.<anonymous> (CheckInCreditCardScreen.kt:151)");
            }
            DpayScreenData dPayScreenData = CreditCardScreen$lambda$0(v4Var).getDPayScreenData();
            String tryAgainButtonText = (dPayScreenData == null || (paymentScreenErrors = dPayScreenData.getPaymentScreenErrors()) == null) ? null : paymentScreenErrors.getTryAgainButtonText();
            if (tryAgainButtonText == null) {
                tryAgainButtonText = "";
            }
            boolean zP = mVar.P(creditCardViewModel) | mVar.P(dPayProcessBridge);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.n1
                    public final Object invoke() {
                        return CheckInCreditCardScreenKt.CreditCardScreen$lambda$6$0$0$0$0(creditCardViewModel, dPayProcessBridge);
                    }
                };
                mVar.G(objN);
            }
            CheckInErrorScreenKt.CheckInErrorPrimaryButton(tryAgainButtonText, (Function0) objN, mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$6$0$0$0$0(CreditCardViewModel creditCardViewModel, DPayProcessBridge dPayProcessBridge) {
        creditCardViewModel.startDPayFlow(dPayProcessBridge);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreen$lambda$7(Function0 function0, int i, n1.m mVar, int i2) {
        CreditCardScreen(function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CreditCardScreenHeaderDisclaimer(@Nullable final String str, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-141691205);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-141691205, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.CreditCardScreenHeaderDisclaimer (CheckInCreditCardScreen.kt:273)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            CheckInTextFieldKt.SupportingInfo(str, androidx.compose.foundation.layout.p2.q(aVar, x3.h.h(f), x3.h.h(12), x3.h.h(f), x3.h.h(f)), mVarA, i2 & 14, 0);
            i1.f6.c(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 0L, mVarA, 6, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.h1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.CreditCardScreenHeaderDisclaimer$lambda$0(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreditCardScreenHeaderDisclaimer$lambda$0(String str, int i, n1.m mVar, int i2) {
        CreditCardScreenHeaderDisclaimer(str, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PaymentFragmentContainer(@Nullable final PaymentSession paymentSession, @NotNull final String str, @NotNull final String str2, @NotNull final String str3, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "incidentalExpensesTitle");
        Intrinsics.checkNotNullParameter(str2, "incidentalExpensesDescription");
        Intrinsics.checkNotNullParameter(str3, "disclaimer");
        n1.m mVarA = mVar.A(-2145447797);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(paymentSession) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(str3) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2145447797, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.PaymentFragmentContainer (CheckInCreditCardScreen.kt:212)");
            }
            final ResortCheckInActivity resortCheckInActivity = (ResortCheckInActivity) mVarA.l(LocalViewModelFactoryKt.getLocalFragmentActivity());
            androidx.compose.foundation.w2 w2VarD = androidx.compose.foundation.l2.d(0, mVarA, 0, 1);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            CreditCardScreenHeaderDisclaimer(str3, mVarA, (i2 >> 9) & 14);
            androidx.compose.ui.e eVarC = androidx.compose.foundation.layout.f0.c(g0Var, androidx.compose.foundation.l2.i(androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.h.d(aVar, e3.a.a(R.color.mb_brand_white, mVarA, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), w2VarD, false, (d0.w0) null, false, 14, (Object) null), 1.0f, false, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.i1
                    public final Object invoke(Object obj) {
                        return CheckInCreditCardScreenKt.PaymentFragmentContainer$lambda$0$0$0((Context) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean zP = mVarA.P(resortCheckInActivity) | ((i2 & 14) == 4);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.j1
                    public final Object invoke(Object obj) {
                        return CheckInCreditCardScreenKt.PaymentFragmentContainer$lambda$0$1$0(resortCheckInActivity, paymentSession, (FragmentContainerView) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.viewinterop.o.b(function1, eVarC, (Function1) objN2, mVarA, 6, 0);
            CheckInTermsKt.HtmlText(str, str2, false, mVarA, (i2 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 4);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.k1
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCreditCardScreenKt.PaymentFragmentContainer$lambda$1(paymentSession, str, str2, str3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentContainerView PaymentFragmentContainer$lambda$0$0$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(R.id.dpay_fragment_container_id);
        return fragmentContainerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit PaymentFragmentContainer$lambda$0$1$0(ResortCheckInActivity resortCheckInActivity, PaymentSession paymentSession, FragmentContainerView fragmentContainerView) {
        Intrinsics.checkNotNullParameter(fragmentContainerView, "view");
        FragmentManager supportFragmentManager = resortCheckInActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentO0 = supportFragmentManager.o0(CreditCardViewModel.DPAY_FRAGMENT_TAG);
        if (fragmentO0 == null) {
            PaymentFragment paymentFragmentA = supportFragmentManager.C0().a(resortCheckInActivity.getClassLoader(), PaymentFragment.class.getName());
            Intrinsics.checkNotNull(paymentFragmentA, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentFragment");
            PaymentFragment paymentFragment = paymentFragmentA;
            Bundle bundle = new Bundle();
            bundle.putString(CreditCardViewModel.SESSION_TOKEN, paymentSession != null ? paymentSession.getSessionToken() : null);
            bundle.putString(CreditCardViewModel.CLIENT_ID, ResortCheckInActivity.PAYMENT_CLIENT_ID);
            bundle.putString(CreditCardViewModel.AUTH_TOKEN, paymentSession != null ? paymentSession.getOauth() : null);
            bundle.putString(CreditCardViewModel.HMAC_TOKEN, paymentSession != null ? paymentSession.getHmac() : null);
            bundle.putBoolean(CreditCardViewModel.USE_LOADER, true);
            bundle.putSerializable(CreditCardViewModel.DISPLAY_STYLE, PaymentDisplayType.HYPERION);
            bundle.putBoolean(CreditCardViewModel.FORM_ONLY, true);
            paymentFragment.setArguments(bundle);
            supportFragmentManager.r().c(fragmentContainerView.getId(), paymentFragment, CreditCardViewModel.DPAY_FRAGMENT_TAG).m();
        } else if (!fragmentO0.isAdded() || fragmentO0.getView() == null) {
            supportFragmentManager.r().u(fragmentO0).m();
            supportFragmentManager.r().c(fragmentContainerView.getId(), fragmentO0, CreditCardViewModel.DPAY_FRAGMENT_TAG).C(fragmentO0).m();
        } else {
            View view = fragmentO0.getView();
            if (!Intrinsics.areEqual(view != null ? view.getParent() : null, fragmentContainerView)) {
                supportFragmentManager.r().u(fragmentO0).m();
                supportFragmentManager.r().c(fragmentContainerView.getId(), fragmentO0, CreditCardViewModel.DPAY_FRAGMENT_TAG).C(fragmentO0).m();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaymentFragmentContainer$lambda$1(PaymentSession paymentSession, String str, String str2, String str3, int i, n1.m mVar, int i2) {
        PaymentFragmentContainer(paymentSession, str, str2, str3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
