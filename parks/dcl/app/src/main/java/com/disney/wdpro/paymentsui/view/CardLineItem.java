package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.R$dimen;
import com.disney.wdpro.R$drawable;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.AccessibilityUiHelperKt;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardLineItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J!\u0010\"\u001a\u00020\b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\u0010J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0010R$\u0010-\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010*\"\u0004\b0\u0010\n¨\u00061"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "validateEnteredCvv", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "value", "displayValue", "(D)V", "showCvvInvalidError", "()V", "", "loggedIn", "isBackupPayment", "isSingleCredit", "setCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZZ)V", "setRewardsCard", "setGiftCard", "hideCardHolderName", "", "count", "populateMultiGiftCard", "(ID)V", "lockCard", "Lkotlin/Function1;", "", "onTextChange", "setOnCvvTextChange", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "clickListener", "setOnCardClickListener", "(Lkotlin/jvm/functions/Function0;)V", "showCvvInput", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "showCvvEmptyError", "hideCvvError", "lineCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getLineCard", "setLineCard", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CardLineItem extends FrameLayout {
    public Map<Integer, View> _$_findViewCache;
    private DisplayCard lineCard;

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLineItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R$layout.item_card_line, (ViewGroup) this, true);
    }

    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    public final void setLineCard(DisplayCard displayCard) {
        this.lineCard = displayCard;
    }

    public final void setCreditCard(final DisplayCard card, boolean loggedIn, boolean isBackupPayment, boolean isSingleCredit) {
        TextView textView;
        Intrinsics.checkNotNullParameter(card, "card");
        this.lineCard = card;
        if (card.getIssuer() == IssuerNameEnum.VIS && !card.getIsDisneyVisa() && card.getDetails().getType() != CardTypeEnum.DVIC) {
            textView = (TextView) _$_findCachedViewById(R$id.visaTokenTxtView);
        } else {
            textView = (TextView) _$_findCachedViewById(R$id.tokenTxtView);
        }
        textView.setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
        textView.setContentDescription(AccessibilityUiHelperKt.getCreditCardNumberContentDescription(this, card));
        textView.setVisibility(0);
        Unit unit = null;
        if (card.getDetails().getType() == CardTypeEnum.DVIC) {
            ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_save_dvic_header));
            ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
            ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView cardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
                Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                }
                ImageDownloaderUtilKt.getIcon(cardImageHolder, creditCardImageUrlForDvicCard);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                AppCompatImageView cardImageHolder2 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
                Intrinsics.checkNotNullExpressionValue(cardImageHolder2, "cardImageHolder");
                ImageDownloaderUtilKt.getIcon(cardImageHolder2, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            }
        } else {
            if (card.getIsDisneyVisa()) {
                ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_save_dvic_header));
                ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
                ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
            } else {
                ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(CardHelperKt.getIssuerName(this, card));
            }
            AppCompatImageView cardImageHolder3 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
            Intrinsics.checkNotNullExpressionValue(cardImageHolder3, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(cardImageHolder3, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            Integer creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(card);
            if (creditCardImageDescription != null) {
                ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(creditCardImageDescription.intValue()));
            }
            ((EditText) _$_findCachedViewById(R$id.cvvInput)).setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(CardValidator.INSTANCE.getCvvLength(card.getIssuer()))});
            ((EditText) _$_findCachedViewById(R$id.cvvInput)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.CardLineItem$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    CardLineItem.setCreditCard$lambda$3(this.f$0, card, view, z);
                }
            });
            ((EditText) _$_findCachedViewById(R$id.cvvInput)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.view.CardLineItem$$ExternalSyntheticLambda2
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    return CardLineItem.setCreditCard$lambda$4(this.f$0, card, textView2, i, keyEvent);
                }
            });
            if (card.getDetails().getIssuer() == IssuerNameEnum.AMX) {
                try {
                    Drawable drawable = ContextCompat.getDrawable(getContext(), R$drawable.cvv_input_field_icon_amex);
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.payment_cvv_input_height);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.payment_cvv_input_width);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize);
                    }
                    ((EditText) _$_findCachedViewById(R$id.cvvInput)).setCompoundDrawables(null, null, drawable, null);
                } catch (Exception unused) {
                }
            }
        }
        if (loggedIn) {
            ((TextView) _$_findCachedViewById(R$id.cardHolderName)).setText(card.getDetails().getCardholderName());
            ((TextView) _$_findCachedViewById(R$id.cardHolderName)).setVisibility(0);
        }
        ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_to_pay));
        ((EditText) _$_findCachedViewById(R$id.cvvInput)).setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(CardValidator.INSTANCE.getCvvLength(card.getIssuer()))});
        if (isBackupPayment) {
            ((TextView) _$_findCachedViewById(R$id.backupPaymentLabel)).setVisibility(0);
        }
        if (card.getAppliedAmount() <= FolioConstants.AMOUNT_ZERO || isSingleCredit) {
            return;
        }
        displayValue(card.getAppliedAmount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCreditCard$lambda$3(CardLineItem this$0, DisplayCard card, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        if (z) {
            return;
        }
        this$0.validateEnteredCvv(card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setCreditCard$lambda$4(CardLineItem this$0, DisplayCard card, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        if (i != 6) {
            return false;
        }
        this$0.validateEnteredCvv(card);
        return false;
    }

    private final void validateEnteredCvv(DisplayCard card) {
        String string = ((EditText) _$_findCachedViewById(R$id.cvvInput)).getText().toString();
        if (string.length() == 0) {
            showCvvEmptyError();
        } else {
            if (CardValidator.INSTANCE.validateSecurityCode(string, card.getIssuer())) {
                return;
            }
            showCvvInvalidError();
        }
    }

    public final void setRewardsCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.lineCard = card;
        AppCompatImageView cardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
        Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(cardImageHolder, CardHelperKt.getRewardsCardIconUrl());
        ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_rewards_card));
        ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_rewards_card_with_line_break));
        ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_points_applied));
        ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
        ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setVisibility(0);
        ((TextView) _$_findCachedViewById(R$id.appliedAmount)).setText(CardHelperKt.formatPoints(card.getAppliedAmount()));
        ((LinearLayout) _$_findCachedViewById(R$id.appliedAmountContainer)).setVisibility(0);
    }

    public final void setGiftCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.lineCard = card;
        AppCompatImageView cardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
        Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(cardImageHolder, CardHelperKt.getGiftCardIconUrl());
        ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_disney_gift_card));
        ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_disney_gift_card));
        ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setVisibility(0);
        ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(card.getDisplayNumber());
        ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_applied));
        displayValue(card.getAppliedAmount());
    }

    public final void hideCardHolderName() {
        ((TextView) _$_findCachedViewById(R$id.cardHolderName)).setVisibility(8);
    }

    private final void displayValue(double value) {
        ((TextView) _$_findCachedViewById(R$id.appliedAmount)).setText(getResources().getString(R$string.payment_amount_with_dollar_sign, Double.valueOf(value)));
        ((LinearLayout) _$_findCachedViewById(R$id.appliedAmountContainer)).setVisibility(0);
    }

    public final void populateMultiGiftCard(int count, double value) {
        ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_disney_gift_card_count, Integer.valueOf(count)));
        ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_applied));
        displayValue(value);
        AppCompatImageView cardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
        Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(cardImageHolder, CardHelperKt.getGiftCardIconUrl());
        ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setVisibility(8);
        hideCardHolderName();
    }

    public final void lockCard() {
        DisplayCard displayCard = this.lineCard;
        if (displayCard != null) {
            displayCard.setLocked(true);
        }
        DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
    }

    public final void setOnCvvTextChange(Function1<? super String, Unit> onTextChange) {
        Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
        EditText cvvInput = (EditText) _$_findCachedViewById(R$id.cvvInput);
        Intrinsics.checkNotNullExpressionValue(cvvInput, "cvvInput");
        EditTextExtensionsKt.onTextChanged(cvvInput, onTextChange);
    }

    public final void setOnCardClickListener(final Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        ((RelativeLayout) _$_findCachedViewById(R$id.creditCardItemContainer)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.CardLineItem$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardLineItem.setOnCardClickListener$lambda$6(clickListener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnCardClickListener$lambda$6(Function0 clickListener, View view) {
        Intrinsics.checkNotNullParameter(clickListener, "$clickListener");
        clickListener.invoke();
    }

    public final void showCvvInput() {
        ((LinearLayout) _$_findCachedViewById(R$id.cvvInputContainer)).setVisibility(0);
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    public final void showCvvEmptyError() {
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setText(getResources().getString(R$string.payment_please_add_your_cvv));
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setVisibility(0);
    }

    private final void showCvvInvalidError() {
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setText(getResources().getString(R$string.payment_invalid_cvv_please_re_enter));
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setCompoundDrawablesRelativeWithIntrinsicBounds(R$drawable.warning_icon_red_sd, 0, 0, 0);
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setVisibility(0);
    }

    public final void hideCvvError() {
        ((TextView) _$_findCachedViewById(R$id.cvvErrorMessage)).setVisibility(4);
    }
}
