package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.CreditCardTileView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np.w;
import pm.l;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "it", "", "e", "(Landroid/view/View;)V", "Lr30/b;", "card", "", "isLoggedIn", "isBackupPayment", "f", "(Lr30/b;ZZ)V", "getDisplayCard", "()Lr30/b;", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;)V", "Lr30/b;", "Lnp/w;", "binding", "Lnp/w;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class CreditCardTileView extends LinearLayout {
    private w binding;
    private DisplayCard card;
    public a tileViewListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardTileView$a;", "", "Lr30/b;", "card", "", "b", "(Lr30/b;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void b(DisplayCard card);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.a.values().length];
            try {
                iArr[g30.a.REWARDS_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.a.GIFT_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        w wVarC = w.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(wVarC, "inflate(...)");
        this.binding = wVarC;
        w wVar = null;
        if (wVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVarC = null;
        }
        addView(wVarC.b());
        w wVar2 = this.binding;
        if (wVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar2 = null;
        }
        wVar2.creditDisplayOuterLayout.setOnClickListener(new View.OnClickListener() { // from class: u30.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView.c(this.a, view);
            }
        });
        w wVar3 = this.binding;
        if (wVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar3 = null;
        }
        wVar3.creditCardSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: u30.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardTileView.d(this.a, view);
            }
        });
        w wVar4 = this.binding;
        if (wVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar4 = null;
        }
        wVar4.backupPaymentLabel.setText(f0.d(context, "payment_backup_payment"));
        w wVar5 = this.binding;
        if (wVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar5 = null;
        }
        wVar5.cardTileErrorText.setText(f0.d(context, "payment_gift_card_locked_error_inline"));
        w wVar6 = this.binding;
        if (wVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar6 = null;
        }
        wVar6.cardImageHolder.setContentDescription(f0.d(context, "payment_disney_visa_card"));
        w wVar7 = this.binding;
        if (wVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            wVar = wVar7;
        }
        wVar.tokenTxtViewPrefix.setContentDescription(f0.d(context, "payment_ending_in"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(CreditCardTileView creditCardTileView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardTileView.e(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(CreditCardTileView creditCardTileView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardTileView.e(view);
    }

    private final void e(View it) {
        DisplayCard displayCard;
        if (!isEnabled() || (displayCard = this.card) == null) {
            return;
        }
        getTileViewListener().b(displayCard);
    }

    public static /* synthetic */ void g(CreditCardTileView creditCardTileView, DisplayCard displayCard, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        creditCardTileView.f(displayCard, z, z2);
    }

    public final void f(DisplayCard card, boolean isLoggedIn, boolean isBackupPayment) {
        String strE;
        String strD;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        w wVar = this.binding;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            wVar = null;
        }
        g30.a aVarE = card.getDetails().e();
        int i = aVarE == null ? -1 : b.$EnumSwitchMapping$0[aVarE.ordinal()];
        if (i == 1) {
            AppCompatImageView appCompatImageView = wVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
            d0.a(appCompatImageView, t30.d.s());
            AppCompatImageView appCompatImageView2 = wVar.cardImageHolder;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            appCompatImageView2.setContentDescription(f0.d(context, "payment_rewards_card"));
            TextView textView = wVar.creditCardIssuerTitle;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(f0.d(context2, "payment_rewards_card_with_line_break"));
            TextView textView2 = wVar.valueLabelTextView;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView2.setText(f0.d(context3, "payment_points_applied"));
            wVar.tokenTxtView.setText(t30.d.n(this, card));
            wVar.cardHolderNmTxtView.setVisibility(8);
        } else if (i != 2) {
            if (isLoggedIn) {
                TextView textView3 = wVar.cardHolderNmTxtView;
                textView3.setVisibility(0);
                textView3.setText(card.getDetails().p());
            } else {
                wVar.cardHolderNmTxtView.setVisibility(8);
            }
            if (t30.j.h(card.getDetails())) {
                String cardArtName = card.getCardArtName();
                if (cardArtName != null) {
                    AppCompatImageView appCompatImageView3 = wVar.cardImageHolder;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "cardImageHolder");
                    String strK = t30.d.k(cardArtName);
                    if (strK == null) {
                        strK = t30.e.INSTANCE.m("m").get("dvis");
                    }
                    d0.a(appCompatImageView3, strK);
                } else {
                    AppCompatImageView appCompatImageView4 = wVar.cardImageHolder;
                    Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "cardImageHolder");
                    d0.a(appCompatImageView4, t30.d.l(card));
                }
                AppCompatImageView appCompatImageView5 = wVar.cardImageHolder;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                appCompatImageView5.setContentDescription(f0.d(context4, "payment_save_dvic_header_content"));
                TextView textView4 = wVar.creditCardIssuerTitle;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView4.setText(f0.j(context5, "payment_save_dvic_header", new Object[0]));
                TextView textView5 = wVar.valueLabelTextView;
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView5.setText(f0.d(context6, "payment_details_value_to_pay"));
                wVar.tokenTxtView.setText(t30.d.o(this, card));
                wVar.tokenTxtView.setContentDescription(t30.d.p(this, card));
            } else {
                AppCompatImageView appCompatImageView6 = wVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView6, "cardImageHolder");
                d0.a(appCompatImageView6, t30.d.l(card));
                String strJ = t30.d.j(card);
                if (strJ != null) {
                    AppCompatImageView appCompatImageView7 = wVar.cardImageHolder;
                    if (Intrinsics.areEqual(strJ, "payment_save_dvic_header")) {
                        Context context7 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        strD = f0.d(context7, "payment_save_dvic_header_content");
                    } else {
                        Context context8 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                        strD = f0.d(context8, strJ);
                    }
                    appCompatImageView7.setContentDescription(strD);
                }
                wVar.creditCardIssuerTitle.setText(t30.d.r(this, card));
                TextView textView6 = wVar.valueLabelTextView;
                Context context9 = getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                textView6.setText(f0.d(context9, "payment_details_value_to_pay"));
                wVar.tokenTxtView.setText(t30.d.o(this, card));
                wVar.tokenTxtView.setContentDescription(t30.d.p(this, card));
                if (!t30.e.INSTANCE.o0(card.getDetails().l())) {
                    TextView textView7 = wVar.cardTileErrorText;
                    Context context10 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    String strD2 = f0.d(context10, "payment_item_wallet_card_address_error_message");
                    Context context11 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                    textView7.setText(strD2 + "  " + f0.d(context11, "payment_item_wallet_card_address_suggestion_message"));
                    wVar.cardTileErrorLayout.setVisibility(0);
                }
            }
        } else {
            AppCompatImageView appCompatImageView8 = wVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView8, "cardImageHolder");
            d0.a(appCompatImageView8, t30.d.q());
            AppCompatImageView appCompatImageView9 = wVar.cardImageHolder;
            Context context12 = getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            appCompatImageView9.setContentDescription(f0.d(context12, "payment_disney_gift_card"));
            TextView textView8 = wVar.creditCardIssuerTitle;
            Context context13 = getContext();
            Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
            textView8.setText(f0.d(context13, "payment_disney_gift_card"));
            TextView textView9 = wVar.valueLabelTextView;
            Context context14 = getContext();
            Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
            textView9.setText(f0.d(context14, "payment_details_value_applied"));
            wVar.tokenTxtView.setText(card.getDisplayNumber());
            wVar.cardHolderNmTxtView.setVisibility(8);
            if (card.getIsLocked()) {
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
                u.h(this, false, false, 2, null);
            }
        } else {
            TextView textView10 = wVar.appliedAmount;
            if (card.getDetails().e() == g30.a.REWARDS_CARD) {
                strE = t30.d.i(card.getAppliedAmount());
            } else {
                Context context15 = getContext();
                Intrinsics.checkNotNullExpressionValue(context15, "getContext(...)");
                strE = f0.e(context15, "payment_amount_with_dollar_sign", Double.valueOf(card.getAppliedAmount()));
            }
            textView10.setText(strE);
        }
        if (card.getIsLocked()) {
            u.h(this, false, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final a getTileViewListener() {
        a aVar = this.tileViewListener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewListener");
        return null;
    }

    public final void setTileViewListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.tileViewListener = aVar;
    }
}
