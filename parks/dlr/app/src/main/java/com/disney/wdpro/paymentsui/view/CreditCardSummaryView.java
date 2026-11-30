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
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.Phone;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PhoneValidator;
import com.disney.wdpro.paymentsui.utils.UsCanadaPhoneValidator;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField;
import com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002HO\u0018\u00002\u00020\u00012\u00020\u0002:\u0001RB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010!J\u001d\u0010'\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001b¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010$¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00102\b\b\u0002\u0010-\u001a\u00020\u001b¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "Landroid/widget/LinearLayout;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countryCodes", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/util/List;)V", "Landroid/view/View;", "v", "", "onClicked", "(Landroid/view/View;)V", "", "dateString", "formatExpiryDate", "(Ljava/lang/String;)Ljava/lang/String;", "", "dateChars", "formatExpiryDateContentDescription", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "", "show", "secCode", "toggleCvvInput", "(ZLjava/lang/String;)V", "checkPhone", "()V", "focusOnCvvInput", "removeFocus", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "isCvvRequired", "updateView", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Z)V", "updateViewWithDvic", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "disable", "disableAddCardButton", "(Z)V", "Landroid/view/View$OnClickListener;", "listener", "setCvvClickListener", "(Landroid/view/View$OnClickListener;)V", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "Lrm/v;", "binding", "Lrm/v;", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "usCanPhoneValidator", "Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "phoneValidator", "Lcom/disney/wdpro/paymentsui/utils/PhoneValidator;", "com/disney/wdpro/paymentsui/view/CreditCardSummaryView$phoneNumberFilter$1", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$phoneNumberFilter$1;", "Landroid/text/TextWatcher;", "phoneWatcher", "Landroid/text/TextWatcher;", "cvvWatcher", "com/disney/wdpro/paymentsui/view/CreditCardSummaryView$cvvValidator$1", "cvvValidator", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$cvvValidator$1;", "SummaryViewListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/CreditCardSummaryView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,438:1\n434#2:439\n507#2,5:440\n*S KotlinDebug\n*F\n+ 1 CreditCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/CreditCardSummaryView\n*L\n366#1:439\n366#1:440,5\n*E\n"})
public final class CreditCardSummaryView extends LinearLayout implements Serializable {

    @NotNull
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;
    private rm.v binding;

    @Nullable
    private DisplayCard card;

    @NotNull
    private final CreditCardSummaryView$cvvValidator$1 cvvValidator;

    @NotNull
    private final TextWatcher cvvWatcher;

    @NotNull
    private final CreditCardSummaryView$phoneNumberFilter$1 phoneNumberFilter;

    @NotNull
    private final PhoneValidator phoneValidator;

    @NotNull
    private final TextWatcher phoneWatcher;
    public SummaryViewListener summaryViewListener;

