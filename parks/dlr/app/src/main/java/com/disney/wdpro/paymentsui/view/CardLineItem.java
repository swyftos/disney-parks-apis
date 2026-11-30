package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.AccessibilityUiHelperKt;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J!\u0010\"\u001a\u00020\b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0010J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0010J\u000f\u0010*\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0010J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0010R$\u0010.\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010+\"\u0004\b1\u0010\nR\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "validateEnteredCvv", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "value", "displayValue", "(D)V", "showCvvInvalidError", "()V", "", "loggedIn", "isBackupPayment", "isSingleCredit", "setCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZZ)V", "setRewardsCard", "setGiftCard", "hideCardHolderName", "", "count", "populateMultiGiftCard", "(ID)V", "lockCard", "Lkotlin/Function1;", "", "onTextChange", "setOnCvvTextChange", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "clickListener", "setOnCardClickListener", "(Lkotlin/jvm/functions/Function0;)V", "hideCvvInput", "showCvvInput", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "showCvvEmptyError", "hideCvvError", "lineCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getLineCard", "setLineCard", "Lrm/u;", "binding", "Lrm/u;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardLineItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardLineItem.kt\ncom/disney/wdpro/paymentsui/view/CardLineItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class CardLineItem extends FrameLayout {
    private rm.u binding;

    @Nullable
    private DisplayCard lineCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLineItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        rm.u uVarC = rm.u.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(uVarC, "inflate(...)");
        this.binding = uVarC;
        rm.u uVar = null;
        if (uVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVarC = null;
        }
        addView(uVarC.b());
        rm.u uVar2 = this.binding;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar2 = null;
        }
        uVar2.backupPaymentLabel.setText(PaymentCopyTextKt.paymentCopy(context, "payment_backup_payment"));
        rm.u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        TextView textView = uVar3.cardTileErrorText;
        if (textView != null) {
            textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_address_error_message"));
        }
        rm.u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar = uVar4;
        }
        uVar.cvvInput.setHint(PaymentCopyTextKt.paymentCopy(context, "payment_cvv_input_field_hint_required"));
    }

    private final void displayValue(double value) {
        rm.u uVar = this.binding;
        rm.u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.appliedAmount;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_amount_with_dollar_sign", Double.valueOf(value)));
        rm.u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar3;
        }
        uVar2.appliedAmountContainer.setVisibility(0);
    }

    public static /* synthetic */ void setCreditCard$default(CardLineItem cardLineItem, DisplayCard displayCard, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        cardLineItem.setCreditCard(displayCard, z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCreditCard$lambda$0$3(CardLineItem cardLineItem, DisplayCard displayCard, View view, boolean z) {
        if (z) {
            return;
        }
        cardLineItem.validateEnteredCvv(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setCreditCard$lambda$0$4(CardLineItem cardLineItem, DisplayCard displayCard, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        cardLineItem.validateEnteredCvv(displayCard);
        return false;
    }

    private final void showCvvInvalidError() {
        rm.u uVar = this.binding;
        rm.u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.cvvErrorMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_invalid_cvv_please_re_enter"));
        rm.u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        uVar3.cvvErrorMessage.setCompoundDrawablesRelativeWithIntrinsicBounds(com.disney.wdpro.d.warning_icon_red_sd, 0, 0, 0);
        rm.u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar4;
        }
        uVar2.cvvErrorMessage.setVisibility(0);
    }

    private final void validateEnteredCvv(DisplayCard card) {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        String string = uVar.cvvInput.getText().toString();
        if (string.length() == 0) {
            showCvvEmptyError();
        } else {
            if (CardValidator.INSTANCE.validateSecurityCode(string, card.getIssuer())) {
                return;
            }
            showCvvInvalidError();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    @Nullable
    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    public final void hideCardHolderName() {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cardHolderName.setVisibility(8);
    }

    public final void hideCvvError() {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cvvErrorMessage.setVisibility(4);
    }

    public final void hideCvvInput() {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cvvInputContainer.setVisibility(8);
    }

    public final void lockCard() {
        DisplayCard displayCard = this.lineCard;
        if (displayCard != null) {
            displayCard.setLocked(true);
        }
        DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
    }

    public final void populateMultiGiftCard(int count, double value) {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.creditCardIssuerTitle;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_disney_gift_card_count", Integer.valueOf(count)));
        TextView textView2 = uVar.valueLabelTextView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_details_value_applied"));
        displayValue(value);
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getGiftCardIconUrl());
        uVar.tokenTxtView.setVisibility(8);
        hideCardHolderName();
    }

    public final void setCreditCard(@NotNull final DisplayCard card, boolean loggedIn, boolean isBackupPayment, boolean isSingleCredit) {
        String strPaymentCopy;
        Intrinsics.checkNotNullParameter(card, "card");
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        this.lineCard = card;
        TextView textView = (card.getIssuer() != IssuerNameEnum.VIS || card.isDisneyVisa() || card.getDetails().getType() == CardTypeEnum.DVIC) ? uVar.tokenTxtView : uVar.visaTokenTxtView;
        Intrinsics.checkNotNull(textView);
        textView.setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
        textView.setContentDescription(AccessibilityUiHelperKt.getCreditCardNumberContentDescription(this, card));
        textView.setVisibility(0);
        if (DisplayCardExtensionsKt.isDvicCard(card.getDetails())) {
            TextView textView2 = uVar.creditCardIssuerTitle;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView2.setText(PaymentCopyTextKt.paymentCopyAsHtml(context, "payment_save_dvic_header", new Object[0]));
            TextView textView3 = uVar.creditCardIssuerTitle;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, "payment_save_dvic_header_content"));
            AppCompatImageView appCompatImageView = uVar.cardImageHolder;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            appCompatImageView.setContentDescription(PaymentCopyTextKt.paymentCopy(context3, "payment_save_dvic_header_content"));
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "cardImageHolder");
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS);
                }
                ImageDownloaderUtilKt.getIcon(appCompatImageView2, creditCardImageUrlForDvicCard);
            } else {
                AppCompatImageView appCompatImageView3 = uVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "cardImageHolder");
                ImageDownloaderUtilKt.getIcon(appCompatImageView3, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            }
        } else {
            if (card.isDisneyVisa()) {
                TextView textView4 = uVar.creditCardIssuerTitle;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView4.setText(PaymentCopyTextKt.paymentCopyAsHtml(context4, "payment_save_dvic_header", new Object[0]));
                TextView textView5 = uVar.creditCardIssuerTitle;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView5.setContentDescription(PaymentCopyTextKt.paymentCopy(context5, "payment_save_dvic_header_content"));
                AppCompatImageView appCompatImageView4 = uVar.cardImageHolder;
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                appCompatImageView4.setContentDescription(PaymentCopyTextKt.paymentCopy(context6, "payment_save_dvic_header_content"));
            } else {
                uVar.creditCardIssuerTitle.setText(CardHelperKt.getIssuerName(this, card));
            }
            AppCompatImageView appCompatImageView5 = uVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView5, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(appCompatImageView5, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            String creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(card);
            if (creditCardImageDescription != null) {
                AppCompatImageView appCompatImageView6 = uVar.cardImageHolder;
                if (Intrinsics.areEqual(creditCardImageDescription, "payment_save_dvic_header")) {
                    Context context7 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context7, "payment_save_dvic_header_content");
                } else {
                    Context context8 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    strPaymentCopy = PaymentCopyTextKt.paymentCopy(context8, creditCardImageDescription);
                }
                appCompatImageView6.setContentDescription(strPaymentCopy);
            }
            uVar.cvvInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(CardValidator.INSTANCE.getCvvLength(card.getIssuer()))});
            uVar.cvvInput.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.d
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    CardLineItem.setCreditCard$lambda$0$3(this.a, card, view, z);
                }
            });
            uVar.cvvInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.view.e
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView6, int i, KeyEvent keyEvent) {
                    return CardLineItem.setCreditCard$lambda$0$4(this.a, card, textView6, i, keyEvent);
                }
            });
            if (card.getDetails().getIssuer() == IssuerNameEnum.AMX) {
                try {
                    Drawable drawable = androidx.core.content.a.getDrawable(getContext(), com.disney.wdpro.d.cvv_input_field_icon_amex);
                    int dimensionPixelSize = getResources().getDimensionPixelSize(com.disney.wdpro.c.payment_cvv_input_height);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(com.disney.wdpro.c.payment_cvv_input_width);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize);
                    }
                    uVar.cvvInput.setCompoundDrawables(null, null, drawable, null);
                } catch (Exception unused) {
                }
            }
        }
        if (loggedIn) {
            uVar.cardHolderName.setText(card.getDetails().getCardholderName());
            uVar.cardHolderName.setVisibility(0);
        }
        TextView textView6 = uVar.valueLabelTextView;
        Context context9 = getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        textView6.setText(PaymentCopyTextKt.paymentCopy(context9, "payment_details_value_to_pay"));
        CardValidator cardValidator = CardValidator.INSTANCE;
        uVar.cvvInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(cardValidator.getCvvLength(card.getIssuer()))});
        if (isBackupPayment) {
            uVar.backupPaymentLabel.setVisibility(0);
        }
        if (card.getAppliedAmount() > 0.0d && !isSingleCredit) {
            displayValue(card.getAppliedAmount());
        }
        if (cardValidator.validateAddress(card.getDetails().getBillingAddress())) {
            return;
        }
        LinearLayout linearLayout = uVar.cardTileAddressErrorLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView7 = uVar.cardTileErrorText;
        if (textView7 != null) {
            Context context10 = getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            String strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(context10, "payment_item_wallet_card_address_error_message");
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            textView7.setText(strPaymentCopy2 + "  " + PaymentCopyTextKt.paymentCopy(context11, "payment_item_wallet_card_address_suggestion_message"));
        }
    }

    public final void setGiftCard(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        this.lineCard = card;
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getGiftCardIconUrl());
        AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatImageView2.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_disney_gift_card"));
        TextView textView = uVar.creditCardIssuerTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_disney_gift_card"));
        uVar.tokenTxtView.setVisibility(0);
        uVar.tokenTxtView.setText(card.getDisplayNumber());
        TextView textView2 = uVar.valueLabelTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_details_value_applied"));
        displayValue(card.getAppliedAmount());
    }

    public final void setLineCard(@Nullable DisplayCard displayCard) {
        this.lineCard = displayCard;
    }

    public final void setOnCardClickListener(@NotNull final Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.creditCardItemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                clickListener.invoke();
            }
        });
    }

    public final void setOnCvvTextChange(@NotNull Function1<? super String, Unit> onTextChange) {
        Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        EditText editText = uVar.cvvInput;
        Intrinsics.checkNotNullExpressionValue(editText, "cvvInput");
        EditTextExtensionsKt.onTextChanged(editText, onTextChange);
    }

    public final void setRewardsCard(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.lineCard = card;
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getRewardsCardIconUrl());
        AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatImageView2.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card"));
        TextView textView = uVar.creditCardIssuerTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_rewards_card_with_line_break"));
        TextView textView2 = uVar.valueLabelTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_points_applied"));
        uVar.tokenTxtView.setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
        uVar.tokenTxtView.setVisibility(0);
        uVar.appliedAmount.setText(CardHelperKt.formatPoints(card.getAppliedAmount()));
        uVar.appliedAmountContainer.setVisibility(0);
    }

    public final void showCvvEmptyError() {
        rm.u uVar = this.binding;
        rm.u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.cvvErrorMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_please_add_your_cvv"));
        rm.u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        uVar3.cvvErrorMessage.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        rm.u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar4;
        }
        uVar2.cvvErrorMessage.setVisibility(0);
    }

    public final void showCvvInput() {
        rm.u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cvvInputContainer.setVisibility(0);
    }
}
