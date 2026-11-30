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
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.u;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J!\u0010\"\u001a\u00020\b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\u0010J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\u0010R$\u0010-\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010*\"\u0004\b0\u0010\nR\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lr30/b;", "card", "", "p", "(Lr30/b;)V", "", "value", "d", "(D)V", "o", "()V", "", "loggedIn", "isBackupPayment", "isSingleCredit", "i", "(Lr30/b;ZZZ)V", "setRewardsCard", "setGiftCard", "e", "", "count", "h", "(ID)V", "g", "Lkotlin/Function1;", "", "onTextChange", "setOnCvvTextChange", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "clickListener", "setOnCardClickListener", "(Lkotlin/jvm/functions/Function0;)V", "n", "getDisplayCard", "()Lr30/b;", "m", "f", "lineCard", "Lr30/b;", "getLineCard", "setLineCard", "Lnp/u;", "binding", "Lnp/u;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardLineItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardLineItem.kt\ncom/disney/wdpro/paymentsui/view/CardLineItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class CardLineItem extends FrameLayout {
    private u binding;
    private DisplayCard lineCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardLineItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        u uVarC = u.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(uVarC, "inflate(...)");
        this.binding = uVarC;
        u uVar = null;
        if (uVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVarC = null;
        }
        addView(uVarC.b());
        u uVar2 = this.binding;
        if (uVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar2 = null;
        }
        uVar2.backupPaymentLabel.setText(f0.d(context, "payment_backup_payment"));
        u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        TextView textView = uVar3.cardTileErrorText;
        if (textView != null) {
            textView.setText(f0.d(context, "payment_item_wallet_card_address_error_message"));
        }
        u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar = uVar4;
        }
        uVar.cvvInput.setHint(f0.d(context, "payment_cvv_input_field_hint_required"));
    }

    private final void d(double value) {
        u uVar = this.binding;
        u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.appliedAmount;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(f0.e(context, "payment_amount_with_dollar_sign", Double.valueOf(value)));
        u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar3;
        }
        uVar2.appliedAmountContainer.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(CardLineItem cardLineItem, DisplayCard displayCard, View view, boolean z) {
        if (z) {
            return;
        }
        cardLineItem.p(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(CardLineItem cardLineItem, DisplayCard displayCard, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        cardLineItem.p(displayCard);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(Function0 function0, View view) {
        function0.invoke();
    }

    private final void o() {
        u uVar = this.binding;
        u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.cvvErrorMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(f0.d(context, "payment_invalid_cvv_please_re_enter"));
        u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        uVar3.cvvErrorMessage.setCompoundDrawablesRelativeWithIntrinsicBounds(pm.d.warning_icon_red_sd, 0, 0, 0);
        u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar4;
        }
        uVar2.cvvErrorMessage.setVisibility(0);
    }

    private final void p(DisplayCard card) {
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        String string = uVar.cvvInput.getText().toString();
        if (string.length() == 0) {
            m();
        } else {
            if (t30.e.INSTANCE.F0(string, card.getIssuer())) {
                return;
            }
            o();
        }
    }

    public final void e() {
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cardHolderName.setVisibility(8);
    }

    public final void f() {
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cvvErrorMessage.setVisibility(4);
    }

    public final void g() {
        DisplayCard displayCard = this.lineCard;
        if (displayCard != null) {
            displayCard.w(true);
        }
        t30.u.g(this, false, false, 2, null);
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    public final DisplayCard getLineCard() {
        return this.lineCard;
    }

    public final void h(int count, double value) {
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.creditCardIssuerTitle;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(f0.e(context, "payment_disney_gift_card_count", Integer.valueOf(count)));
        TextView textView2 = uVar.valueLabelTextView;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(f0.d(context2, "payment_details_value_applied"));
        d(value);
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        d0.a(appCompatImageView, t30.d.q());
        uVar.tokenTxtView.setVisibility(8);
        e();
    }

    public final void i(final DisplayCard card, boolean loggedIn, boolean isBackupPayment, boolean isSingleCredit) {
        String strD;
        Intrinsics.checkNotNullParameter(card, "card");
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        this.lineCard = card;
        TextView textView = (card.getIssuer() != g30.b.VIS || card.getIsDisneyVisa() || card.getDetails().e() == g30.a.DVIC) ? uVar.tokenTxtView : uVar.visaTokenTxtView;
        Intrinsics.checkNotNull(textView);
        textView.setText(t30.d.n(this, card));
        textView.setContentDescription(t30.b.a(this, card));
        textView.setVisibility(0);
        if (t30.j.h(card.getDetails())) {
            TextView textView2 = uVar.creditCardIssuerTitle;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView2.setText(f0.j(context, "payment_save_dvic_header", new Object[0]));
            TextView textView3 = uVar.creditCardIssuerTitle;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setContentDescription(f0.d(context2, "payment_save_dvic_header_content"));
            AppCompatImageView appCompatImageView = uVar.cardImageHolder;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            appCompatImageView.setContentDescription(f0.d(context3, "payment_save_dvic_header_content"));
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "cardImageHolder");
                String strK = t30.d.k(cardArtName);
                if (strK == null) {
                    strK = t30.e.INSTANCE.m("m").get("dvis");
                }
                d0.a(appCompatImageView2, strK);
            } else {
                AppCompatImageView appCompatImageView3 = uVar.cardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "cardImageHolder");
                d0.a(appCompatImageView3, t30.d.l(card));
            }
        } else {
            if (card.getIsDisneyVisa()) {
                TextView textView4 = uVar.creditCardIssuerTitle;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView4.setText(f0.j(context4, "payment_save_dvic_header", new Object[0]));
                TextView textView5 = uVar.creditCardIssuerTitle;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                textView5.setContentDescription(f0.d(context5, "payment_save_dvic_header_content"));
                AppCompatImageView appCompatImageView4 = uVar.cardImageHolder;
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                appCompatImageView4.setContentDescription(f0.d(context6, "payment_save_dvic_header_content"));
            } else {
                uVar.creditCardIssuerTitle.setText(t30.d.r(this, card));
            }
            AppCompatImageView appCompatImageView5 = uVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView5, "cardImageHolder");
            d0.a(appCompatImageView5, t30.d.l(card));
            String strJ = t30.d.j(card);
            if (strJ != null) {
                AppCompatImageView appCompatImageView6 = uVar.cardImageHolder;
                if (Intrinsics.areEqual(strJ, "payment_save_dvic_header")) {
                    Context context7 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    strD = f0.d(context7, "payment_save_dvic_header_content");
                } else {
                    Context context8 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    strD = f0.d(context8, strJ);
                }
                appCompatImageView6.setContentDescription(strD);
            }
            uVar.cvvInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(t30.e.INSTANCE.r(card.getIssuer()))});
            uVar.cvvInput.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: u30.f
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    CardLineItem.j(this.a, card, view, z);
                }
            });
            uVar.cvvInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: u30.g
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView6, int i, KeyEvent keyEvent) {
                    return CardLineItem.k(this.a, card, textView6, i, keyEvent);
                }
            });
            if (card.getDetails().d() == g30.b.AMX) {
                try {
                    Drawable drawable = androidx.core.content.a.getDrawable(getContext(), pm.d.cvv_input_field_icon_amex);
                    int dimensionPixelSize = getResources().getDimensionPixelSize(pm.c.payment_cvv_input_height);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(pm.c.payment_cvv_input_width);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize);
                    }
                    uVar.cvvInput.setCompoundDrawables(null, null, drawable, null);
                } catch (Exception unused) {
                }
            }
        }
        if (loggedIn) {
            uVar.cardHolderName.setText(card.getDetails().p());
            uVar.cardHolderName.setVisibility(0);
        }
        TextView textView6 = uVar.valueLabelTextView;
        Context context9 = getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        textView6.setText(f0.d(context9, "payment_details_value_to_pay"));
        t30.e eVar = t30.e.INSTANCE;
        uVar.cvvInput.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(eVar.r(card.getIssuer()))});
        if (isBackupPayment) {
            uVar.backupPaymentLabel.setVisibility(0);
        }
        if (card.getAppliedAmount() > 0.0d && !isSingleCredit) {
            d(card.getAppliedAmount());
        }
        if (eVar.o0(card.getDetails().l())) {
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
            String strD2 = f0.d(context10, "payment_item_wallet_card_address_error_message");
            Context context11 = getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            textView7.setText(strD2 + "  " + f0.d(context11, "payment_item_wallet_card_address_suggestion_message"));
        }
    }

    public final void m() {
        u uVar = this.binding;
        u uVar2 = null;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        TextView textView = uVar.cvvErrorMessage;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(f0.d(context, "payment_please_add_your_cvv"));
        u uVar3 = this.binding;
        if (uVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar3 = null;
        }
        uVar3.cvvErrorMessage.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        u uVar4 = this.binding;
        if (uVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            uVar2 = uVar4;
        }
        uVar2.cvvErrorMessage.setVisibility(0);
    }

    public final void n() {
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.cvvInputContainer.setVisibility(0);
    }

    public final void setGiftCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        this.lineCard = card;
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        d0.a(appCompatImageView, t30.d.q());
        AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatImageView2.setContentDescription(f0.d(context, "payment_disney_gift_card"));
        TextView textView = uVar.creditCardIssuerTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(f0.d(context2, "payment_disney_gift_card"));
        uVar.tokenTxtView.setVisibility(0);
        uVar.tokenTxtView.setText(card.getDisplayNumber());
        TextView textView2 = uVar.valueLabelTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setText(f0.d(context3, "payment_details_value_applied"));
        d(card.getAppliedAmount());
    }

    public final void setLineCard(DisplayCard displayCard) {
        this.lineCard = displayCard;
    }

    public final void setOnCardClickListener(final Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        uVar.creditCardItemContainer.setOnClickListener(new View.OnClickListener() { // from class: u30.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardLineItem.l(clickListener, view);
            }
        });
    }

    public final void setOnCvvTextChange(Function1<? super String, Unit> onTextChange) {
        Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        EditText editText = uVar.cvvInput;
        Intrinsics.checkNotNullExpressionValue(editText, "cvvInput");
        w.b(editText, onTextChange);
    }

    public final void setRewardsCard(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.lineCard = card;
        u uVar = this.binding;
        if (uVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            uVar = null;
        }
        AppCompatImageView appCompatImageView = uVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        d0.a(appCompatImageView, t30.d.s());
        AppCompatImageView appCompatImageView2 = uVar.cardImageHolder;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        appCompatImageView2.setContentDescription(f0.d(context, "payment_rewards_card"));
        TextView textView = uVar.creditCardIssuerTitle;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setText(f0.d(context2, "payment_rewards_card_with_line_break"));
        TextView textView2 = uVar.valueLabelTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setText(f0.d(context3, "payment_points_applied"));
        uVar.tokenTxtView.setText(t30.d.n(this, card));
        uVar.tokenTxtView.setVisibility(0);
        uVar.appliedAmount.setText(t30.d.i(card.getAppliedAmount()));
        uVar.appliedAmountContainer.setVisibility(0);
    }
}
