package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001(\u0018\u00002\u00020\u0001:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\u001d\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\rR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "hideAmountInput", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "", "lockCard", "()V", "disableAmountMods", "focusOnAmountInput", "removeFocus", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "imageSrc", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "validate", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lrm/y;", "binding", "Lrm/y;", "Landroid/text/TextWatcher;", "appliedAmountWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountValidator$1", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountValidator$1;", "StoredValueTileViewListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueTileView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,193:1\n434#2:194\n507#2,5:195\n*S KotlinDebug\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView\n*L\n71#1:194\n71#1:195,5\n*E\n"})
public final class StoredValueTileView extends LinearLayout {

    @NotNull
    private final StoredValueTileView$appliedAmountValidator$1 appliedAmountValidator;

    @NotNull
    private final TextWatcher appliedAmountWatcher;
    private rm.y binding;

    @Nullable
    private DisplayCard card;
    public StoredValueTileViewListener tileViewListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "", "onAppliedAmountEntered", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onAppliedAmountValidated", "onAppliedAmountError", "message", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface StoredValueTileViewListener {
        void onAppliedAmountEntered(@NotNull DisplayCard card);

        void onAppliedAmountError(@NotNull DisplayCard card, @NotNull String message);

        void onAppliedAmountValidated(@NotNull DisplayCard card);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueTileView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.appliedAmountWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueTileView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                rm.y yVar = this.this$0.binding;
                if (yVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    yVar = null;
                }
                yVar.appliedAmountErrorLabel.displayValidationStatus();
                DisplayCard displayCard = this.this$0.card;
                if (displayCard != null) {
                    displayCard.setTouched(true);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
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
                        Context context2 = storedValueTileView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        if (cCharAt != PaymentCopyTextKt.paymentCopy(context2, "payment_dollar_sign").charAt(0)) {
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
        this.appliedAmountValidator = new StoredValueTileView$appliedAmountValidator$1(this);
    }

    private final void disableAmountMods() {
        rm.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountInputTxt.removeTextChangedListener(this.appliedAmountWatcher);
    }

    private final void lockCard() {
        disableAmountMods();
        rm.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountInputTxt.setEnabled(false);
        rm.y yVar2 = this.binding;
        if (yVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar2 = null;
        }
        yVar2.appliedAmountInputTxt.setClickable(false);
        rm.y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar3 = null;
        }
        AbstractFloatLabelInput abstractFloatLabelInput = yVar3.appliedAmountErrorLabel;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelInput, "appliedAmountErrorLabel");
        DpayLayoutExtensionsKt.disableAllChildren$default((LinearLayout) abstractFloatLabelInput, false, false, 2, (Object) null);
    }

    public final void focusOnAmountInput() {
        rm.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    @Nullable
    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    @NotNull
    public final StoredValueTileViewListener getTileViewListener() {
        StoredValueTileViewListener storedValueTileViewListener = this.tileViewListener;
        if (storedValueTileViewListener != null) {
            return storedValueTileViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewListener");
        return null;
    }

    public final void removeFocus() {
        rm.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountErrorLabel.displayValidationStatus();
    }

    public final void setTileViewListener(@NotNull StoredValueTileViewListener storedValueTileViewListener) {
        Intrinsics.checkNotNullParameter(storedValueTileViewListener, "<set-?>");
        this.tileViewListener = storedValueTileViewListener;
    }

    public final void updateView(@NotNull DisplayCard card, @NotNull String imageSrc) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        rm.y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        AppCompatImageView appCompatImageView = yVar.storedValueImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "storedValueImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, imageSrc);
        yVar.storedValueTokenTxtView.setText(card.getDisplayNumber());
        TextView textView = yVar.storedValueTokenTxtView;
        String displayNumber = card.getDisplayNumber();
        StringBuilder sb = new StringBuilder();
        int length = displayNumber.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = displayNumber.charAt(i);
            if (cCharAt != '*') {
                sb.append(cCharAt);
            }
        }
        textView.setContentDescription(sb.toString());
        TextView textView2 = yVar.currentBalanceNumberField;
        if (card.getIssuer() == IssuerNameEnum.SV) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            CharSequence text = yVar.currentBalanceNumberField.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String string = text.subSequence(0, 1).toString();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = string + str2;
        }
        textView2.setText(str);
        CharSequence text2 = yVar.currentBalanceNumberField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        text2.subSequence(0, 1).toString();
        Intrinsics.checkNotNullExpressionValue(String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1)), "format(...)");
        Editable text3 = yVar.appliedAmountInputTxt.getText();
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        text3.insert(0, str3);
        if (card.getDetails().getType() == CardTypeEnum.REWARDS_CARD) {
            TextView textView3 = yVar.currentBalanceLabel;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView3.setText(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card_total_points"));
            AbstractFloatLabelInput abstractFloatLabelInput = yVar.appliedAmountErrorLabel;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            abstractFloatLabelInput.setLabelText(PaymentCopyTextKt.paymentCopy(context2, "payment_points_to_apply"));
            TextView textView4 = yVar.storedValueCardTokenLabel;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView4.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_rewards_card_with_line_break"));
        } else {
            TextView textView5 = yVar.currentBalanceLabel;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView5.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_gift_card_total_value"));
            AbstractFloatLabelInput abstractFloatLabelInput2 = yVar.appliedAmountErrorLabel;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            abstractFloatLabelInput2.setLabelText(PaymentCopyTextKt.paymentCopy(context5, "payment_applied_value_hint"));
            TextView textView6 = yVar.storedValueCardTokenLabel;
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            textView6.setText(PaymentCopyTextKt.paymentCopy(context6, "payment_disney_gift_card"));
        }
        if (card.isLocked()) {
            lockCard();
        }
    }

    public final void validate() {
        StoredValueTileView$appliedAmountValidator$1 storedValueTileView$appliedAmountValidator$1 = this.appliedAmountValidator;
        rm.y yVar = this.binding;
        rm.y yVar2 = null;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        Editable text = yVar.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        rm.y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar3 = null;
        }
        Editable text2 = yVar3.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        storedValueTileView$appliedAmountValidator$1.validate(StringsKt.substring(text, StringsKt.getIndices(text2)));
        rm.y yVar4 = this.binding;
        if (yVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar4 = null;
        }
        Editable text3 = yVar4.appliedAmountInputTxt.getText();
        rm.y yVar5 = this.binding;
        if (yVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            yVar2 = yVar5;
        }
        int length = yVar2.appliedAmountInputTxt.getText().length();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        DisplayCard displayCard = this.card;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(displayCard != null ? displayCard.getAppliedAmount() : 0.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        text3.replace(0, length, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueTileView(@NotNull Context context, @Nullable AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TextWatcher textWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueTileView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                rm.y yVar = this.this$0.binding;
                if (yVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    yVar = null;
                }
                yVar.appliedAmountErrorLabel.displayValidationStatus();
                DisplayCard displayCard = this.this$0.card;
                if (displayCard != null) {
                    displayCard.setTouched(true);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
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
                        Context context2 = storedValueTileView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        if (cCharAt != PaymentCopyTextKt.paymentCopy(context2, "payment_dollar_sign").charAt(0)) {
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
        StoredValueTileView$appliedAmountValidator$1 storedValueTileView$appliedAmountValidator$1 = new StoredValueTileView$appliedAmountValidator$1(this);
        this.appliedAmountValidator = storedValueTileView$appliedAmountValidator$1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.disney.wdpro.l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        rm.y yVarC = rm.y.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(yVarC, "inflate(...)");
        this.binding = yVarC;
        rm.y yVar = null;
        if (yVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVarC = null;
        }
        addView(yVarC.b());
        if (z) {
            rm.y yVar2 = this.binding;
            if (yVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar2 = null;
            }
            yVar2.appliedAmountErrorLabel.setVisibility(8);
        } else {
            rm.y yVar3 = this.binding;
            if (yVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar3 = null;
            }
            yVar3.appliedAmountErrorLabel.addValidatorToChild(storedValueTileView$appliedAmountValidator$1);
            rm.y yVar4 = this.binding;
            if (yVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar4 = null;
            }
            yVar4.appliedAmountInputTxt.addTextChangedListener(textWatcher);
        }
        rm.y yVar5 = this.binding;
        if (yVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar5 = null;
        }
        yVar5.appliedAmountInputTxt.setImportantForAccessibility(4);
        rm.y yVar6 = this.binding;
        if (yVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar6 = null;
        }
        yVar6.currentBalanceNumberField.setText(PaymentCopyTextKt.paymentCopy(context, "payment_dollar_sign"));
        rm.y yVar7 = this.binding;
        if (yVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            yVar = yVar7;
        }
        yVar.appliedAmountErrorLabel.setLabelText(PaymentCopyTextKt.paymentCopy(context, "payment_applied_value_hint"));
    }

    public /* synthetic */ StoredValueTileView(Context context, AttributeSet attributeSet, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i & 4) != 0 ? false : z);
    }
}
