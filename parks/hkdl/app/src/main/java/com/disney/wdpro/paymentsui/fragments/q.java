package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.g0;
import t30.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 :2\u00020\u0001:\u0002;<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/q;", "Lcom/disney/wdpro/commons/f;", "", "fromWallet", "<init>", "(Z)V", "", "B2", "()V", "y2", "z2", "A2", "D2", "", "message", "C2", "(Ljava/lang/String;)V", "u2", "E2", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "launchingCcForm", "Z", "Lv30/c;", "viewModel", "Lv30/c;", "Lcom/disney/wdpro/paymentsui/fragments/q$b;", "paymentOptionsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/q$b;", "isFromWallet", "", "analyticsContextMap", "Ljava/util/Map;", "Lnp/p;", "_binding", "Lnp/p;", "s2", "()Lnp/p;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "t2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class q extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.p _binding;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final boolean isFromWallet;
    private boolean launchingCcForm;
    private b paymentOptionsNavigationListener;
    private v30.c viewModel;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/q$a;", "", "<init>", "()V", "", "isFromWallet", "Lcom/disney/wdpro/paymentsui/fragments/q;", "a", "(Z)Lcom/disney/wdpro/paymentsui/fragments/q;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a(boolean isFromWallet) {
            return new q(isFromWallet);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0011\u0010\u0010J+\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\rH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/q$b;", "Lt30/v;", "", "title", "", "b", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/payments/models/n;", "session", "Lr30/b;", "displayCard", "H0", "(Lcom/disney/wdpro/payments/models/n;Lr30/b;)V", "", "isSecRequired", "L", "(Ljava/lang/Boolean;Lr30/b;)V", "a0", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "compact", "c", "(Z)V", "q", "()V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        static /* synthetic */ void C0(b bVar, com.disney.wdpro.payments.models.n nVar, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchCreditFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            bVar.H0(nVar, displayCard);
        }

        static /* synthetic */ void D0(b bVar, Boolean bool, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchRewardsFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            bVar.a0(bool, displayCard);
        }

        static /* synthetic */ void u0(b bVar, Boolean bool, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLaunchGiftFragmentFromPaymentOptions");
            }
            if ((i & 2) != 0) {
                displayCard = null;
            }
            bVar.L(bool, displayCard);
        }

        void H0(com.disney.wdpro.payments.models.n session, DisplayCard displayCard);

        void L(Boolean isSecRequired, DisplayCard displayCard);

        void a(n30.c event, Map<String, String> contextMap);

        void a0(Boolean isSecRequired, DisplayCard displayCard);

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        void c(boolean compact);

        void q();
    }

    public q(boolean z) {
        this.isFromWallet = z;
    }

    private final void A2() {
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
        if (nVar != null) {
            b bVar = this.paymentOptionsNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                bVar = null;
            }
            b.D0(bVar, (Boolean) nVar.b().get("REQUIRE_REWARDS_CARD_SECURITY_CODE"), null, 2, null);
        }
    }

    private final void B2() {
        b parentFragment = getParentFragment();
        if (!(parentFragment instanceof b)) {
            throw new RuntimeException("Parent fragment must implement onPaymentCheckoutNavigationListener");
        }
        this.paymentOptionsNavigationListener = parentFragment;
    }

    private final void C2(String message) {
        LinearLayout linearLayout;
        TextView textView;
        np.p pVar = get_binding();
        if (pVar == null || (linearLayout = pVar.cardLimitWarningLayout) == null) {
            return;
        }
        linearLayout.setVisibility(0);
        np.p pVar2 = get_binding();
        if (pVar2 == null || (textView = pVar2.cardLimitWarningLabel) == null) {
            return;
        }
        textView.setText(message);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    private final void D2() {
        np.p pVar;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        np.p pVar2;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        np.p pVar3;
        LinearLayout linearLayout6;
        LinearLayout linearLayout7;
        ImageView imageView;
        LinearLayout linearLayout8;
        int i;
        ImageView imageView2;
        LinearLayout linearLayout9;
        int i2;
        LinearLayout linearLayout10;
        v30.c cVar = this.viewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        v30.c.Companion companionB0 = cVar.b0();
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        List listEmptyList = (List) cVar3.h0().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        List listEmptyList2 = (List) cVar4.i0().getValue();
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        int iF = t30.j.f(listEmptyList2, g30.b.GC);
        int iF2 = t30.j.f(listEmptyList2, g30.b.SV);
        int i3 = 0;
        boolean z = companionB0.e() > 1;
        b bVar = this.paymentOptionsNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            bVar = null;
        }
        bVar.b(f0.f(this, "payment_add_a_payment_option"));
        np.p pVar4 = get_binding();
        if (pVar4 != null && (linearLayout10 = pVar4.dvicCardSelectionLayout) != null) {
            linearLayout10.setVisibility(8);
        }
        np.p pVar5 = get_binding();
        if (pVar5 != null && (linearLayout9 = pVar5.creditCardSelectionLayout) != null) {
            if (listEmptyList.size() < companionB0.a()) {
                E2();
                i2 = 0;
            } else {
                v30.c cVar5 = this.viewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    cVar2 = cVar5;
                }
                if (cVar2.b1() && this.isFromWallet) {
                    E2();
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            linearLayout9.setVisibility(i2);
        }
        np.p pVar6 = get_binding();
        if (pVar6 != null && (linearLayout8 = pVar6.giftCardSelectionLayout) != null) {
            if (iF >= companionB0.b() || !(z || iF2 == 0)) {
                i = 8;
            } else {
                np.p pVar7 = get_binding();
                if (pVar7 != null && (imageView2 = pVar7.giftCardIconView) != null) {
                    d0.a(imageView2, t30.e.INSTANCE.m("m").get("GIFT_CARD"));
                }
                i = 0;
            }
            linearLayout8.setVisibility(i);
        }
        np.p pVar8 = get_binding();
        if (pVar8 != null && (linearLayout7 = pVar8.rewardsCardSelectionLayout) != null) {
            if (iF2 >= companionB0.c() || !(z || iF == 0)) {
                i3 = 8;
            } else {
                np.p pVar9 = get_binding();
                if (pVar9 != null && (imageView = pVar9.rewardsCardIconView) != null) {
                    d0.a(imageView, t30.e.INSTANCE.m("m").get("REWARDS_CARD"));
                }
            }
            linearLayout7.setVisibility(i3);
        }
        np.p pVar10 = get_binding();
        if (pVar10 == null || (linearLayout5 = pVar10.giftCardSelectionLayout) == null || linearLayout5.getVisibility() != 0 || (pVar3 = get_binding()) == null || (linearLayout6 = pVar3.rewardsCardSelectionLayout) == null || linearLayout6.getVisibility() != 8 || companionB0.c() == 0 || z) {
            np.p pVar11 = get_binding();
            if (pVar11 == null || (linearLayout3 = pVar11.giftCardSelectionLayout) == null || linearLayout3.getVisibility() != 8 || (pVar2 = get_binding()) == null || (linearLayout4 = pVar2.rewardsCardSelectionLayout) == null || linearLayout4.getVisibility() != 0 || companionB0.b() == 0 || z) {
                np.p pVar12 = get_binding();
                if ((pVar12 == null || (linearLayout2 = pVar12.giftCardSelectionLayout) == null || linearLayout2.getVisibility() != 8) && ((pVar = get_binding()) == null || (linearLayout = pVar.rewardsCardSelectionLayout) == null || linearLayout.getVisibility() != 8)) {
                    u2();
                } else if (companionB0.c() <= iF2) {
                    if (z) {
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        C2(f0.d(contextRequireContext, "payment_sv_card_limit_reached_can_mix"));
                    } else {
                        Context contextRequireContext2 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        C2(f0.d(contextRequireContext2, "payment_sv_card_limit_reached"));
                    }
                } else if (companionB0.b() > iF) {
                    u2();
                } else if (z) {
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    C2(f0.d(contextRequireContext3, "payment_gift_card_limit_reached_can_mix"));
                } else {
                    Context contextRequireContext4 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    C2(f0.d(contextRequireContext4, "payment_gift_card_limit_reached"));
                }
            } else {
                Context contextRequireContext5 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                C2(f0.d(contextRequireContext5, "payment_sv_card_mix_error"));
            }
        } else {
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            C2(f0.d(contextRequireContext6, "payment_gift_card_mix_error"));
        }
        np.p pVar13 = get_binding();
        if (pVar13 == null || pVar13.giftCardSummaryHint == null) {
            return;
        }
        t30.e.INSTANCE.p();
    }

    private final void E2() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        LinearLayout linearLayout;
        g30.b bVarFromValue;
        String strF = f0.f(this, "payment_credit_header_content");
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.o().d()) {
            np.p pVar = get_binding();
            LinearLayout linearLayout2 = pVar != null ? pVar.cardLogoLayout : null;
            List<String> listA = eVar.o().a();
            int childCount = linearLayout2 != null ? linearLayout2.getChildCount() : 0;
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    if (i < listA.size()) {
                        if (Intrinsics.areEqual(listA.get(i), "dvis")) {
                            bVarFromValue = g30.b.VIS;
                        } else {
                            String upperCase = listA.get(i).toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            bVarFromValue = g30.b.fromValue(upperCase);
                        }
                        String strM = t30.d.m(bVarFromValue, Boolean.valueOf(Intrinsics.areEqual(listA.get(i), "dvis")));
                        if (strM != null) {
                            Context contextRequireContext = requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            strF = ((Object) strF) + StringsKt.replace$default(f0.d(contextRequireContext, strM), f0.f(this, "payment_registered_symbol"), "", false, 4, (Object) null) + ",";
                        }
                        View childAt = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView7 = childAt instanceof ImageView ? (ImageView) childAt : null;
                        if (imageView7 != null) {
                            d0.a(imageView7, t30.e.INSTANCE.m("m").get(listA.get(i)));
                        }
                    } else {
                        View childAt2 = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView8 = childAt2 instanceof ImageView ? (ImageView) childAt2 : null;
                        if (imageView8 != null) {
                            d0.a(imageView8, t30.e.INSTANCE.m("m").get(listA.get(0)));
                        }
                        View childAt3 = linearLayout2 != null ? linearLayout2.getChildAt(i) : null;
                        ImageView imageView9 = childAt3 instanceof ImageView ? (ImageView) childAt3 : null;
                        if (imageView9 != null) {
                            imageView9.setVisibility(4);
                        }
                    }
                    if (i == childCount) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            np.p pVar2 = get_binding();
            if (pVar2 != null && (imageView6 = pVar2.disVisaCardIconView) != null) {
                d0.a(imageView6, eVar.m("m").get("dvis"));
            }
            np.p pVar3 = get_binding();
            if (pVar3 != null && (imageView5 = pVar3.visaCardIconView) != null) {
                d0.a(imageView5, eVar.m("m").get("vis"));
            }
            np.p pVar4 = get_binding();
            if (pVar4 != null && (imageView4 = pVar4.amxCardIconView) != null) {
                d0.a(imageView4, eVar.m("m").get("amx"));
            }
            np.p pVar5 = get_binding();
            if (pVar5 != null && (imageView3 = pVar5.masCardIconView) != null) {
                d0.a(imageView3, eVar.m("m").get("mas"));
            }
            np.p pVar6 = get_binding();
            if (pVar6 != null && (imageView2 = pVar6.discoverCardIconView) != null) {
                d0.a(imageView2, eVar.m("m").get("dnn"));
            }
            np.p pVar7 = get_binding();
            if (pVar7 != null && (imageView = pVar7.dinersCardIconView) != null) {
                d0.a(imageView, eVar.m("m").get("din"));
            }
            strF = ((Object) strF) + f0.f(this, "payment_accepted_issuer_list_content");
        }
        np.p pVar8 = get_binding();
        if (pVar8 == null || (linearLayout = pVar8.creditCardSelectionLayout) == null) {
            return;
        }
        linearLayout.setContentDescription(strF);
    }

    /* JADX INFO: renamed from: s2, reason: from getter */
    private final np.p get_binding() {
        return this._binding;
    }

    private final void u2() {
        LinearLayout linearLayout;
        np.p pVar = get_binding();
        if (pVar == null || (linearLayout = pVar.cardLimitWarningLayout) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v2(q qVar, View view) {
        b bVar = null;
        if (t30.e.INSTANCE.G()) {
            b bVar2 = qVar.paymentOptionsNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            } else {
                bVar = bVar2;
            }
            bVar.q();
            return;
        }
        b bVar3 = qVar.paymentOptionsNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.a(n30.c.SelectPaymentMethod, g0.l(qVar.analyticsContextMap, "CreditCard"));
        qVar.y2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w2(q qVar, View view) {
        b bVar = qVar.paymentOptionsNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.SelectPaymentMethod, g0.l(qVar.analyticsContextMap, "RewardRedemptionCard"));
        qVar.A2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(q qVar, View view) {
        b bVar = qVar.paymentOptionsNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.SelectPaymentMethod, g0.l(qVar.analyticsContextMap, "GiftCard"));
        qVar.z2();
    }

    private final void y2() {
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
        if (nVar != null) {
            b bVar = this.paymentOptionsNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                bVar = null;
            }
            b.C0(bVar, nVar, null, 2, null);
        }
    }

    private final void z2() {
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
        if (nVar != null) {
            b bVar = this.paymentOptionsNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
                bVar = null;
            }
            b.u0(bVar, (Boolean) nVar.b().get("REQUIRE_GIFT_CARD_EAN"), null, 2, null);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        t2();
        b bVar = null;
        this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        B2();
        np.p pVar = get_binding();
        if (pVar != null && (textView9 = pVar.cardLimitWarningLabel) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView9.setText(f0.d(contextRequireContext, "payment_gift_card_limit_reached"));
        }
        np.p pVar2 = get_binding();
        if (pVar2 != null && (textView8 = pVar2.creditCardSummaryDescription) != null) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView8.setText(f0.d(contextRequireContext2, "payment_credit_header"));
        }
        np.p pVar3 = get_binding();
        if (pVar3 != null && (textView7 = pVar3.giftCardSummaryDescription) != null) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            textView7.setText(f0.d(contextRequireContext3, "payment_disney_gift_card"));
        }
        np.p pVar4 = get_binding();
        if (pVar4 != null && (textView6 = pVar4.giftCardSummaryHint) != null) {
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            textView6.setText(f0.d(contextRequireContext4, "payment_gc_multi_card_copy"));
        }
        np.p pVar5 = get_binding();
        if (pVar5 != null && (textView5 = pVar5.rewardsCardSummaryDescription) != null) {
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            textView5.setText(f0.d(contextRequireContext5, "payment_rewards_card"));
        }
        np.p pVar6 = get_binding();
        if (pVar6 != null && (textView4 = pVar6.dvicCardSummaryDescription) != null) {
            Context contextRequireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
            textView4.setText(f0.j(contextRequireContext6, "payment_save_dvic_header", new Object[0]));
        }
        np.p pVar7 = get_binding();
        if (pVar7 != null && (textView3 = pVar7.creditCardSummaryDescription) != null) {
            Context contextRequireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
            textView3.setContentDescription(f0.d(contextRequireContext7, "payment_credit_header_content"));
        }
        np.p pVar8 = get_binding();
        if (pVar8 != null && (textView2 = pVar8.giftCardSummaryDescription) != null) {
            Context contextRequireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "requireContext(...)");
            textView2.setContentDescription(f0.d(contextRequireContext8, "payment_disney_gift_card_content"));
        }
        np.p pVar9 = get_binding();
        if (pVar9 != null && (textView = pVar9.rewardsCardSummaryDescription) != null) {
            Context contextRequireContext9 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext9, "requireContext(...)");
            textView.setContentDescription(f0.d(contextRequireContext9, "payment_rewards_card_content"));
        }
        np.p pVar10 = get_binding();
        if (pVar10 != null && (linearLayout3 = pVar10.creditCardSelectionLayout) != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: p30.p8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.q.v2(this.a, view);
                }
            });
        }
        np.p pVar11 = get_binding();
        if (pVar11 != null && (linearLayout2 = pVar11.rewardsCardOuterLayout) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: p30.q8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.q.w2(this.a, view);
                }
            });
        }
        np.p pVar12 = get_binding();
        if (pVar12 != null && (linearLayout = pVar12.giftCardSelectionLayout) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.r8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.q.x2(this.a, view);
                }
            });
        }
        D2();
        b bVar2 = this.paymentOptionsNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
            bVar2 = null;
        }
        bVar2.a(n30.c.checkoutpayment, MapsKt.emptyMap());
        b bVar3 = this.paymentOptionsNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentOptionsNavigationListener");
        } else {
            bVar = bVar3;
        }
        bVar.c(false);
        if (this.launchingCcForm) {
            return;
        }
        t30.e eVar = t30.e.INSTANCE;
        if (eVar.G()) {
            return;
        }
        if (eVar.M() || eVar.L()) {
            this.launchingCcForm = true;
            eVar.m0(false);
            y2();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.p.c(inflater, container, false);
        np.p pVar = get_binding();
        if (pVar != null) {
            return pVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final v30.d t2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
