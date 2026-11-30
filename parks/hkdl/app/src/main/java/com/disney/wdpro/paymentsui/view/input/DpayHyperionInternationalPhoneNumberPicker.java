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
import com.google.common.base.p;
import com.google.common.base.v;
import com.google.common.collect.u0;
import java.util.Iterator;
import java.util.List;
import pm.f;
import pm.g;
import pm.h;
import pm.j;
import pm.k;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionInternationalPhoneNumberPicker extends DpayHyperionAbstractFloatLabelTextField {
    private String EMPTY_STRING;
    private e adapter;
    private List<com.disney.wdpro.support.international_phone_numbers.e> countries;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    private com.disney.wdpro.support.international_phone_numbers.e selectedCountry;
    private List<d> selectionChangeListeners;
    private androidx.appcompat.app.c titleDialog;

    class a implements View.OnTouchListener {
        final /* synthetic */ Context val$context;

        a(Context context) {
            this.val$context = context;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (1 == motionEvent.getAction() && DpayHyperionInternationalPhoneNumberPicker.this.titleDialog != null && !DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.isShowing()) {
                ((InputMethodManager) this.val$context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionInternationalPhoneNumberPicker.this.editText.getWindowToken(), 0);
                DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.show();
                DpayHyperionInternationalPhoneNumberPicker.this.editText.requestFocus();
            }
            return false;
        }
    }

    class b implements View.OnFocusChangeListener {
        final /* synthetic */ Context val$context;

        b(Context context) {
            this.val$context = context;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            DpayHyperionInternationalPhoneNumberPicker.this.M();
            if (z && DpayHyperionInternationalPhoneNumberPicker.this.titleDialog != null && !DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.isShowing()) {
                ((InputMethodManager) this.val$context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionInternationalPhoneNumberPicker.this.editText.getWindowToken(), 0);
                DpayHyperionInternationalPhoneNumberPicker.this.titleDialog.show();
                DpayHyperionInternationalPhoneNumberPicker.this.editText.requestFocus();
            }
            if (DpayHyperionInternationalPhoneNumberPicker.this.editTextOnFocusChangeListener != null) {
                DpayHyperionInternationalPhoneNumberPicker.this.editTextOnFocusChangeListener.onFocusChange(view, z);
            }
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DpayHyperionInternationalPhoneNumberPicker.this.setSelection(i);
            DpayHyperionInternationalPhoneNumberPicker.this.a0();
            dialogInterface.dismiss();
        }
    }

    public interface d<T> {
        void a(T t);
    }

    class e extends BaseAdapter {
        private LayoutInflater inflater;
        private List<com.disney.wdpro.support.international_phone_numbers.e> values = u0.h();

        public e(Context context, List<com.disney.wdpro.support.international_phone_numbers.e> list) {
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
            this.values.clear();
            this.values.addAll(list);
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.disney.wdpro.support.international_phone_numbers.e getItem(int i) {
            return this.values.get(i);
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
            b0.w(textView, k.Payment_Hyperion_Dropdown_Item);
            TextView textView2 = (TextView) view.findViewById(f.tv_spinner_country_code);
            textView2.setText(DpayHyperionInternationalPhoneNumberPicker.this.W(this.values.get(i).b()));
            b0.w(textView2, k.Payment_Hyperion_Dropdown_Item);
            return view;
        }
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void V(Context context) {
        this.editText.setOnTouchListener(new a(context));
        this.editText.setOnFocusChangeListener(new b(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String W(String str) {
        return v.b(str) ? this.EMPTY_STRING : getContext().getString(j.dsl_country_code_placeholder, str);
    }

    private void X(Context context) {
        this.countries = u0.h();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            V(getContext());
        }
        setEditTextImportantForAccessibility(2);
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getResources().getDrawable(pm.d.gray_down_arrow));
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
    public /* synthetic */ void Y(DialogInterface dialogInterface) {
        v80.b.k(getContext()).p(this, getResources().getInteger(g.accessibility_delay_to_focus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        List<d> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<d> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(this.selectedCountry);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelection(int i) {
        com.disney.wdpro.support.international_phone_numbers.e eVar = this.countries.get(i);
        this.selectedCountry = eVar;
        this.editText.setText(W(eVar.b()));
    }

    public void U(d dVar) {
        List<d> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(dVar);
        }
    }

    public void Z(List<com.disney.wdpro.support.international_phone_numbers.e> list, String str) {
        p.t(list, getContext().getString(j.dsl_international_phone_numbers_empty_list_error));
        this.countries = list;
        this.adapter = new e(getContext(), this.countries);
        TextView textView = (TextView) View.inflate(getContext(), h.view_picker_phone_title, null);
        textView.setText(str);
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(getContext());
        aVar.c(textView);
        aVar.a(this.adapter, new c());
        androidx.appcompat.app.c cVarCreate = aVar.create();
        this.titleDialog = cVarCreate;
        cVarCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.input.c
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.Y(dialogInterface);
            }
        });
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        com.disney.wdpro.support.international_phone_numbers.e eVar;
        List<com.disney.wdpro.support.international_phone_numbers.e> list = this.countries;
        return (list == null || list.isEmpty() || (eVar = this.selectedCountry) == null) ? super.getContentDescriptionForEditText() : eVar.b();
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public com.disney.wdpro.support.international_phone_numbers.e getSelectedCountry() {
        return this.selectedCountry;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void m(k70.d dVar) {
        super.l(dVar);
        dVar.j(j.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    public void o() {
        super.o();
        this.selectedCountry = null;
        a0();
    }

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.editTextOnFocusChangeListener = onFocusChangeListener;
    }

    public void setSelectedCountry(com.disney.wdpro.support.international_phone_numbers.e eVar) {
        for (int i = 0; i < this.countries.size(); i++) {
            if (this.countries.get(i).equals(eVar)) {
                setSelection(i);
                return;
            }
        }
    }

    public void setSelectedCountryByCountryCode(String str) {
        for (com.disney.wdpro.support.international_phone_numbers.e eVar : this.countries) {
            if (eVar.a().equalsIgnoreCase(str)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    public void setSelectedCountryByDialCode(String str) {
        for (com.disney.wdpro.support.international_phone_numbers.e eVar : this.countries) {
            if (eVar.b().equalsIgnoreCase(str)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void z() {
    }

    public DpayHyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EMPTY_STRING = "";
        this.selectionChangeListeners = u0.h();
        X(context);
    }
}
