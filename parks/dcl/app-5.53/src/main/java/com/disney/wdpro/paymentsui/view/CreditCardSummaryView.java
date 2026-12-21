package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PhoneValidator;
import com.disney.wdpro.paymentsui.utils.UsCanadaPhoneValidator;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.support.input.filter.LettersOnlyInputFilter;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreditCardSummaryView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u00029@\u0018\u00002\u00020\u00012\u00020\u0002:\u0001CB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001cJ\u001d\u0010\"\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "Landroid/widget/LinearLayout;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "countryCodes", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/util/List;)V", "", "dateString", "formatExpiryDate", "(Ljava/lang/String;)Ljava/lang/String;", "", "dateChars", "formatExpiryDateContentDescription", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "", "show", "secCode", "", "toggleCvvInput", "(ZLjava/lang/String;)V", "checkPhone", "()V", "focusOnCvvInput", "removeFocus", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "isCvvRequired", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Z)V", "updateViewWithDvic", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "usCanPhoneValidator", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "phoneValidator", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "com/disney/wdpro/paymentsui/view/CreditCardSummaryView$phoneNumberFilter$1", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$phoneNumberFilter$1;", "Landroid/text/TextWatcher;", "phoneWatcher", "Landroid/text/TextWatcher;", "cvvWatcher", "com/disney/wdpro/paymentsui/view/CreditCardSummaryView$cvvValidator$1", "cvvValidator", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$cvvValidator$1;", "SummaryViewListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CreditCardSummaryView extends LinearLayout implements Serializable {
    public Map<Integer, View> _$_findViewCache;
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;
    private DisplayCard card;
    private final CreditCardSummaryView$cvvValidator$1 cvvValidator;
    private final TextWatcher cvvWatcher;
    private final CreditCardSummaryView$phoneNumberFilter$1 phoneNumberFilter;
    private final PhoneValidator phoneValidator;
    private final TextWatcher phoneWatcher;
    public SummaryViewListener summaryViewListener;
    private final UsCanadaPhoneValidator usCanPhoneValidator;

    /* JADX INFO: compiled from: CreditCardSummaryView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "", "onCvvEntered", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "onCvvValidated", "()V", "onPhoneUpdated", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SummaryViewListener {
        void onCvvEntered(DisplayCard card);

        void onCvvValidated();

        void onPhoneUpdated(DisplayCard card);
    }

    /* JADX INFO: compiled from: CreditCardSummaryView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IssuerNameEnum.values().length];
            try {
                iArr[IssuerNameEnum.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IssuerNameEnum.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IssuerNameEnum.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IssuerNameEnum.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IssuerNameEnum.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IssuerNameEnum.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IssuerNameEnum.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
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
    public final SummaryViewListener getSummaryViewListener() throws UninitializedPropertyAccessException {
        SummaryViewListener summaryViewListener = this.summaryViewListener;
        if (summaryViewListener != null) {
            return summaryViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void setSummaryViewListener(SummaryViewListener summaryViewListener) {
        Intrinsics.checkNotNullParameter(summaryViewListener, "<set-?>");
        this.summaryViewListener = summaryViewListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.disney.wdpro.paymentsui.view.CreditCardSummaryView$cvvValidator$1, com.disney.wdpro.support.input.validation.AbstractValidator] */
    public CreditCardSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher();
        this.usCanPhoneValidator = new UsCanadaPhoneValidator();
        this.phoneValidator = new PhoneValidator();
        this.phoneNumberFilter = new LettersOnlyInputFilter() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
            }
        };
        this.phoneWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneWatcher$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) throws IOException {
                this.this$0._$_findCachedViewById(R.id.phoneNumberInput).setContentDescription(new Regex("[0-9](?!$)").replace(String.valueOf(editable), "$0 "));
                this.this$0.checkPhone();
            }
        };
        this.cvvWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$cvvWatcher$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s == null || s.length() == 0) {
                    ((RelativeLayout) this.this$0._$_findCachedViewById(R.id.cvvLayout)).setContentDescription(this.this$0.getContext().getString(R.string.payment_enter_security_code_content_invalid_empty));
                    setErrorMessage(this.this$0.getResources().getString(R.string.payment_cvv_error));
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                DisplayCard displayCard = this.this$0.card;
                CardDetails details = displayCard != null ? displayCard.getDetails() : null;
                if (details != null) {
                    details.setSecurityCode(String.valueOf(s));
                }
                DisplayCard displayCard2 = this.this$0.card;
                if (displayCard2 != null) {
                    this.this$0.getSummaryViewListener().onCvvEntered(displayCard2);
                }
            }
        };
        ?? r0 = new AbstractValidator() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$cvvValidator$1
            public boolean validate(String input) {
                CardValidator cardValidator = CardValidator.INSTANCE;
                DisplayCard displayCard = this.this$0.card;
                boolean zValidateSecurityCode = cardValidator.validateSecurityCode(input, displayCard != null ? displayCard.getIssuer() : null);
                if (zValidateSecurityCode) {
                    this.this$0._$_findCachedViewById(R.id.cvvInputTxt).setBackgroundResource(R.drawable.white_box_gray_border);
                    ((RelativeLayout) this.this$0._$_findCachedViewById(R.id.cvvLayout)).setContentDescription(this.this$0.getContext().getString(R.string.payment_enter_security_code_content_valid));
                    this.this$0.getSummaryViewListener().onCvvValidated();
                    return zValidateSecurityCode;
                }
                ((RelativeLayout) this.this$0._$_findCachedViewById(R.id.cvvLayout)).setContentDescription(this.this$0.getContext().getString(R.string.payment_enter_security_code_content_invalid_empty));
                this.this$0._$_findCachedViewById(R.id.cvvInputTxt).setBackgroundResource(R.drawable.white_box_blue_border);
                return zValidateSecurityCode;
            }
        };
        this.cvvValidator = r0;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…em,\n                0, 0)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ((LayoutInflater) systemService).inflate(R.layout.item_credit_card_summary, (ViewGroup) this, true);
        ((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).setContentDescription(context.getString(R.string.payment_enter_security_code_content_new));
        r0.setErrorMessage(getResources().getString(R.string.payment_cvv_missing));
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.cvvInputLabel)).addValidatorToChild(r0);
        _$_findCachedViewById(R.id.cvvInputTxt).setImportantForAccessibility(4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardSummaryView(Context context, AttributeSet attributeSet, List<? extends UICountry> countryCodes) throws UninitializedPropertyAccessException {
        this(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(countryCodes, "countryCodes");
        ((LinearLayout) _$_findCachedViewById(R.id.phoneNumberContainer)).setVisibility(0);
        _$_findCachedViewById(R.id.phoneNumberInput).setInputType(3);
        _$_findCachedViewById(R.id.phoneNumberInput).setFilters((InputFilter[]) new CreditCardSummaryView$phoneNumberFilter$1[]{this.phoneNumberFilter});
        PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput = (PhoneCodePickerFloatLabelInput) _$_findCachedViewById(R.id.countryCodeInputLabel);
        String string = getResources().getString(R.string.payment_country_code);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.payment_country_code)");
        phoneCodePickerFloatLabelInput.loadContent(countryCodes, string);
        PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput2 = (PhoneCodePickerFloatLabelInput) _$_findCachedViewById(R.id.countryCodeInputLabel);
        String country = Locale.US.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "US.country");
        phoneCodePickerFloatLabelInput2.setSelectedCountryByCountryCode(country);
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.phoneNumberInputLabel)).addValidatorToChild(this.usCanPhoneValidator);
        this.usCanPhoneValidator.setErrorMessage(getResources().getString(R.string.payment_phone_num_error_us_can));
        this.phoneValidator.setErrorMessage(getResources().getString(R.string.payment_phone_num_error));
        ((PhoneCodePickerFloatLabelInput) _$_findCachedViewById(R.id.countryCodeInputLabel)).addOnSelectionChangedListener(new PickerFloatLabelInput.OnSelectionChangeListener<UICountry>() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // com.disney.wdpro.paymentsui.view.PickerFloatLabelInput.OnSelectionChangeListener
            public void onSelectionChanged(UICountry entry) throws UninitializedPropertyAccessException, IOException {
                Intrinsics.checkNotNullParameter(entry, "entry");
                CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).clearFocus();
                String code = entry.getCode();
                Locale locale = Locale.US;
                if (Intrinsics.areEqual(code, locale.getCountry()) || Intrinsics.areEqual(entry.getCode(), Locale.CANADA.getCountry())) {
                    ((AbstractFloatLabelInput) CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInputLabel)).removeAllValidators();
                    ((AbstractFloatLabelInput) CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInputLabel)).addValidatorToChild(CreditCardSummaryView.this.usCanPhoneValidator);
                } else {
                    ((AbstractFloatLabelInput) CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInputLabel)).removeAllValidators();
                    ((AbstractFloatLabelInput) CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInputLabel)).addValidatorToChild(CreditCardSummaryView.this.phoneValidator);
                }
                CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).removeTextChangedListener(CreditCardSummaryView.this.activePhoneFormatter);
                CreditCardSummaryView.this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(entry.getCode());
                Editable text = CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).getText();
                Intrinsics.checkNotNullExpressionValue(text, "phoneNumberInput.text");
                if (!StringsKt.isBlank(text)) {
                    Editable text2 = CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "phoneNumberInput.text");
                    String strReplace = new Regex("[^\\d]").replace(text2, "");
                    if (Intrinsics.areEqual(entry.getCode(), locale.getCountry()) || Intrinsics.areEqual(entry.getCode(), Locale.CANADA.getCountry())) {
                        strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
                    }
                    CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).setText(strReplace);
                    CreditCardSummaryView.this.activePhoneFormatter.afterTextChanged(CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInput).getText());
                }
                ((AbstractFloatLabelInput) CreditCardSummaryView.this._$_findCachedViewById(R.id.phoneNumberInputLabel)).displayValidationStatus();
                CreditCardSummaryView.this.checkPhone();
            }
        });
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.phoneNumberInputLabel)).addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CreditCardSummaryView._init_$lambda$0(this.f$0, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CreditCardSummaryView this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z) {
            this$0._$_findCachedViewById(R.id.phoneNumberInput).removeTextChangedListener(this$0.activePhoneFormatter);
            UICountry selection = ((PhoneCodePickerFloatLabelInput) this$0._$_findCachedViewById(R.id.countryCodeInputLabel)).getSelection();
            String code = selection != null ? selection.getCode() : null;
            Editable text = this$0._$_findCachedViewById(R.id.phoneNumberInput).getText();
            if (text == null || text.length() == 0) {
                return;
            }
            Editable text2 = this$0._$_findCachedViewById(R.id.phoneNumberInput).getText();
            Intrinsics.checkNotNullExpressionValue(text2, "phoneNumberInput.text");
            String strReplace = new Regex("[^\\d]").replace(text2, "");
            if (Intrinsics.areEqual(code, Locale.US.getCountry()) || Intrinsics.areEqual(code, Locale.CANADA.getCountry())) {
                strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
            }
            this$0._$_findCachedViewById(R.id.phoneNumberInput).setText(strReplace);
            PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = new PhoneNumberFormattingTextWatcher(code);
            this$0.activePhoneFormatter = phoneNumberFormattingTextWatcher;
            phoneNumberFormattingTextWatcher.afterTextChanged(this$0._$_findCachedViewById(R.id.phoneNumberInput).getText());
            return;
        }
        this$0._$_findCachedViewById(R.id.phoneNumberInput).addTextChangedListener(this$0.activePhoneFormatter);
    }

    public final void focusOnCvvInput() {
        _$_findCachedViewById(R.id.cvvInputTxt).requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    public final void removeFocus() {
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.phoneNumberInputLabel)).displayValidationStatus();
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.cvvInputLabel)).displayValidationStatus();
        ((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).announceForAccessibility(((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).getContentDescription());
    }

    public final void updateView(DisplayCard card, boolean isCvvRequired) {
        Integer numValueOf;
        int i;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tokenTxtView);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tokenTxtView);
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        String strReplace = new Regex("[0-9](?!$)").replace(str2, "$0 ");
        String string = getContext().getString(R.string.payment_zero);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.payment_zero)");
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", string, false, 4, (Object) null));
        IssuerNameEnum issuer = card.getIssuer();
        if ((issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) == 4) {
            card.getIsDisneyVisa();
        }
        switch (issuer != null ? WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()] : -1) {
            case 1:
                numValueOf = Integer.valueOf(R.string.payment_credit_card_amex);
                break;
            case 2:
                numValueOf = Integer.valueOf(R.string.payment_master_card);
                break;
            case 3:
                numValueOf = Integer.valueOf(R.string.payment_discover_card);
                break;
            case 4:
                if (card.getIsDisneyVisa()) {
                    i = R.string.payment_disney_visa_card;
                } else {
                    i = R.string.payment_visa_card;
                }
                numValueOf = Integer.valueOf(i);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.string.payment_diners_club_card);
                break;
            case 6:
                numValueOf = Integer.valueOf(R.string.payment_jcb_card);
                break;
            case 7:
                numValueOf = Integer.valueOf(R.string.payment_credit_china_union_pay);
                break;
            default:
                numValueOf = null;
                break;
        }
        if (issuer == IssuerNameEnum.AMX) {
            _$_findCachedViewById(R.id.cvvInputTxt).setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            _$_findCachedViewById(R.id.cvvInputTxt).setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        AppCompatImageView cardImageHolder = _$_findCachedViewById(R.id.cardImageHolder);
        Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(cardImageHolder, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
        if (numValueOf != null) {
            _$_findCachedViewById(R.id.cardImageHolder).setContentDescription(getResources().getString(numValueOf.intValue()));
        }
        String exprDate = card.getDetails().getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate, "card.details.exprDate");
        String expiryDate = formatExpiryDate(exprDate);
        ((TextView) _$_findCachedViewById(R.id.expireTextView)).setText(getResources().getString(R.string.payment_expires_abbr) + ' ' + expiryDate);
        ((TextView) _$_findCachedViewById(R.id.expireTextView)).setContentDescription(formatExpiryDateContentDescription(expiryDate));
        if (CardHelperKt.isExpired(card)) {
            ((TextView) _$_findCachedViewById(R.id.expireTextView)).setTextColor(getResources().getColor(R.color.payment_error));
            ((LinearLayout) _$_findCachedViewById(R.id.expireCardErrorLabel)).setVisibility(0);
            ((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(R.id.phoneNumberContainer)).setVisibility(8);
        } else {
            String securityCode = card.getDetails().getSecurityCode();
            boolean z = ((securityCode == null || StringsKt.isBlank(securityCode)) && isCvvRequired) || (card.getIsCardOnFile() && CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired()) || (((LinearLayout) _$_findCachedViewById(R.id.phoneNumberContainer)).getVisibility() == 0 && CardValidator.INSTANCE.getFinancialSettingsHelper().getPhoneNumberRequired());
            CardDetails details = card.getDetails();
            toggleCvvInput(z, details != null ? details.getSecurityCode() : null);
            if (((LinearLayout) _$_findCachedViewById(R.id.phoneNumberContainer)).getVisibility() == 0) {
                _$_findCachedViewById(R.id.phoneNumberInput).addTextChangedListener(this.phoneWatcher);
            }
        }
        ((TextView) _$_findCachedViewById(R.id.addressLine1TextView)).setText(card.getDetails().getBillingAddress().getAddressLine1());
        String addressLine2 = card.getDetails().getBillingAddress().getAddressLine2();
        if (addressLine2 != null) {
            ((TextView) _$_findCachedViewById(R.id.addressLine2TextView)).setText(addressLine2);
            ((TextView) _$_findCachedViewById(R.id.addressLine2TextView)).setVisibility(0);
        }
        ((TextView) _$_findCachedViewById(R.id.addressCityTextView)).setText(card.getDetails().getBillingAddress().getCity());
        ((TextView) _$_findCachedViewById(R.id.addressStateTextView)).setText(card.getDetails().getBillingAddress().getStateProvince());
        ((TextView) _$_findCachedViewById(R.id.addressZipTextView)).setText(card.getDetails().getBillingAddress().getPostalCode());
        if (!StringsKt.equals(card.getDetails().getBillingAddress().getCountry(), "US", true) || CardValidator.INSTANCE.getFinancialSettingsHelper().getDisplayCountry()) {
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.addressCountryTextView);
            CardValidator cardValidator = CardValidator.INSTANCE;
            Address billingAddress = card.getDetails().getBillingAddress();
            Intrinsics.checkNotNullExpressionValue(billingAddress, "card.details.billingAddress");
            textView3.setText(cardValidator.findCountryName(billingAddress));
            textView3.setVisibility(0);
        }
    }

    public final void updateViewWithDvic(DisplayCard card) {
        Unit unit;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tokenTxtView);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        textView.setText(str);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tokenTxtView);
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        String strReplace = new Regex("[0-9](?!$)").replace(str2, "$0 ");
        String string = getContext().getString(R.string.payment_zero);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.payment_zero)");
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", string, false, 4, (Object) null));
        String exprDate = card.getDetails().getExprDate();
        Intrinsics.checkNotNullExpressionValue(exprDate, "card.details.exprDate");
        String expiryDate = formatExpiryDate(exprDate);
        ((TextView) _$_findCachedViewById(R.id.expireTextView)).setText(getResources().getString(R.string.payment_expires) + ' ' + expiryDate);
        ((TextView) _$_findCachedViewById(R.id.expireTextView)).setContentDescription(formatExpiryDateContentDescription(expiryDate));
        String cardArtName = card.getCardArtName();
        if (cardArtName != null) {
            AppCompatImageView cardImageHolder = _$_findCachedViewById(R.id.cardImageHolder);
            Intrinsics.checkNotNullExpressionValue(cardImageHolder, "cardImageHolder");
            String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
            if (creditCardImageUrlForDvicCard == null) {
                creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
            }
            ImageDownloaderUtilKt.getIcon(cardImageHolder, creditCardImageUrlForDvicCard);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            AppCompatImageView cardImageHolder2 = _$_findCachedViewById(R.id.cardImageHolder);
            Intrinsics.checkNotNullExpressionValue(cardImageHolder2, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(cardImageHolder2, CardValidator.INSTANCE.getCardImages("m").get("dvis"));
        }
        _$_findCachedViewById(R.id.cardImageHolder).setContentDescription(getResources().getString(R.string.payment_disney_visa_card));
        toggleCvvInput(false, null);
        ((TextView) _$_findCachedViewById(R.id.addressLine1TextView)).setVisibility(8);
        if (card.getDetails().getBillingAddress().getAddressLine2() != null) {
            ((TextView) _$_findCachedViewById(R.id.addressLine2TextView)).setVisibility(8);
        }
        ((TextView) _$_findCachedViewById(R.id.addressCityTextView)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.addressStateTextView)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.addressZipTextView)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.addressComaSeparator)).setVisibility(8);
    }

    private final String formatExpiryDate(String dateString) throws ParseException {
        String str = new SimpleDateFormat("MM/yyyy", Locale.getDefault()).format(new SimpleDateFormat("MMyy", Locale.getDefault()).parse(dateString));
        Intrinsics.checkNotNullExpressionValue(str, "SimpleDateFormat(\"MM/yyy…etDefault()).format(date)");
        return str;
    }

    private final String formatExpiryDateContentDescription(CharSequence dateChars) {
        return getResources().getString(R.string.payment_expires) + ' ' + new DateFormatSymbols().getMonths()[Integer.parseInt(StringsKt.take(dateChars, 2).toString()) - 1] + ' ' + ((Object) StringsKt.takeLast(dateChars, 4));
    }

    private final void toggleCvvInput(boolean show, String secCode) {
        if (show) {
            ((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).setVisibility(0);
            ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.cvvInputLabel)).setVisibility(0);
            if (secCode != null && secCode.length() != 0) {
                _$_findCachedViewById(R.id.cvvInputTxt).setText(secCode);
            }
            _$_findCachedViewById(R.id.cvvInputTxt).addTextChangedListener(this.cvvWatcher);
            return;
        }
        ((RelativeLayout) _$_findCachedViewById(R.id.cvvLayout)).setVisibility(8);
        ((AbstractFloatLabelInput) _$_findCachedViewById(R.id.cvvInputLabel)).setVisibility(8);
        _$_findCachedViewById(R.id.cvvInputTxt).removeTextChangedListener(this.cvvWatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPhone() throws IOException {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            String phoneCountry = displayCard.getPhoneCountry();
            String phoneNumber = displayCard.getDetails().getProfilePhone().getPhoneNumber();
            UICountry selection = ((PhoneCodePickerFloatLabelInput) _$_findCachedViewById(R.id.countryCodeInputLabel)).getSelection();
            String code = selection != null ? selection.getCode() : null;
            String str = "";
            if (code == null) {
                code = "";
            } else {
                Intrinsics.checkNotNullExpressionValue(code, "countryCodeInputLabel.getSelection()?.code?: \"\"");
            }
            displayCard.setPhoneCountry(code);
            CardDetails details = displayCard.getDetails();
            UICountry selection2 = ((PhoneCodePickerFloatLabelInput) _$_findCachedViewById(R.id.countryCodeInputLabel)).getSelection();
            String dialCode = selection2 != null ? selection2.getDialCode() : null;
            if (dialCode != null) {
                Intrinsics.checkNotNullExpressionValue(dialCode, "countryCodeInputLabel.ge…election()?.dialCode?: \"\"");
                str = dialCode;
            }
            String string = _$_findCachedViewById(R.id.phoneNumberInput).getText().toString();
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = string.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "filterTo(StringBuilder(), predicate).toString()");
            details.setProfilePhone(new Phone(str, string2));
            if (Intrinsics.areEqual(phoneCountry, displayCard.getPhoneCountry()) && Intrinsics.areEqual(phoneNumber, displayCard.getDetails().getProfilePhone().getPhoneNumber())) {
                return;
            }
            getSummaryViewListener().onPhoneUpdated(displayCard);
        }
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }
}
