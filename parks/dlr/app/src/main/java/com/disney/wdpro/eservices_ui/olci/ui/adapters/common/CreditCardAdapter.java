package com.disney.wdpro.eservices_ui.olci.ui.adapters.common;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.databinding.AddCreditCardSectionBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.ExpandedCollapsedAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.support.widget.ExpandableView;
import h70.g;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u0000 )2\u00020\u0001:\u0003'()B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001c\u0010\u001a\u001a\u00020\u00192\n\u0010\b\u001a\u00060\tR\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cH\u0004J\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u0006\u0010!\u001a\u00020\u0019J\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001cJ\u0010\u0010$\u001a\u00020\u00192\b\u0010%\u001a\u0004\u0018\u00010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0018\u00010\tR\u00020\u0000X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "creditCardAdapterListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "holder", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder;", "getHolder", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder;", "setHolder", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder;)V", "expandedCollapsedAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "paymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "setPaymentFragment", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;)V", "setCreditCardAdapterListener", "", "bindViewHolder", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "requestFocus", "setFragmentManager", "showDpayView", "showCreditCardView", "processCards", "reloadPaymentFragment", "olciViewModel", "updateCreditCardNorgi", "settlementDetailInfo", "", "CreditCardViewHolder", "CreditCardAdapterListener", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CreditCardAdapter {
    private static final float ALPHA_DISABLED = 0.3f;

    @NotNull
    private final Context context;

    @Nullable
    private CreditCardAdapterListener creditCardAdapterListener;

    @NotNull
    private final ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate;

    @Nullable
    private FragmentManager fragmentManager;

    @Nullable
    private CreditCardViewHolder holder;

    @Nullable
    private PaymentFragment paymentFragment;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "", "onUseDifferentCard", "", "onViewPaymentDetailsExpanded", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CreditCardAdapterListener {
        void onUseDifferentCard();

        void onViewPaymentDetailsExpanded();
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u001bJ\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u001bR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010-\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u0017\u0010/\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u0017\u00101\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b2\u0010*R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0017\u00106\u001a\u0002038\u0006¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/AddCreditCardSectionBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/AddCreditCardSectionBinding;)V", "", "editEnabled", "", "cardType", "cardLastFourDigits", "cardExpirationMonthAccessibility", "cardExpirationYear", "", "setCardDetailsContentDescription", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "text", "showCreditCardDetailsPanel", "(Ljava/lang/String;)V", "setExpandedMessageForNewCard", "setExpandedMessageForExistingCard", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "viewModel", "updateCreditCardDetailsPanel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;)V", "onGlobalLayout", "()V", "replacePaymentFragment", "showDpayView", "hideDpayView", "showCreditCardContainer", "hideCreditCardContainer", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "Lcom/disney/wdpro/support/widget/ExpandableView;", "getExpandableView", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "Landroidx/appcompat/widget/AppCompatTextView;", "title", "Landroidx/appcompat/widget/AppCompatTextView;", "getTitle", "()Landroidx/appcompat/widget/AppCompatTextView;", "shortIntroduction", "getShortIntroduction", "expandedText", "getExpandedText", "cardNumberDetails", "getCardNumberDetails", "useDifferentCardText", "getUseDifferentCardText", "Landroid/view/View;", "addCardDetails", "Landroid/view/View;", "useDifferentCardContainer", "getUseDifferentCardContainer", "()Landroid/view/View;", "Landroid/widget/FrameLayout;", "dPayContainer", "Landroid/widget/FrameLayout;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCreditCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1740#2,3:262\n*S KotlinDebug\n*F\n+ 1 CreditCardAdapter.kt\ncom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardViewHolder\n*L\n214#1:262,3\n*E\n"})
    public final class CreditCardViewHolder extends RecyclerView.g0 implements ViewTreeObserver.OnGlobalLayoutListener {

        @NotNull
        private final View addCardDetails;

        @NotNull
        private final AppCompatTextView cardNumberDetails;

        @NotNull
        private final FrameLayout dPayContainer;

        @NotNull
        private final ExpandableView expandableView;

        @Nullable
        private final AppCompatTextView expandedText;

        @NotNull
        private final AppCompatTextView shortIntroduction;
        final /* synthetic */ CreditCardAdapter this$0;

        @NotNull
        private final AppCompatTextView title;

        @NotNull
        private final View useDifferentCardContainer;

        @NotNull
        private final AppCompatTextView useDifferentCardText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreditCardViewHolder(@NotNull final CreditCardAdapter creditCardAdapter, AddCreditCardSectionBinding addCreditCardSectionBinding) {
            super(addCreditCardSectionBinding.getRoot());
            Intrinsics.checkNotNullParameter(addCreditCardSectionBinding, "binding");
            this.this$0 = creditCardAdapter;
            ExpandableView expandableView = addCreditCardSectionBinding.addCcExpandableView;
            Intrinsics.checkNotNullExpressionValue(expandableView, "addCcExpandableView");
            this.expandableView = expandableView;
            AppCompatTextView appCompatTextView = addCreditCardSectionBinding.addCcHeaderText;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "addCcHeaderText");
            this.title = appCompatTextView;
            AppCompatTextView appCompatTextView2 = addCreditCardSectionBinding.addCcShortIntroductionText;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "addCcShortIntroductionText");
            this.shortIntroduction = appCompatTextView2;
            AppCompatTextView appCompatTextView3 = addCreditCardSectionBinding.addCcCardDetails.addCcTapToUseDifferentCard;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView3, "addCcTapToUseDifferentCard");
            this.useDifferentCardText = appCompatTextView3;
            ((TextView) expandableView.findViewById(g.expandable_view_title)).setTypeface(com.disney.wdpro.support.font.a.e(creditCardAdapter.context));
            expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.d
                public final void a(ExpandableView expandableView2, boolean z) {
                    CreditCardAdapter.CreditCardViewHolder._init_$lambda$0(creditCardAdapter, expandableView2, z);
                }
            });
            AppCompatTextView norgieBodyTextView = new NorgieBodyTextView(((RecyclerView.g0) this).itemView.getContext());
            this.expandedText = norgieBodyTextView;
            norgieBodyTextView.setId(R.id.add_cc_expanded_view_text);
            AppCompatTextView appCompatTextView4 = addCreditCardSectionBinding.addCcCardDetails.cardNumberExpiration;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView4, "cardNumberExpiration");
            this.cardNumberDetails = appCompatTextView4;
            ConstraintLayout root = addCreditCardSectionBinding.addCcCardDetails.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.addCardDetails = root;
            AppCompatTextView appCompatTextView5 = addCreditCardSectionBinding.addCcCardDetails.addCcTapToUseDifferentCard;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView5, "addCcTapToUseDifferentCard");
            this.useDifferentCardContainer = appCompatTextView5;
            FrameLayout frameLayout = addCreditCardSectionBinding.dpayContainer;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "dpayContainer");
            this.dPayContainer = frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(CreditCardAdapter creditCardAdapter, ExpandableView expandableView, boolean z) {
            CreditCardAdapterListener creditCardAdapterListener;
            creditCardAdapter.expandedCollapsedAccessibilityDelegate.setExpanded(!z);
            if (!z || creditCardAdapter.creditCardAdapterListener == null || (creditCardAdapterListener = creditCardAdapter.creditCardAdapterListener) == null) {
                return;
            }
            creditCardAdapterListener.onViewPaymentDetailsExpanded();
        }

        @NotNull
        public final AppCompatTextView getCardNumberDetails() {
            return this.cardNumberDetails;
        }

        @NotNull
        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }

        @Nullable
        public final AppCompatTextView getExpandedText() {
            return this.expandedText;
        }

        @NotNull
        public final AppCompatTextView getShortIntroduction() {
            return this.shortIntroduction;
        }

        @NotNull
        public final AppCompatTextView getTitle() {
            return this.title;
        }

        @NotNull
        public final View getUseDifferentCardContainer() {
            return this.useDifferentCardContainer;
        }

        @NotNull
        public final AppCompatTextView getUseDifferentCardText() {
            return this.useDifferentCardText;
        }

        public final void hideCreditCardContainer() {
            this.addCardDetails.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.addCardDetails.setVisibility(8);
        }

        public final void hideDpayView() {
            this.dPayContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.dPayContainer.setVisibility(8);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout frameLayout;
            CreditCardViewHolder holder;
            FrameLayout frameLayout2;
            View view;
            View view2;
            CreditCardViewHolder holder2 = this.this$0.getHolder();
            if (holder2 != null && (view = holder2.addCardDetails) != null && view.getVisibility() == 0) {
                CreditCardViewHolder holder3 = this.this$0.getHolder();
                if (holder3 == null || (view2 = holder3.addCardDetails) == null) {
                    return;
                }
                view2.sendAccessibilityEvent(8);
                return;
            }
            CreditCardViewHolder holder4 = this.this$0.getHolder();
            if (holder4 == null || (frameLayout = holder4.dPayContainer) == null || frameLayout.getVisibility() != 0 || (holder = this.this$0.getHolder()) == null || (frameLayout2 = holder.dPayContainer) == null) {
                return;
            }
            frameLayout2.sendAccessibilityEvent(8);
        }

        public final void replacePaymentFragment(@Nullable OlciViewModel viewModel) {
            List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(this.this$0.fragmentManager != null), Boolean.valueOf(this.this$0.getPaymentFragment() != null), Boolean.valueOf(viewModel != null && viewModel.shouldShowDpayView()), Boolean.valueOf(this.this$0.getHolder() != null)});
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                        return;
                    }
                }
            }
            FragmentManager fragmentManager = this.this$0.fragmentManager;
            if ((fragmentManager != null ? fragmentManager.n0(R.id.dpay_container) : null) != null) {
                FragmentManager fragmentManager2 = this.this$0.fragmentManager;
                Intrinsics.checkNotNull(fragmentManager2, "null cannot be cast to non-null type androidx.fragment.app.FragmentManager");
                n0 n0VarR = fragmentManager2.r();
                PaymentFragment paymentFragment = this.this$0.getPaymentFragment();
                Intrinsics.checkNotNull(paymentFragment, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentFragment");
                n0VarR.u(paymentFragment).k();
            }
            FragmentManager fragmentManager3 = this.this$0.fragmentManager;
            Intrinsics.checkNotNull(fragmentManager3, "null cannot be cast to non-null type androidx.fragment.app.FragmentManager");
            n0 n0VarR2 = fragmentManager3.r();
            int i = R.id.dpay_container;
            PaymentFragment paymentFragment2 = this.this$0.getPaymentFragment();
            Intrinsics.checkNotNull(paymentFragment2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.PaymentFragment");
            n0VarR2.b(i, paymentFragment2).i((String) null).k();
        }

        public final void setCardDetailsContentDescription(boolean editEnabled, @Nullable String cardType, @Nullable String cardLastFourDigits, @Nullable String cardExpirationMonthAccessibility, @Nullable String cardExpirationYear) {
            AppCompatTextView appCompatTextView = this.cardNumberDetails;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("", Arrays.copyOf(new Object[]{cardType, cardLastFourDigits, cardExpirationMonthAccessibility, cardExpirationYear}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setContentDescription(str);
        }

        public final void setExpandedMessageForExistingCard(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.expandedText;
            if (appCompatTextView != null) {
                appCompatTextView.setText(text);
            }
        }

        public final void setExpandedMessageForNewCard(@Nullable String text) {
            AppCompatTextView appCompatTextView = this.expandedText;
            if (appCompatTextView != null) {
                appCompatTextView.setText(text);
            }
        }

        public final void showCreditCardContainer() {
            this.addCardDetails.setVisibility(0);
            this.addCardDetails.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        public final void showCreditCardDetailsPanel(@Nullable String text) {
            this.addCardDetails.setVisibility(0);
            setExpandedMessageForExistingCard(text);
        }

        public final void showDpayView() {
            this.dPayContainer.setVisibility(0);
            this.dPayContainer.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        public final void updateCreditCardDetailsPanel(@NotNull OlciViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.cardNumberDetails.setCompoundDrawablesWithIntrinsicBounds(androidx.core.content.a.getDrawable(this.this$0.context, viewModel.getCardLogoDrawableId()), (Drawable) null, (Drawable) null, (Drawable) null);
            AppCompatTextView appCompatTextView = this.cardNumberDetails;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("", Arrays.copyOf(new Object[]{viewModel.getCardNumberLastFourDigits(), viewModel.getCardExpirationMonth(), viewModel.getCardExpirationYear()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
        }
    }

    protected CreditCardAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.expandedCollapsedAccessibilityDelegate = new ExpandedCollapsedAccessibilityDelegate(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewHolder$lambda$0(CreditCardAdapter creditCardAdapter, View view) {
        CreditCardAdapterListener creditCardAdapterListener = creditCardAdapter.creditCardAdapterListener;
        if (creditCardAdapterListener == null || creditCardAdapterListener == null) {
            return;
        }
        creditCardAdapterListener.onUseDifferentCard();
    }

    private final void showCreditCardView() {
        CreditCardViewHolder creditCardViewHolder = this.holder;
        if (creditCardViewHolder != null) {
            creditCardViewHolder.hideDpayView();
        }
        CreditCardViewHolder creditCardViewHolder2 = this.holder;
        if (creditCardViewHolder2 != null) {
            creditCardViewHolder2.showCreditCardContainer();
        }
    }

    private final void showDpayView() {
        CreditCardViewHolder creditCardViewHolder = this.holder;
        if (creditCardViewHolder != null) {
            creditCardViewHolder.hideCreditCardContainer();
        }
        CreditCardViewHolder creditCardViewHolder2 = this.holder;
        if (creditCardViewHolder2 != null) {
            creditCardViewHolder2.showDpayView();
        }
    }

    protected final void bindViewHolder(@NotNull CreditCardViewHolder holder, @NotNull OlciViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.holder = holder;
        holder.getUseDifferentCardText().setText(viewModel.getSettlementDetailSectionUpdateCard());
        holder.getUseDifferentCardText().setContentDescription("context.getString(R.string.add_cc_content_description, useDifferentCardContent)");
        holder.getTitle().setText(viewModel.getSettlementDetailSectionTitle());
        holder.getTitle().setContentDescription(viewModel.getSettlementDetailSectionTitleAccessibility());
        holder.getShortIntroduction().setText(viewModel.getSettlementDetailSectionDescription());
        String settlementDetailSectionAdditionalInformation = viewModel.getSettlementDetailSectionAdditionalInformation();
        this.expandedCollapsedAccessibilityDelegate.setTitleTv(settlementDetailSectionAdditionalInformation);
        holder.getExpandableView().p(settlementDetailSectionAdditionalInformation, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, R.color.disney_blue), holder.getExpandedText(), this.expandedCollapsedAccessibilityDelegate);
        holder.setExpandedMessageForNewCard(viewModel.getSettlementDetailSectionAdditionalInformationDetail());
        if (viewModel.hasDpayCard()) {
            holder.setExpandedMessageForExistingCard(viewModel.getSettlementDetailSectionAdditionalInformationReview());
        } else if (viewModel.hasCreditCard() && !viewModel.shouldShowDpayView()) {
            holder.showCreditCardDetailsPanel(viewModel.getSettlementDetailSectionAdditionalInformationReview());
            holder.updateCreditCardDetailsPanel(viewModel);
            holder.getUseDifferentCardContainer().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CreditCardAdapter.bindViewHolder$lambda$0(this.a, view);
                }
            });
            holder.getCardNumberDetails().setAlpha(ALPHA_DISABLED);
            holder.setCardDetailsContentDescription(viewModel.isEditionEnabled(), viewModel.getCardType(), viewModel.getCardNumberLastFourDigits(), viewModel.getCardExpirationMonthAccessibility(), viewModel.getCardExpirationYearAccessibility());
        }
        if (viewModel.shouldShowDpayView()) {
            showDpayView();
        } else {
            showCreditCardView();
        }
    }

    @Nullable
    protected final CreditCardViewHolder getHolder() {
        return this.holder;
    }

    @Nullable
    public final PaymentFragment getPaymentFragment() {
        return this.paymentFragment;
    }

    public final void processCards() {
        PaymentFragment paymentFragment = this.paymentFragment;
        if (paymentFragment != null) {
            paymentFragment.processCards(new FraudParameter[0]);
        }
    }

    public final void reloadPaymentFragment(@NotNull OlciViewModel olciViewModel) {
        Intrinsics.checkNotNullParameter(olciViewModel, "olciViewModel");
        showDpayView();
        olciViewModel.setShowDpayView(true);
        CreditCardViewHolder creditCardViewHolder = this.holder;
        if (creditCardViewHolder != null) {
            creditCardViewHolder.replacePaymentFragment(olciViewModel);
        }
    }

    public final void requestFocus() {
        CreditCardViewHolder creditCardViewHolder = this.holder;
        if (creditCardViewHolder != null) {
            ((RecyclerView.g0) creditCardViewHolder).itemView.requestFocus();
            ((RecyclerView.g0) creditCardViewHolder).itemView.sendAccessibilityEvent(8);
        }
    }

    public final void setCreditCardAdapterListener(@Nullable CreditCardAdapterListener creditCardAdapterListener) {
        this.creditCardAdapterListener = creditCardAdapterListener;
    }

    public final void setFragmentManager(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (this.fragmentManager == null) {
            this.fragmentManager = fragmentManager;
        }
    }

    protected final void setHolder(@Nullable CreditCardViewHolder creditCardViewHolder) {
        this.holder = creditCardViewHolder;
    }

    public final void setPaymentFragment(@Nullable PaymentFragment paymentFragment) {
        this.paymentFragment = paymentFragment;
    }

    public final void updateCreditCardNorgi(@Nullable String settlementDetailInfo) {
        CreditCardViewHolder creditCardViewHolder = this.holder;
        if (creditCardViewHolder != null) {
            creditCardViewHolder.setExpandedMessageForExistingCard(settlementDetailInfo);
        }
    }
}
