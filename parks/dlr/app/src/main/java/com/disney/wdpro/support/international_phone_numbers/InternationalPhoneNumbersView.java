package com.disney.wdpro.support.international_phone_numbers;

import android.content.Context;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import h70.g;
import h70.i;
import h70.l;
import h70.n;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class InternationalPhoneNumbersView extends FrameLayout {
    private LinearLayout containerHomeNumber;
    private LinearLayout containerMobileNumber;
    private Set<AbstractFloatLabelTextField> fieldsToValidate;
    private InternationalPhoneNumberPicker pickerHomeNumber;
    private InternationalPhoneNumberPicker pickerMobileNumber;
    private FloatLabelTextField tvHomeNumber;
    private FloatLabelTextField tvMobileNumber;
    private TextView tvTitle;

    public InternationalPhoneNumbersView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d(AttributeSet attributeSet) {
        View.inflate(getContext(), i.view_international_phone_number, this);
        this.tvTitle = (TextView) findViewById(g.dsl_phone_numbers_title);
        this.containerHomeNumber = (LinearLayout) findViewById(g.container_home_phone_number);
        this.containerMobileNumber = (LinearLayout) findViewById(g.container_mobile_phone_number);
        FloatLabelTextField floatLabelTextField = (FloatLabelTextField) findViewById(g.fltf_home_phone_number);
        this.tvHomeNumber = floatLabelTextField;
        floatLabelTextField.getEditText().setInputType(3);
        this.tvHomeNumber.getEditText().addTextChangedListener(new PhoneNumberFormattingTextWatcher());
        FloatLabelTextField floatLabelTextField2 = (FloatLabelTextField) findViewById(g.fltf_mobile_phone_number);
        this.tvMobileNumber = floatLabelTextField2;
        floatLabelTextField2.getEditText().setInputType(3);
        this.tvMobileNumber.getEditText().addTextChangedListener(new PhoneNumberFormattingTextWatcher());
        this.pickerHomeNumber = (InternationalPhoneNumberPicker) findViewById(g.picker_home_phone_number);
        InternationalPhoneNumberPicker internationalPhoneNumberPicker = (InternationalPhoneNumberPicker) findViewById(g.picker_mobile_phone_number);
        this.pickerMobileNumber = internationalPhoneNumberPicker;
        this.fieldsToValidate = t2.n(n1.l(new AbstractFloatLabelTextField[]{this.tvHomeNumber, this.tvMobileNumber, this.pickerHomeNumber, internationalPhoneNumberPicker}));
        if (getContext().getTheme().obtainStyledAttributes(attributeSet, n.InternationalPhoneNumbersView, 0, 0).getBoolean(n.InternationalPhoneNumbersView_display_home_number_first, true)) {
            b();
        } else {
            c();
        }
    }

    public void a(TextWatcher textWatcher) {
        this.tvMobileNumber.getEditText().addTextChangedListener(textWatcher);
    }

    public void b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, g.container_home_phone_number);
        this.containerMobileNumber.setLayoutParams(layoutParams);
    }

    public void c() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, g.container_mobile_phone_number);
        this.containerHomeNumber.setLayoutParams(layoutParams);
    }

    public void e(List<e> list, String str) {
        this.pickerMobileNumber.q(list, str);
    }

    public void f(boolean z) {
        this.containerHomeNumber.setVisibility(z ? 0 : 8);
    }

    public void g(boolean z) {
        this.containerMobileNumber.setVisibility(z ? 0 : 8);
    }

    public String getContentDescriptionForErrorMessages() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        for (AbstractFloatLabelTextField abstractFloatLabelTextField : this.fieldsToValidate) {
            if (!abstractFloatLabelTextField.isValid()) {
                dVar.f(m.a(getContext().getString(l.accessibility_alert_prefix)));
                dVar.f(abstractFloatLabelTextField.getErrorMessage());
            }
        }
        return dVar.toString();
    }

    public Collection<AbstractFloatLabelTextField> getFieldsToValidate() {
        return this.fieldsToValidate;
    }

    public e getHomeCountry() {
        return this.pickerHomeNumber.getSelectedCountry();
    }

    public String getHomeNumber() {
        return this.tvHomeNumber.getEditText().getText().toString();
    }

    public FloatLabelTextField getHomeNumberField() {
        return this.tvHomeNumber;
    }

    public InternationalPhoneNumberPicker getHomeNumberPicker() {
        return this.pickerHomeNumber;
    }

    public String getMobileNumber() {
        return this.tvMobileNumber.getEditText().getText().toString();
    }

    public e getMobileNumberCountry() {
        return this.pickerMobileNumber.getSelectedCountry();
    }

    public FloatLabelTextField getMobileNumberField() {
        return this.tvMobileNumber;
    }

    public InternationalPhoneNumberPicker getMobileNumberPicker() {
        return this.pickerMobileNumber;
    }

    public TextView getTextViewTitle() {
        return this.tvTitle;
    }

    public void h(boolean z) {
        this.tvTitle.setVisibility(z ? 0 : 8);
    }

    public void setHomeNumber(String str) {
        this.tvHomeNumber.setText(str);
    }

    public void setMobileNumber(String str) {
        this.tvMobileNumber.setText(str);
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public InternationalPhoneNumbersView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(attributeSet);
    }
}
