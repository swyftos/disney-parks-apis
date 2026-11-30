package com.disney.wdpro.support.input;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.font.DisneyTypefaceSpan;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PickerTextField<T> extends AbstractFloatLabelTextField {
    protected T[] accesibility;
    private String[] accessibilityText;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    protected T[] entries;
    private String[] entriesText;
    private T selectedEntry;
    private int selectedNum;
    private List<OnSelectionChangeListener> selectionChangeListeners;
    private AlertDialog titleDialog;

    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T t);
    }

    public PickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectionChangeListeners = new ArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(context);
        }
        setEditTextImportantForAccessibility(2);
    }

    private void clearSelectedEntry() {
        this.selectedEntry = null;
    }

    private void enablePicker(final Context context) {
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.input.PickerTextField.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (1 == motionEvent.getAction() && PickerTextField.this.titleDialog != null && !PickerTextField.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(PickerTextField.this.editText.getWindowToken(), 0);
                    PickerTextField.this.titleDialog.show();
                    PickerTextField.this.editText.requestFocus();
                }
                return false;
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.PickerTextField.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                PickerTextField.this.updateBackground();
                if (z && PickerTextField.this.titleDialog != null && !PickerTextField.this.titleDialog.isShowing()) {
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(PickerTextField.this.editText.getWindowToken(), 0);
                    PickerTextField.this.titleDialog.show();
                    PickerTextField.this.editText.requestFocus();
                }
                if (PickerTextField.this.editTextOnFocusChangeListener != null) {
                    PickerTextField.this.editTextOnFocusChangeListener.onFocusChange(view, z);
                }
            }
        });
    }

    private SpannableString getTitle(String str, Context context) {
        DisneyTypefaceSpan disneyTypefaceSpan = new DisneyTypefaceSpan("", DisneyFonts.getAvenirRomanTypeface(context));
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(disneyTypefaceSpan, 0, spannableString.length(), 33);
        return spannableString;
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

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder contentDescriptionBuilder) {
        super.appendAccessibilityTextBeforeRequired(contentDescriptionBuilder);
        contentDescriptionBuilder.appendWithSeparator(R.string.accessibility_picker_text_field);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    public void clear() {
        super.clear();
        clearSelectedEntry();
        notifySelectionChanged();
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        String[] strArr = this.accessibilityText;
        return (strArr == null || strArr.length == 0 || this.entriesText[this.selectedNum].isEmpty()) ? super.getContentDescriptionForEditText() : this.accessibilityText[this.selectedNum];
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public T getSelectedEntry() {
        return this.selectedEntry;
    }

    public AlertDialog getTitleDialog() {
        return this.titleDialog;
    }

    public void loadContent(T[] tArr, String str, Context context) {
        loadContent(tArr, null, str, context);
    }

    public void loadContent(final T[] tArr, T[] tArr2, String str, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(getTitle(str, context));
        loadEntries(tArr);
        loadAccesibilityDescriptions(tArr2);
        builder.setAdapter(new AccessibilityArrayAdapter(getContext(), android.R.layout.simple_list_item_1, this.entriesText, this.accessibilityText), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.input.PickerTextField.3
            @Override // android.content.DialogInterface.OnClickListener
            @SensorsDataInstrumented
            public void onClick(DialogInterface dialogInterface, int i) {
                PickerTextField.this.selectedNum = i;
                PickerTextField pickerTextField = PickerTextField.this;
                pickerTextField.editText.setText(pickerTextField.entriesText[i]);
                PickerTextField.this.selectedEntry = tArr[i];
                PickerTextField.this.notifySelectionChanged();
                dialogInterface.dismiss();
                SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.support.input.PickerTextField.4
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                PickerTextField.this.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.input.PickerTextField.4.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        PickerTextField.this.sendAccessibilityEvent(8);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }, PickerTextField.this.getContext().getResources().getInteger(R.integer.accessibility_delay_to_focus));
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
}
