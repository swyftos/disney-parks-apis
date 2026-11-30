package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import np.y;
import pm.l;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.k;
import t30.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001$\u0018\u00002\u00020\u0001:\u0001'B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "hideAmountInput", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Z)V", "", "d", "()V", "c", "Lr30/b;", "card", "", "imageSrc", "e", "(Lr30/b;Ljava/lang/String;)V", "getDisplayCard", "()Lr30/b;", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "tileViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "getTileViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "setTileViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;)V", "Lr30/b;", "Lnp/y;", "binding", "Lnp/y;", "Landroid/text/TextWatcher;", "appliedAmountWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/i", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/i;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueTileView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,193:1\n434#2:194\n507#2,5:195\n*S KotlinDebug\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView\n*L\n71#1:194\n71#1:195,5\n*E\n"})
public final class StoredValueTileView extends LinearLayout {
    private final i appliedAmountValidator;
    private final TextWatcher appliedAmountWatcher;
    private y binding;
    private DisplayCard card;
    public a tileViewListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "", "Lr30/b;", "card", "", "a", "(Lr30/b;)V", "b", "", "message", "c", "(Lr30/b;Ljava/lang/String;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(DisplayCard card);

        void b(DisplayCard card);

        void c(DisplayCard card, String message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueTileView(Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        j jVar = new j(this);
        this.appliedAmountWatcher = jVar;
        i iVar = new i(this);
        this.appliedAmountValidator = iVar;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        y yVarC = y.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(yVarC, "inflate(...)");
        this.binding = yVarC;
        y yVar = null;
        if (yVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVarC = null;
        }
        addView(yVarC.b());
        if (z) {
            y yVar2 = this.binding;
            if (yVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar2 = null;
            }
            yVar2.appliedAmountErrorLabel.setVisibility(8);
        } else {
            y yVar3 = this.binding;
            if (yVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar3 = null;
            }
            yVar3.appliedAmountErrorLabel.e(iVar);
            y yVar4 = this.binding;
            if (yVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                yVar4 = null;
            }
            yVar4.appliedAmountInputTxt.addTextChangedListener(jVar);
        }
        y yVar5 = this.binding;
        if (yVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar5 = null;
        }
        yVar5.appliedAmountInputTxt.setImportantForAccessibility(4);
        y yVar6 = this.binding;
        if (yVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar6 = null;
        }
        yVar6.currentBalanceNumberField.setText(f0.d(context, "payment_dollar_sign"));
        y yVar7 = this.binding;
        if (yVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            yVar = yVar7;
        }
        yVar.appliedAmountErrorLabel.setLabelText(f0.d(context, "payment_applied_value_hint"));
    }

    private final void c() {
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountInputTxt.removeTextChangedListener(this.appliedAmountWatcher);
    }

    private final void d() {
        c();
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountInputTxt.setEnabled(false);
        y yVar2 = this.binding;
        if (yVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar2 = null;
        }
        yVar2.appliedAmountInputTxt.setClickable(false);
        y yVar3 = this.binding;
        if (yVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar3 = null;
        }
        AbstractFloatLabelInput abstractFloatLabelInput = yVar3.appliedAmountErrorLabel;
        Intrinsics.checkNotNullExpressionValue(abstractFloatLabelInput, "appliedAmountErrorLabel");
        u.e(abstractFloatLabelInput, false, false, 2, null);
    }

    public final void e(DisplayCard card, String imageSrc) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        y yVar = this.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        AppCompatImageView appCompatImageView = yVar.storedValueImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "storedValueImageHolder");
        d0.a(appCompatImageView, imageSrc);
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
        if (card.getIssuer() == g30.b.SV) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            CharSequence text = yVar.currentBalanceNumberField.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String string = text.subSequence(0, 1).toString();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(card.getBalance(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = string + str2;
        }
        textView2.setText(str);
        CharSequence text2 = yVar.currentBalanceNumberField.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        text2.subSequence(0, 1).toString();
        Intrinsics.checkNotNullExpressionValue(String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(k.c(card.getBalance(), 2))}, 1)), "format(...)");
        Editable text3 = yVar.appliedAmountInputTxt.getText();
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        text3.insert(0, str3);
        if (card.getDetails().e() == g30.a.REWARDS_CARD) {
            TextView textView3 = yVar.currentBalanceLabel;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView3.setText(f0.d(context, "payment_rewards_card_total_points"));
            AbstractFloatLabelInput abstractFloatLabelInput = yVar.appliedAmountErrorLabel;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            abstractFloatLabelInput.setLabelText(f0.d(context2, "payment_points_to_apply"));
            TextView textView4 = yVar.storedValueCardTokenLabel;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView4.setText(f0.d(context3, "payment_rewards_card_with_line_break"));
        } else {
            TextView textView5 = yVar.currentBalanceLabel;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView5.setText(f0.d(context4, "payment_gift_card_total_value"));
            AbstractFloatLabelInput abstractFloatLabelInput2 = yVar.appliedAmountErrorLabel;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            abstractFloatLabelInput2.setLabelText(f0.d(context5, "payment_applied_value_hint"));
            TextView textView6 = yVar.storedValueCardTokenLabel;
            Context context6 = getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            textView6.setText(f0.d(context6, "payment_disney_gift_card"));
        }
        if (card.getIsLocked()) {
            d();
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
