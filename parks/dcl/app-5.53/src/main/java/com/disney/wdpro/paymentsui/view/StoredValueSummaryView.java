package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayLayoutExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtil;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StoredValueSummaryView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001-\u0018\u00002\u00020\u0001:\u00010B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nJ\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\nR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "focusOnAmountInput", "()V", "removeFocus", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "imageSrc", "", "showApplied", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "issuer", "showDeclineState", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)V", "lockCard", "disableAmountMods", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "validate", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Landroid/view/View;", "view", "Landroid/view/View;", "cntxt", "Landroid/content/Context;", "Landroid/text/TextWatcher;", "appliedAmountWatcher", "Landroid/text/TextWatcher;", "com/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1", "appliedAmountValidator", "Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$appliedAmountValidator$1;", "StoredValueViewListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class StoredValueSummaryView extends LinearLayout {
    public Map<Integer, View> _$_findViewCache;
    private final StoredValueSummaryView$appliedAmountValidator$1 appliedAmountValidator;
    private final TextWatcher appliedAmountWatcher;
    private DisplayCard card;
    private Context cntxt;
    public StoredValueViewListener summaryViewListener;
    private View view;

    /* JADX INFO: compiled from: StoredValueSummaryView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/StoredValueSummaryView$StoredValueViewListener;", "", "onAppliedAmountEntered", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onAppliedAmountValidated", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface StoredValueViewListener {
        void onAppliedAmountEntered(DisplayCard card);

        void onAppliedAmountValidated(DisplayCard card);
    }

    /* JADX INFO: compiled from: StoredValueSummaryView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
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
    public final StoredValueViewListener getSummaryViewListener() throws UninitializedPropertyAccessException {
        StoredValueViewListener storedValueViewListener = this.summaryViewListener;
        if (storedValueViewListener != null) {
            return storedValueViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void setSummaryViewListener(StoredValueViewListener storedValueViewListener) {
        Intrinsics.checkNotNullParameter(storedValueViewListener, "<set-?>");
        this.summaryViewListener = storedValueViewListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoredValueSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.appliedAmountWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.StoredValueSummaryView$appliedAmountWatcher$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) throws UninitializedPropertyAccessException {
                ((AbstractFloatLabelInput) this.this$0._$_findCachedViewById(R.id.appliedAmountErrorLabel)).displayValidationStatus();
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence chars, int start, int before, int count) {
                DisplayCard displayCard;
                if (chars != null) {
                    StoredValueSummaryView storedValueSummaryView = this.this$0;
                    if (chars.length() <= 0 || (displayCard = storedValueSummaryView.card) == null) {
                        return;
                    }
                    displayCard.setAppliedAmount(DoubleExtensionsKt.round(Double.parseDouble(chars.toString()), 2));
                    storedValueSummaryView.getSummaryViewListener().onAppliedAmountEntered(displayCard);
                }
            }
        };
        StoredValueSummaryView$appliedAmountValidator$1 storedValueSummaryView$appliedAmountValidator$1 = new StoredValueSummaryView$appliedAmountValidator$1(this);
        this.appliedAmountValidator = storedValueSummaryView$appliedAmountValidator$1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…em,\n                0, 0)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        this.cntxt = context;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.item_stored_value_card_summary, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(R.layou…ard_summary , this, true)");
        this.view = viewInflate;
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel)).addValidatorToChild(storedValueSummaryView$appliedAmountValidator$1);
        _$_findCachedViewById(R.id.appliedAmountInputTxt).setImportantForAccessibility(4);
    }

    public final void focusOnAmountInput() {
        _$_findCachedViewById(R.id.appliedAmountInputTxt).requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void removeFocus() throws UninitializedPropertyAccessException {
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.appliedAmountErrorLabel)).displayValidationStatus();
    }

    public static /* synthetic */ void updateView$default(StoredValueSummaryView storedValueSummaryView, DisplayCard displayCard, String str, boolean z, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            z = true;
        }
        storedValueSummaryView.updateView(displayCard, str, z);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0102  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:39:0x0131  */
    public final void updateView(DisplayCard card, String imageSrc, boolean showApplied) throws IOException {
        Unit unitValueOf;
        String string;
        IssuerNameEnum issuer;
        int i;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        this.card = card;
        AppCompatImageView storedValueImageHolder = _$_findCachedViewById(R.id.storedValueImageHolder);
        Intrinsics.checkNotNullExpressionValue(storedValueImageHolder, "storedValueImageHolder");
        AsyncTaskInstrumentation.execute(new ImageDownloaderUtil(storedValueImageHolder), new String[]{imageSrc});
        ((TextView) _$_findCachedViewById(R.id.storedValueTokenTxtView)).setText(card.getDisplayNumber());
        TextView textView = (TextView) _$_findCachedViewById(R.id.storedValueTokenTxtView);
        String displayNumber = card.getDisplayNumber();
        StringBuilder sb = new StringBuilder();
        int length = displayNumber.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = displayNumber.charAt(i2);
            if (cCharAt != '*') {
                sb.append(cCharAt);
            }
        }
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "filterTo(StringBuilder(), predicate).toString()");
        textView.setContentDescription(string4);
        String str = "";
        Unit unit = null;
        if (showApplied) {
            unitValueOf = Double.valueOf(card.getAppliedAmount());
            String sVCardContentByKey = ContentCopyHelperKt.getSVCardContentByKey(CardValidator.INSTANCE.getContentCopyData(), "valueApplied", card.getIssuer());
            if (sVCardContentByKey != null) {
                ((TextView) _$_findCachedViewById(R.id.currentBalanceLabel)).setText(sVCardContentByKey);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.currentBalanceLabel);
                Context context = this.cntxt;
                if (context != null && (string3 = context.getString(R.string.payment_applied_value_hint)) != null) {
                    str = string3;
                }
                textView2.setText(str);
            }
        } else {
            if (!showApplied) {
                unitValueOf = Double.valueOf(card.getBalance());
                String sVCardContentByKey2 = ContentCopyHelperKt.getSVCardContentByKey(CardValidator.INSTANCE.getContentCopyData(), "balanceLabel", card.getIssuer());
                if (sVCardContentByKey2 != null) {
                    ((TextView) _$_findCachedViewById(R.id.currentBalanceLabel)).setText(sVCardContentByKey2);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    TextView textView3 = (TextView) _$_findCachedViewById(R.id.currentBalanceLabel);
                    Context context2 = this.cntxt;
                    if (context2 != null && (string = context2.getString(R.string.payment_current_balance)) != null) {
                        str = string;
                    }
                    textView3.setText(str);
                }
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.currentBalanceNumberField);
            issuer = card.getIssuer();
            if (issuer == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
            }
            if (i == 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                string2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(unit.doubleValue(), 2))}, 1));
                Intrinsics.checkNotNullExpressionValue(string2, "format(format, *args)");
            } else {
                StringBuilder sb2 = new StringBuilder();
                CharSequence text = ((TextView) _$_findCachedViewById(R.id.currentBalanceNumberField)).getText();
                Intrinsics.checkNotNullExpressionValue(text, "currentBalanceNumberField.text");
                sb2.append(text.subSequence(0, 1).toString());
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(unit.doubleValue(), 2))}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                sb2.append(str2);
                string2 = sb2.toString();
            }
            textView4.setText(string2);
            Editable text2 = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
            text2.insert(0, str3);
        }
        unit = unitValueOf;
        TextView textView5 = (TextView) _$_findCachedViewById(R.id.currentBalanceNumberField);
        issuer = card.getIssuer();
        if (issuer == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
        }
        if (i == 1) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            string2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(unit.doubleValue(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(string2, "format(format, *args)");
        } else {
            StringBuilder sb3 = new StringBuilder();
            CharSequence text3 = ((TextView) _$_findCachedViewById(R.id.currentBalanceNumberField)).getText();
            Intrinsics.checkNotNullExpressionValue(text3, "currentBalanceNumberField.text");
            sb3.append(text3.subSequence(0, 1).toString());
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(DoubleExtensionsKt.round(unit.doubleValue(), 2))}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
            sb3.append(str4);
            string2 = sb3.toString();
        }
        textView5.setText(string2);
        Editable text4 = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
        String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(card.getAppliedAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(format, *args)");
        text4.insert(0, str5);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void showDeclineState(IssuerNameEnum issuer) throws UninitializedPropertyAccessException {
        View view = this.view;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        ((LinearLayout) view.findViewById(R.id.declineErrorLine)).setVisibility(0);
        View view3 = this.view;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view3 = null;
        }
        ((LinearLayout) view3.findViewById(R.id.declineErrorLayout)).setVisibility(0);
        String svcInlineError = ContentCopyHelperKt.getSvcInlineError(CardValidator.INSTANCE.getContentCopyData(), issuer);
        if (svcInlineError != null) {
            View view4 = this.view;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                view2 = view4;
            }
            ((TextView) view2.findViewById(R.id.declineErrorMessage)).setText(svcInlineError);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void lockCard() throws UninitializedPropertyAccessException {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            displayCard.setValidated(true);
        }
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        ((ImageButton) view.findViewById(R.id.cardSummaryDeleteButton)).setVisibility(8);
        disableAmountMods();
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
        RelativeLayout relativeLayout = (RelativeLayout) view3.findViewById(R.id.appliedAmountLayout);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "view.appliedAmountLayout");
        DpayLayoutExtensionsKt.disableAllChildren$default(relativeLayout, true, false, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void disableAmountMods() throws UninitializedPropertyAccessException {
        View view = this.view;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        ((RelativeLayout) view.findViewById(R.id.appliedAmountLayout)).setVisibility(8);
        View view3 = this.view;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view3 = null;
        }
        ((AbstractFloatLabelInput) view3.findViewById(R.id.appliedAmountErrorLabel)).setVisibility(8);
        View view4 = this.view;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        } else {
            view2 = view4;
        }
        view2.findViewById(R.id.appliedAmountInputTxt).removeTextChangedListener(this.appliedAmountWatcher);
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final void validate() {
        StoredValueSummaryView$appliedAmountValidator$1 storedValueSummaryView$appliedAmountValidator$1 = this.appliedAmountValidator;
        Editable text = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
        Intrinsics.checkNotNullExpressionValue(text, "appliedAmountInputTxt.text");
        Editable text2 = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
        Intrinsics.checkNotNullExpressionValue(text2, "appliedAmountInputTxt.text");
        storedValueSummaryView$appliedAmountValidator$1.validate(StringsKt.substring(text, StringsKt.getIndices(text2)));
        Editable text3 = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText();
        int length = _$_findCachedViewById(R.id.appliedAmountInputTxt).getText().length();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        DisplayCard displayCard = this.card;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(displayCard != null ? displayCard.getAppliedAmount() : 0.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        text3.replace(0, length, str);
    }
}
