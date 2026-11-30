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
import com.disney.wdpro.d;
import com.disney.wdpro.g;
import com.disney.wdpro.j;
import com.disney.wdpro.support.input.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class DpayHyperionPickerTextField<T> extends DpayHyperionAbstractFloatLabelTextField {
    protected T[] accesibility;
    private String[] accessibilityText;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    protected T[] entries;
    private String[] entriesText;
    private boolean hadFirstFocus;
    private T selectedEntry;
    private int selectedNum;
    private final List<OnSelectionChangeListener> selectionChangeListeners;
    private AlertDialog titleDialog;

    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T t);
    }

    public DpayHyperionPickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectionChangeListeners = new ArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(context);
        }
        setEditTextImportantForAccessibility(2);
        this.isEmptyAllowed = false;
        this.errorBackgroundId = d.dpay_hyperion_input_box_default;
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

    private void clearSelectedEntry() {
        this.selectedEntry = null;
    }

    private void enablePicker(final Context context) {
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (1 == motionEvent.getAction() && DpayHyperionPickerTextField.this.titleDialog != null && !DpayHyperionPickerTextField.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionPickerTextField.this.editText.getWindowToken(), 0);
                    DpayHyperionPickerTextField.this.titleDialog.show();
                    DpayHyperionPickerTextField.this.editText.requestFocus();
                }
                return false;
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                DpayHyperionPickerTextField.this.hadFirstFocus = true;
                DpayHyperionPickerTextField.this.updateBackground();
                if (!z || DpayHyperionPickerTextField.this.titleDialog == null || DpayHyperionPickerTextField.this.titleDialog.isShowing()) {
                    DpayHyperionPickerTextField.this.validationColor = context.getColor(com.disney.wdpro.b.payment_error);
                    DpayHyperionPickerTextField.this.displayValidationStatus();
                } else {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionPickerTextField.this.editText.getWindowToken(), 0);
                    DpayHyperionPickerTextField.this.titleDialog.show();
                    DpayHyperionPickerTextField.this.editText.requestFocus();
                }
                if (DpayHyperionPickerTextField.this.editTextOnFocusChangeListener != null) {
                    DpayHyperionPickerTextField.this.editTextOnFocusChangeListener.onFocusChange(view, z);
                }
            }
        });
    }

    private void loadAccesibilityDescriptions(T[] tArr) {
        if (tArr != null) {
            this.accesibility = (T[]) ((Object[]) tArr.clone());
            this.accessibilityText = new String[tArr.length];
            for (int i = 0; i < tArr.length; i++) {
                this.accessibilityText[i] = tArr[i].toString();
            }
        }
    }

    private void loadEntries(T[] tArr) {
        this.entries = (T[]) ((Object[]) tArr.clone());
        this.entriesText = new String[tArr.length];
        for (int i = 0; i < tArr.length; i++) {
            this.entriesText[i] = tArr[i].toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySelectionChanged() {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<OnSelectionChangeListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onSelectionChanged(this.selectedEntry);
            }
        }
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
        clearSelectedEntry();
        notifySelectionChanged();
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
    protected void initializeAccessibility() {
    }

    public void loadContent(T[] tArr, String str, Context context) {
        loadContent(tArr, null, str, context);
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
    protected boolean shouldDisplayErrorWhenHasNoFocus() {
        return this.hadFirstFocus;
    }

    public void loadContent(final T[] tArr, T[] tArr2, String str, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        loadEntries(tArr);
        loadAccesibilityDescriptions(tArr2);
        builder.setAdapter(new f(getContext(), R.layout.simple_list_item_1, this.entriesText, this.accessibilityText), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DpayHyperionPickerTextField.this.selectedNum = i;
                DpayHyperionPickerTextField dpayHyperionPickerTextField = DpayHyperionPickerTextField.this;
                dpayHyperionPickerTextField.editText.setText(dpayHyperionPickerTextField.entriesText[i]);
                DpayHyperionPickerTextField.this.selectedEntry = tArr[i];
                DpayHyperionPickerTextField.this.notifySelectionChanged();
                dialogInterface.dismiss();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.4
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                DpayHyperionPickerTextField.this.postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DpayHyperionPickerTextField.this.sendAccessibilityEvent(8);
                    }
                }, DpayHyperionPickerTextField.this.getContext().getResources().getInteger(g.accessibility_delay_to_focus));
            }
        });
    }
}
