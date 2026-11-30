package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b*\u00019\u0018\u00002\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0004\u0018\u00010+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/n;", "Lcom/disney/wdpro/commons/f;", "", "<init>", "()V", "", "J2", "R2", "", "balanceDue", "B2", "(D)V", "H2", "", "Lr30/b;", "cardsToBeUsed", "", "Q2", "(Ljava/util/List;)Z", "D2", "Lcom/disney/wdpro/payments/models/n;", "session", "card", "C2", "(Lcom/disney/wdpro/payments/models/n;Lr30/b;)V", "G2", "I2", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "inject", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lnp/n;", "_binding", "Lnp/n;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Lcom/disney/wdpro/paymentsui/fragments/n$a;", "onPaymentDetailsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/n$a;", "", "analyticsContextMap", "Ljava/util/Map;", "haveBackUp", "Z", "com/disney/wdpro/paymentsui/fragments/n$b", "creditTileViewListener", "Lcom/disney/wdpro/paymentsui/fragments/n$b;", "E2", "()Lnp/n;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "F2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentDetailsFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n52#2:302\n25#2,11:303\n1869#3,2:314\n1761#3,3:316\n*S KotlinDebug\n*F\n+ 1 PaymentDetailsFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment\n*L\n77#1:302\n78#1:303,11\n198#1:314,2\n212#1:316,3\n*E\n"})
public final class n extends com.disney.wdpro.commons.f {
    private np.n _binding;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final b creditTileViewListener = new b();
    private boolean haveBackUp;
    private a onPaymentDetailsNavigationListener;
    private v30.c paymentViewModel;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u000eJ!\u0010\u0017\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00022\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0014H&¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/n$a;", "Lt30/v;", "Ln30/c;", "editPaymentMethod", "", "o", "(Ln30/c;)V", "Lcom/disney/wdpro/payments/models/n;", "it", "Lr30/b;", "card", "N", "(Lcom/disney/wdpro/payments/models/n;Lr30/b;)V", "S0", "()V", "R1", "n", "u", "W", "Q", "", "isSecRequired", "displayCard", "e2", "(Ljava/lang/Boolean;Lr30/b;)V", "e1", "", "title", "b", "(Ljava/lang/String;)V", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "compact", "c", "(Z)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a extends v {
        default void N(com.disney.wdpro.payments.models.n it, DisplayCard card) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        void Q();

        void R1();

        void S0();

        void W();

        void a(n30.c event, Map<String, String> contextMap);

        void b(String title);

        void c(boolean compact);

        void e1(Boolean isSecRequired, DisplayCard displayCard);

        void e2(Boolean isSecRequired, DisplayCard displayCard);

        void n();

        void o(n30.c editPaymentMethod);

        void u();
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/fragments/n$b", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;", "Lr30/b;", "card", "", "b", "(Lr30/b;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b implements CreditCardTileView.a {

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[g30.a.values().length];
                try {
                    iArr[g30.a.DVIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g30.a.CREDIT_CARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[g30.a.DEBIT_CARD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[g30.a.GIFT_CARD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[g30.a.REWARDS_CARD.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardTileView.a
        public void b(DisplayCard card) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(card, "card");
            a aVar = n.this.onPaymentDetailsNavigationListener;
            v30.c cVar = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                aVar = null;
            }
            aVar.o(n30.c.EditPaymentMethod);
            v30.c cVar2 = n.this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar = cVar2;
            }
            com.disney.wdpro.payments.models.n nVar = (com.disney.wdpro.payments.models.n) cVar.A0().getValue();
            if (nVar != null) {
                n nVar2 = n.this;
                g30.a aVarE = card.getDetails().e();
                if (aVarE != null) {
                    int i = a.$EnumSwitchMapping$0[aVarE.ordinal()];
                    if (i == 1) {
                        nVar2.D2();
                        return;
                    }
                    if (i == 2 || i == 3) {
                        nVar2.C2(nVar, card);
                    } else if (i == 4) {
                        nVar2.G2(nVar, card);
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        nVar2.I2(nVar, card);
                    }
                }
            }
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    private final void B2(double balanceDue) {
        TextView textView;
        np.n nVar;
        TextView textView2;
        Button button;
        boolean z;
        RelativeLayout relativeLayout;
        TextView textView3;
        Button button2;
        RelativeLayout relativeLayout2;
        TextView textView4;
        if (balanceDue > 0.0d) {
            String strG = f0.g(this, "payment_amount_with_dollar_sign", Double.valueOf(balanceDue));
            String strG2 = f0.g(this, "payment_you_still_have_remaining_to_pay", strG);
            np.n nVar2 = get_binding();
            if (nVar2 != null && (textView4 = nVar2.amountRemainingToPayMessage) != null) {
                SpannableString spannableString = new SpannableString(strG2);
                spannableString.setSpan(new StyleSpan(1), 15, strG.length() + 15, 18);
                textView4.setText(spannableString);
            }
            np.n nVar3 = get_binding();
            if (nVar3 != null && (relativeLayout2 = nVar3.addPaymentBtnLayout) != null) {
                relativeLayout2.setVisibility(0);
            }
            np.n nVar4 = get_binding();
            if (nVar4 == null || (button2 = nVar4.reviewOrderBtn) == null) {
                return;
            }
            button2.setEnabled(false);
            return;
        }
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.l0().isEmpty()) {
            np.n nVar5 = get_binding();
            if (nVar5 != null && (textView = nVar5.amountRemainingToPayMessage) != null) {
                textView.setVisibility(8);
            }
        } else {
            np.n nVar6 = get_binding();
            if (nVar6 != null && (textView3 = nVar6.amountRemainingToPayMessage) != null) {
                SpannableString spannableString2 = new SpannableString(f0.f(this, "payment_your_payments_cover_the_whole_order"));
                spannableString2.setSpan(new StyleSpan(1), 0, 36, 18);
                textView3.setText(spannableString2);
            }
        }
        np.n nVar7 = get_binding();
        if (nVar7 != null && (relativeLayout = nVar7.addPaymentBtnLayout) != null) {
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            List<DisplayCard> listF0 = cVar2.F0();
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            relativeLayout.setVisibility(Q2(CollectionsKt.plus(listF0, cVar3.g0())) ? 0 : 8);
        }
        np.n nVar8 = get_binding();
        if (nVar8 != null && (button = nVar8.reviewOrderBtn) != null) {
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            if (t30.d.x(cVar4, false, 1, null) && this.haveBackUp) {
                z = true;
            } else {
                v30.c cVar5 = this.paymentViewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar5 = null;
                }
                if (t30.d.x(cVar5, false, 1, null)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            button.setEnabled(z);
        }
        v30.c cVar6 = this.paymentViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar6 = null;
        }
        if (!t30.d.x(cVar6, false, 1, null) || this.haveBackUp || (nVar = get_binding()) == null || (textView2 = nVar.amountRemainingToPayMessage) == null) {
            return;
        }
        textView2.setVisibility(0);
        SpannableString spannableString3 = new SpannableString(f0.f(this, "payment_remaining_balance_backup_required"));
        spannableString3.setSpan(new StyleSpan(1), 0, 16, 18);
        textView2.setText(spannableString3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C2(com.disney.wdpro.payments.models.n session, DisplayCard card) {
        a aVar = this.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.SelectPaymentMethod, g0.l(this.analyticsContextMap, "CreditCard"));
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.Q0(card)) {
            a aVar3 = this.onPaymentDetailsNavigationListener;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            } else {
                aVar2 = aVar3;
            }
            aVar2.u();
            return;
        }
        a aVar4 = this.onPaymentDetailsNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar4;
        }
        aVar2.N(session, card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D2() {
        a aVar = this.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.SelectPaymentMethod, g0.l(this.analyticsContextMap, "DVICCard"));
        a aVar3 = this.onPaymentDetailsNavigationListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.S0();
    }

    /* JADX INFO: renamed from: E2, reason: from getter */
    private final np.n get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G2(com.disney.wdpro.payments.models.n session, DisplayCard card) {
        a aVar = this.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.SelectPaymentMethod, g0.l(this.analyticsContextMap, "GiftCard"));
        a aVar3 = this.onPaymentDetailsNavigationListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.e2((Boolean) session.b().get("REQUIRE_GIFT_CARD_EAN"), card);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    private final void H2() {
        RelativeLayout relativeLayout;
        boolean z;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List<DisplayCard> listF0 = cVar.F0();
        v30.c cVar2 = this.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        List<DisplayCard> listPlus = CollectionsKt.plus(listF0, cVar2.g0());
        np.n nVar = get_binding();
        if (nVar != null && (linearLayout2 = nVar.creditCardContainer) != null) {
            linearLayout2.removeAllViews();
        }
        for (DisplayCard displayCard : CollectionsKt.sortedWith(listPlus, new t30.i(false, 1, null))) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            CreditCardTileView creditCardTileView = new CreditCardTileView(rVarRequireActivity, null);
            creditCardTileView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            if (displayCard.getDetails().e() != g30.a.CREDIT_CARD) {
                z = false;
            } else {
                v30.c cVar3 = this.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar3 = null;
                }
                if (t30.d.w(cVar3, false)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            displayCard.getDetails().F(z);
            this.haveBackUp = z;
            CreditCardTileView.g(creditCardTileView, displayCard, false, z, 2, null);
            creditCardTileView.setTileViewListener(this.creditTileViewListener);
            np.n nVar2 = get_binding();
            if (nVar2 != null && (linearLayout = nVar2.creditCardContainer) != null) {
                linearLayout.addView(creditCardTileView);
            }
        }
        t30.e.INSTANCE.p();
        np.n nVar3 = get_binding();
        if (nVar3 == null || (relativeLayout = nVar3.addPaymentBtnLayout) == null) {
            return;
        }
        relativeLayout.setVisibility(Q2(listPlus) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I2(com.disney.wdpro.payments.models.n session, DisplayCard card) {
        a aVar = this.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.SelectPaymentMethod, g0.l(this.analyticsContextMap, "RewardRedemptionCard"));
        a aVar3 = this.onPaymentDetailsNavigationListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.e1((Boolean) session.b().get("REQUIRE_REWARDS_CARD_SECURITY_CODE"), card);
    }

    private final void J2() {
        Button button;
        Button button2;
        Button button3;
        v30.c cVar = this.paymentViewModel;
        a aVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        v30.c.W(cVar, false, 1, null);
        v30.c cVar2 = this.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        cVar2.i0().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p30.x7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.n.K2(this.a, (List) obj);
            }
        }));
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        cVar3.h0().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p30.y7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.n.L2(this.a, (List) obj);
            }
        }));
        np.n nVar = get_binding();
        if (nVar != null && (button3 = nVar.addPaymentButton) != null) {
            button3.setText(f0.f(this, "payment_add_payment_header"));
            button3.setOnClickListener(new View.OnClickListener() { // from class: p30.z7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.n.M2(this.a, view);
                }
            });
        }
        np.n nVar2 = get_binding();
        if (nVar2 != null && (button2 = nVar2.reviewOrderBtn) != null) {
            button2.setText(f0.f(this, "payment_review"));
        }
        np.n nVar3 = get_binding();
        if (nVar3 != null && (button = nVar3.reviewOrderBtn) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p30.a8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.n.N2(this.a, view);
                }
            });
        }
        v30.c cVar4 = this.paymentViewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar4 = null;
        }
        cVar4.h1().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p30.b8
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.n.O2(this.a, (Double) obj);
            }
        }));
        v30.c cVar5 = this.paymentViewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar5 = null;
        }
        cVar5.q0().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: p30.c8
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.n.P2(this.a, (Double) obj);
            }
        }));
        a aVar2 = this.onPaymentDetailsNavigationListener;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar = aVar2;
        }
        aVar.b(f0.f(this, "payment_payment_details"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(n nVar, List list) {
        v30.c cVar = nVar.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            nVar.R2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L2(n nVar, List list) {
        v30.c cVar = nVar.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            nVar.R2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(n nVar, View view) {
        a aVar = nVar.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.AddPayment, MapsKt.emptyMap());
        a aVar3 = nVar.onPaymentDetailsNavigationListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(n nVar, View view) {
        a aVar = nVar.onPaymentDetailsNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.CheckoutPaymentReviewPaymentDetails, MapsKt.emptyMap());
        a aVar3 = nVar.onPaymentDetailsNavigationListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.R1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(n nVar, Double d) {
        TextView textView;
        nVar.R2();
        Intrinsics.checkNotNull(d);
        nVar.B2(d.doubleValue());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        v30.c cVar = nVar.paymentViewModel;
        CharSequence text = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        a aVar = nVar.onPaymentDetailsNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        np.n nVar2 = nVar.get_binding();
        if (nVar2 != null && (textView = nVar2.amountRemainingToPayMessage) != null) {
            text = textView.getText();
        }
        g0.c(linkedHashMap, cVar, aVar, String.valueOf(text));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(n nVar, Double d) {
        Intrinsics.checkNotNull(d);
        nVar.B2(d.doubleValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    private final boolean Q2(List<DisplayCard> cardsToBeUsed) {
        v30.c cVar;
        v30.c cVar2;
        int iF;
        v30.c cVar3;
        int size;
        v30.c cVar4;
        v30.c cVar5;
        v30.c cVar6 = this.paymentViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar6 = null;
        }
        Double d = (Double) cVar6.h1().getValue();
        if (d == null || t30.k.b(d)) {
            cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            if (t30.d.x(cVar, false, 1, null) || this.haveBackUp) {
                return false;
            }
        } else {
            v30.c cVar7 = this.paymentViewModel;
            if (cVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar7 = null;
            }
            int iF2 = t30.j.f((List) cVar7.i0().getValue(), g30.b.GC);
            v30.c cVar8 = this.paymentViewModel;
            if (cVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar8 = null;
            }
            if (iF2 < cVar8.b0().b()) {
                cVar2 = this.paymentViewModel;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar2 = null;
                }
                iF = t30.j.f((List) cVar2.i0().getValue(), g30.b.SV);
                cVar3 = this.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar3 = null;
                }
                if (iF < cVar3.b0().c()) {
                    size = cardsToBeUsed.size();
                    cVar4 = this.paymentViewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar4 = null;
                    }
                    if (size >= cVar4.b0().f()) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                } else {
                    cVar5 = this.paymentViewModel;
                    if (cVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar5 = null;
                    }
                    if (cVar5.b0().b() == 0) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                    size = cardsToBeUsed.size();
                    cVar4 = this.paymentViewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar4 = null;
                    }
                    if (size >= cVar4.b0().f()) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                }
            } else {
                v30.c cVar9 = this.paymentViewModel;
                if (cVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar9 = null;
                }
                if (cVar9.b0().b() != 0) {
                    cVar = this.paymentViewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar = null;
                    }
                    if (t30.d.x(cVar, false, 1, null)) {
                    }
                    return false;
                }
                cVar2 = this.paymentViewModel;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar2 = null;
                }
                iF = t30.j.f((List) cVar2.i0().getValue(), g30.b.SV);
                cVar3 = this.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar3 = null;
                }
                if (iF < cVar3.b0().c()) {
                    size = cardsToBeUsed.size();
                    cVar4 = this.paymentViewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar4 = null;
                    }
                    if (size >= cVar4.b0().f()) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                } else {
                    cVar5 = this.paymentViewModel;
                    if (cVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar5 = null;
                    }
                    if (cVar5.b0().b() == 0) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                    size = cardsToBeUsed.size();
                    cVar4 = this.paymentViewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar4 = null;
                    }
                    if (size >= cVar4.b0().f()) {
                        cVar = this.paymentViewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                            cVar = null;
                        }
                        if (t30.d.x(cVar, false, 1, null)) {
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final void R2() {
        v30.c cVar = this.paymentViewModel;
        a aVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List list = (List) cVar.h0().getValue();
        if (list != null && list.isEmpty()) {
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            List list2 = (List) cVar2.j0().getValue();
            if (list2 != null && list2.isEmpty()) {
                v30.c cVar3 = this.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar3 = null;
                }
                if (cVar3.u1()) {
                    a aVar2 = this.onPaymentDetailsNavigationListener;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                    } else {
                        aVar = aVar2;
                    }
                    aVar.n();
                    return;
                }
                a aVar3 = this.onPaymentDetailsNavigationListener;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                } else {
                    aVar = aVar3;
                }
                aVar.Q();
                return;
            }
        }
        H2();
    }

    public final v30.d F2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final void inject() {
        F2();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof a)) {
                throw new RuntimeException("Parent fragment must implement " + a.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof a)) {
                throw new RuntimeException(getContext() + " must implement " + a.class.getSimpleName());
            }
            a aVarRequireActivity = requireActivity();
            if (aVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener");
            }
            parentFragment = aVarRequireActivity;
        }
        this.onPaymentDetailsNavigationListener = parentFragment;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        J2();
        a aVar = this.onPaymentDetailsNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            aVar = null;
        }
        aVar.c(false);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.n.c(inflater, container, false);
        np.n nVar = get_binding();
        if (nVar != null) {
            return nVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
