package com.disney.wdpro.paymentsui.view.input;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.input.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pm.g;
import pm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class DpayHyperionPickerTextField<T> extends DpayHyperionAbstractFloatLabelTextField {
    protected T[] accesibility;
    private String[] accessibilityText;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    protected T[] entries;
    private String[] entriesText;
    private boolean hadFirstFocus;
    private T selectedEntry;
    private int selectedNum;
    private final List<e> selectionChangeListeners;
    private AlertDialog titleDialog;

    class a implements View.OnTouchListener {
        final /* synthetic */ Context val$context;

        a(Context context) {
            this.val$context = context;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (1 == motionEvent.getAction() && DpayHyperionPickerTextField.this.titleDialog != null && !DpayHyperionPickerTextField.this.titleDialog.isShowing()) {
                ((InputMethodManager) this.val$context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionPickerTextField.this.editText.getWindowToken(), 0);
                DpayHyperionPickerTextField.this.titleDialog.show();
                DpayHyperionPickerTextField.this.editText.requestFocus();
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
            DpayHyperionPickerTextField.this.hadFirstFocus = true;
            DpayHyperionPickerTextField.this.M();
            if (!z || DpayHyperionPickerTextField.this.titleDialog == null || DpayHyperionPickerTextField.this.titleDialog.isShowing()) {
                DpayHyperionPickerTextField.this.validationColor = this.val$context.getColor(pm.b.payment_error);
                DpayHyperionPickerTextField.this.u();
            } else {
                ((InputMethodManager) this.val$context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionPickerTextField.this.editText.getWindowToken(), 0);
                DpayHyperionPickerTextField.this.titleDialog.show();
                DpayHyperionPickerTextField.this.editText.requestFocus();
            }
            if (DpayHyperionPickerTextField.this.editTextOnFocusChangeListener != null) {
                DpayHyperionPickerTextField.this.editTextOnFocusChangeListener.onFocusChange(view, z);
            }
        }
    }

    class c implements DialogInterface.OnClickListener {
        final /* synthetic */ Object[] val$entries;

        c(Object[] objArr) {
            this.val$entries = objArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DpayHyperionPickerTextField.this.selectedNum = i;
            DpayHyperionPickerTextField dpayHyperionPickerTextField = DpayHyperionPickerTextField.this;
            dpayHyperionPickerTextField.editText.setText(dpayHyperionPickerTextField.entriesText[i]);
            DpayHyperionPickerTextField.this.selectedEntry = this.val$entries[i];
            DpayHyperionPickerTextField.this.c0();
            dialogInterface.dismiss();
        }
    }

    class d implements DialogInterface.OnDismissListener {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DpayHyperionPickerTextField.this.sendAccessibilityEvent(8);
            }
        }

        d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            DpayHyperionPickerTextField.this.postDelayed(new a(), DpayHyperionPickerTextField.this.getContext().getResources().getInteger(g.accessibility_delay_to_focus));
        }
    }

    public interface e<T> {
        void a(T t);
    }

    public DpayHyperionPickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectionChangeListeners = new ArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            X(context);
        }
        setEditTextImportantForAccessibility(2);
        this.isEmptyAllowed = false;
        this.errorBackgroundId = pm.d.dpay_hyperion_input_box_default;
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

    private void W() {
        this.selectedEntry = null;
    }

    private void X(Context context) {
        this.editText.setOnTouchListener(new a(context));
        this.editText.setOnFocusChangeListener(new b(context));
    }

    private void Y(T[] tArr) {
        if (tArr != null) {
            this.accesibility = (T[]) ((Object[]) tArr.clone());
            this.accessibilityText = new String[tArr.length];
            for (int i = 0; i < tArr.length; i++) {
                this.accessibilityText[i] = tArr[i].toString();
            }
        }
    }

    private void b0(T[] tArr) {
        this.entries = (T[]) ((Object[]) tArr.clone());
        this.entriesText = new String[tArr.length];
        for (int i = 0; i < tArr.length; i++) {
            this.entriesText[i] = tArr[i].toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        List<e> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(this.selectedEntry);
            }
        }
    }

    public void V(e eVar) {
        List<e> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(eVar);
        }
    }

    public void Z(T[] tArr, String str, Context context) {
        a0(tArr, null, str, context);
    }

    public void a0(T[] tArr, T[] tArr2, String str, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        b0(tArr);
        Y(tArr2);
        builder.setAdapter(new f(getContext(), R.layout.simple_list_item_1, this.entriesText, this.accessibilityText), new c(tArr));
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new d());
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        String[] strArr = this.accessibilityText;
        return (strArr == null || strArr.length == 0 || this.entriesText[this.selectedNum].isEmpty()) ? super.getContentDescriptionForEditText() : this.accessibilityText[this.selectedNum];
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public T getSelectedEntry() {
        return this.selectedEntry;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void m(k70.d dVar) {
        super.l(dVar);
        dVar.j(j.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    public void o() {
        super.o();
        W();
        c0();
    }

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.editTextOnFocusChangeListener = onFocusChangeListener;
    }

    public void setSelectedEntry(T t) {
        int i = 0;
        while (true) {
            T[] tArr = this.entries;
            if (i >= tArr.length) {
                return;
            }
            if (tArr[i].equals(t)) {
                this.selectedNum = i;
                this.editText.setText(this.entriesText[i]);
                this.selectedEntry = this.entries[i];
                return;
            }
            i++;
        }
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void z() {
    }
}
