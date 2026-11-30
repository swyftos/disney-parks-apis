package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.telephony.PhoneNumberFormattingTextWatcher;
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
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.CreditCardSummaryView;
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
import np.v;
import pm.l;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.h0;
import t30.i0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0002FM\u0018\u00002\u00020\u00012\u00020\u0002:\u0001PB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010 J\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b\u000e\u0010&J\u0015\u0010'\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010#¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010+\u001a\u00020\u001a¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView;", "Landroid/widget/LinearLayout;", "Ljava/io/Serializable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countryCodes", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/util/List;)V", "Landroid/view/View;", "v", "", "onClicked", "(Landroid/view/View;)V", "", "dateString", "r", "(Ljava/lang/String;)Ljava/lang/String;", "", "dateChars", "s", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "", "show", "secCode", "u", "(ZLjava/lang/String;)V", "n", "()V", "q", "t", "Lr30/b;", "card", "isCvvRequired", "(Lr30/b;Z)V", "x", "(Lr30/b;)V", "getDisplayCard", "()Lr30/b;", "disable", "o", "(Z)V", "Landroid/view/View$OnClickListener;", "listener", "setCvvClickListener", "(Landroid/view/View$OnClickListener;)V", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "summaryViewListener", "Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "getSummaryViewListener", "()Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "setSummaryViewListener", "(Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;)V", "Lr30/b;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "activePhoneFormatter", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "Lnp/v;", "binding", "Lnp/v;", "Lt30/i0;", "usCanPhoneValidator", "Lt30/i0;", "Lt30/h0;", "phoneValidator", "Lt30/h0;", "com/disney/wdpro/paymentsui/view/c", "phoneNumberFilter", "Lcom/disney/wdpro/paymentsui/view/c;", "Landroid/text/TextWatcher;", "phoneWatcher", "Landroid/text/TextWatcher;", "cvvWatcher", "com/disney/wdpro/paymentsui/view/a", "cvvValidator", "Lcom/disney/wdpro/paymentsui/view/a;", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardSummaryView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/CreditCardSummaryView\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,438:1\n434#2:439\n507#2,5:440\n*S KotlinDebug\n*F\n+ 1 CreditCardSummaryView.kt\ncom/disney/wdpro/paymentsui/view/CreditCardSummaryView\n*L\n366#1:439\n366#1:440,5\n*E\n"})
public final class CreditCardSummaryView extends LinearLayout implements Serializable {
    private PhoneNumberFormattingTextWatcher activePhoneFormatter;
    private v binding;
    private DisplayCard card;
    private final com.disney.wdpro.paymentsui.view.a cvvValidator;
    private final TextWatcher cvvWatcher;
    private final com.disney.wdpro.paymentsui.view.c phoneNumberFilter;
    private final h0 phoneValidator;
    private final TextWatcher phoneWatcher;
    public b summaryViewListener;
    private final i0 usCanPhoneValidator;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/paymentsui/view/CreditCardSummaryView$a", "Lcom/disney/wdpro/paymentsui/view/input/DpayHyperionInternationalPhoneNumberPicker$d;", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "entry", "", "b", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DpayHyperionInternationalPhoneNumberPicker.d<com.disney.wdpro.support.international_phone_numbers.e> {
        a() {
        }

