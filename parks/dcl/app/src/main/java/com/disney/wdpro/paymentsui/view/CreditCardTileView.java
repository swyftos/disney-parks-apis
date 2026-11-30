package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.R$styleable;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreditCardTileView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001eB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "it", "", "sendClickEvent", "(Landroid/view/View;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "isLoggedIn", "isBackupPayment", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;ZZ)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "TileViewListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CreditCardTileView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
    private DisplayCard card;
    public TileViewListener tileViewListener;

    /* JADX INFO: compiled from: CreditCardTileView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$TileViewListener;", "", "onCardSummaryClicked", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface TileViewListener {
        void onCardSummaryClicked(DisplayCard card);
    }

    /* JADX INFO: compiled from: CreditCardTileView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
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

    public final TileViewListener getTileViewListener() {
        TileViewListener tileViewListener = this.tileViewListener;
        if (tileViewListener != null) {
            return tileViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewListener");
        return null;
    }

    public final void setTileViewListener(TileViewListener tileViewListener) {
        Intrinsics.checkNotNullParameter(tileViewListener, "<set-?>");
        this.tileViewListener = tileViewListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…em,\n                0, 0)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R$layout.item_credit_card_tile, (ViewGroup) this, true);
        ((LinearLayout) _$_findCachedViewById(R$id.creditDisplayOuterLayout)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.CreditCardTileView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView._init_$lambda$0(this.f$0, view);
            }
        });
        ((ImageButton) _$_findCachedViewById(R$id.creditCardSlideRightButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.CreditCardTileView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView._init_$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CreditCardTileView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.sendClickEvent(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(CreditCardTileView this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.sendClickEvent(it);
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

    public final void updateView(DisplayCard card, boolean isLoggedIn, boolean isBackupPayment) {
        String string;
        Unit unit;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        CardTypeEnum type = card.getDetails().getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            AppCompatImageView cardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
            Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(cardImageHolder, CardHelperKt.getRewardsCardIconUrl());
            ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_rewards_card));
            ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_rewards_card_with_line_break));
            ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_points_applied));
            ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(CardHelperKt.getCreditCardTokenizedNumber(this, card));
            ((TextView) _$_findCachedViewById(R$id.cardHolderNmTxtView)).setVisibility(8);
        } else if (i == 2) {
            AppCompatImageView cardImageHolder2 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
            Intrinsics.checkNotNullExpressionValue(cardImageHolder2, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(cardImageHolder2, CardHelperKt.getGiftCardIconUrl());
            ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_disney_gift_card));
            ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_disney_gift_card));
            ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_applied));
            ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(card.getDisplayNumber());
            ((TextView) _$_findCachedViewById(R$id.cardHolderNmTxtView)).setVisibility(8);
            if (card.getIsLocked()) {
                ((LinearLayout) _$_findCachedViewById(R$id.cardTileErrorLayout)).setVisibility(0);
            }
        } else {
            if (isLoggedIn) {
                TextView textView = (TextView) _$_findCachedViewById(R$id.cardHolderNmTxtView);
                textView.setVisibility(0);
                textView.setText(card.getDetails().getCardholderName());
            } else {
                ((TextView) _$_findCachedViewById(R$id.cardHolderNmTxtView)).setVisibility(8);
            }
            if (card.getDetails().getType() == CardTypeEnum.DVIC) {
                String cardArtName = card.getCardArtName();
                if (cardArtName != null) {
                    AppCompatImageView cardImageHolder3 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
                    Intrinsics.checkNotNullExpressionValue(cardImageHolder3, "cardImageHolder");
                    String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                    if (creditCardImageUrlForDvicCard == null) {
                        creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                    }
                    ImageDownloaderUtilKt.getIcon(cardImageHolder3, creditCardImageUrlForDvicCard);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    AppCompatImageView cardImageHolder4 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
                    Intrinsics.checkNotNullExpressionValue(cardImageHolder4, "cardImageHolder");
                    ImageDownloaderUtilKt.getIcon(cardImageHolder4, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
                }
                ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
                ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(getResources().getString(R$string.payment_save_dvic_header));
                ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_to_pay));
                ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(this, card));
                ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(this, card));
            } else {
                AppCompatImageView cardImageHolder5 = (AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder);
                Intrinsics.checkNotNullExpressionValue(cardImageHolder5, "cardImageHolder");
                ImageDownloaderUtilKt.getIcon(cardImageHolder5, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
                Integer creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(card);
                if (creditCardImageDescription != null) {
                    ((AppCompatImageView) _$_findCachedViewById(R$id.cardImageHolder)).setContentDescription(getResources().getString(creditCardImageDescription.intValue()));
                }
                ((TextView) _$_findCachedViewById(R$id.creditCardIssuerTitle)).setText(CardHelperKt.getIssuerName(this, card));
                ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setText(getResources().getString(R$string.payment_details_value_to_pay));
                ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(this, card));
                ((TextView) _$_findCachedViewById(R$id.tokenTxtView)).setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(this, card));
            }
        }
        if (isBackupPayment) {
            ((TextView) _$_findCachedViewById(R$id.backupPaymentLabel)).setVisibility(0);
        }
        if (card.getAppliedAmount() == FolioConstants.AMOUNT_ZERO) {
            ((TextView) _$_findCachedViewById(R$id.valueLabelTextView)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R$id.appliedAmount)).setVisibility(8);
            if (!isBackupPayment) {
                DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
            }
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.appliedAmount);
            if (card.getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
                string = CardHelperKt.formatPoints(card.getAppliedAmount());
            } else {
                string = getResources().getString(R$string.payment_amount_with_dollar_sign, Double.valueOf(card.getAppliedAmount()));
            }
            textView2.setText(string);
        }
        if (card.getIsLocked()) {
            DpayLayoutExtensionsKt.disableAllChildren$default(this, false, false, 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }
}
