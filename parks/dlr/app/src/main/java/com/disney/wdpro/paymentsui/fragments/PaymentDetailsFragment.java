package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\b\b*\u0001B\u0018\u00002\u00020\u00012\u00020\u0002:\u0001HB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010>\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u0004\u0018\u00010-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/OnBackPressedListener;", "<init>", "()V", "", "setUpView", "verifyAndLoadCards", "", "balanceDue", "adjustBalanceLabel", "(D)V", "loadCards", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cardsToBeUsed", "", "shouldDisplayAddPayBtn", "(Ljava/util/List;)Z", "dvicOnClick", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "card", "creditOnClick", "(Lcom/disney/wdpro/payments/models/Session;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "giftOnClick", "rewardsOnClick", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "inject", "onBackPressed", "()Z", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lrm/n;", "_binding", "Lrm/n;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "onPaymentDetailsNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "", "analyticsContextMap", "Ljava/util/Map;", "haveBackUp", "Z", "com/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$creditTileViewListener$1", "creditTileViewListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$creditTileViewListener$1;", "getBinding", "()Lrm/n;", "binding", "OnPaymentDetailsNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPaymentDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentDetailsFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n52#2:302\n25#2,11:303\n1869#3,2:314\n1761#3,3:316\n*S KotlinDebug\n*F\n+ 1 PaymentDetailsFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment\n*L\n77#1:302\n78#1:303,11\n198#1:314,2\n212#1:316,3\n*E\n"})
public final class PaymentDetailsFragment extends com.disney.wdpro.commons.f implements OnBackPressedListener {