        @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.disney.wdpro.support.international_phone_numbers.e entry) throws IOException {
            Intrinsics.checkNotNullParameter(entry, "entry");
            v vVar = CreditCardSummaryView.this.binding;
            v vVar2 = null;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar = null;
            }
            vVar.phoneNumberInput.clearFocus();
            String strA = entry.a();
            Locale locale = Locale.US;
            if (Intrinsics.areEqual(strA, locale.getCountry()) || Intrinsics.areEqual(entry.a(), Locale.CANADA.getCountry())) {
                v vVar3 = CreditCardSummaryView.this.binding;
                if (vVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar3 = null;
                }
                vVar3.phoneNumberInput.q();
                v vVar4 = CreditCardSummaryView.this.binding;
                if (vVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar4 = null;
                }
                vVar4.phoneNumberInput.i(CreditCardSummaryView.this.usCanPhoneValidator);
            } else {
                v vVar5 = CreditCardSummaryView.this.binding;
                if (vVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar5 = null;
                }
                vVar5.phoneNumberInput.q();
                v vVar6 = CreditCardSummaryView.this.binding;
                if (vVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar6 = null;
                }
                vVar6.phoneNumberInput.i(CreditCardSummaryView.this.phoneValidator);
            }
            CreditCardSummaryView.this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher(entry.a());
            v vVar7 = CreditCardSummaryView.this.binding;
            if (vVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar7 = null;
            }
            String text = vVar7.phoneNumberInput.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (!StringsKt.isBlank(text)) {
                v vVar8 = CreditCardSummaryView.this.binding;
                if (vVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar8 = null;
                }
                String text2 = vVar8.phoneNumberInput.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                String strReplace = new Regex("[^\\d]").replace(text2, "");
                if (Intrinsics.areEqual(entry.a(), locale.getCountry()) || Intrinsics.areEqual(entry.a(), Locale.CANADA.getCountry())) {
                    strReplace = new Regex("^[01]+").replaceFirst(strReplace, "");
                }
                v vVar9 = CreditCardSummaryView.this.binding;
                if (vVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar9 = null;
                }
                vVar9.phoneNumberInput.setText(strReplace);
                PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = CreditCardSummaryView.this.activePhoneFormatter;
                v vVar10 = CreditCardSummaryView.this.binding;
                if (vVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    vVar10 = null;
                }
                phoneNumberFormattingTextWatcher.afterTextChanged(vVar10.phoneNumberInput.getEditText().getText());
            }
            v vVar11 = CreditCardSummaryView.this.binding;
            if (vVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar2 = vVar11;
            }
            vVar2.phoneNumberInput.u();
            CreditCardSummaryView.this.n();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/CreditCardSummaryView$b;", "", "Lr30/b;", "card", "", "a", "(Lr30/b;)V", "d", "()V", "b", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(DisplayCard card);

        void b(DisplayCard card);

        void c(DisplayCard card);

        void d();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.b.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g30.b.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g30.b.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g30.b.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g30.b.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[g30.b.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreditCardSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.activePhoneFormatter = new PhoneNumberFormattingTextWatcher();
        this.usCanPhoneValidator = new i0();
        this.phoneValidator = new h0();
        this.phoneNumberFilter = new com.disney.wdpro.paymentsui.view.c();
        this.phoneWatcher = new d(this);
        this.cvvWatcher = new com.disney.wdpro.paymentsui.view.b(this);
        com.disney.wdpro.paymentsui.view.a aVar = new com.disney.wdpro.paymentsui.view.a(this);
        this.cvvValidator = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l.cardItem, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        v vVar = null;
        if (this.binding == null) {
            v vVarC = v.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(vVarC, "inflate(...)");
            this.binding = vVarC;
            if (vVarC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVarC = null;
            }
            addView(vVarC.b());
        }
        v vVar2 = this.binding;
        if (vVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar2 = null;
        }
        vVar2.cvvLayout.setContentDescription(f0.d(context, "payment_enter_security_code_content_new"));
        aVar.setErrorMessage(f0.d(context, "payment_cvv_missing"));
        v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        vVar3.cvvInputLabel.e(aVar);
        v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        vVar4.cvvInputTxt.setImportantForAccessibility(4);
        v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.phoneNumberInputErrorLabel.setText(f0.d(context, "payment_phone_num_error"));
        v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.billingAddressLabelTextView.setText(f0.d(context, "payment_billing_address"));
        v vVar7 = this.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        vVar7.useDiffCreditCardButton.setText(f0.d(context, "payment_use_diff_card"));
        v vVar8 = this.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        vVar8.creditSummaryAddressErrorPrimary.setText(f0.d(context, "payment_item_wallet_card_address_error_message"));
        v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar9 = null;
        }
        vVar9.creditSummaryAddressErrorSuggestion.setText(f0.d(context, "payment_item_wallet_card_address_suggestion_message"));
        v vVar10 = this.binding;
        if (vVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar10 = null;
        }
        vVar10.creditSummaryExpireErrorPrimary.setText(f0.d(context, "payment_item_wallet_card_expired_error_message"));
        v vVar11 = this.binding;
        if (vVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar11 = null;
        }
        vVar11.creditSummaryExpireErrorSuggestion.setText(f0.d(context, "payment_item_wallet_card_expired_suggestion_message"));
        v vVar12 = this.binding;
        if (vVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar12 = null;
        }
        vVar12.tokenTxtViewPrefix.setContentDescription(f0.d(context, "payment_ending_in"));
        v vVar13 = this.binding;
        if (vVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar13 = null;
        }
        vVar13.cvvInputTxt.setHint(f0.d(context, "payment_cvv_label"));
        v vVar14 = this.binding;
        if (vVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar14;
        }
        vVar.phoneNumberInput.setLabel(f0.d(context, "payment_phone_num_label"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(CreditCardSummaryView creditCardSummaryView) {
        v vVar = creditCardSummaryView.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        TextView textView = vVar.phoneNumberInputErrorLabel;
        textView.setVisibility(0);
        textView.setText(creditCardSummaryView.phoneValidator.getErrorMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(CreditCardSummaryView creditCardSummaryView, View view, boolean z) {
        v vVar = null;
        if (z) {
            v vVar2 = creditCardSummaryView.binding;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar = vVar2;
            }
            vVar.phoneNumberInput.getEditText().addTextChangedListener(creditCardSummaryView.activePhoneFormatter);
            return;
        }
        v vVar3 = creditCardSummaryView.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        com.disney.wdpro.support.international_phone_numbers.e selectedCountry = vVar3.countryCodeInput.getSelectedCountry();
        String strA = selectedCountry != null ? selectedCountry.a() : null;
        v vVar4 = creditCardSummaryView.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        String text = vVar4.phoneNumberInput.getText();
        if (text == null || text.length() == 0) {
            return;
        }
        v vVar5 = creditCardSummaryView.binding;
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
        v vVar6 = creditCardSummaryView.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.phoneNumberInput.setText(strReplace);
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = new PhoneNumberFormattingTextWatcher(strA);
        creditCardSummaryView.activePhoneFormatter = phoneNumberFormattingTextWatcher;
        v vVar7 = creditCardSummaryView.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        phoneNumberFormattingTextWatcher.afterTextChanged(vVar7.phoneNumberInput.getEditText().getText());
        v vVar8 = creditCardSummaryView.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        TextView textView = vVar8.phoneNumberInputErrorLabel;
        v vVar9 = creditCardSummaryView.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar9;
        }
        textView.setVisibility(vVar.phoneNumberInput.C() ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() throws IOException {
        String strA;
        String strB;
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            String phoneCountry = displayCard.getPhoneCountry();
            String strB2 = displayCard.getDetails().u().b();
            v vVar = this.binding;
            v vVar2 = null;
            if (vVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e selectedCountry = vVar.countryCodeInput.getSelectedCountry();
            String str = "";
            if (selectedCountry == null || (strA = selectedCountry.a()) == null) {
                strA = "";
            }
            displayCard.y(strA);
            com.disney.wdpro.payments.models.c details = displayCard.getDetails();
            v vVar3 = this.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar3 = null;
            }
            com.disney.wdpro.support.international_phone_numbers.e selectedCountry2 = vVar3.countryCodeInput.getSelectedCountry();
            if (selectedCountry2 != null && (strB = selectedCountry2.b()) != null) {
                str = strB;
            }
            v vVar4 = this.binding;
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
            details.W(new com.disney.wdpro.payments.models.l(str, sb.toString()));
            if (Intrinsics.areEqual(phoneCountry, displayCard.getPhoneCountry()) && Intrinsics.areEqual(strB2, displayCard.getDetails().u().b())) {
                return;
            }
            getSummaryViewListener().c(displayCard);
        }
    }

    private final void onClicked(View v) {
        DisplayCard displayCard = this.card;
        if (displayCard != null) {
            getSummaryViewListener().b(displayCard);
        }
    }

    public static /* synthetic */ void p(CreditCardSummaryView creditCardSummaryView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        creditCardSummaryView.o(z);
    }

    private final String r(String dateString) throws ParseException {
        String str = new SimpleDateFormat("MM/yyyy", Locale.getDefault()).format(new SimpleDateFormat("MMyy", Locale.getDefault()).parse(dateString));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String s(CharSequence dateChars) {
        String str = new DateFormatSymbols().getMonths()[Integer.parseInt(StringsKt.take(dateChars, 2).toString()) - 1];
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return f0.d(context, "payment_expires") + " " + str + " " + ((Object) StringsKt.takeLast(dateChars, 4));
    }

    private final void u(boolean show, String secCode) {
        v vVar = null;
        if (!show) {
            v vVar2 = this.binding;
            if (vVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar2 = null;
            }
            vVar2.cvvLayout.setVisibility(8);
            v vVar3 = this.binding;
            if (vVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar3 = null;
            }
            vVar3.cvvInputLabel.setVisibility(8);
            v vVar4 = this.binding;
            if (vVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                vVar = vVar4;
            }
            vVar.cvvInputTxt.removeTextChangedListener(this.cvvWatcher);
            return;
        }
        v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.cvvLayout.setVisibility(0);
        v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.cvvInputLabel.setVisibility(0);
        if (secCode == null || secCode.length() == 0) {
            String strE = t30.e.INSTANCE.E();
            if (strE == null) {
                Context context = getContext();
                strE = context != null ? f0.d(context, "payment_security_code_label") : null;
            }
            v vVar7 = this.binding;
            if (vVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar7 = null;
            }
            vVar7.cvvInputTxt.setHint(strE + "*");
        } else {
            v vVar8 = this.binding;
            if (vVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                vVar8 = null;
            }
            vVar8.cvvInputTxt.setText(secCode);
        }
        v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar = vVar9;
        }
        vVar.cvvInputTxt.addTextChangedListener(this.cvvWatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(CreditCardSummaryView creditCardSummaryView, View view) {
        Intrinsics.checkNotNull(view);
        creditCardSummaryView.onClicked(view);
    }

    /* JADX INFO: renamed from: getDisplayCard, reason: from getter */
    public final DisplayCard getCard() {
        return this.card;
    }

    public final b getSummaryViewListener() {
        b bVar = this.summaryViewListener;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("summaryViewListener");
        return null;
    }

    public final void o(boolean disable) {
        v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        Button button = vVar.useDiffCreditCardButton;
        if (button != null) {
            button.setVisibility(disable ? 8 : 0);
        }
    }

    public final void q() {
        v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvInputTxt.requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).toggleSoftInput(2, 0);
    }

    public final void setCvvClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        v vVar = this.binding;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvLayout.setOnClickListener(listener);
    }

    public final void setSummaryViewListener(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.summaryViewListener = bVar;
    }

    public final void t() {
        v vVar = this.binding;
        v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.cvvInputLabel.j();
        v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        LinearLayout linearLayout = vVar3.cvvLayout;
        v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar2 = vVar4;
        }
        linearLayout.announceForAccessibility(vVar2.cvvLayout.getContentDescription());
    }

    public final void v(DisplayCard card, boolean isCvvRequired) throws ParseException {
        String str;
        CharSequence charSequenceR;
        String strQ;
        Intrinsics.checkNotNullParameter(card, "card");
        v vVar = this.binding;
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
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", f0.d(context, "payment_zero"), false, 4, (Object) null));
        g30.b issuer = card.getIssuer();
        switch (issuer == null ? -1 : c.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                str = "payment_credit_card_amex";
                break;
            case 2:
                str = "payment_master_card";
                break;
            case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                str = "payment_discover_card";
                break;
            case 4:
                str = !card.getIsDisneyVisa() ? "payment_visa_card" : "payment_disney_visa_card";
                break;
            case 5:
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
        if (issuer == g30.b.AMX) {
            vVar.cvvInputTxt.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            vVar.cvvInputTxt.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(3)});
        }
        AppCompatImageView appCompatImageView = vVar.cardImageHolder;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
        d0.a(appCompatImageView, t30.d.l(card));
        if (str != null) {
            AppCompatImageView appCompatImageView2 = vVar.cardImageHolder;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            appCompatImageView2.setContentDescription(f0.d(context2, str));
        }
        com.disney.wdpro.payments.models.c details = card.getDetails();
        if (details != null && (strQ = details.q()) != null) {
            String strR = r(strQ);
            TextView textView3 = vVar.expireTextView;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView3.setText(f0.d(context3, "payment_expires_abbr") + " " + strR);
            vVar.expireTextView.setContentDescription(s(strR));
        }
        TextView textView4 = vVar.issuerTxtViewLabel;
        if (card.getIsDisneyVisa()) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            charSequenceR = f0.j(context4, "payment_save_dvic_header", new Object[0]);
        } else {
            charSequenceR = t30.d.r(this, card);
        }
        textView4.setText(charSequenceR);
        if (t30.d.v(card)) {
            vVar.expireTextView.setTextColor(getResources().getColor(pm.b.payment_error));
            vVar.expireCardErrorLabel.setVisibility(0);
            vVar.cvvLayout.setVisibility(8);
            vVar.phoneNumberContainer.setVisibility(8);
        } else {
            boolean z = isCvvRequired || (card.getIsCardOnFile() && t30.e.INSTANCE.x().v());
            com.disney.wdpro.payments.models.c details2 = card.getDetails();
            u(z, details2 != null ? details2.x() : null);
            if (vVar.phoneNumberContainer.getVisibility() == 0) {
                vVar.phoneNumberInput.getEditText().addTextChangedListener(this.phoneWatcher);
            }
        }
        com.disney.wdpro.payments.models.a aVarL = card.getDetails().l();
        if (aVarL != null) {
            vVar.addressLine1TextView.setText(aVarL.a());
            String strB = aVarL.b();
            if (strB != null) {
                vVar.addressLine2TextView.setText(strB);
                vVar.addressLine2TextView.setVisibility(0);
            }
            vVar.addressCityTextView.setText(aVarL.c());
            vVar.addressStateTextView.setText(aVarL.f());
            vVar.addressZipTextView.setText(aVarL.e());
            if (!StringsKt.equals(aVarL.d(), "US", true) || t30.e.INSTANCE.x().d()) {
                TextView textView5 = vVar.addressCountryTextView;
                textView5.setText(t30.e.INSTANCE.g(aVarL));
                textView5.setVisibility(0);
            }
        } else {
            vVar.billingAddressLayout.setVisibility(8);
            vVar.addressInvalidErrorLabel.setVisibility(0);
        }
        vVar.useDiffCreditCardButton.setOnClickListener(new View.OnClickListener() { // from class: u30.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreditCardSummaryView.w(this.a, view);
            }
        });
    }

    public final void x(DisplayCard card) throws ParseException {
        String strQ;
        Intrinsics.checkNotNullParameter(card, "card");
        this.card = card;
        v vVar = this.binding;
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
        textView2.setContentDescription(StringsKt.replace$default(strReplace, "0", f0.d(context, "payment_zero"), false, 4, (Object) null));
        com.disney.wdpro.payments.models.c details = card.getDetails();
        if (details != null && (strQ = details.q()) != null) {
            String strR = r(strQ);
            TextView textView3 = vVar.expireTextView;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView3.setText(f0.d(context2, "payment_expires_abbr") + " " + strR);
            vVar.expireTextView.setContentDescription(s(strR));
        }
        String cardArtName = card.getCardArtName();
        if (cardArtName != null) {
            AppCompatImageView appCompatImageView = vVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "cardImageHolder");
            String strK = t30.d.k(cardArtName);
            if (strK == null) {
                strK = t30.e.INSTANCE.m("m").get("dvis");
            }
            d0.a(appCompatImageView, strK);
        } else {
            AppCompatImageView appCompatImageView2 = vVar.cardImageHolder;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "cardImageHolder");
            d0.a(appCompatImageView2, t30.e.INSTANCE.m("m").get("dvis"));
        }
        AppCompatImageView appCompatImageView3 = vVar.cardImageHolder;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        appCompatImageView3.setContentDescription(f0.d(context3, "payment_disney_visa_card"));
        TextView textView4 = vVar.issuerTxtViewLabel;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView4.setText(f0.j(context4, "payment_save_dvic_header", new Object[0]));
        u(false, null);
        vVar.addressLine1TextView.setText(card.getDetails().l().a());
        String strB = card.getDetails().l().b();
        if (strB != null && strB.length() > 0) {
            vVar.addressLine2TextView.setVisibility(0);
            vVar.addressLine2TextView.setText(strB);
        }
        vVar.addressCityTextView.setText(card.getDetails().l().c());
        vVar.addressStateTextView.setText(card.getDetails().l().f());
        vVar.addressZipTextView.setText(card.getDetails().l().e());
        if (!StringsKt.equals(card.getDetails().l().d(), "US", true) || t30.e.INSTANCE.x().d()) {
            TextView textView5 = vVar.addressCountryTextView;
            t30.e eVar = t30.e.INSTANCE;
            com.disney.wdpro.payments.models.a aVarL = card.getDetails().l();
            Intrinsics.checkNotNullExpressionValue(aVarL, "getBillingAddress(...)");
            textView5.setText(eVar.g(aVarL));
            textView5.setVisibility(0);
        }
        vVar.useDiffCreditCardButton.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardSummaryView(Context context, AttributeSet attributeSet, List<? extends com.disney.wdpro.support.international_phone_numbers.e> list) {
        this(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "countryCodes");
        v vVar = this.binding;
        v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar = null;
        }
        vVar.phoneNumberContainer.setVisibility(0);
        v vVar3 = this.binding;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar3 = null;
        }
        vVar3.phoneNumberInput.getEditText().setInputType(3);
        v vVar4 = this.binding;
        if (vVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar4 = null;
        }
        vVar4.phoneNumberInput.getEditText().setFilters((InputFilter[]) new com.disney.wdpro.paymentsui.view.c[]{this.phoneNumberFilter});
        v vVar5 = this.binding;
        if (vVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar5 = null;
        }
        vVar5.countryCodeInput.Z(list, f0.d(context, "payment_country_code"));
        v vVar6 = this.binding;
        if (vVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar6 = null;
        }
        vVar6.countryCodeInput.setSelectedCountryByCountryCode(Locale.US.getCountry());
        v vVar7 = this.binding;
        if (vVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar7 = null;
        }
        vVar7.phoneNumberInput.i(this.usCanPhoneValidator);
        this.usCanPhoneValidator.setErrorMessage(f0.d(context, "payment_phone_num_error_us_can"));
        this.phoneValidator.setErrorMessage(f0.d(context, "payment_phone_num_error"));
        v vVar8 = this.binding;
        if (vVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar8 = null;
        }
        vVar8.phoneNumberInput.setValidationFieldListener(new DpayHyperionAbstractFloatLabelTextField.f() { // from class: u30.i
            @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField.f
            public final void a() {
                CreditCardSummaryView.d(this.a);
            }
        });
        v vVar9 = this.binding;
        if (vVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            vVar9 = null;
        }
        vVar9.countryCodeInput.U(new a());
        v vVar10 = this.binding;
        if (vVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            vVar2 = vVar10;
        }
        vVar2.phoneNumberInput.h(new View.OnFocusChangeListener() { // from class: u30.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CreditCardSummaryView.e(this.a, view, z);
            }
        });
    }
}
