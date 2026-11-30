package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "it", "", "sendClickEvent", "(Landroid/view/View;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "isLoggedIn", "isBackupPayment", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lrm/w;", "binding", "Lrm/w;", "TileViewListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreditCardTileView extends LinearLayout {
    private rm.w binding;

    @Nullable
    private DisplayCard card;
    public TileViewListener tileViewListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "", "onCardSummaryClicked", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TileViewListener {
        void onCardSummaryClicked(@NotNull DisplayCard card);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardTypeEnum.values().length];
            try {
                iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardTileView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CreditCardTileView creditCardTileView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardTileView.sendClickEvent(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(CreditCardTileView creditCardTileView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardTileView.sendClickEvent(view);
    }

    private final void sendClickEvent(View it) {
        DisplayCard displayCard;
        if (!isEnabled() || (displayCard = this.card) == null) {
            return;
        }
        getTileViewListener().onCardSummaryClicked(displayCard);
    }

    public static /* synthetic */ void updateView$default(CreditCardTileView creditCardTileView, DisplayCard displayCard, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        creditCardTileView.updateView(displayCard, z, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    @NotNull
    public final TileViewListener getTileViewListener() {
        TileViewListener tileViewListener = this.tileViewListener;
        if (tileViewListener != null) {
            return tileViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewListener");
        return null;
    }

    public final void setTileViewListener(@NotNull TileViewListener tileViewListener) {
        Intrinsics.checkNotNullParameter(tileViewListener, "<set-?>");
        this.tileViewListener = tileViewListener;
    }

    public final void updateView(@NotNull DisplayCard card, boolean isLoggedIn, boolean isBackupPayment) {
        String strPaymentCopy;
        String strPaymentCopy2;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        rm.w wVar = this.binding;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar = null;
        }
        CardTypeEnum type = card.getDetails().getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            AppCompatImageView appCompatImageView = wVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getRewardsCardIconUrl());
            AppCompatImageView appCompatImageView2 = wVar.cardImageHolder;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatImageView2.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card"));
            TextView textView = wVar.creditCardIssuerTitle;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_rewards_card_with_line_break"));
            TextView textView2 = wVar.valueLabelTextView;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView2.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_points_applied"));
            wVar.tokenTxtView.setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
            wVar.cardHolderNmTxtView.setVisibility(8);
        } else if (i != 2) {
            if (isLoggedIn) {
                TextView textView3 = wVar.cardHolderNmTxtView;
                textView3.setVisibility(0);
                textView3.setText(card.getDetails().getCardholderName());
            } else {
                wVar.cardHolderNmTxtView.setVisibility(8);
            }
            if (DisplayCardExtensionsKt.isDvicCard(card.getDetails())) {
                String cardArtName = card.getCardArtName();
                if (cardArtName != null) {
                    AppCompatImageView appCompatImageView3 = wVar.cardImageHolder;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "cardImageHolder");
                    String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                    if (creditCardImageUrlForDvicCard == null) {
                        creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS);
                    }
                    ImageDownloaderUtilKt.getIcon(appCompatImageView3, creditCardImageUrlForDvicCard);
                } else {
                    AppCompatImageView appCompatImageView4 = wVar.cardImageHolder;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "cardImageHolder");
                    ImageDownloaderUtilKt.getIcon(appCompatImageView4, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
                }
                AppCompatImageView appCompatImageView5 = wVar.cardImageHolder;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                appCompatImageView5.setContentDescription(PaymentCopyTextKt.paymentCopy(context4, "payment_save_dvic_header_content"));
                TextView textView4 = wVar.creditCardIssuerTitle;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView4.setText(PaymentCopyTextKt.paymentCopyAsHtml(context5, "payment_save_dvic_header", new Object[0]));
                TextView textView5 = wVar.valueLabelTextView;
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView5.setText(PaymentCopyTextKt.paymentCopy(context6, "payment_details_value_to_pay"));
                wVar.tokenTxtView.setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(this, card));
                wVar.tokenTxtView.setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(this, card));
            } else {
                AppCompatImageView appCompatImageView6 = wVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView6, "cardImageHolder");
                ImageDownloaderUtilKt.getIcon(appCompatImageView6, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
                String creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(card);
                if (creditCardImageDescription != null) {
                    AppCompatImageView appCompatImageView7 = wVar.cardImageHolder;
                    if (Intrinsics.areEqual(creditCardImageDescription, "payment_save_dvic_header")) {
                        Context context7 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(context7, "payment_save_dvic_header_content");
                    } else {
                        Context context8 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                        strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(context8, creditCardImageDescription);
                    }
                    appCompatImageView7.setContentDescription(strPaymentCopy2);
                }
                wVar.creditCardIssuerTitle.setText(CardHelperKt.getIssuerName(this, card));
                TextView textView6 = wVar.valueLabelTextView;
                Context context9 = getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                textView6.setText(PaymentCopyTextKt.paymentCopy(context9, "payment_details_value_to_pay"));
                wVar.tokenTxtView.setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(this, card));
                wVar.tokenTxtView.setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(this, card));
                if (!CardValidator.INSTANCE.validateAddress(card.getDetails().getBillingAddress())) {
                    TextView textView7 = wVar.cardTileErrorText;
                    Context context10 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    String strPaymentCopy3 = PaymentCopyTextKt.paymentCopy(context10, "payment_item_wallet_card_address_error_message");
                    Context context11 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                    textView7.setText(strPaymentCopy3 + "  " + PaymentCopyTextKt.paymentCopy(context11, "payment_item_wallet_card_address_suggestion_message"));
                    wVar.cardTileErrorLayout.setVisibility(0);
                }
            }
        } else {
            AppCompatImageView appCompatImageView8 = wVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView8, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(appCompatImageView8, CardHelperKt.getGiftCardIconUrl());
            AppCompatImageView appCompatImageView9 = wVar.cardImageHolder;
            Context context12 = getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            appCompatImageView9.setContentDescription(PaymentCopyTextKt.paymentCopy(context12, "payment_disney_gift_card"));
            TextView textView8 = wVar.creditCardIssuerTitle;
            Context context13 = getContext();
            Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
            textView8.setText(PaymentCopyTextKt.paymentCopy(context13, "payment_disney_gift_card"));
            TextView textView9 = wVar.valueLabelTextView;
            Context context14 = getContext();
            Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
            textView9.setText(PaymentCopyTextKt.paymentCopy(context14, "payment_details_value_applied"));
            wVar.tokenTxtView.setText(card.getDisplayNumber());
            wVar.cardHolderNmTxtView.setVisibility(8);
            if (card.isLocked()) {
                wVar.cardTileErrorLayout.setVisibility(0);
            }
        }
        if (isBackupPayment) {
            wVar.backupPaymentLabel.setVisibility(0);
        }
        if (card.getAppliedAmount() == 0.0d) {
            wVar.valueLabelTextView.setVisibility(8);
            wVar.appliedAmount.setVisibility(8);
            if (!isBackupPayment) {
                DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
            }
        } else {
            TextView textView10 = wVar.appliedAmount;
            if (card.getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
                strPaymentCopy = CardHelperKt.formatPoints(card.getAppliedAmount());
            } else {
                Context context15 = getContext();
                Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(context15, "payment_amount_with_dollar_sign", Double.valueOf(card.getAppliedAmount()));
            }
            textView10.setText(strPaymentCopy);
        }
        if (card.isLocked()) {
            DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardTileView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.disney.wdpro.l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        rm.w wVarC = rm.w.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(wVarC, "inflate(...)");
        this.binding = wVarC;
        rm.w wVar = null;
        if (wVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVarC = null;
        }
        addView(wVarC.b());
        rm.w wVar2 = this.binding;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar2 = null;
        }
        wVar2.creditDisplayOuterLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView._init_$lambda$0(this.a, view);
            }
        });
        rm.w wVar3 = this.binding;
        if (wVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar3 = null;
        }
        wVar3.creditCardSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView._init_$lambda$1(this.a, view);
            }
        });
        rm.w wVar4 = this.binding;
        if (wVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar4 = null;
        }
        wVar4.backupPaymentLabel.setText(PaymentCopyTextKt.paymentCopy(context, "payment_backup_payment"));
        rm.w wVar5 = this.binding;
        if (wVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar5 = null;
        }
        wVar5.cardTileErrorText.setText(PaymentCopyTextKt.paymentCopy(context, "payment_gift_card_locked_error_inline"));
        rm.w wVar6 = this.binding;
        if (wVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar6 = null;
        }
        wVar6.cardImageHolder.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_disney_visa_card"));
        rm.w wVar7 = this.binding;
        if (wVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wVar = wVar7;
        }
        wVar.tokenTxtViewPrefix.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_ending_in"));
    }
}
