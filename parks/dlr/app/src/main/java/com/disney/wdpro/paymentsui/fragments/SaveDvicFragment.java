package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.text.NumberFormat;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 62\u00020\u0001:\u000267B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "Lcom/disney/wdpro/commons/f;", "", "isEdit", "<init>", "(Z)V", "", "inject", "()V", "removeDvicFromOrder", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "removeDvicFromWallet", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "saveDvic", "displayDvic", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lrm/r;", "_binding", "Lrm/r;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "saveDvicListener", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "isEditMode", "Z", "fromLanding", "fromDetails", "getBinding", "()Lrm/r;", "binding", "Companion", "SaveDvicListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveDvicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n25#2,11:190\n52#2:201\n1#3:202\n*S KotlinDebug\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment\n*L\n60#1:190,11\n96#1:201\n*E\n"})
public final class SaveDvicFragment extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.r _binding;
    private boolean fromDetails;
    private boolean fromLanding;
    private boolean isEditMode;
    private PaymentViewModel paymentViewModel;
    private SaveDvicListener saveDvicListener;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J\u001a\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007J$\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "isEdit", "", "isFromLanding", "isFromDetails", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSaveDvicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SaveDvicFragment newInstance$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.newInstance(z);
        }

        @NotNull
        public final SaveDvicFragment newInstance(boolean isEdit) {
            return new SaveDvicFragment(isEdit);
        }

        private Companion() {
        }

        public static /* synthetic */ SaveDvicFragment newInstance$default(Companion companion, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            return companion.newInstance(z, z2);
        }

        @NotNull
        public final SaveDvicFragment newInstance(boolean isEdit, boolean isFromLanding) {
            SaveDvicFragment saveDvicFragment = new SaveDvicFragment(isEdit);
            saveDvicFragment.fromLanding = isFromLanding;
            return saveDvicFragment;
        }

        public static /* synthetic */ SaveDvicFragment newInstance$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.newInstance(z, z2, z3);
        }

        @NotNull
        public final SaveDvicFragment newInstance(boolean isEdit, boolean isFromLanding, boolean isFromDetails) {
            SaveDvicFragment saveDvicFragment = new SaveDvicFragment(isEdit);
            saveDvicFragment.fromLanding = isFromLanding;
            saveDvicFragment.fromDetails = isFromDetails;
            return saveDvicFragment;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "", "updatePaymentHeader", "", "title", "", "onSaveCreditCompact", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "navigateToWalletFragmentAndCleanStack", "onLaunchPaymentDetails", "navigateBack", "isViewCompact", "compact", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SaveDvicListener {
        void isViewCompact(boolean compact);

        void navigateBack();

        void navigateToWalletFragmentAndCleanStack();

        void onLaunchPaymentDetails();

        void onSaveCreditCompact(@Nullable DisplayCard card);

        void updatePaymentHeader(@NotNull String title);
    }

    public SaveDvicFragment(boolean z) {
        this.isEditMode = z;
    }

    private final void displayDvic(final DisplayCard card) {
        rm.r rVar = get_binding();
        if (rVar != null) {
            TextView textView = rVar.dvicApprovalText;
            CharSequence text = textView.getText();
            textView.setText(((Object) text) + " " + NumberFormat.getCurrencyInstance(Locale.US).format(card.getCreditLimit()));
            TextView textView2 = rVar.dvicTokenTxtView;
            LinearLayout linearLayoutB = rVar.b();
            Intrinsics.checkNotNullExpressionValue(linearLayoutB, "getRoot(...)");
            textView2.setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(linearLayoutB, card));
            TextView textView3 = rVar.dvicTokenTxtView;
            LinearLayout linearLayoutB2 = rVar.b();
            Intrinsics.checkNotNullExpressionValue(linearLayoutB2, "getRoot(...)");
            textView3.setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(linearLayoutB2, card));
            rVar.dvicCardHolderNmTxtView.setText(card.getDetails().getCardholderName());
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView appCompatImageView = rVar.dvicCardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "dvicCardImageHolder");
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS);
                }
                ImageDownloaderUtilKt.getIcon(appCompatImageView, creditCardImageUrlForDvicCard);
            } else {
                AppCompatImageView appCompatImageView2 = rVar.dvicCardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "dvicCardImageHolder");
                ImageDownloaderUtilKt.getIcon(appCompatImageView2, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            }
            AppCompatImageView appCompatImageView3 = rVar.dvicCardImageHolder;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            appCompatImageView3.setContentDescription(PaymentCopyTextKt.paymentCopy(contextRequireContext, "payment_save_dvic_header_content"));
            if (!this.isEditMode) {
                rVar.dvicSaveCardToProfile.setVisibility(0);
                rVar.removeDvicButton.setVisibility(8);
                return;
            }
            if (!this.fromLanding) {
                if ((card.getDetails().isSaveToProfile() || card.isCardOnFile()) && !this.fromDetails) {
                    TextView textView4 = rVar.removeDvicButton;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.t8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.a.removeDvicFromWallet(card);
                        }
                    });
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    textView4.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext2, "payment_remove_card_from_wallet_label"));
                } else {
                    TextView textView5 = rVar.removeDvicButton;
                    textView5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.u8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.a.removeDvicFromOrder();
                        }
                    });
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    textView5.setText(PaymentCopyTextKt.paymentCopy(contextRequireContext3, "payment_remove_card_label"));
                }
                rVar.removeDvicButton.setVisibility(0);
            }
            rVar.dvicSaveCardToProfile.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.r get_binding() {
        return this._binding;
    }

    private final void inject() {
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(SaveDvicFragment saveDvicFragment, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        SaveDvicListener saveDvicListener = null;
        if (saveDvicFragment.fromLanding) {
            SaveDvicListener saveDvicListener2 = saveDvicFragment.saveDvicListener;
            if (saveDvicListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            } else {
                saveDvicListener = saveDvicListener2;
            }
            saveDvicListener.navigateToWalletFragmentAndCleanStack();
        } else {
            SaveDvicListener saveDvicListener3 = saveDvicFragment.saveDvicListener;
            if (saveDvicListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            } else {
                saveDvicListener = saveDvicListener3;
            }
            saveDvicListener.navigateBack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$0(SaveDvicFragment saveDvicFragment, DisplayCard displayCard) {
        Intrinsics.checkNotNull(displayCard);
        saveDvicFragment.displayDvic(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$1(rm.r rVar, SaveDvicFragment saveDvicFragment, CompoundButton compoundButton, boolean z) {
        CardDetails details;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (rVar.dvicSaveCardToProfile.getVisibility() == 0) {
            PaymentViewModel paymentViewModel = saveDvicFragment.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            DisplayCard displayCard = (DisplayCard) paymentViewModel.getDvicCard().getValue();
            if (displayCard == null || (details = displayCard.getDetails()) == null) {
                return;
            }
            details.setSaveToProfile(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeDvicFromOrder() {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        SaveDvicListener saveDvicListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        SaveDvicListener saveDvicListener2 = this.saveDvicListener;
        if (saveDvicListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            saveDvicListener = saveDvicListener2;
        }
        saveDvicListener.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeDvicFromWallet(DisplayCard card) {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "getCardToken(...)");
        paymentViewModel.processRemoveWalletCard(cardToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDvic() {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        SaveDvicListener saveDvicListener = null;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel2 = null;
        }
        DisplayCard displayCard = (DisplayCard) paymentViewModel2.getDvicCard().getValue();
        if (displayCard != null) {
            CardHelperKt.applyFlagsForProcessing(displayCard);
            if (this.isEditMode && !this.fromLanding) {
                if (displayCard.getDetails().isSaveToProfile()) {
                    PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                        paymentViewModel3 = null;
                    }
                    paymentViewModel3.addWalletCreditCard(displayCard);
                }
                PaymentViewModel paymentViewModel4 = this.paymentViewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel = null;
                } else {
                    paymentViewModel = paymentViewModel4;
                }
                PaymentViewModel.addCreditCard$default(paymentViewModel, displayCard, false, false, 6, null);
                SaveDvicListener saveDvicListener2 = this.saveDvicListener;
                if (saveDvicListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    saveDvicListener = saveDvicListener2;
                }
                saveDvicListener.navigateBack();
                return;
            }
            if (displayCard.getDetails().isSaveToProfile()) {
                PaymentViewModel paymentViewModel5 = this.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                    paymentViewModel5 = null;
                }
                paymentViewModel5.addWalletCreditCard(displayCard);
                SaveDvicListener saveDvicListener3 = this.saveDvicListener;
                if (saveDvicListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    saveDvicListener = saveDvicListener3;
                }
                saveDvicListener.navigateToWalletFragmentAndCleanStack();
                return;
            }
            PaymentViewModel paymentViewModel6 = this.paymentViewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel6 = null;
            }
            paymentViewModel6.removeCreditCards();
            SaveDvicListener saveDvicListener4 = this.saveDvicListener;
            if (saveDvicListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                saveDvicListener4 = null;
            }
            saveDvicListener4.onSaveCreditCompact(null);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        AppCompatImageView appCompatImageView;
        TextView textView3;
        Button button;
        CheckBox checkBox;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        SaveDvicListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof SaveDvicListener)) {
                throw new RuntimeException("Parent fragment must implement " + SaveDvicListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof SaveDvicListener)) {
                throw new RuntimeException(getContext() + " must implement " + SaveDvicListener.class.getSimpleName());
            }
            SaveDvicListener saveDvicListenerRequireActivity = requireActivity();
            if (saveDvicListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener");
            }
            parentFragment = saveDvicListenerRequireActivity;
        }
        this.saveDvicListener = parentFragment;
        rm.r rVar = get_binding();
        if (rVar != null && (textView6 = rVar.dvicApprovalHeader) != null) {
            textView6.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_approval_header"));
        }
        rm.r rVar2 = get_binding();
        if (rVar2 != null && (textView5 = rVar2.dvicApprovalText) != null) {
            textView5.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_approval_text"));
        }
        rm.r rVar3 = get_binding();
        if (rVar3 != null && (textView4 = rVar3.dvicApprovalHeaderDisclaimer) != null) {
            textView4.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_dvic_approval_disclaimer"));
        }
        rm.r rVar4 = get_binding();
        if (rVar4 != null && (checkBox = rVar4.dvicSaveCardToProfile) != null) {
            checkBox.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile_compact"));
        }
        rm.r rVar5 = get_binding();
        if (rVar5 != null && (button = rVar5.dvicSavePaymentCard) != null) {
            button.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_continue_button"));
        }
        SaveDvicListener saveDvicListener = this.saveDvicListener;
        SaveDvicListener saveDvicListener2 = null;
        if (saveDvicListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            saveDvicListener = null;
        }
        saveDvicListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopyAsHtml((Fragment) this, "payment_save_dvic_header", new Object[0]));
        rm.r rVar6 = get_binding();
        if (rVar6 != null && (textView3 = rVar6.dvicCardIssuerTitle) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView3.setText(PaymentCopyTextKt.paymentCopyAsHtml(contextRequireContext, "payment_save_dvic_header", new Object[0]));
        }
        rm.r rVar7 = get_binding();
        if (rVar7 != null && (appCompatImageView = rVar7.dvicCardImageHolder) != null) {
            appCompatImageView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_disney_visa_card"));
        }
        rm.r rVar8 = get_binding();
        if (rVar8 != null && (textView2 = rVar8.dvicCardIssuerTitle) != null) {
            textView2.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_dvic_header_content"));
        }
        rm.r rVar9 = get_binding();
        if (rVar9 != null && (textView = rVar9.dvicTokenTxtViewPrefix) != null) {
            textView.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_ending_in"));
        }
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
            paymentViewModel = null;
        }
        paymentViewModel.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.v8
            public final Object invoke(Object obj) {
                return SaveDvicFragment.onActivityCreated$lambda$0(this.a, (Unit) obj);
            }
        }));
        final rm.r rVar10 = get_binding();
        if (rVar10 != null) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel2 = null;
            }
            paymentViewModel2.getDvicCard().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.w8
                public final void onChanged(Object obj) {
                    SaveDvicFragment.onActivityCreated$lambda$1$0(this.a, (DisplayCard) obj);
                }
            });
            rVar10.dvicSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.x8
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SaveDvicFragment.onActivityCreated$lambda$1$1(rVar10, this, compoundButton, z);
                }
            });
            rVar10.dvicSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.y8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.saveDvic();
                }
            });
        }
        SaveDvicListener saveDvicListener3 = this.saveDvicListener;
        if (saveDvicListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            saveDvicListener2 = saveDvicListener3;
        }
        saveDvicListener2.isViewCompact(false);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.r.c(inflater, container, false);
        rm.r rVar = get_binding();
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }
}
