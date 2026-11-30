package com.disney.wdpro.dine.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.ui.R;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\fJ\u0015\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\"\u0010!J\u0017\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b'\u0010&J\r\u0010(\u001a\u00020\n¢\u0006\u0004\b(\u0010\fR\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010I\u001a\u00020;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010?\"\u0004\bK\u0010AR\"\u0010L\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010D\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR\u0013\u0010Q\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\bO\u0010PR(\u0010V\u001a\u0004\u0018\u00010\u00192\b\u0010R\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010\u001cR\u0013\u0010X\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\bW\u0010PR(\u0010[\u001a\u0004\u0018\u00010\u00192\b\u0010R\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010T\"\u0004\bZ\u0010\u001cR\u0011\u0010]\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\\\u0010T¨\u0006^"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumbersView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "displayHomeNumberFirst", "()V", "displayMobileNumberFirst", "", "show", "showHomeNumber", "(Z)V", "showMobileNumber", "showTitle", "clearAllFields", "", "", "getFieldsToValidate", "()Ljava/util/Collection;", "", "title", "setTitle", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countries", "setHomeNumbersList", "(Ljava/util/List;Ljava/lang/String;)V", "setMobileNumbersList", "Landroid/text/TextWatcher;", "inputChangeListener", "addTextChangedListenerToHomeNumber", "(Landroid/text/TextWatcher;)V", "addTextChangedListenerToMobileNumber", "clearDefaultMobileNumberFormatWatcher", "Landroid/widget/LinearLayout;", "containerHomeNumber", "Landroid/widget/LinearLayout;", "containerMobileNumber", "", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField;", "fieldsToValidate", "Ljava/util/Set;", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "phoneNumberFormattingWatcher", "Landroid/telephony/PhoneNumberFormattingTextWatcher;", "Landroid/widget/TextView;", "textViewTitle", "Landroid/widget/TextView;", "getTextViewTitle", "()Landroid/widget/TextView;", "setTextViewTitle", "(Landroid/widget/TextView;)V", "Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "homeNumberField", "Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "getHomeNumberField", "()Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "setHomeNumberField", "(Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;)V", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;", "homeNumberPicker", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;", "getHomeNumberPicker", "()Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;", "setHomeNumberPicker", "(Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;)V", "mobileNumberField", "getMobileNumberField", "setMobileNumberField", "mobileNumberPicker", "getMobileNumberPicker", "setMobileNumberPicker", "getHomeCountry", "()Lcom/disney/wdpro/support/international_phone_numbers/e;", "homeCountry", CBDineDetailConstants.NUMBER, "getHomeNumber", "()Ljava/lang/String;", "setHomeNumber", "homeNumber", "getMobileNumberCountry", "mobileNumberCountry", "getMobileNumber", "setMobileNumber", "mobileNumber", "getContentDescriptionForErrorMessages", "contentDescriptionForErrorMessages", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionInternationalPhoneNumbersView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionInternationalPhoneNumbersView.kt\ncom/disney/wdpro/dine/view/HyperionInternationalPhoneNumbersView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
public final class HyperionInternationalPhoneNumbersView extends FrameLayout {

    @NotNull
    private LinearLayout containerHomeNumber;

    @NotNull
    private LinearLayout containerMobileNumber;

    @NotNull
    private Set<HyperionAbstractFloatLabelTextField> fieldsToValidate;

    @NotNull
    private HyperionFloatLabelTextField homeNumberField;

    @NotNull
    private HyperionInternationalPhoneNumberPicker homeNumberPicker;

    @NotNull
    private HyperionFloatLabelTextField mobileNumberField;

    @NotNull
    private HyperionInternationalPhoneNumberPicker mobileNumberPicker;

    @NotNull
    private final PhoneNumberFormattingTextWatcher phoneNumberFormattingWatcher;