    @NotNull
    private final UsCanadaPhoneValidator usCanPhoneValidator;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$SummaryViewListener;", "", "onCvvEntered", "", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCvvValidated", "onCardSummaryClicked", "onPhoneUpdated", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SummaryViewListener {
        void onCardSummaryClicked(@NotNull DisplayCard card);

        void onCvvEntered(@NotNull DisplayCard card);

        void onCvvValidated();

        void onPhoneUpdated(@NotNull DisplayCard card);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1] */
    public CreditCardSummaryView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher();
        this.usCanPhoneValidator = new UsCanadaPhoneValidator();
        this.phoneValidator = new PhoneValidator();
        this.phoneNumberFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
            }
        };
        this.phoneWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) throws IOException {
                rm.v vVar = this.this$0.binding;
                if (vVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar = null;
                }
                vVar.phoneNumberInput.setContentDescription(new Regex("[0-9](?!$)").replace(String.valueOf(editable), "$0 "));
                this.this$0.checkPhone();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }
        };
        this.cvvWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$cvvWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s == null || s.length() == 0) {
                    rm.v vVar = this.this$0.binding;
                    rm.v vVar2 = null;
                    if (vVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar = null;
                    }
                    LinearLayout linearLayout = vVar.cvvLayout;
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    linearLayout.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, "payment_enter_security_code_content_invalid_empty"));
                    CreditCardSummaryView$cvvValidator$1 creditCardSummaryView$cvvValidator$1 = this.this$0.cvvValidator;
                    Context context3 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    creditCardSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context3, "payment_cvv_error"));
                    rm.v vVar3 = this.this$0.binding;
                    if (vVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        vVar2 = vVar3;
                    }
                    TextView textView = vVar2.cvvErrorMessage;
                    textView.setVisibility(0);
                    Context context4 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    textView.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_cvv_missing"));
                    this.this$0.cvvValidator.validate(String.valueOf(s));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CardDetails details;
                DisplayCard displayCard = this.this$0.card;
                if (displayCard != null && (details = displayCard.getDetails()) != null) {
                    details.setSecurityCode(String.valueOf(s));
                }
                DisplayCard displayCard2 = this.this$0.card;
                if (displayCard2 != null) {
                    this.this$0.getSummaryViewListener().onCvvEntered(displayCard2);
                }
            }
        };
        this.cvvValidator = new CreditCardSummaryView$cvvValidator$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CreditCardSummaryView creditCardSummaryView) {
        rm.v vVar = creditCardSummaryView.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        TextView textView = vVar.phoneNumberInputErrorLabel;
        textView.setVisibility(0);
        textView.setText(creditCardSummaryView.phoneValidator.getErrorMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(CreditCardSummaryView creditCardSummaryView, View view, boolean z) {
        rm.v vVar = null;
        if (z) {
            rm.v vVar2 = creditCardSummaryView.binding;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar = vVar2;
            }
            vVar.phoneNumberInput.getEditText().addTextChangedListener(creditCardSummaryView.activePhoneFormatter);
            return;
        }
        rm.v vVar3 = creditCardSummaryView.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        com.disney.wdpro.support.international_phone_numbers.e selectedCountry = vVar3.countryCodeInput.getSelectedCountry();
        String strA = selectedCountry != null ? selectedCountry.a() : null;
        rm.v vVar4 = creditCardSummaryView.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        String text = vVar4.phoneNumberInput.getText();
        if (text == null || text.length() == 0) {
            return;
        }
        rm.v vVar5 = creditCardSummaryView.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        String text2 = vVar5.phoneNumberInput.getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strReplace = new Regex("[^\\d]").replace(text2, "");
        if (Intrinsics.areEqual(strA, Locale.US.getCountry()) || Intrinsics.areEqual(strA, Locale.CANADA.getCountry())) {
            strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
        }
        rm.v vVar6 = creditCardSummaryView.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.phoneNumberInput.setText(strReplace);
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = new PhoneNumberFormattingTextWatcher(strA);
        creditCardSummaryView.activePhoneFormatter = phoneNumberFormattingTextWatcher;
        rm.v vVar7 = creditCardSummaryView.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        phoneNumberFormattingTextWatcher.afterTextChanged(vVar7.phoneNumberInput.getEditText().getText());
        rm.v vVar8 = creditCardSummaryView.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        TextView textView = vVar8.phoneNumberInputErrorLabel;
        rm.v vVar9 = creditCardSummaryView.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar9;
        }
        textView.setVisibility(vVar.phoneNumberInput.isValid() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPhone() throws IOException {
        String strA;
        String strB;
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            String phoneCountry = displayCard.getPhoneCountry();
            String phoneNumber = displayCard.getDetails().getProfilePhone().getPhoneNumber();
            rm.v vVar = this.binding;
            rm.v vVar2 = null;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e selectedCountry = vVar.countryCodeInput.getSelectedCountry();
            String str = "";
            if (selectedCountry == null || (strA = selectedCountry.a()) == null) {
                strA = "";
            }
            displayCard.setPhoneCountry(strA);
            CardDetails details = displayCard.getDetails();
            rm.v vVar3 = this.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar3 = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e selectedCountry2 = vVar3.countryCodeInput.getSelectedCountry();
            if (selectedCountry2 != null && (strB = selectedCountry2.b()) != null) {
                str = strB;
            }
            rm.v vVar4 = this.binding;
            if (vVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar2 = vVar4;
            }
            String string = vVar2.phoneNumberInput.getText().toString();
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = string.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            details.setProfilePhone(new Phone(str, sb.toString()));
            if (Intrinsics.areEqual(phoneCountry, displayCard.getPhoneCountry()) && Intrinsics.areEqual(phoneNumber, displayCard.getDetails().getProfilePhone().getPhoneNumber())) {
                return;
            }
            getSummaryViewListener().onPhoneUpdated(displayCard);
        }
    }

    public static /* synthetic */ void disableAddCardButton$default(CreditCardSummaryView creditCardSummaryView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        creditCardSummaryView.disableAddCardButton(z);
    }

    private final String formatExpiryDate(String dateString) throws ParseException {
        String str = new SimpleDateFormat("MM/yyyy", Locale.getDefault()).format(new SimpleDateFormat("MMyy", Locale.getDefault()).parse(dateString));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String formatExpiryDateContentDescription(CharSequence dateChars) {
        String str = new DateFormatSymbols().getMonths()[Integer.parseInt(StringsKt.take(dateChars, 2).toString()) - 1];
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return PaymentCopyTextKt.paymentCopy(context, "payment_expires") + " " + str + " " + ((Object) StringsKt.takeLast(dateChars, 4));
    }

    private final void onClicked(View v) {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            getSummaryViewListener().onCardSummaryClicked(displayCard);
        }
    }

    private final void toggleCvvInput(boolean show, String secCode) {
        rm.v vVar = null;
        if (!show) {
            rm.v vVar2 = this.binding;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar2 = null;
            }
            vVar2.cvvLayout.setVisibility(8);
            rm.v vVar3 = this.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar3 = null;
            }
            vVar3.cvvInputLabel.setVisibility(8);
            rm.v vVar4 = this.binding;
            if (vVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar = vVar4;
            }
            vVar.cvvInputTxt.removeTextChangedListener(this.cvvWatcher);
            return;
        }
        rm.v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.cvvLayout.setVisibility(0);
        rm.v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.cvvInputLabel.setVisibility(0);
        if (secCode == null || secCode.length() == 0) {
            String securityCodeLabel = CardValidator.INSTANCE.getSecurityCodeLabel();
            if (securityCodeLabel == null) {
                Context context = getContext();
                securityCodeLabel = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_security_code_label") : null;
            }
            rm.v vVar7 = this.binding;
            if (vVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar7 = null;
            }
            vVar7.cvvInputTxt.setHint(securityCodeLabel + "*");
        } else {
            rm.v vVar8 = this.binding;
            if (vVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar8 = null;
            }
            vVar8.cvvInputTxt.setText(secCode);
        }
        rm.v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar9;
        }
        vVar.cvvInputTxt.addTextChangedListener(this.cvvWatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateView$lambda$0$4(CreditCardSummaryView creditCardSummaryView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardSummaryView.onClicked(view);
    }

    public final void disableAddCardButton(boolean disable) {
        rm.v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        Button button = vVar.useDiffCreditCardButton;
        if (button != null) {
            button.setVisibility(disable ? 8 : 0);
        }
    }

    public final void focusOnCvvInput() {
        rm.v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvInputTxt.requestFocus();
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
    public final SummaryViewListener getSummaryViewListener() {
        SummaryViewListener summaryViewListener = this.summaryViewListener;
        if (summaryViewListener != null) {
            return summaryViewListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void removeFocus() {
        rm.v vVar = this.binding;
        rm.v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvInputLabel.displayValidationStatus();
        rm.v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        LinearLayout linearLayout = vVar3.cvvLayout;
        rm.v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar2 = vVar4;
        }
        linearLayout.announceForAccessibility(vVar2.cvvLayout.getContentDescription());
    }

    public final void setCvvClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        rm.v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvLayout.setOnClickListener(listener);
    }

    public final void setSummaryViewListener(@NotNull SummaryViewListener summaryViewListener) {
        Intrinsics.checkNotNullParameter(summaryViewListener, "<set-?>");
        this.summaryViewListener = summaryViewListener;
    }

    public final void updateView(@NotNull DisplayCard card, boolean isCvvRequired) throws ParseException {
        String str;
        CharSequence issuerName;
        String exprDate;
        Intrinsics.checkNotNullParameter(card, "card");
        rm.v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        this.card = card;
        TextView textView = vVar.tokenTxtView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView.setText(str2);
        TextView textView2 = vVar.tokenTxtView;
        String str3 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String strReplace = new Regex("[0-9](?!$)").replace(str3, "$0 ");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", PaymentCopyTextKt.paymentCopy(context, "payment_zero"), false, 4, (Object) null));
        IssuerNameEnum issuer = card.getIssuer();
        switch (issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case 1:
                str = "payment_credit_card_amex";
                break;
            case 2:
                str = "payment_master_card";
                break;
            case 3:
                str = "payment_discover_card";
                break;
            case 4:
                str = !card.isDisneyVisa() ? "payment_visa_card" : "payment_disney_visa_card";
                break;
            case com.disney.wdpro.park.feature_flags.a.START_WAIT_SECONDS /* 5 */:
                str = "payment_diners_club_card";
                break;
            case 6:
                str = "payment_jcb_card";
                break;
            case 7:
                str = "payment_credit_china_union_pay";
                break;
            default:
                str = null;
                break;
        }
        if (issuer == IssuerNameEnum.AMX) {
            vVar.cvvInputTxt.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            vVar.cvvInputTxt.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        AppCompatImageView appCompatImageView = vVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        ImageDownloaderUtilKt.getIcon(appCompatImageView, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
        if (str != null) {
            AppCompatImageView appCompatImageView2 = vVar.cardImageHolder;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appCompatImageView2.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, str));
        }
        CardDetails details = card.getDetails();
        if (details != null && (exprDate = details.getExprDate()) != null) {
            String expiryDate = formatExpiryDate(exprDate);
            TextView textView3 = vVar.expireTextView;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_expires_abbr") + " " + expiryDate);
            vVar.expireTextView.setContentDescription(formatExpiryDateContentDescription(expiryDate));
        }
        TextView textView4 = vVar.issuerTxtViewLabel;
        if (card.isDisneyVisa()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            issuerName = PaymentCopyTextKt.paymentCopyAsHtml(context4, "payment_save_dvic_header", new Object[0]);
        } else {
            issuerName = CardHelperKt.getIssuerName(this, card);
        }
        textView4.setText(issuerName);
        if (CardHelperKt.isExpired(card)) {
            vVar.expireTextView.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_error));
            vVar.expireCardErrorLabel.setVisibility(0);
            vVar.cvvLayout.setVisibility(8);
            vVar.phoneNumberContainer.setVisibility(8);
        } else {
            boolean z = isCvvRequired || (card.isCardOnFile() && CardValidator.INSTANCE.getFinancialSettingsHelper().getStoredCvvRequired());
            CardDetails details2 = card.getDetails();
            toggleCvvInput(z, details2 != null ? details2.getSecurityCode() : null);
            if (vVar.phoneNumberContainer.getVisibility() == 0) {
                vVar.phoneNumberInput.getEditText().addTextChangedListener(this.phoneWatcher);
            }
        }
        Address billingAddress = card.getDetails().getBillingAddress();
        if (billingAddress != null) {
            vVar.addressLine1TextView.setText(billingAddress.getAddressLine1());
            String addressLine2 = billingAddress.getAddressLine2();
            if (addressLine2 != null) {
                vVar.addressLine2TextView.setText(addressLine2);
                vVar.addressLine2TextView.setVisibility(0);
            }
            vVar.addressCityTextView.setText(billingAddress.getCity());
            vVar.addressStateTextView.setText(billingAddress.getStateProvince());
            vVar.addressZipTextView.setText(billingAddress.getPostalCode());
            if (!StringsKt.equals(billingAddress.getCountry(), PaymentsConstants.US, true) || CardValidator.INSTANCE.getFinancialSettingsHelper().getDisplayCountry()) {
                TextView textView5 = vVar.addressCountryTextView;
                textView5.setText(CardValidator.INSTANCE.findCountryName(billingAddress));
                textView5.setVisibility(0);
            }
        } else {
            vVar.billingAddressLayout.setVisibility(8);
            vVar.addressInvalidErrorLabel.setVisibility(0);
        }
        vVar.useDiffCreditCardButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardSummaryView.updateView$lambda$0$4(this.a, view);
            }
        });
    }

    public final void updateViewWithDvic(@NotNull DisplayCard card) throws ParseException {
        String exprDate;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        rm.v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        TextView textView = vVar.tokenTxtView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        TextView textView2 = vVar.tokenTxtView;
        String str2 = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(card.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String strReplace = new Regex("[0-9](?!$)").replace(str2, "$0 ");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", PaymentCopyTextKt.paymentCopy(context, "payment_zero"), false, 4, (Object) null));
        CardDetails details = card.getDetails();
        if (details != null && (exprDate = details.getExprDate()) != null) {
            String expiryDate = formatExpiryDate(exprDate);
            TextView textView3 = vVar.expireTextView;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setText(PaymentCopyTextKt.paymentCopy(context2, "payment_expires_abbr") + " " + expiryDate);
            vVar.expireTextView.setContentDescription(formatExpiryDateContentDescription(expiryDate));
        }
        String cardArtName = card.getCardArtName();
        if (cardArtName != null) {
            AppCompatImageView appCompatImageView = vVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
            String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
            if (creditCardImageUrlForDvicCard == null) {
                creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS);
            }
            ImageDownloaderUtilKt.getIcon(appCompatImageView, creditCardImageUrlForDvicCard);
        } else {
            AppCompatImageView appCompatImageView2 = vVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "cardImageHolder");
            ImageDownloaderUtilKt.getIcon(appCompatImageView2, CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS));
        }
        AppCompatImageView appCompatImageView3 = vVar.cardImageHolder;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        appCompatImageView3.setContentDescription(PaymentCopyTextKt.paymentCopy(context3, "payment_disney_visa_card"));
        TextView textView4 = vVar.issuerTxtViewLabel;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setText(PaymentCopyTextKt.paymentCopyAsHtml(context4, "payment_save_dvic_header", new Object[0]));
        toggleCvvInput(false, null);
        vVar.addressLine1TextView.setText(card.getDetails().getBillingAddress().getAddressLine1());
        String addressLine2 = card.getDetails().getBillingAddress().getAddressLine2();
        if (addressLine2 != null && addressLine2.length() > 0) {
            vVar.addressLine2TextView.setVisibility(0);
            vVar.addressLine2TextView.setText(addressLine2);
        }
        vVar.addressCityTextView.setText(card.getDetails().getBillingAddress().getCity());
        vVar.addressStateTextView.setText(card.getDetails().getBillingAddress().getStateProvince());
        vVar.addressZipTextView.setText(card.getDetails().getBillingAddress().getPostalCode());
        if (!StringsKt.equals(card.getDetails().getBillingAddress().getCountry(), PaymentsConstants.US, true) || CardValidator.INSTANCE.getFinancialSettingsHelper().getDisplayCountry()) {
            TextView textView5 = vVar.addressCountryTextView;
            CardValidator cardValidator = CardValidator.INSTANCE;
            Address billingAddress = card.getDetails().getBillingAddress();
            Intrinsics.checkNotNullExpressionValue(billingAddress, "getBillingAddress(...)");
            textView5.setText(cardValidator.findCountryName(billingAddress));
            textView5.setVisibility(0);
        }
        vVar.useDiffCreditCardButton.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1] */
    public CreditCardSummaryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher();
        this.usCanPhoneValidator = new UsCanadaPhoneValidator();
        this.phoneValidator = new PhoneValidator();
        this.phoneNumberFilter = new com.disney.wdpro.support.input.filter.d() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneNumberFilter$1
            protected boolean isCharAllowed(char c) {
                return Character.isDigit(c) || c == ' ' || c == '-' || c == '(' || c == ')' || c == '+';
            }
        };
        this.phoneWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$phoneWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) throws IOException {
                rm.v vVar = this.this$0.binding;
                if (vVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar = null;
                }
                vVar.phoneNumberInput.setContentDescription(new Regex("[0-9](?!$)").replace(String.valueOf(editable), "$0 "));
                this.this$0.checkPhone();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(s, "s");
            }
        };
        this.cvvWatcher = new TextWatcher() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView$cvvWatcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s == null || s.length() == 0) {
                    rm.v vVar = this.this$0.binding;
                    rm.v vVar2 = null;
                    if (vVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar = null;
                    }
                    LinearLayout linearLayout = vVar.cvvLayout;
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    linearLayout.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, "payment_enter_security_code_content_invalid_empty"));
                    CreditCardSummaryView$cvvValidator$1 creditCardSummaryView$cvvValidator$1 = this.this$0.cvvValidator;
                    Context context3 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    creditCardSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context3, "payment_cvv_error"));
                    rm.v vVar3 = this.this$0.binding;
                    if (vVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        vVar2 = vVar3;
                    }
                    TextView textView = vVar2.cvvErrorMessage;
                    textView.setVisibility(0);
                    Context context4 = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    textView.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_cvv_missing"));
                    this.this$0.cvvValidator.validate(String.valueOf(s));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CardDetails details;
                DisplayCard displayCard = this.this$0.card;
                if (displayCard != null && (details = displayCard.getDetails()) != null) {
                    details.setSecurityCode(String.valueOf(s));
                }
                DisplayCard displayCard2 = this.this$0.card;
                if (displayCard2 != null) {
                    this.this$0.getSummaryViewListener().onCvvEntered(displayCard2);
                }
            }
        };
        CreditCardSummaryView$cvvValidator$1 creditCardSummaryView$cvvValidator$1 = new CreditCardSummaryView$cvvValidator$1(this);
        this.cvvValidator = creditCardSummaryView$cvvValidator$1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.disney.wdpro.l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        rm.v vVar = null;
        if (this.binding == null) {
            rm.v vVarC = rm.v.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(vVarC, "inflate(...)");
            this.binding = vVarC;
            if (vVarC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVarC = null;
            }
            addView(vVarC.b());
        }
        rm.v vVar2 = this.binding;
        if (vVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar2 = null;
        }
        vVar2.cvvLayout.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_enter_security_code_content_new"));
        creditCardSummaryView$cvvValidator$1.setErrorMessage(PaymentCopyTextKt.paymentCopy(context, "payment_cvv_missing"));
        rm.v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        vVar3.cvvInputLabel.addValidatorToChild(creditCardSummaryView$cvvValidator$1);
        rm.v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        vVar4.cvvInputTxt.setImportantForAccessibility(4);
        rm.v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.phoneNumberInputErrorLabel.setText(PaymentCopyTextKt.paymentCopy(context, "payment_phone_num_error"));
        rm.v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.billingAddressLabelTextView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_billing_address"));
        rm.v vVar7 = this.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        vVar7.useDiffCreditCardButton.setText(PaymentCopyTextKt.paymentCopy(context, "payment_use_diff_card"));
        rm.v vVar8 = this.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        vVar8.creditSummaryAddressErrorPrimary.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_address_error_message"));
        rm.v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar9 = null;
        }
        vVar9.creditSummaryAddressErrorSuggestion.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_address_suggestion_message"));
        rm.v vVar10 = this.binding;
        if (vVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar10 = null;
        }
        vVar10.creditSummaryExpireErrorPrimary.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_expired_error_message"));
        rm.v vVar11 = this.binding;
        if (vVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar11 = null;
        }
        vVar11.creditSummaryExpireErrorSuggestion.setText(PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_card_expired_suggestion_message"));
        rm.v vVar12 = this.binding;
        if (vVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar12 = null;
        }
        vVar12.tokenTxtViewPrefix.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_ending_in"));
        rm.v vVar13 = this.binding;
        if (vVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar13 = null;
        }
        vVar13.cvvInputTxt.setHint(PaymentCopyTextKt.paymentCopy(context, "payment_cvv_label"));
        rm.v vVar14 = this.binding;
        if (vVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar14;
        }
        vVar.phoneNumberInput.setLabel(PaymentCopyTextKt.paymentCopy(context, "payment_phone_num_label"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardSummaryView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull List<? extends com.disney.wdpro.support.international_phone_numbers.e> list) {
        this(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "countryCodes");
        rm.v vVar = this.binding;
        rm.v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.phoneNumberContainer.setVisibility(0);
        rm.v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        vVar3.phoneNumberInput.getEditText().setInputType(3);
        rm.v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        vVar4.phoneNumberInput.getEditText().setFilters((InputFilter[]) new CreditCardSummaryView$phoneNumberFilter$1[]{this.phoneNumberFilter});
        rm.v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.countryCodeInput.loadContent(list, PaymentCopyTextKt.paymentCopy(context, "payment_country_code"));
        rm.v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.countryCodeInput.setSelectedCountryByCountryCode(Locale.US.getCountry());
        rm.v vVar7 = this.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        vVar7.phoneNumberInput.addValidator(this.usCanPhoneValidator);
        this.usCanPhoneValidator.setErrorMessage(PaymentCopyTextKt.paymentCopy(context, "payment_phone_num_error_us_can"));
        this.phoneValidator.setErrorMessage(PaymentCopyTextKt.paymentCopy(context, "payment_phone_num_error"));
        rm.v vVar8 = this.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        vVar8.phoneNumberInput.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener() { // from class: com.disney.wdpro.paymentsui.view.h
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.ValidationFieldListener
            public final void onValidationErrorFired() {
                CreditCardSummaryView._init_$lambda$0(this.a);
            }
        });
        rm.v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar9 = null;
        }
        vVar9.countryCodeInput.addOnEntryChangeListener(new DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener<com.disney.wdpro.support.international_phone_numbers.e>() { // from class: com.disney.wdpro.paymentsui.view.CreditCardSummaryView.2
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.OnSelectionChangeListener
            public void onSelectionChanged(com.disney.wdpro.support.international_phone_numbers.e entry) throws IOException {
                Intrinsics.checkNotNullParameter(entry, "entry");
                rm.v vVar10 = CreditCardSummaryView.this.binding;
                rm.v vVar11 = null;
                if (vVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar10 = null;
                }
                vVar10.phoneNumberInput.clearFocus();
                String strA = entry.a();
                Locale locale = Locale.US;
                if (Intrinsics.areEqual(strA, locale.getCountry()) || Intrinsics.areEqual(entry.a(), Locale.CANADA.getCountry())) {
                    rm.v vVar12 = CreditCardSummaryView.this.binding;
                    if (vVar12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar12 = null;
                    }
                    vVar12.phoneNumberInput.clearValidators();
                    rm.v vVar13 = CreditCardSummaryView.this.binding;
                    if (vVar13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar13 = null;
                    }
                    vVar13.phoneNumberInput.addValidator(CreditCardSummaryView.this.usCanPhoneValidator);
                } else {
                    rm.v vVar14 = CreditCardSummaryView.this.binding;
                    if (vVar14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar14 = null;
                    }
                    vVar14.phoneNumberInput.clearValidators();
                    rm.v vVar15 = CreditCardSummaryView.this.binding;
                    if (vVar15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar15 = null;
                    }
                    vVar15.phoneNumberInput.addValidator(CreditCardSummaryView.this.phoneValidator);
                }
                CreditCardSummaryView.this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(entry.a());
                rm.v vVar16 = CreditCardSummaryView.this.binding;
                if (vVar16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar16 = null;
                }
                String text = vVar16.phoneNumberInput.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (!StringsKt.isBlank(text)) {
                    rm.v vVar17 = CreditCardSummaryView.this.binding;
                    if (vVar17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar17 = null;
                    }
                    String text2 = vVar17.phoneNumberInput.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    String strReplace = new Regex("[^\\d]").replace(text2, "");
                    if (Intrinsics.areEqual(entry.a(), locale.getCountry()) || Intrinsics.areEqual(entry.a(), Locale.CANADA.getCountry())) {
                        strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
                    }
                    rm.v vVar18 = CreditCardSummaryView.this.binding;
                    if (vVar18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar18 = null;
                    }
                    vVar18.phoneNumberInput.setText(strReplace);
                    PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = CreditCardSummaryView.this.activePhoneFormatter;
                    rm.v vVar19 = CreditCardSummaryView.this.binding;
                    if (vVar19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        vVar19 = null;
                    }
                    phoneNumberFormattingTextWatcher.afterTextChanged(vVar19.phoneNumberInput.getEditText().getText());
                }
                rm.v vVar20 = CreditCardSummaryView.this.binding;
                if (vVar20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    vVar11 = vVar20;
                }
                vVar11.phoneNumberInput.displayValidationStatus();
                CreditCardSummaryView.this.checkPhone();
            }
        });
        rm.v vVar10 = this.binding;
        if (vVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar2 = vVar10;
        }
        vVar2.phoneNumberInput.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CreditCardSummaryView._init_$lambda$1(this.a, view, z);
            }
        });
    }
}
