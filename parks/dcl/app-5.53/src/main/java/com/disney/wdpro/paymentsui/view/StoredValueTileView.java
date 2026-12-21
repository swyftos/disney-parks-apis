package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: StoredValueTileView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001$\u0018\u00002\u00020\u0001:\u0001'B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "hideAmountInput", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "", "lockCard", "()V", "disableAmountMods", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "imageSrc", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Landroid/view/View;", "view", "Landroid/view/View;", "Landroid/text/TextWatcher;", "appliedAmountWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountValidator$1", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountValidator$1;", "StoredValueTileViewListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StoredValueTileView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
    private final StoredValueTileView$appliedAmountValidator$1 appliedAmountValidator;
    private final TextWatcher appliedAmountWatcher;
    private DisplayCard card;
    public StoredValueTileViewListener tileViewListener;
    private View view;

    /* JADX INFO: compiled from: StoredValueTileView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "", "onAppliedAmountEntered", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onAppliedAmountError", "message", "", "onAppliedAmountValidated", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface StoredValueTileViewListener {
        void onAppliedAmountEntered(DisplayCard card);

        void onAppliedAmountError(DisplayCard card, String message);

        void onAppliedAmountValidated(DisplayCard card);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final StoredValueTileViewListener getTileViewListener() throws UninitializedPropertyAccessException {
        StoredValueTileViewListener storedValueTileViewListener = this.tileViewListener;
        if (storedValueTileViewListener != null) {
            return storedValueTileViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewListener");
        return null;
    }

    public final void setTileViewListener(StoredValueTileViewListener storedValueTileViewListener) {
        Intrinsics.checkNotNullParameter(storedValueTileViewListener, "<set-?>");
        this.tileViewListener = storedValueTileViewListener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.disney.wdpro.paymentsui.view.StoredValueTileView$appliedAmountValidator$1, com.disney.wdpro.support.input.validation.AbstractValidator] */
    public StoredValueTileView(Context context, AttributeSet attributeSet, boolean z) throws UninitializedPropertyAccessException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        TextWatcher textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueTileView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) throws UninitializedPropertyAccessException {
                ((AbstractFloatLabelInput) this.this$0._$_findCachedViewById(R.id.appliedAmountErrorLabel)).displayValidationStatus();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence chars, int start, int before, int count) throws IOException {
                double dRound;
                if (chars != null) {
                    StoredValueTileView storedValueTileView = this.this$0;
                    StringBuilder sb = new StringBuilder();
                    int length = chars.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = chars.charAt(i);
                        if (cCharAt != storedValueTileView.getContext().getString(R.string.payment_dollar_sign).charAt(0)) {
                            sb.append(cCharAt);
                        }
                    }
                    DisplayCard displayCard = storedValueTileView.card;
                    if (displayCard != null) {
                        try {
                            dRound = DoubleExtensionsKt.round(Double.parseDouble(sb.toString()), 2);
                        } catch (NumberFormatException unused) {
                            dRound = 0.0d;
                        }
                        displayCard.setAppliedAmount(dRound);
                        storedValueTileView.getTileViewListener().onAppliedAmountEntered(displayCard);
                    }
                }
            }
        };
        this.appliedAmountWatcher = textWatcher;
        ?? r1 = new AbstractValidator() { // from class: com.disney.wdpro.paymentsui.view.StoredValueTileView$appliedAmountValidator$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            public boolean validate(String input) throws UninitializedPropertyAccessException {
                double dRound;
                DisplayCard displayCard = this.this$0.card;
                if (displayCard != null) {
                    displayCard.setTouched(true);
                }
                ((AbstractValidator) this).errorMessage = this.this$0.getResources().getString(R.string.payment_applied_value_hint);
                if (input != null) {
                    try {
                        dRound = DoubleExtensionsKt.round(Double.parseDouble(input), 2);
                    } catch (NumberFormatException unused) {
                        dRound = 0.0d;
                    }
                } else {
                    dRound = 0.0d;
                }
                DisplayCard displayCard2 = this.this$0.card;
                if (displayCard2 == null) {
                    return false;
                }
                StoredValueTileView storedValueTileView = this.this$0;
                if (dRound == 0.0d) {
                    StoredValueTileView.StoredValueTileViewListener tileViewListener = storedValueTileView.getTileViewListener();
                    String string = storedValueTileView.getResources().getString(R.string.payment_value_applied_invalid_error);
                    Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…ue_applied_invalid_error)");
                    tileViewListener.onAppliedAmountError(displayCard2, string);
                    return false;
                }
                CardValidator cardValidator = CardValidator.INSTANCE;
                if (cardValidator.isOrderAmountExceeded(displayCard2)) {
                    StoredValueTileView.StoredValueTileViewListener tileViewListener2 = storedValueTileView.getTileViewListener();
                    String string2 = storedValueTileView.getResources().getString(R.string.payment_value_applied_overage_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…ue_applied_overage_error)");
                    tileViewListener2.onAppliedAmountError(displayCard2, string2);
                    return false;
                }
                if (cardValidator.isBalanceExceeded(displayCard2)) {
                    StoredValueTileView.StoredValueTileViewListener tileViewListener3 = storedValueTileView.getTileViewListener();
                    String string3 = storedValueTileView.getResources().getString(R.string.payment_value_applied_balance_error);
                    Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st…ue_applied_balance_error)");
                    tileViewListener3.onAppliedAmountError(displayCard2, string3);
                    return false;
                }
                storedValueTileView.getTileViewListener().onAppliedAmountValidated(displayCard2);
                return true;
            }
        };
        this.appliedAmountValidator = r1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…em,\n                0, 0)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.item_stored_value_card_tile, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…ue_card_tile, this, true)");
        this.view = viewInflate;
        if (z) {
            ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel)).setVisibility(8);
        } else {
            ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel)).addValidatorToChild(r1);
            View view = this.view;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view = null;
            }
            view.findViewById(R.id.appliedAmountInputTxt).addTextChangedListener(textWatcher);
        }
        _$_findCachedViewById(R.id.appliedAmountInputTxt).setImportantForAccessibility(4);
    }

    public final void updateView(DisplayCard card, String imageSrc) {
        String string;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        AppCompatImageView storedValueImageHolder = _$_findCachedViewById(R.id.storedValueImageHolder);
        Intrinsics.checkNotNullExpressionValue(storedValueImageHolder, "storedValueImageHolder");
        ImageDownloaderUtilKt.getIcon(storedValueImageHolder, imageSrc);
        ((TextView) _$_findCachedViewById(R.id.storedValueTokenTxtView)).setText(card.getDisplayNumber());
        TextView textView = (TextView) _$_findCachedViewById(R.id.storedValueTokenTxtView);
        String displayNumber = card.getDisplayNumber();
        StringBuilder sb = new StringBuilder();
        int length = displayNumber.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = displayNumber.charAt(i);
            if (cCharAt != '*') {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "filterTo(StringBuilder(), predicate).toString()");
        textView.setContentDescription(string2);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.currentBalanceNumberField);
        if (card.getIssuer() == IssuerNameEnum.SV) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            string = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(string, "format(format, *args)");
        } else {
            StringBuilder sb2 = new StringBuilder();
            CharSequence text = ((TextView) _$_findCachedViewById(R.id.currentBalanceNumberField)).getText();
            Intrinsics.checkNotNullExpressionValue(text, "currentBalanceNumberField.text");
            sb2.append(text.subSequence(0, 1).toString());
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            sb2.append(str);
            string = sb2.toString();
        }
        textView2.setText(string);
        CharSequence text2 = ((TextView) _$_findCachedViewById(R.id.currentBalanceNumberField)).getText();
        Intrinsics.checkNotNullExpressionValue(text2, "currentBalanceNumberField.text");
        text2.subSequence(0, 1).toString();
        Intrinsics.checkNotNullExpressionValue(String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1)), "format(format, *args)");
        Editable text3 = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        text3.insert(0, str2);
        if (card.getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
            ((TextView) _$_findCachedViewById(R.id.currentBalanceLabel)).setText(getResources().getString(R.string.payment_rewards_card_total_points));
            AbstractFloatLabelInput abstractFloatLabelInput = (AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel);
            String string3 = getResources().getString(R.string.payment_points_to_apply);
            Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st….payment_points_to_apply)");
            abstractFloatLabelInput.setLabelText(string3);
            ((TextView) _$_findCachedViewById(R.id.storedValueCardTokenLabel)).setText(getResources().getString(R.string.payment_rewards_card_with_line_break));
        } else {
            ((TextView) _$_findCachedViewById(R.id.currentBalanceLabel)).setText(getResources().getString(R.string.payment_gift_card_total_value));
            AbstractFloatLabelInput abstractFloatLabelInput2 = (AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel);
            String string4 = getResources().getString(R.string.payment_applied_value_hint);
            Intrinsics.checkNotNullExpressionValue(string4, "resources.getString(R.st…yment_applied_value_hint)");
            abstractFloatLabelInput2.setLabelText(string4);
            ((TextView) _$_findCachedViewById(R.id.storedValueCardTokenLabel)).setText(getResources().getString(R.string.payment_disney_gift_card));
        }
        if (card.getIsLocked()) {
            lockCard();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void lockCard() throws UninitializedPropertyAccessException {
        disableAmountMods();
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        view.findViewById(R.id.appliedAmountInputTxt).setEnabled(false);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view2 = null;
        }
        view2.findViewById(R.id.appliedAmountInputTxt).setClickable(false);
        View view3 = this.view;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view3 = null;
        }
        AbstractFloatLabelInput abstractFloatLabelInput = (AbstractFloatLabelInput) view3.findViewById(R.id.appliedAmountErrorLabel);
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelInput, "view.appliedAmountErrorLabel");
        DpayLayoutExtensionsKt.disableAllChildren$default((LinearLayout) abstractFloatLabelInput, false, false, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void disableAmountMods() throws UninitializedPropertyAccessException {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        view.findViewById(R.id.appliedAmountInputTxt).removeTextChangedListener(this.appliedAmountWatcher);
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }
}
