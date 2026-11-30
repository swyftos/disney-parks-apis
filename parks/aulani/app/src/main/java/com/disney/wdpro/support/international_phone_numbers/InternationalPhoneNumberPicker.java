package com.disney.wdpro.support.international_phone_numbers;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class InternationalPhoneNumberPicker extends AbstractFloatLabelTextField {
    private static final String EMPTY_STRING = "";
    private PhonePickerAdapter adapter;
    private List<UICountry> countries;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    private UICountry selectedCountry;
    private final List<OnSelectionChangeListener<UICountry>> selectionChangeListeners;
    private AlertDialog titleDialog;

    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T entry);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void initializeAccessibility() {
    }

    public InternationalPhoneNumberPicker(Context context) {
        this(context, null, 0);
    }

    public InternationalPhoneNumberPicker(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public InternationalPhoneNumberPicker(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.selectionChangeListeners = Lists.newArrayList();
        init();
    }

    private void init() {
        this.countries = Lists.newArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(getContext());
        }
        setEditTextImportantForAccessibility(2);
    }

    private void enablePicker(final Context context) {
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m122xae3bd9ea(context, view, motionEvent);
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m123x6628476b(context, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$enablePicker$0$com-disney-wdpro-support-international_phone_numbers-InternationalPhoneNumberPicker, reason: not valid java name */
    /* synthetic */ boolean m122xae3bd9ea(Context context, View view, MotionEvent motionEvent) {
        AlertDialog alertDialog;
        if (1 == motionEvent.getAction() && (alertDialog = this.titleDialog) != null && !alertDialog.isShowing()) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            this.titleDialog.show();
            this.editText.requestFocus();
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$enablePicker$1$com-disney-wdpro-support-international_phone_numbers-InternationalPhoneNumberPicker, reason: not valid java name */
    /* synthetic */ void m123x6628476b(Context context, View view, boolean z) {
        AlertDialog alertDialog;
        updateBackground();
        if (z && (alertDialog = this.titleDialog) != null && !alertDialog.isShowing()) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            this.titleDialog.show();
            this.editText.requestFocus();
        }
        View.OnFocusChangeListener onFocusChangeListener = this.editTextOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    public void loadContent(final List<UICountry> countries, final String title) {
        Preconditions.checkNotNull(countries, getContext().getString(R.string.dsl_international_phone_numbers_empty_list_error));
        this.countries = countries;
        this.adapter = new PhonePickerAdapter(getContext(), this.countries);
        TextView textView = (TextView) inflate(getContext(), R.layout.view_picker_phone_title, null);
        textView.setText(title);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(this.adapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m124x2aab6494(dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m125xe297d215(dialogInterface);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadContent$2$com-disney-wdpro-support-international_phone_numbers-InternationalPhoneNumberPicker, reason: not valid java name */
    /* synthetic */ void m124x2aab6494(DialogInterface dialogInterface, int i) {
        setSelection(i);
        notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$loadContent$3$com-disney-wdpro-support-international_phone_numbers-InternationalPhoneNumberPicker, reason: not valid java name */
    /* synthetic */ void m125xe297d215(DialogInterface dialogInterface) {
        AccessibilityUtil.getInstance(getContext()).sendPostDelayForFocus(this, getResources().getInteger(R.integer.accessibility_delay_to_focus));
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder builder) {
        super.appendAccessibilityTextBeforeRequired(builder);
        builder.appendWithSeparator(R.string.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    public void clear() {
        super.clear();
        this.selectedCountry = null;
        notifySelectionChanged();
    }

    private void notifySelectionChanged() {
        List<OnSelectionChangeListener<UICountry>> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<OnSelectionChangeListener<UICountry>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onSelectionChanged(this.selectedCountry);
            }
        }
    }

    public UICountry getSelectedCountry() {
        return this.selectedCountry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFormattedDialCode(String dialCode) {
        return Strings.isNullOrEmpty(dialCode) ? "" : getContext().getString(R.string.dsl_country_code_placeholder, dialCode);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        UICountry uICountry;
        List<UICountry> list = this.countries;
        if (list == null || list.isEmpty() || (uICountry = this.selectedCountry) == null) {
            return super.getContentDescriptionForEditText();
        }
        return uICountry.getDialCode();
    }

    public void addOnEntryChangeListener(OnSelectionChangeListener listener) {
        List<OnSelectionChangeListener<UICountry>> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    public void removeOnEntryChangeListener(OnSelectionChangeListener listener) {
        List<OnSelectionChangeListener<UICountry>> list = this.selectionChangeListeners;
        if (list != null) {
            list.remove(listener);
        }
    }

    public void setSelectedCountry(UICountry country) {
        for (int i = 0; i < this.countries.size(); i++) {
            if (this.countries.get(i).equals(country)) {
                setSelection(i);
                return;
            }
        }
    }

    public void setSelectedCountryByDialCode(String dialCode) {
        for (UICountry uICountry : this.countries) {
            if (uICountry.getDialCode().equalsIgnoreCase(dialCode)) {
                setSelectedCountry(uICountry);
                return;
            }
        }
    }

    public void setSelectedCountryByCountryCode(String countryCode) {
        for (UICountry uICountry : this.countries) {
            if (uICountry.getCode().equalsIgnoreCase(countryCode)) {
                setSelectedCountry(uICountry);
                return;
            }
        }
    }

    private void setSelection(int position) {
        this.selectedCountry = this.countries.get(position);
        this.editText.setText(getFormattedDialCode(this.selectedCountry.getDialCode()));
    }

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener editTextFocusChangeListener) {
        this.editTextOnFocusChangeListener = editTextFocusChangeListener;
    }

    class PhonePickerAdapter extends BaseAdapter {
        private final LayoutInflater inflater;
        private List<UICountry> values = Lists.newArrayList();

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public PhonePickerAdapter(Context context) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        public PhonePickerAdapter(Context context, List<UICountry> countries) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
            this.values.clear();
            this.values.addAll(countries);
        }

        public void setValues(List<UICountry> countries) {
            this.values = countries;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.values.size();
        }

        @Override // android.widget.Adapter
        public UICountry getItem(int position) {
            return this.values.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = this.inflater.inflate(R.layout.view_picker_phone_pop_up, parent, false);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.tv_spinner_country_name);
            textView.setText(this.values.get(position).getName());
            TextViewCompat.setTextAppearance(textView, R.style.Avenir_Roman_B2_B);
            TextView textView2 = (TextView) convertView.findViewById(R.id.tv_spinner_country_code);
            textView2.setText(InternationalPhoneNumberPicker.this.getFormattedDialCode(this.values.get(position).getDialCode()));
            TextViewCompat.setTextAppearance(textView2, R.style.Avenir_Roman_B2_G);
            return convertView;
        }
    }
}
