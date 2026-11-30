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
import androidx.appcompat.app.c;
import com.disney.wdpro.d;
import com.disney.wdpro.f;
import com.disney.wdpro.g;
import com.disney.wdpro.h;
import com.disney.wdpro.j;
import com.disney.wdpro.k;
import com.disney.wdpro.support.international_phone_numbers.e;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayHyperionInternationalPhoneNumberPicker extends DpayHyperionAbstractFloatLabelTextField {
    private String EMPTY_STRING;
    private PhonePickerAdapter adapter;
    private List<e> countries;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    private e selectedCountry;
    private List<OnSelectionChangeListener> selectionChangeListeners;
    private c titleDialog;

    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T t);
    }

    class PhonePickerAdapter extends BaseAdapter {
        private LayoutInflater inflater;
        private List<e> values = n1.i();

        public PhonePickerAdapter(Context context) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.values.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.inflater.inflate(h.view_picker_phone_pop_up, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(f.tv_spinner_country_name);
            textView.setText(this.values.get(i).c());
            e0.w(textView, k.Payment_Hyperion_Dropdown_Item);
            TextView textView2 = (TextView) view.findViewById(f.tv_spinner_country_code);
            textView2.setText(DpayHyperionInternationalPhoneNumberPicker.this.getFormattedDialCode(this.values.get(i).b()));
            e0.w(textView2, k.Payment_Hyperion_Dropdown_Item);
            return view;
        }

        public void setValues(List<e> list) {
            this.values = list;
        }

        @Override // android.widget.Adapter
        public e getItem(int i) {
            return this.values.get(i);
        }

        public PhonePickerAdapter(Context context, List<e> list) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
            this.values.clear();
            this.values.addAll(list);
        }
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context) {
        this(context, null, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public String getFormattedDialCode(String str) {
        return y.b(str) ? this.EMPTY_STRING : getContext().getString(j.dsl_country_code_placeholder, str);
    }

    private void init(Context context) {
        this.countries = n1.i();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(getContext());
        }
        setEditTextImportantForAccessibility(2);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getResources().getDrawable(d.gray_down_arrow));
        imageView.setBackgroundResource(R.color.transparent);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.editTextLayout.getId());
        layoutParams.setMargins(0, 0, 35, 0);
        imageView.setLayoutParams(layoutParams);
        this.editTextLayout.addView(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadContent$0(DialogInterface dialogInterface) {
        com.disney.wdpro.support.util.b.r(getContext()).x(this, getResources().getInteger(g.accessibility_delay_to_focus));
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelection(int i) {
        e eVar = this.countries.get(i);
        this.selectedCountry = eVar;
        this.editText.setText(getFormattedDialCode(eVar.b()));
    }

    public void addOnEntryChangeListener(OnSelectionChangeListener onSelectionChangeListener) {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(onSelectionChangeListener);
        }
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(com.disney.wdpro.support.accessibility.d dVar) {
        super.appendAccessibilityTextBeforeRequired(dVar);
        dVar.k(j.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    public void clear() {
        super.clear();
        this.selectedCountry = null;
        notifySelectionChanged();
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        e eVar;
        List<e> list = this.countries;
        return (list == null || list.isEmpty() || (eVar = this.selectedCountry) == null) ? super.getContentDescriptionForEditText() : eVar.b();
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public e getSelectedCountry() {
        return this.selectedCountry;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void initializeAccessibility() {
    }

    public void loadContent(List<e> list, String str) {
        s.t(list, getContext().getString(j.dsl_international_phone_numbers_empty_list_error));
        this.countries = list;
        this.adapter = new PhonePickerAdapter(getContext(), this.countries);
        TextView textView = (TextView) View.inflate(getContext(), h.view_picker_phone_title, null);
        textView.setText(str);
        c.a aVar = new c.a(getContext());
        aVar.c(textView);
        aVar.a(this.adapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionInternationalPhoneNumberPicker.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DpayHyperionInternationalPhoneNumberPicker.this.setSelection(i);
                DpayHyperionInternationalPhoneNumberPicker.this.notifySelectionChanged();
                dialogInterface.dismiss();
            }
        });
        c cVarCreate = aVar.create();
        this.titleDialog = cVarCreate;
        cVarCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.input.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.lambda$loadContent$0(dialogInterface);
            }
        });
    }

    public void removeOnEntryChangeListener(OnSelectionChangeListener onSelectionChangeListener) {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            list.remove(onSelectionChangeListener);
        }
    }

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.editTextOnFocusChangeListener = onFocusChangeListener;
    }

    public void setSelectedCountry(e eVar) {
        for (int i = 0; i < this.countries.size(); i++) {
            if (this.countries.get(i).equals(eVar)) {
                setSelection(i);
                return;
            }
        }
    }

    public void setSelectedCountryByCountryCode(String str) {
        for (e eVar : this.countries) {
            if (eVar.a().equalsIgnoreCase(str)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    public void setSelectedCountryByDialCode(String str) {
        for (e eVar : this.countries) {
            if (eVar.b().equalsIgnoreCase(str)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EMPTY_STRING = "";
        this.selectionChangeListeners = n1.i();
        init(context);
    }
}