    @Nullable
    private rm.n _binding;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @NotNull
    private final PaymentDetailsFragment$creditTileViewListener$1 creditTileViewListener = new CreditCardTileView.TileViewListener() { // from class: com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment$creditTileViewListener$1

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CardTypeEnum.values().length];
                try {
                    iArr[CardTypeEnum.DVIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CardTypeEnum.CREDIT_CARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CardTypeEnum.DEBIT_CARD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.paymentsui.view.CreditCardTileView.TileViewListener
        public void onCardSummaryClicked(DisplayCard card) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(card, "card");
            PaymentDetailsFragment.OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.this$0.onPaymentDetailsNavigationListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentDetailsNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                onPaymentDetailsNavigationListener = null;
            }
            onPaymentDetailsNavigationListener.onUserEvent(PaymentsAnalyticsEvent.EditPaymentMethod);
            PaymentViewModel paymentViewModel2 = this.this$0.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            } else {
                paymentViewModel = paymentViewModel2;
            }
            Session session = (Session) paymentViewModel.getSession().getValue();
            if (session != null) {
                PaymentDetailsFragment paymentDetailsFragment = this.this$0;
                CardTypeEnum type = card.getDetails().getType();
                if (type != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i == 1) {
                        paymentDetailsFragment.dvicOnClick();
                        return;
                    }
                    if (i == 2 || i == 3) {
                        paymentDetailsFragment.creditOnClick(session, card);
                    } else if (i == 4) {
                        paymentDetailsFragment.giftOnClick(session, card);
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        paymentDetailsFragment.rewardsOnClick(session, card);
                    }
                }
            }
        }
    };
    private boolean haveBackUp;
    private OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u001f\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\nH&¢\u0006\u0002\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\nH&¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J$\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0013H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment$OnPaymentDetailsNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onUserEvent", "", "editPaymentMethod", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "onLaunchCreditFragmentFromCompact", "it", "Lcom/disney/wdpro/payments/models/Session;", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onLaunchEditDvicFragmentFromDetails", "onReviewOrder", "navigateToWalletFragmentAndCleanStack", "navigateToWalletFragment", "navigateToPaymentOptionsFromPaymentDetails", "navigateToPaymentOptionsFromEmptyPaymentDetails", "navigateToEditGiftCardFromPaymentDetails", "isSecRequired", "", "displayCard", "(Ljava/lang/Boolean;Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "navigateToEditRewardsCardFromPaymentDetails", "updatePaymentHeader", "title", "", "trackAction", "event", "contextMap", "", "isViewCompact", "compact", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentDetailsNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentDetailsNavigationListener.super.onError(str, str2, th);
            }

            @Deprecated
            public static void onLaunchCreditFragmentFromCompact(@NotNull OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener, @NotNull Session session, @Nullable DisplayCard displayCard) {
                Intrinsics.checkNotNullParameter(session, "it");
                OnPaymentDetailsNavigationListener.super.onLaunchCreditFragmentFromCompact(session, displayCard);
            }
        }

        void isViewCompact(boolean compact);

        void navigateToEditGiftCardFromPaymentDetails(@Nullable Boolean isSecRequired, @NotNull DisplayCard displayCard);

        void navigateToEditRewardsCardFromPaymentDetails(@Nullable Boolean isSecRequired, @NotNull DisplayCard displayCard);

        void navigateToPaymentOptionsFromEmptyPaymentDetails();

        void navigateToPaymentOptionsFromPaymentDetails();

        void navigateToWalletFragment();

        void navigateToWalletFragmentAndCleanStack();

        default void onLaunchCreditFragmentFromCompact(@NotNull Session it, @Nullable DisplayCard card) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        void onLaunchEditDvicFragmentFromDetails();

        void onReviewOrder();

        void onUserEvent(@NotNull PaymentsAnalyticsEvent editPaymentMethod);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        void updatePaymentHeader(@NotNull String title);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    private final void adjustBalanceLabel(double balanceDue) {
        TextView textView;
        rm.n nVar;
        TextView textView2;
        Button button;
        boolean z;
        RelativeLayout relativeLayout;
        TextView textView3;
        Button button2;
        RelativeLayout relativeLayout2;
        TextView textView4;
        if (balanceDue > 0.0d) {
            String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_amount_with_dollar_sign", Double.valueOf(balanceDue));
            String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_you_still_have_remaining_to_pay", strPaymentCopy);
            rm.n nVar2 = get_binding();
            if (nVar2 != null && (textView4 = nVar2.amountRemainingToPayMessage) != null) {
                SpannableString spannableString = new SpannableString(strPaymentCopy2);
                spannableString.setSpan(new StyleSpan(1), 15, strPaymentCopy.length() + 15, 18);
                textView4.setText(spannableString);
            }
            rm.n nVar3 = get_binding();
            if (nVar3 != null && (relativeLayout2 = nVar3.addPaymentBtnLayout) != null) {
                relativeLayout2.setVisibility(0);
            }
            rm.n nVar4 = get_binding();
            if (nVar4 == null || (button2 = nVar4.reviewOrderBtn) == null) {
                return;
            }
            button2.setEnabled(false);
            return;
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.getGiftCards().isEmpty()) {
            rm.n nVar5 = get_binding();
            if (nVar5 != null && (textView = nVar5.amountRemainingToPayMessage) != null) {
                textView.setVisibility(8);
            }
        } else {
            rm.n nVar6 = get_binding();
            if (nVar6 != null && (textView3 = nVar6.amountRemainingToPayMessage) != null) {
                SpannableString spannableString2 = new SpannableString(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_your_payments_cover_the_whole_order"));
                spannableString2.setSpan(new StyleSpan(1), 0, 36, 18);
                textView3.setText(spannableString2);
            }
        }
        rm.n nVar7 = get_binding();
        if (nVar7 != null && (relativeLayout = nVar7.addPaymentBtnLayout) != null) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            List<DisplayCard> storedValueCards = paymentViewModel2.getStoredValueCards();
            PaymentViewModel paymentViewModel3 = this.paymentViewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel3 = null;
            }
            relativeLayout.setVisibility(shouldDisplayAddPayBtn(CollectionsKt.plus(storedValueCards, paymentViewModel3.getCreditCards())) ? 0 : 8);
        }
        rm.n nVar8 = get_binding();
        if (nVar8 != null && (button = nVar8.reviewOrderBtn) != null) {
            PaymentViewModel paymentViewModel4 = this.paymentViewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel4 = null;
            }
            if (CardHelperKt.needBackupCard$default(paymentViewModel4, false, 1, null) && this.haveBackUp) {
                z = true;
            } else {
                PaymentViewModel paymentViewModel5 = this.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel5 = null;
                }
                if (CardHelperKt.needBackupCard$default(paymentViewModel5, false, 1, null)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            button.setEnabled(z);
        }
        PaymentViewModel paymentViewModel6 = this.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        if (!CardHelperKt.needBackupCard$default(paymentViewModel6, false, 1, null) || this.haveBackUp || (nVar = get_binding()) == null || (textView2 = nVar.amountRemainingToPayMessage) == null) {
            return;
        }
        textView2.setVisibility(0);
        SpannableString spannableString3 = new SpannableString(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remaining_balance_backup_required"));
        spannableString3.setSpan(new StyleSpan(1), 0, 16, 18);
        textView2.setText(spannableString3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void creditOnClick(Session session, DisplayCard card) {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, PaymentsAnalyticsEventKt.CREDIT_PAYMENT_TYPE));
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.isCardPresentInWallet(card)) {
            OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
            if (onPaymentDetailsNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            } else {
                onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
            }
            onPaymentDetailsNavigationListener2.navigateToWalletFragment();
            return;
        }
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener4 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener4;
        }
        onPaymentDetailsNavigationListener2.onLaunchCreditFragmentFromCompact(session, card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dvicOnClick() {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, PaymentsAnalyticsEventKt.DVIC_PAYMENT_TYPE));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.onLaunchEditDvicFragmentFromDetails();
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.n get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void giftOnClick(Session session, DisplayCard card) {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, PaymentsAnalyticsEventKt.GIFT_PAYMENT_TYPE));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToEditGiftCardFromPaymentDetails((Boolean) session.getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_GIFT_CARD_EAN), card);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    private final void loadCards() {
        RelativeLayout relativeLayout;
        String walletLogo;
        ImageView imageView;
        boolean z;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List<DisplayCard> storedValueCards = paymentViewModel.getStoredValueCards();
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel2 = null;
        }
        List<DisplayCard> listPlus = CollectionsKt.plus(storedValueCards, paymentViewModel2.getCreditCards());
        rm.n nVar = get_binding();
        if (nVar != null && (linearLayout2 = nVar.creditCardContainer) != null) {
            linearLayout2.removeAllViews();
        }
        List<DisplayCard> list = listPlus;
        for (DisplayCard displayCard : CollectionsKt.sortedWith(list, new DisplayCardComparator(false, 1, null))) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            CreditCardTileView creditCardTileView = new CreditCardTileView(rVarRequireActivity, null);
            creditCardTileView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            if (displayCard.getDetails().getType() != CardTypeEnum.CREDIT_CARD) {
                z = false;
            } else {
                PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                if (CardHelperKt.needBackupCard(paymentViewModel3, false)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            displayCard.getDetails().setBackup(z);
            this.haveBackUp = z;
            CreditCardTileView.updateView$default(creditCardTileView, displayCard, false, z, 2, null);
            creditCardTileView.setTileViewListener(this.creditTileViewListener);
            rm.n nVar2 = get_binding();
            if (nVar2 != null && (linearLayout = nVar2.creditCardContainer) != null) {
                linearLayout.addView(creditCardTileView);
            }
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        if (contentCopyData != null && (walletLogo = ContentCopyHelperKt.getWalletLogo(contentCopyData)) != null && cardValidator.getFinancialSettingsHelper().getShowWallet() && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayCard) it.next()).isCardOnFile()) {
                    rm.n nVar3 = get_binding();
                    if (nVar3 != null && (imageView = nVar3.walletLogo) != null) {
                        ImageDownloaderUtilKt.getIcon(imageView, walletLogo);
                        break;
                    } else {
                        break;
                        break;
                    }
                }
            }
        }
        rm.n nVar4 = get_binding();
        if (nVar4 == null || (relativeLayout = nVar4.addPaymentBtnLayout) == null) {
            return;
        }
        relativeLayout.setVisibility(shouldDisplayAddPayBtn(listPlus) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rewardsOnClick(Session session, DisplayCard card) {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.SelectPaymentMethod, PaymentsAnalyticsExtensionsKt.getClearMapWithSelectedPaymentMethod(this.analyticsContextMap, PaymentsAnalyticsEventKt.REWARDS_PAYMENT_TYPE));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToEditRewardsCardFromPaymentDetails((Boolean) session.getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_REWARDS_CARD_SECURITY_CODE), card);
    }

    private final void setUpView() {
        Button button;
        Button button2;
        Button button3;
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        PaymentViewModel.coverRemainingBalanceWithCreditCard$default(paymentViewModel, false, 1, null);
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel2 = null;
        }
        paymentViewModel2.getDisplayStoredValue().observe(getViewLifecycleOwner(), new PaymentDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.w7
            public final Object invoke(Object obj) {
                return PaymentDetailsFragment.setUpView$lambda$0(this.a, (List) obj);
            }
        }));
        PaymentViewModel paymentViewModel3 = this.paymentViewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel3 = null;
        }
        paymentViewModel3.getDisplayCreditCards().observe(getViewLifecycleOwner(), new PaymentDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.x7
            public final Object invoke(Object obj) {
                return PaymentDetailsFragment.setUpView$lambda$1(this.a, (List) obj);
            }
        }));
        rm.n nVar = get_binding();
        if (nVar != null && (button3 = nVar.addPaymentButton) != null) {
            button3.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_payment_header"));
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.y7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentDetailsFragment.setUpView$lambda$2$0(this.a, view);
                }
            });
        }
        rm.n nVar2 = get_binding();
        if (nVar2 != null && (button2 = nVar2.reviewOrderBtn) != null) {
            button2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_review"));
        }
        rm.n nVar3 = get_binding();
        if (nVar3 != null && (button = nVar3.reviewOrderBtn) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.z7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentDetailsFragment.setUpView$lambda$3(this.a, view);
                }
            });
        }
        PaymentViewModel paymentViewModel4 = this.paymentViewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel4 = null;
        }
        paymentViewModel4.remainingAmountToPay().observe(getViewLifecycleOwner(), new PaymentDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.a8
            public final Object invoke(Object obj) {
                return PaymentDetailsFragment.setUpView$lambda$4(this.a, (Double) obj);
            }
        }));
        PaymentViewModel paymentViewModel5 = this.paymentViewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel5 = null;
        }
        paymentViewModel5.getOrderTotalRemainingAmount().observe(getViewLifecycleOwner(), new PaymentDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.b8
            public final Object invoke(Object obj) {
                return PaymentDetailsFragment.setUpView$lambda$5(this.a, (Double) obj);
            }
        }));
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener2;
        }
        onPaymentDetailsNavigationListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_payment_details"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0(PaymentDetailsFragment paymentDetailsFragment, List list) {
        PaymentViewModel paymentViewModel = paymentDetailsFragment.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentDetailsFragment.verifyAndLoadCards();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$1(PaymentDetailsFragment paymentDetailsFragment, List list) {
        PaymentViewModel paymentViewModel = paymentDetailsFragment.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentDetailsFragment.verifyAndLoadCards();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$2$0(PaymentDetailsFragment paymentDetailsFragment, View view) {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = paymentDetailsFragment.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.AddPayment, MapsKt.emptyMap());
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = paymentDetailsFragment.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.navigateToPaymentOptionsFromPaymentDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpView$lambda$3(PaymentDetailsFragment paymentDetailsFragment, View view) {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = paymentDetailsFragment.onPaymentDetailsNavigationListener;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = null;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentReviewPaymentDetails, MapsKt.emptyMap());
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = paymentDetailsFragment.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
        } else {
            onPaymentDetailsNavigationListener2 = onPaymentDetailsNavigationListener3;
        }
        onPaymentDetailsNavigationListener2.onReviewOrder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$4(PaymentDetailsFragment paymentDetailsFragment, Double d) {
        TextView textView;
        paymentDetailsFragment.verifyAndLoadCards();
        Intrinsics.checkNotNull(d);
        paymentDetailsFragment.adjustBalanceLabel(d.doubleValue());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PaymentViewModel paymentViewModel = paymentDetailsFragment.paymentViewModel;
        CharSequence text = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = paymentDetailsFragment.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        rm.n nVar = paymentDetailsFragment.get_binding();
        if (nVar != null && (textView = nVar.amountRemainingToPayMessage) != null) {
            text = textView.getText();
        }
        PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithPaymentDetails(linkedHashMap, paymentViewModel, onPaymentDetailsNavigationListener, String.valueOf(text));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$5(PaymentDetailsFragment paymentDetailsFragment, Double d) {
        Intrinsics.checkNotNull(d);
        paymentDetailsFragment.adjustBalanceLabel(d.doubleValue());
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
    private final boolean shouldDisplayAddPayBtn(List<DisplayCard> cardsToBeUsed) {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        int iHowManyOfWhatType;
        PaymentViewModel paymentViewModel3;
        int size;
        PaymentViewModel paymentViewModel4;
        PaymentViewModel paymentViewModel5;
        PaymentViewModel paymentViewModel6 = this.paymentViewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel6 = null;
        }
        Double d = (Double) paymentViewModel6.remainingAmountToPay().getValue();
        if (d == null || DoubleExtensionsKt.isNotPositive(d)) {
            paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null) || this.haveBackUp) {
                return false;
            }
        } else {
            PaymentViewModel paymentViewModel7 = this.paymentViewModel;
            if (paymentViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel7 = null;
            }
            int iHowManyOfWhatType2 = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) paymentViewModel7.getDisplayStoredValue().getValue(), IssuerNameEnum.GC);
            PaymentViewModel paymentViewModel8 = this.paymentViewModel;
            if (paymentViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel8 = null;
            }
            if (iHowManyOfWhatType2 < paymentViewModel8.getCardCountLimit().getGift()) {
                paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel2 = null;
                }
                iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) paymentViewModel2.getDisplayStoredValue().getValue(), IssuerNameEnum.SV);
                paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                if (iHowManyOfWhatType < paymentViewModel3.getCardCountLimit().getRewards()) {
                    size = cardsToBeUsed.size();
                    paymentViewModel4 = this.paymentViewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel4 = null;
                    }
                    if (size >= paymentViewModel4.getCardCountLimit().getTotal()) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                } else {
                    paymentViewModel5 = this.paymentViewModel;
                    if (paymentViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel5 = null;
                    }
                    if (paymentViewModel5.getCardCountLimit().getGift() == 0) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                    size = cardsToBeUsed.size();
                    paymentViewModel4 = this.paymentViewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel4 = null;
                    }
                    if (size >= paymentViewModel4.getCardCountLimit().getTotal()) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                }
            } else {
                PaymentViewModel paymentViewModel9 = this.paymentViewModel;
                if (paymentViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel9 = null;
                }
                if (paymentViewModel9.getCardCountLimit().getGift() != 0) {
                    paymentViewModel = this.paymentViewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel = null;
                    }
                    if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                    }
                    return false;
                }
                paymentViewModel2 = this.paymentViewModel;
                if (paymentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel2 = null;
                }
                iHowManyOfWhatType = DisplayCardExtensionsKt.howManyOfWhatType((List<DisplayCard>) paymentViewModel2.getDisplayStoredValue().getValue(), IssuerNameEnum.SV);
                paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                if (iHowManyOfWhatType < paymentViewModel3.getCardCountLimit().getRewards()) {
                    size = cardsToBeUsed.size();
                    paymentViewModel4 = this.paymentViewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel4 = null;
                    }
                    if (size >= paymentViewModel4.getCardCountLimit().getTotal()) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                } else {
                    paymentViewModel5 = this.paymentViewModel;
                    if (paymentViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel5 = null;
                    }
                    if (paymentViewModel5.getCardCountLimit().getGift() == 0) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                    size = cardsToBeUsed.size();
                    paymentViewModel4 = this.paymentViewModel;
                    if (paymentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel4 = null;
                    }
                    if (size >= paymentViewModel4.getCardCountLimit().getTotal()) {
                        paymentViewModel = this.paymentViewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                            paymentViewModel = null;
                        }
                        if (CardHelperKt.needBackupCard$default(paymentViewModel, false, 1, null)) {
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final void verifyAndLoadCards() {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        List list = (List) paymentViewModel.getDisplayCreditCards().getValue();
        if (list != null && list.isEmpty()) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            List list2 = (List) paymentViewModel2.getDisplayStoredValueCards$dpay_ui_release().getValue();
            if (list2 != null && list2.isEmpty()) {
                PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                if (paymentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel3 = null;
                }
                if (paymentViewModel3.shouldDisplayWalletFromPaymentDetails()) {
                    OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener2 = this.onPaymentDetailsNavigationListener;
                    if (onPaymentDetailsNavigationListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                    } else {
                        onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener2;
                    }
                    onPaymentDetailsNavigationListener.navigateToWalletFragmentAndCleanStack();
                    return;
                }
                OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener3 = this.onPaymentDetailsNavigationListener;
                if (onPaymentDetailsNavigationListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
                } else {
                    onPaymentDetailsNavigationListener = onPaymentDetailsNavigationListener3;
                }
                onPaymentDetailsNavigationListener.navigateToPaymentOptionsFromEmptyPaymentDetails();
                return;
            }
        }
        loadCards();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public final void inject() {
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
        OnPaymentDetailsNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof OnPaymentDetailsNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + OnPaymentDetailsNavigationListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof OnPaymentDetailsNavigationListener)) {
                throw new RuntimeException(getContext() + " must implement " + OnPaymentDetailsNavigationListener.class.getSimpleName());
            }
            OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListenerRequireActivity = requireActivity();
            if (onPaymentDetailsNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment.OnPaymentDetailsNavigationListener");
            }
            parentFragment = onPaymentDetailsNavigationListenerRequireActivity;
        }
        this.onPaymentDetailsNavigationListener = parentFragment;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        setUpView();
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.isViewCompact(false);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.OnBackPressedListener
    public boolean onBackPressed() {
        OnPaymentDetailsNavigationListener onPaymentDetailsNavigationListener = this.onPaymentDetailsNavigationListener;
        if (onPaymentDetailsNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentDetailsNavigationListener");
            onPaymentDetailsNavigationListener = null;
        }
        onPaymentDetailsNavigationListener.onReviewOrder();
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.n.c(inflater, container, false);
        rm.n nVar = get_binding();
        if (nVar != null) {
            return nVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }
}
