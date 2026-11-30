package com.disney.wdpro.paymentsui.view.input;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.disney.wdpro.R$drawable;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$integer;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.R$style;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DpayHyperionInternationalPhoneNumberPicker extends DpayHyperionAbstractFloatLabelTextField {
    private String EMPTY_STRING;
    private PhonePickerAdapter adapter;
    private List<UICountry> countries;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    private UICountry selectedCountry;
    private List<OnSelectionChangeListener> selectionChangeListeners;
    private AlertDialog titleDialog;

    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T t);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void initializeAccessibility() {
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EMPTY_STRING = "";
        this.selectionChangeListeners = Lists.newArrayList();
        init(context);
    }

    private void init(Context context) {
        this.countries = Lists.newArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(getContext());
        }
        setEditTextImportantForAccessibility(2);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getResources().getDrawable(R$drawable.gray_down_arrow));
        imageView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.editTextLayout.getId());
        layoutParams.setMargins(0, 0, 35, 0);
        imageView.setLayoutParams(layoutParams);
        this.editTextLayout.addView(imageView);
    }

    private void enablePicker(final Context context) {
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (1 == motionEvent.getAction() && DpayHyperionInternationalPhoneNumberPicker.this.titleDialog != null && !DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionInternationalPhoneNumberPicker.this.editText.getWindowToken(), 0);
                    DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.show();
                    DpayHyperionInternationalPhoneNumberPicker.this.editText.requestFocus();
                }
                return false;
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                DpayHyperionInternationalPhoneNumberPicker.this.updateBackground();
                if (z && DpayHyperionInternationalPhoneNumberPicker.this.titleDialog != null && !DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionInternationalPhoneNumberPicker.this.editText.getWindowToken(), 0);
                    DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.show();
                    DpayHyperionInternationalPhoneNumberPicker.this.editText.requestFocus();
                }
                if (DpayHyperionInternationalPhoneNumberPicker.this.editTextOnFocusChangeListener != null) {
                    DpayHyperionInternationalPhoneNumberPicker.this.editTextOnFocusChangeListener.onFocusChange(view, z);
                }
            }
        });
    }

    public void loadContent(List<UICountry> list, String str) {
        Preconditions.checkNotNull(list, getContext().getString(R$string.dsl_international_phone_numbers_empty_list_error));
        this.countries = list;
        this.adapter = new PhonePickerAdapter(getContext(), this.countries);
        TextView textView = (TextView) View.inflate(getContext(), R$layout.view_picker_phone_title, null);
        textView.setText(str);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(this.adapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DpayHyperionInternationalPhoneNumberPicker.this.setSelection(i);
                DpayHyperionInternationalPhoneNumberPicker.this.notifySelectionChanged();
                dialogInterface.dismiss();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DpayHyperionInternationalPhoneNumberPicker dpayHyperionInternationalPhoneNumberPicker = this.f$0;
                AccessibilityUtil.getInstance(dpayHyperionInternationalPhoneNumberPicker.getContext()).sendPostDelayForFocus(dpayHyperionInternationalPhoneNumberPicker, dpayHyperionInternationalPhoneNumberPicker.getResources().getInteger(R$integer.accessibility_delay_to_focus));
            }
        });
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
        contentDescriptionBuilder.appendWithSeparator(R$string.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    public void clear() {
        super.clear();
        this.selectedCountry = null;
        notifySelectionChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySelectionChanged() {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<OnSelectionChangeListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onSelectionChanged(this.selectedCountry);
            }
        }
    }

    public UICountry getSelectedCountry() {
        return this.selectedCountry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFormattedDialCode(String str) {
        return Strings.isNullOrEmpty(str) ? this.EMPTY_STRING : getContext().getString(R$string.dsl_country_code_placeholder, str);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        UICountry uICountry;
        List<UICountry> list = this.countries;
        if (list == null || list.isEmpty() || (uICountry = this.selectedCountry) == null) {
            return super.getContentDescriptionForEditText();
        }
        return uICountry.getDialCode();
    }

    public void addOnEntryChangeListener(OnSelectionChangeListener onSelectionChangeListener) {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(onSelectionChangeListener);
        }
    }

    public void setSelectedCountry(UICountry uICountry) {
        for (int i = 0; i < this.countries.size(); i++) {
            if (this.countries.get(i).equals(uICountry)) {
                setSelection(i);
                return;
            }
        }
    }

    public void setSelectedCountryByDialCode(String str) {
        for (UICountry uICountry : this.countries) {
            if (uICountry.getDialCode().equalsIgnoreCase(str)) {
                setSelectedCountry(uICountry);
                return;
            }
        }
    }

    public void setSelectedCountryByCountryCode(String str) {
        for (UICountry uICountry : this.countries) {
            if (uICountry.getCode().equalsIgnoreCase(str)) {
                setSelectedCountry(uICountry);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelection(int i) {
        UICountry uICountry = this.countries.get(i);
        this.selectedCountry = uICountry;
        this.editText.setText(getFormattedDialCode(uICountry.getDialCode()));
    }

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.editTextOnFocusChangeListener = onFocusChangeListener;
    }

    class PhonePickerAdapter extends BaseAdapter {
        private LayoutInflater inflater;
        private List<UICountry> values = Lists.newArrayList();

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public PhonePickerAdapter(Context context, List<UICountry> list) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
            this.values.clear();
            this.values.addAll(list);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.values.size();
        }

        @Override // android.widget.Adapter
        public UICountry getItem(int i) {
            return this.values.get(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.inflater.inflate(R$layout.view_picker_phone_pop_up, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R$id.tv_spinner_country_name);
            textView.setText(this.values.get(i).getName());
            ViewUtil.setTextAppearance(textView, R$style.Payment_Hyperion_Dropdown_Item);
            TextView textView2 = (TextView) view.findViewById(R$id.tv_spinner_country_code);
            textView2.setText(DpayHyperionInternationalPhoneNumberPicker.this.getFormattedDialCode(this.values.get(i).getDialCode()));
            ViewUtil.setTextAppearance(textView2, R$style.Payment_Hyperion_Dropdown_Item);
            return view;
        }
    }
}
