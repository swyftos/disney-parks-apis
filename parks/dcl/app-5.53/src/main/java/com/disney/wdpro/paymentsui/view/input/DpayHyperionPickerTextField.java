package com.disney.wdpro.paymentsui.view.input;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.disney.wdpro.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.input.AccessibilityArrayAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void initializeAccessibility() {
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
        this.errorBackgroundId = R.drawable.dpay_hyperion_input_box_default;
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getResources().getDrawable(R.drawable.gray_down_arrow));
        imageView.setBackgroundResource(android.R.color.transparent);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.editTextLayout.getId());
        layoutParams.setMargins(0, 0, 35, 0);
        imageView.setLayoutParams(layoutParams);
        this.editTextLayout.addView(imageView);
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
                if (z && DpayHyperionPickerTextField.this.titleDialog != null && !DpayHyperionPickerTextField.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(DpayHyperionPickerTextField.this.editText.getWindowToken(), 0);
                    DpayHyperionPickerTextField.this.titleDialog.show();
                    DpayHyperionPickerTextField.this.editText.requestFocus();
                } else {
                    DpayHyperionPickerTextField.this.validationColor = context.getColor(R.color.payment_error);
                    DpayHyperionPickerTextField.this.displayValidationStatus();
                }
                if (DpayHyperionPickerTextField.this.editTextOnFocusChangeListener != null) {
                    DpayHyperionPickerTextField.this.editTextOnFocusChangeListener.onFocusChange(view, z);
                }
            }
        });
    }

    public void addOnEntryChangeListener(OnSelectionChangeListener onSelectionChangeListener) {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(onSelectionChangeListener);
        }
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

    private void clearSelectedEntry() {
        this.selectedEntry = null;
    }

    public T getSelectedEntry() {
        return this.selectedEntry;
    }

    public void loadContent(T[] tArr, String str, Context context) {
        loadContent(tArr, null, str, context);
    }

    public void loadContent(final T[] tArr, T[] tArr2, String str, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str);
        loadEntries(tArr);
        loadAccesibilityDescriptions(tArr2);
        builder.setAdapter(new AccessibilityArrayAdapter(getContext(), android.R.layout.simple_list_item_1, this.entriesText, this.accessibilityText), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.input.DpayHyperionPickerTextField.3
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
                }, DpayHyperionPickerTextField.this.getContext().getResources().getInteger(R.integer.accessibility_delay_to_focus));
            }
        });
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        String[] strArr = this.accessibilityText;
        if (strArr == null || strArr.length == 0 || this.entriesText[this.selectedNum].isEmpty()) {
            return super.getContentDescriptionForEditText();
        }
        return this.accessibilityText[this.selectedNum];
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_picker_text_field);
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

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.editTextOnFocusChangeListener = onFocusChangeListener;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.DpayHyperionAbstractFloatLabelTextField
    public void clear() {
        super.clear();
        clearSelectedEntry();
        notifySelectionChanged();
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
}