    @NotNull
    private TextView textViewTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumbersView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void addTextChangedListenerToHomeNumber(@Nullable TextWatcher inputChangeListener) {
        this.homeNumberField.getEditText().addTextChangedListener(inputChangeListener);
    }

    public final void addTextChangedListenerToMobileNumber(@Nullable TextWatcher inputChangeListener) {
        this.mobileNumberField.getEditText().addTextChangedListener(inputChangeListener);
    }

    public final void clearAllFields() {
        this.mobileNumberField.setText(null);
        this.mobileNumberField.displayValidationStatus();
        this.homeNumberField.setText(null);
        this.homeNumberField.displayValidationStatus();
        this.homeNumberPicker.clear();
        this.mobileNumberPicker.clear();
    }

    public final void clearDefaultMobileNumberFormatWatcher() {
        this.mobileNumberField.getEditText().removeTextChangedListener(this.phoneNumberFormattingWatcher);
    }

    public final void displayHomeNumberFirst() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, R.id.container_home_phone_number);
        LinearLayout linearLayout = this.containerMobileNumber;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setLayoutParams(layoutParams);
    }

    public final void displayMobileNumberFirst() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, R.id.container_mobile_phone_number);
        this.containerHomeNumber.setLayoutParams(layoutParams);
    }

    @NotNull
    public final String getContentDescriptionForErrorMessages() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        for (HyperionAbstractFloatLabelTextField hyperionAbstractFloatLabelTextField : this.fieldsToValidate) {
            if (!hyperionAbstractFloatLabelTextField.getIsValid()) {
                dVar.a(R.string.accessibility_alert_prefix);
                dVar.f(hyperionAbstractFloatLabelTextField.getErrorMessage());
            }
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final Collection<Object> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    @Nullable
    public final com.disney.wdpro.support.international_phone_numbers.e getHomeCountry() {
        return this.homeNumberPicker.getMSelectedCountry();
    }

    @Nullable
    public final String getHomeNumber() {
        return this.homeNumberField.getEditText().getText().toString();
    }

    @NotNull
    public final HyperionFloatLabelTextField getHomeNumberField() {
        return this.homeNumberField;
    }

    @NotNull
    public final HyperionInternationalPhoneNumberPicker getHomeNumberPicker() {
        return this.homeNumberPicker;
    }

    @Nullable
    public final String getMobileNumber() {
        return this.mobileNumberField.getEditText().getText().toString();
    }

    @Nullable
    public final com.disney.wdpro.support.international_phone_numbers.e getMobileNumberCountry() {
        return this.mobileNumberPicker.getMSelectedCountry();
    }

    @NotNull
    public final HyperionFloatLabelTextField getMobileNumberField() {
        return this.mobileNumberField;
    }

    @NotNull
    public final HyperionInternationalPhoneNumberPicker getMobileNumberPicker() {
        return this.mobileNumberPicker;
    }

    @NotNull
    public final TextView getTextViewTitle() {
        return this.textViewTitle;
    }

    public final void setHomeNumber(@Nullable String str) {
        this.homeNumberField.setText(str);
    }

    public final void setHomeNumberField(@NotNull HyperionFloatLabelTextField hyperionFloatLabelTextField) {
        Intrinsics.checkNotNullParameter(hyperionFloatLabelTextField, "<set-?>");
        this.homeNumberField = hyperionFloatLabelTextField;
    }

    public final void setHomeNumberPicker(@NotNull HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker) {
        Intrinsics.checkNotNullParameter(hyperionInternationalPhoneNumberPicker, "<set-?>");
        this.homeNumberPicker = hyperionInternationalPhoneNumberPicker;
    }

    public final void setHomeNumbersList(@Nullable List<? extends com.disney.wdpro.support.international_phone_numbers.e> countries, @Nullable String title) {
        if (countries != null) {
            this.homeNumberPicker.loadContent(countries, title);
        }
    }

    public final void setMobileNumber(@Nullable String str) {
        this.mobileNumberField.setText(str);
    }

    public final void setMobileNumberField(@NotNull HyperionFloatLabelTextField hyperionFloatLabelTextField) {
        Intrinsics.checkNotNullParameter(hyperionFloatLabelTextField, "<set-?>");
        this.mobileNumberField = hyperionFloatLabelTextField;
    }

    public final void setMobileNumberPicker(@NotNull HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker) {
        Intrinsics.checkNotNullParameter(hyperionInternationalPhoneNumberPicker, "<set-?>");
        this.mobileNumberPicker = hyperionInternationalPhoneNumberPicker;
    }

    public final void setMobileNumbersList(@Nullable List<? extends com.disney.wdpro.support.international_phone_numbers.e> countries, @Nullable String title) {
        if (countries != null) {
            this.mobileNumberPicker.loadContent(countries, title);
        }
    }

    public final void setTextViewTitle(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textViewTitle = textView;
    }

    public final void setTitle(@Nullable String title) {
        this.textViewTitle.setText(title);
    }

    public final void showHomeNumber(boolean show) {
        this.containerHomeNumber.setVisibility(show ? 0 : 8);
    }

    public final void showMobileNumber(boolean show) {
        this.containerMobileNumber.setVisibility(show ? 0 : 8);
    }

    public final void showTitle(boolean show) {
        this.textViewTitle.setVisibility(show ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumbersView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumbersView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fieldsToValidate = new LinkedHashSet();
        PhoneNumberFormattingTextWatcher phoneNumberFormattingTextWatcher = new PhoneNumberFormattingTextWatcher();
        this.phoneNumberFormattingWatcher = phoneNumberFormattingTextWatcher;
        View.inflate(context, R.layout.hyperion_international_phone_number_picker_view, this);
        View viewFindViewById = findViewById(R.id.dsl_phone_numbers_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.textViewTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.container_home_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.containerHomeNumber = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.container_mobile_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.containerMobileNumber = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.fltf_home_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        HyperionFloatLabelTextField hyperionFloatLabelTextField = (HyperionFloatLabelTextField) viewFindViewById4;
        this.homeNumberField = hyperionFloatLabelTextField;
        hyperionFloatLabelTextField.getEditText().setInputType(3);
        this.homeNumberField.getEditText().addTextChangedListener(phoneNumberFormattingTextWatcher);
        View viewFindViewById5 = findViewById(R.id.fltf_mobile_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        HyperionFloatLabelTextField hyperionFloatLabelTextField2 = (HyperionFloatLabelTextField) viewFindViewById5;
        this.mobileNumberField = hyperionFloatLabelTextField2;
        hyperionFloatLabelTextField2.getEditText().setInputType(3);
        this.mobileNumberField.getEditText().addTextChangedListener(phoneNumberFormattingTextWatcher);
        View viewFindViewById6 = findViewById(R.id.picker_home_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.homeNumberPicker = (HyperionInternationalPhoneNumberPicker) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.picker_mobile_phone_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker = (HyperionInternationalPhoneNumberPicker) viewFindViewById7;
        this.mobileNumberPicker = hyperionInternationalPhoneNumberPicker;
        LinkedHashSet linkedHashSetN = t2.n(n1.l(new HyperionAbstractFloatLabelTextField[]{this.homeNumberField, this.mobileNumberField, this.homeNumberPicker, hyperionInternationalPhoneNumberPicker}));
        Intrinsics.checkNotNullExpressionValue(linkedHashSetN, "newLinkedHashSet(...)");
        this.fieldsToValidate = linkedHashSetN;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.InternationalPhoneNumbersView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.InternationalPhoneNumbersView_display_home_number_first, true)) {
            displayHomeNumberFirst();
        } else {
            displayMobileNumberFirst();
        }
        setImportantForAccessibility(2);
    }

    public /* synthetic */ HyperionInternationalPhoneNumbersView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
