package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtil;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionCheckBox;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionContentAwareTextField;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0002ae\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001hB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u000f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010!\u001a\u00020\u000f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b \u0010\u001eJ\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u000f¢\u0006\u0004\b%\u0010#J\r\u0010&\u001a\u00020\u000f¢\u0006\u0004\b&\u0010#J1\u0010+\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u000f2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u0010#J\r\u00107\u001a\u00020\u000f¢\u0006\u0004\b7\u0010#J\r\u00108\u001a\u00020\u000f¢\u0006\u0004\b8\u0010#J\u000f\u00109\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000f¢\u0006\u0004\b;\u0010#J!\u0010=\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010<\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u000f¢\u0006\u0004\b?\u0010#J\r\u0010@\u001a\u00020\u000f¢\u0006\u0004\b@\u0010#J#\u0010D\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0B¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\u000f2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0B¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u00020\u000f2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0B¢\u0006\u0004\bH\u0010GR\"\u0010I\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010JR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\\\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010d\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010`R\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;", "Landroid/widget/LinearLayout;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/view/View$OnFocusChangeListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "show", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "toggleCvvInput", "(ZLcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "balanceToDisplay", "Landroid/widget/TextView;", "viewToUpdate", "formatAppliedValue", "(DLandroid/widget/TextView;)V", "Lrm/x;", "getBinding", "()Lrm/x;", "Landroid/view/View;", "v", "validateCvv$dpay_ui_release", "(Landroid/view/View;)V", "validateCvv", "clearAmountModsIfNeeded$dpay_ui_release", "clearAmountModsIfNeeded", "focusOnAmountInput", "()V", "focusOnSecCode", "removeFocusFromCvv", "removeFocus", "", "imageSrc", "isCvvRequired", "showApplied", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;ZZ)V", "Landroid/widget/CompoundButton;", "buttonView", "isChecked", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "showDeclineState", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)V", "lockCard", "enableAmountMods", "disableAmountMods", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "validate", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "showGiftTokenLabel", "showRewardTokenLabel", "visible", "Lkotlin/Function0;", "listener", "handleDeleteButton", "(ZLkotlin/jvm/functions/Function0;)V", "setAppliedAmountListener", "(Lkotlin/jvm/functions/Function0;)V", "setCvvListener", "shouldFocusOnCVV", "Z", "getShouldFocusOnCVV", "()Z", "setShouldFocusOnCVV", "(Z)V", "amountEnabled", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "cntxt", "Landroid/content/Context;", "binding", "Lrm/x;", "cvvFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "Landroid/text/TextWatcher;", "cvvWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/StoredValueSummaryView$cvvValidator$1", "cvvValidator", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$cvvValidator$1;", "appliedAmountWatcher", "com/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1;", "StoredValueViewListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nStoredValueSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueSummaryView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueSummaryView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,564:1\n434#2:565\n507#2,5:566\n1#3:571\n*S KotlinDebug\n*F\n+ 1 StoredValueSummaryView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueSummaryView\n*L\n139#1:565\n139#1:566,5\n*E\n"})
public final class StoredValueSummaryView extends LinearLayout implements CompoundButton.OnCheckedChangeListener, View.OnFocusChangeListener {
    private boolean amountEnabled;

    @NotNull
    private final StoredValueSummaryView$appliedAmountValidator$1 appliedAmountValidator;

    @NotNull
    private final TextWatcher appliedAmountWatcher;
    private rm.x binding;

    @Nullable
    private DisplayCard card;

    @Nullable
    private Context cntxt;

    @NotNull
    private final View.OnFocusChangeListener cvvFocusChangeListener;

    @NotNull
    private final StoredValueSummaryView$cvvValidator$1 cvvValidator;

    @NotNull
    private final TextWatcher cvvWatcher;
    private boolean shouldFocusOnCVV;
    public StoredValueViewListener summaryViewListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "", "onAppliedAmountEntered", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "zeroAmountExcepted", "", "onAppliedAmountValidated", "onCvvEntered", "onCvvValidated", "onCheckBoxSelected", "isChecked", "onAppliedAmountError", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface StoredValueViewListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onAppliedAmountError(@NotNull StoredValueViewListener storedValueViewListener, @NotNull DisplayCard displayCard) {
                Intrinsics.checkNotNullParameter(displayCard, "card");
                StoredValueViewListener.super.onAppliedAmountError(displayCard);
            }
        }

        void onAppliedAmountEntered(@NotNull DisplayCard card, boolean zeroAmountExcepted);

        default void onAppliedAmountError(@NotNull DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
        }

        void onAppliedAmountValidated(@NotNull DisplayCard card);

        void onCheckBoxSelected(@NotNull DisplayCard card, boolean isChecked);

        void onCvvEntered(@NotNull DisplayCard card);

        void onCvvValidated(@Nullable DisplayCard card);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueSummaryView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cvvFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                StoredValueSummaryView.cvvFocusChangeListener$lambda$0(this.a, view, z);
            }
        };
        this.cvvWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueSummaryView$cvvWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                DisplayCard displayCard = this.this$0.card;
                rm.x xVar = null;
                if ((displayCard != null ? displayCard.getIssuer() : null) == IssuerNameEnum.SV) {
                    StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$1 = this.this$0.cvvValidator;
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    storedValueSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context2, "payment_cvv_error"));
                    rm.x xVar2 = this.this$0.binding;
                    if (xVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar2 = null;
                    }
                    TextView textView = xVar2.cvvErrorMessage;
                    Context context3 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    textView.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_cvv_missing"));
                } else {
                    StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$2 = this.this$0.cvvValidator;
                    Context context4 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    storedValueSummaryView$cvvValidator$2.setErrorMessage(PaymentCopyTextKt.paymentCopy(context4, "payment_card_ean_error"));
                    rm.x xVar3 = this.this$0.binding;
                    if (xVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar3 = null;
                    }
                    TextView textView2 = xVar3.cvvErrorMessage;
                    Context context5 = textView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    textView2.setText(PaymentCopyTextKt.paymentCopy(context5, "payment_card_ean_error"));
                }
                if (s != null && s.length() != 0) {
                    this.this$0.cvvValidator.validate(s.toString());
                    return;
                }
                rm.x xVar4 = this.this$0.binding;
                if (xVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar = xVar4;
                }
                xVar.cvvErrorMessage.setVisibility(0);
                this.this$0.cvvValidator.validate(String.valueOf(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CardDetails details;
                DisplayCard displayCard = this.this$0.card;
                if (displayCard == null || (details = displayCard.getDetails()) == null) {
                    return;
                }
                details.setSecurityCode(String.valueOf(s));
            }
        };
        this.cvvValidator = new StoredValueSummaryView$cvvValidator$1(this);
        this.appliedAmountWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueSummaryView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                rm.x xVar = this.this$0.binding;
                if (xVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar = null;
                }
                xVar.appliedAmountInputTxt.displayValidationStatus();
                rm.x xVar2 = this.this$0.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar2 = null;
                }
                TextView textView = xVar2.appliedAmountErrorLabel;
                rm.x xVar3 = this.this$0.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                int i = 0;
                if (xVar3.appliedAmountInputTxt.isValid()) {
                    rm.x xVar4 = this.this$0.binding;
                    if (xVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar4 = null;
                    }
                    DpayHyperionCheckBox dpayHyperionCheckBox = xVar4.giftCardSelectCardChkBx;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox, "giftCardSelectCardChkBx");
                    DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox, true, false, 2, (Object) null);
                    i = 8;
                } else {
                    if (s == null || StringsKt.isBlank(s)) {
                        rm.x xVar5 = this.this$0.binding;
                        if (xVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            xVar5 = null;
                        }
                        TextView textView2 = xVar5.appliedAmountErrorLabel;
                        Context context2 = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        textView2.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_amount_error"));
                    }
                    rm.x xVar6 = this.this$0.binding;
                    if (xVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar6 = null;
                    }
                    DpayHyperionCheckBox dpayHyperionCheckBox2 = xVar6.giftCardSelectCardChkBx;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox2, "giftCardSelectCardChkBx");
                    DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox2, false, false, 2, (Object) null);
                }
                textView.setVisibility(i);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence chars, int start, int before, int count) {
                DisplayCard displayCard;
                double dRound;
                if (chars != null) {
                    StoredValueSummaryView storedValueSummaryView = this.this$0;
                    if (chars.length() <= 0 || (displayCard = storedValueSummaryView.card) == null) {
                        return;
                    }
                    displayCard.setTouched(true);
                    displayCard.setOriginalAmountOnCard(displayCard.getAppliedAmount());
                    try {
                        dRound = DoubleExtensionsKt.round(Double.parseDouble(chars.toString()), 2);
                    } catch (NumberFormatException unused) {
                        dRound = 0.0d;
                    }
                    displayCard.setAppliedAmount(dRound);
                    displayCard.setAdjustingBalance(true);
                }
            }
        };
        this.appliedAmountValidator = new StoredValueSummaryView$appliedAmountValidator$1(this);
        this.cntxt = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(StoredValueSummaryView storedValueSummaryView, Context context, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        rm.x xVar = storedValueSummaryView.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        DpayHyperionContentAwareTextField dpayHyperionContentAwareTextField = xVar.appliedAmountInputTxt;
        if (dpayHyperionContentAwareTextField != null) {
            dpayHyperionContentAwareTextField.getGlobalVisibleRect(rect);
        }
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        storedValueSummaryView.clearAmountModsIfNeeded$dpay_ui_release(view);
        if (context == null || !(view instanceof EditText)) {
            return true;
        }
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((EditText) view).getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(StoredValueSummaryView storedValueSummaryView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        clearAmountModsIfNeeded$dpay_ui_release$default(storedValueSummaryView, null, 1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(StoredValueSummaryView storedValueSummaryView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        validateCvv$dpay_ui_release$default(storedValueSummaryView, null, 1, null);
        return false;
    }

    public static /* synthetic */ void clearAmountModsIfNeeded$dpay_ui_release$default(StoredValueSummaryView storedValueSummaryView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        storedValueSummaryView.clearAmountModsIfNeeded$dpay_ui_release(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cvvFocusChangeListener$lambda$0(StoredValueSummaryView storedValueSummaryView, View view, boolean z) {
        DisplayCard displayCard;
        if (z || (displayCard = storedValueSummaryView.card) == null) {
            return;
        }
        storedValueSummaryView.getSummaryViewListener().onCvvEntered(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableAmountMods$lambda$1(StoredValueSummaryView storedValueSummaryView) {
        rm.x xVar = storedValueSummaryView.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        if (xVar.appliedAmountInputTxt.isValid()) {
            rm.x xVar3 = storedValueSummaryView.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            DpayHyperionCheckBox dpayHyperionCheckBox = xVar3.giftCardSelectCardChkBx;
            Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox, "giftCardSelectCardChkBx");
            DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox, true, false, 2, (Object) null);
            rm.x xVar4 = storedValueSummaryView.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar2 = xVar4;
            }
            xVar2.appliedAmountErrorLabel.setVisibility(8);
            return;
        }
        rm.x xVar5 = storedValueSummaryView.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        TextView textView = xVar5.appliedAmountErrorLabel;
        textView.setVisibility(0);
        textView.setText(storedValueSummaryView.appliedAmountValidator.getErrorMessage());
        rm.x xVar6 = storedValueSummaryView.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        DpayHyperionCheckBox dpayHyperionCheckBox2 = xVar6.giftCardSelectCardChkBx;
        Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox2, "giftCardSelectCardChkBx");
        DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox2, false, false, 2, (Object) null);
    }

    private final void formatAppliedValue(double balanceToDisplay, TextView viewToUpdate) {
        String str;
        DisplayCard displayCard = this.card;
        IssuerNameEnum issuer = displayCard != null ? displayCard.getIssuer() : null;
        if ((issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(balanceToDisplay, 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(balanceToDisplay, 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = "$" + str2;
        }
        viewToUpdate.setText(str);
    }

    private final void toggleCvvInput(boolean show, DisplayCard card) {
        TextView textView;
        IssuerNameEnum issuer = card.getIssuer();
        IssuerNameEnum issuerNameEnum = IssuerNameEnum.SV;
        rm.x xVar = null;
        if (issuer == issuerNameEnum) {
            String svSecCodeLabel = CardValidator.INSTANCE.getSvSecCodeLabel();
            if (svSecCodeLabel == null) {
                Context context = getContext();
                svSecCodeLabel = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_cvv_label") : null;
            }
            rm.x xVar2 = this.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.cvvInputTxt.setHint(svSecCodeLabel + "*");
        } else {
            String eanLabel = CardValidator.INSTANCE.getEanLabel();
            if (eanLabel == null) {
                Context context2 = getContext();
                eanLabel = context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_ean_label") : null;
            }
            rm.x xVar3 = this.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            xVar3.cvvInputTxt.setHint(eanLabel + "*");
        }
        if (!show) {
            rm.x xVar4 = this.binding;
            if (xVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar4 = null;
            }
            xVar4.cvvLayout.setVisibility(8);
            rm.x xVar5 = this.binding;
            if (xVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar5 = null;
            }
            xVar5.cvvInputLabel.setVisibility(8);
            rm.x xVar6 = this.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar = xVar6;
            }
            xVar.cvvInputTxt.removeTextChangedListener(this.cvvWatcher);
            return;
        }
        rm.x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.cvvLayout.setVisibility(0);
        rm.x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar8 = null;
        }
        xVar8.cvvInputLabel.setVisibility(0);
        String securityCode = card.getDetails().getSecurityCode();
        if (securityCode == null || securityCode.length() == 0) {
            this.shouldFocusOnCVV = true;
            if (card.getIssuer() == issuerNameEnum) {
                StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$1 = this.cvvValidator;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                storedValueSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context3, "payment_cvv_error"));
                rm.x xVar9 = this.binding;
                if (xVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar9 = null;
                }
                textView = xVar9.cvvErrorMessage;
                Context context4 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                textView.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_cvv_missing"));
            } else {
                StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$2 = this.cvvValidator;
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                storedValueSummaryView$cvvValidator$2.setErrorMessage(PaymentCopyTextKt.paymentCopy(context5, "payment_card_ean_error"));
                rm.x xVar10 = this.binding;
                if (xVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar10 = null;
                }
                textView = xVar10.cvvErrorMessage;
                Context context6 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                textView.setText(PaymentCopyTextKt.paymentCopy(context6, "payment_card_ean_error"));
            }
            Intrinsics.checkNotNull(textView);
        } else {
            rm.x xVar11 = this.binding;
            if (xVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar11 = null;
            }
            xVar11.cvvInputTxt.setText(card.getDetails().getSecurityCode());
            this.cvvValidator.validate(card.getDetails().getSecurityCode());
        }
        rm.x xVar12 = this.binding;
        if (xVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar12 = null;
        }
        xVar12.cvvInputLabel.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.focusOnSecCode();
            }
        });
        rm.x xVar13 = this.binding;
        if (xVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar13 = null;
        }
        xVar13.cvvInputTxt.addTextChangedListener(this.cvvWatcher);
        rm.x xVar14 = this.binding;
        if (xVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar14;
        }
        xVar.cvvInputTxt.setOnFocusChangeListener(this.cvvFocusChangeListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void updateView$default(StoredValueSummaryView storedValueSummaryView, DisplayCard displayCard, String str, boolean z, boolean z2, int i, Object obj) throws NoWhenBranchMatchedException, IOException {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        storedValueSummaryView.updateView(displayCard, str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$7$0(Button button, StoredValueSummaryView storedValueSummaryView, View view) {
        button.setVisibility(8);
        storedValueSummaryView.enableAmountMods();
    }

    public static /* synthetic */ void validateCvv$dpay_ui_release$default(StoredValueSummaryView storedValueSummaryView, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        storedValueSummaryView.validateCvv$dpay_ui_release(view);
    }

    public final void clearAmountModsIfNeeded$dpay_ui_release(@Nullable View v) {
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.displayValidationStatus();
        if (this.amountEnabled) {
            rm.x xVar3 = this.binding;
            if (xVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar3 = null;
            }
            if (xVar3.appliedAmountInputTxt.isValid()) {
                rm.x xVar4 = this.binding;
                if (xVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar4 = null;
                }
                xVar4.giftCardSelectCardChkBx.setChecked(true);
                removeFocus();
                rm.x xVar5 = this.binding;
                if (xVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar2 = xVar5;
                }
                xVar2.appliedAmountInputTxt.clearFocus();
                disableAmountMods();
                if (v != null) {
                    v.clearFocus();
                }
            }
        }
    }

    public final void disableAmountMods() {
        this.amountEnabled = false;
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setVisibility(8);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.getEditText().removeTextChangedListener(this.appliedAmountWatcher);
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.appliedAmountInputTxt.setOnFocusChangeListener(null);
        rm.x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        if (xVar5.giftCardSelectCardChkBx.isChecked()) {
            rm.x xVar6 = this.binding;
            if (xVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                xVar2 = xVar6;
            }
            xVar2.adjustStoredValueAmountButton.setVisibility(0);
            return;
        }
        rm.x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar7;
        }
        xVar2.adjustStoredValueAmountButton.setVisibility(8);
    }

    public final void enableAmountMods() {
        this.amountEnabled = true;
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setVisibility(0);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.focusOnAmountInput();
            }
        });
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.appliedAmountInputTxt.getEditText().addTextChangedListener(this.appliedAmountWatcher);
        rm.x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.appliedAmountInputTxt.getEditText().setInputType(3);
        rm.x xVar6 = this.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        xVar6.appliedAmountInputTxt.addValidator(this.appliedAmountValidator);
        rm.x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.appliedAmountInputTxt.getEditText().setOnFocusChangeListener(this);
        rm.x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar8;
        }
        xVar2.appliedAmountInputTxt.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.view.u
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                StoredValueSummaryView.enableAmountMods$lambda$1(this.a);
            }
        });
        focusOnAmountInput();
    }

    public final void focusOnAmountInput() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.setWasRemoved(false);
        }
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    public final void focusOnSecCode() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.setWasRemoved(false);
        }
        DisplayCard displayCard2 = this.card;
        if (displayCard2 != null) {
            displayCard2.setTouched(true);
        }
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    @NotNull
    public final rm.x getBinding() {
        rm.x xVar = this.binding;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final boolean getShouldFocusOnCVV() {
        return this.shouldFocusOnCVV;
    }

    @NotNull
    public final StoredValueViewListener getSummaryViewListener() {
        StoredValueViewListener storedValueViewListener = this.summaryViewListener;
        if (storedValueViewListener != null) {
            return storedValueViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void handleDeleteButton(boolean visible, @NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cardSummaryDeleteButton.setVisibility(visible ? 0 : 8);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.cardSummaryDeleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }

    public final void lockCard() {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.setValidated(true);
        }
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cardSummaryDeleteButton.setVisibility(8);
        disableAmountMods();
        rm.x xVar2 = this.binding;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar2 = null;
        }
        xVar2.appliedAmountInputTxt.setClickable(false);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        LinearLayout linearLayout = xVar3.appliedAmountLayout;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "appliedAmountLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(linearLayout, true, false, 2, (Object) null);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(@NotNull CompoundButton buttonView, boolean isChecked) {
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            rm.x xVar = null;
            if (isChecked) {
                rm.x xVar2 = this.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar = xVar2;
                }
                if (xVar != null && (button = xVar.adjustStoredValueAmountButton) != null) {
                    button.setVisibility(8);
                }
                displayCard.setAppliedAmount(displayCard.getOriginalAmountOnCard());
            } else {
                rm.x xVar3 = this.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                if (xVar3 != null && (button2 = xVar3.adjustStoredValueAmountButton) != null) {
                    button2.setVisibility(8);
                }
                if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
                    rm.x xVar4 = this.binding;
                    if (xVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        xVar = xVar4;
                    }
                    if (xVar.appliedAmountInputTxt.isValid()) {
                        displayCard.setOriginalAmountOnCard(displayCard.getAppliedAmount());
                    }
                }
                displayCard.setAppliedAmount(0.0d);
            }
            displayCard.setWasRemoved(!isChecked);
            displayCard.setApplyAmount(isChecked);
            getSummaryViewListener().onAppliedAmountEntered(displayCard, true);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(@Nullable View v, boolean hasFocus) {
        DisplayCard displayCard;
        if (hasFocus || (displayCard = this.card) == null) {
            return;
        }
        displayCard.setAdjustingBalance(false);
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        if (!xVar.appliedAmountInputTxt.isValid()) {
            displayCard.setAppliedAmount(displayCard.getOriginalAmountOnCard());
        } else {
            disableAmountMods();
            getSummaryViewListener().onAppliedAmountEntered(displayCard, false);
        }
    }

    public final void removeFocus() {
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountInputTxt.displayValidationStatus();
    }

    public final void removeFocusFromCvv() {
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputLabel.displayValidationStatus();
    }

    public final void setAppliedAmountListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }

    public final void setCvvListener(@NotNull final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.appliedAmountLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }

    public final void setShouldFocusOnCVV(boolean z) {
        this.shouldFocusOnCVV = z;
    }

    public final void setSummaryViewListener(@NotNull StoredValueViewListener storedValueViewListener) {
        Intrinsics.checkNotNullParameter(storedValueViewListener, "<set-?>");
        this.summaryViewListener = storedValueViewListener;
    }

    public final void showDeclineState(@Nullable IssuerNameEnum issuer) {
        String svcInlineError;
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.declineErrorLine.setVisibility(0);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.declineErrorLayout.setVisibility(0);
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData == null || (svcInlineError = ContentCopyHelperKt.getSvcInlineError(contentCopyData, issuer)) == null) {
            return;
        }
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar4;
        }
        xVar2.declineErrorMessage.setText(svcInlineError);
    }

    public final void showGiftTokenLabel() {
        CardDetails details;
        String nickname;
        DisplayCard displayCard = this.card;
        rm.x xVar = null;
        if (displayCard != null && (details = displayCard.getDetails()) != null && (nickname = details.getNickname()) != null && !StringsKt.isBlank(nickname)) {
            rm.x xVar2 = this.binding;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                xVar2 = null;
            }
            xVar2.giftCardTokenLabel.setText(nickname);
        }
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.giftCardTokenLabel.setVisibility(0);
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar4;
        }
        xVar.rewardsCardTokenLabel.setVisibility(8);
    }

    public final void showRewardTokenLabel() {
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        TextView textView = xVar.rewardsCardTokenLabel;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card"));
        textView.setVisibility(0);
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.giftCardTokenLabel.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateView(@NotNull DisplayCard card, @NotNull String imageSrc, boolean isCvvRequired, boolean showApplied) throws NoWhenBranchMatchedException, IOException {
        String strPaymentCopy;
        String sVCardContentByKey;
        String strPaymentCopy2;
        String strPaymentCopy3;
        String sVCardContentByKey2;
        String sVCardContentByKey3;
        Double dValueOf = Double.valueOf(0.0d);
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        rm.x xVar = this.binding;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        AppCompatImageView appCompatImageView = xVar.storedValueImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "storedValueImageHolder");
        AsyncTaskInstrumentation.execute(new ImageDownloaderUtil(appCompatImageView), new String[]{imageSrc});
        xVar.storedValueTokenTxtView.setText(card.getDisplayNumber());
        TextView textView = xVar.storedValueTokenTxtView;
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
        String str = "";
        if (showApplied) {
            if (!card.getWasRemoved()) {
                dValueOf = Double.valueOf(card.getAppliedAmount());
            }
            CardValidator cardValidator = CardValidator.INSTANCE;
            ContentCopyData contentCopyData = cardValidator.getContentCopyData();
            if (contentCopyData == null || (sVCardContentByKey3 = ContentCopyHelperKt.getSVCardContentByKey(contentCopyData, PaymentsConstants.VALUE_APPLIED, card.getIssuer())) == null) {
                TextView textView2 = xVar.currentBalanceLabel;
                Context context = this.cntxt;
                if (context == null || (strPaymentCopy2 = PaymentCopyTextKt.paymentCopy(context, "payment_applied_value_hint")) == null) {
                    strPaymentCopy2 = "";
                }
                textView2.setText(strPaymentCopy2);
            } else {
                xVar.currentBalanceLabel.setText(sVCardContentByKey3);
            }
            ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
            if (contentCopyData2 == null || (sVCardContentByKey2 = ContentCopyHelperKt.getSVCardContentByKey(contentCopyData2, PaymentsConstants.BALANCE_LABEL, card.getIssuer())) == null) {
                TextView textView3 = xVar.totalBalanceLabel;
                Context context2 = this.cntxt;
                if (context2 == null || (strPaymentCopy3 = PaymentCopyTextKt.paymentCopy(context2, "payment_current_balance")) == null) {
                    strPaymentCopy3 = "";
                }
                textView3.setText(strPaymentCopy3);
            } else {
                xVar.totalBalanceLabel.setText(sVCardContentByKey2);
            }
            if (card.getDetails().getBalanceFailure().booleanValue()) {
                rm.x xVar2 = this.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar2 = null;
                }
                xVar2.totalBalanceNumberField.setText("");
                rm.x xVar3 = this.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                xVar3.totalBalanceNumberFieldOverflow.setText("");
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(card.getBalance(), 2))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                if (str2.length() <= 4) {
                    double balance = card.getBalance();
                    TextView textView4 = xVar.totalBalanceNumberField;
                    Intrinsics.checkNotNullExpressionValue(textView4, "totalBalanceNumberField");
                    formatAppliedValue(balance, textView4);
                } else {
                    double balance2 = card.getBalance();
                    TextView textView5 = xVar.totalBalanceNumberFieldOverflow;
                    Intrinsics.checkNotNullExpressionValue(textView5, "totalBalanceNumberFieldOverflow");
                    formatAppliedValue(balance2, textView5);
                }
            }
        } else {
            if (showApplied) {
                throw new NoWhenBranchMatchedException();
            }
            if (!card.getWasRemoved()) {
                dValueOf = Double.valueOf(card.getBalance());
            }
            ContentCopyData contentCopyData3 = CardValidator.INSTANCE.getContentCopyData();
            if (contentCopyData3 == null || (sVCardContentByKey = ContentCopyHelperKt.getSVCardContentByKey(contentCopyData3, PaymentsConstants.BALANCE_LABEL, card.getIssuer())) == null) {
                TextView textView6 = xVar.currentBalanceLabel;
                Context context3 = this.cntxt;
                if (context3 != null && (strPaymentCopy = PaymentCopyTextKt.paymentCopy(context3, "payment_current_balance")) != null) {
                    str = strPaymentCopy;
                }
                textView6.setText(str);
            } else {
                xVar.currentBalanceLabel.setText(sVCardContentByKey);
            }
            xVar.totalBalanceLayout.setVisibility(8);
        }
        double dDoubleValue = dValueOf.doubleValue();
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        TextView textView7 = xVar4.currentBalanceNumberField;
        Intrinsics.checkNotNullExpressionValue(textView7, "currentBalanceNumberField");
        formatAppliedValue(dDoubleValue, textView7);
        Editable text = xVar.appliedAmountInputTxt.getEditText().getText();
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        text.insert(0, str3);
        if (showApplied) {
            xVar.giftCardSelectCardChkBx.setChecked(!DoubleExtensionsKt.isNotPositive(dValueOf));
            xVar.giftCardSelectCardChkBx.setOnCheckedChangeListener(this);
            if (xVar.giftCardSelectCardChkBx.isChecked()) {
                final Button button = xVar.adjustStoredValueAmountButton;
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        StoredValueSummaryView.updateView$lambda$0$7$0(button, this, view);
                    }
                });
                button.setVisibility(0);
                Intrinsics.checkNotNull(button);
            } else {
                xVar.adjustStoredValueAmountButton.setVisibility(8);
            }
        } else {
            xVar.giftCardSelectCardChkBx.setVisibility(8);
        }
        if (xVar.giftCardSelectCardChkBx.isChecked()) {
            toggleCvvInput(isCvvRequired, card);
        }
    }

    public final void validate() {
        StoredValueSummaryView$appliedAmountValidator$1 storedValueSummaryView$appliedAmountValidator$1 = this.appliedAmountValidator;
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        String text = xVar.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        String text2 = xVar3.appliedAmountInputTxt.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        storedValueSummaryView$appliedAmountValidator$1.validate(StringsKt.substring(text, StringsKt.getIndices(text2)));
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        Editable text3 = xVar4.appliedAmountInputTxt.getEditText().getText();
        rm.x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar5;
        }
        int length = xVar2.appliedAmountInputTxt.getText().length();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        DisplayCard displayCard = this.card;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(displayCard != null ? displayCard.getAppliedAmount() : 0.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        text3.replace(0, length, str);
    }

    public final void validateCvv$dpay_ui_release(@Nullable View v) {
        rm.x xVar = this.binding;
        rm.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar = null;
        }
        xVar.cvvInputLabel.displayValidationStatus();
        removeFocusFromCvv();
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar2 = xVar3;
        }
        xVar2.cvvInputLabel.clearFocus();
        if (v != null) {
            v.clearFocus();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueSummaryView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cvvFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                StoredValueSummaryView.cvvFocusChangeListener$lambda$0(this.a, view, z);
            }
        };
        this.cvvWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueSummaryView$cvvWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                DisplayCard displayCard = this.this$0.card;
                rm.x xVar = null;
                if ((displayCard != null ? displayCard.getIssuer() : null) == IssuerNameEnum.SV) {
                    StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$1 = this.this$0.cvvValidator;
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    storedValueSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context2, "payment_cvv_error"));
                    rm.x xVar2 = this.this$0.binding;
                    if (xVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar2 = null;
                    }
                    TextView textView = xVar2.cvvErrorMessage;
                    Context context3 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    textView.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_cvv_missing"));
                } else {
                    StoredValueSummaryView$cvvValidator$1 storedValueSummaryView$cvvValidator$2 = this.this$0.cvvValidator;
                    Context context4 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    storedValueSummaryView$cvvValidator$2.setErrorMessage(PaymentCopyTextKt.paymentCopy(context4, "payment_card_ean_error"));
                    rm.x xVar3 = this.this$0.binding;
                    if (xVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar3 = null;
                    }
                    TextView textView2 = xVar3.cvvErrorMessage;
                    Context context5 = textView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    textView2.setText(PaymentCopyTextKt.paymentCopy(context5, "payment_card_ean_error"));
                }
                if (s != null && s.length() != 0) {
                    this.this$0.cvvValidator.validate(s.toString());
                    return;
                }
                rm.x xVar4 = this.this$0.binding;
                if (xVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    xVar = xVar4;
                }
                xVar.cvvErrorMessage.setVisibility(0);
                this.this$0.cvvValidator.validate(String.valueOf(s));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CardDetails details;
                DisplayCard displayCard = this.this$0.card;
                if (displayCard == null || (details = displayCard.getDetails()) == null) {
                    return;
                }
                details.setSecurityCode(String.valueOf(s));
            }
        };
        this.cvvValidator = new StoredValueSummaryView$cvvValidator$1(this);
        this.appliedAmountWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueSummaryView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                rm.x xVar = this.this$0.binding;
                if (xVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar = null;
                }
                xVar.appliedAmountInputTxt.displayValidationStatus();
                rm.x xVar2 = this.this$0.binding;
                if (xVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar2 = null;
                }
                TextView textView = xVar2.appliedAmountErrorLabel;
                rm.x xVar3 = this.this$0.binding;
                if (xVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    xVar3 = null;
                }
                int i = 0;
                if (xVar3.appliedAmountInputTxt.isValid()) {
                    rm.x xVar4 = this.this$0.binding;
                    if (xVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar4 = null;
                    }
                    DpayHyperionCheckBox dpayHyperionCheckBox = xVar4.giftCardSelectCardChkBx;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox, "giftCardSelectCardChkBx");
                    DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox, true, false, 2, (Object) null);
                    i = 8;
                } else {
                    if (s == null || StringsKt.isBlank(s)) {
                        rm.x xVar5 = this.this$0.binding;
                        if (xVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            xVar5 = null;
                        }
                        TextView textView2 = xVar5.appliedAmountErrorLabel;
                        Context context2 = this.this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        textView2.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_amount_error"));
                    }
                    rm.x xVar6 = this.this$0.binding;
                    if (xVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        xVar6 = null;
                    }
                    DpayHyperionCheckBox dpayHyperionCheckBox2 = xVar6.giftCardSelectCardChkBx;
                    Intrinsics.checkNotNullExpressionValue(dpayHyperionCheckBox2, "giftCardSelectCardChkBx");
                    DpayLayoutExtensionsKt.disableAllChildren$default((RelativeLayout) dpayHyperionCheckBox2, false, false, 2, (Object) null);
                }
                textView.setVisibility(i);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence chars, int start, int before, int count) {
                DisplayCard displayCard;
                double dRound;
                if (chars != null) {
                    StoredValueSummaryView storedValueSummaryView = this.this$0;
                    if (chars.length() <= 0 || (displayCard = storedValueSummaryView.card) == null) {
                        return;
                    }
                    displayCard.setTouched(true);
                    displayCard.setOriginalAmountOnCard(displayCard.getAppliedAmount());
                    try {
                        dRound = DoubleExtensionsKt.round(Double.parseDouble(chars.toString()), 2);
                    } catch (NumberFormatException unused) {
                        dRound = 0.0d;
                    }
                    displayCard.setAppliedAmount(dRound);
                    displayCard.setAdjustingBalance(true);
                }
            }
        };
        this.appliedAmountValidator = new StoredValueSummaryView$appliedAmountValidator$1(this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.disney.wdpro.l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        this.cntxt = context;
        rm.x xVarC = rm.x.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(xVarC, "inflate(...)");
        this.binding = xVarC;
        rm.x xVar = null;
        if (xVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVarC = null;
        }
        addView(xVarC.b());
        rm.x xVar2 = this.binding;
        if (xVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar2 = null;
        }
        RelativeLayout relativeLayoutB = xVar2.b();
        if (relativeLayoutB != null) {
            relativeLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.view.y
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return StoredValueSummaryView._init_$lambda$0(this.a, context, view, motionEvent);
                }
            });
        }
        rm.x xVar3 = this.binding;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar3 = null;
        }
        xVar3.appliedAmountInputTxt.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.view.z
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return StoredValueSummaryView._init_$lambda$1(this.a, textView, i, keyEvent);
            }
        });
        rm.x xVar4 = this.binding;
        if (xVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar4 = null;
        }
        xVar4.cvvInputTxt.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.view.a0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return StoredValueSummaryView._init_$lambda$2(this.a, textView, i, keyEvent);
            }
        });
        rm.x xVar5 = this.binding;
        if (xVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar5 = null;
        }
        xVar5.appliedAmountInputTxt.setImportantForAccessibility(4);
        rm.x xVar6 = this.binding;
        if (xVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar6 = null;
        }
        xVar6.adjustStoredValueAmountButton.setText(PaymentCopyTextKt.paymentCopy(context, "payment_edit_card_amount"));
        rm.x xVar7 = this.binding;
        if (xVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar7 = null;
        }
        xVar7.declineErrorMessage.setText(PaymentCopyTextKt.paymentCopy(context, "payment_remove_sv_card_decline_label"));
        rm.x xVar8 = this.binding;
        if (xVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar8 = null;
        }
        xVar8.appliedAmountErrorLabel.setText(PaymentCopyTextKt.paymentCopy(context, "payment_amount_error"));
        rm.x xVar9 = this.binding;
        if (xVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xVar9 = null;
        }
        xVar9.cardSummaryDeleteButton.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_delete_button"));
        rm.x xVar10 = this.binding;
        if (xVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            xVar = xVar10;
        }
        xVar.appliedAmountInputTxt.setLabel(PaymentCopyTextKt.paymentCopy(context, "payment_details_value_applied"));
    }
}
