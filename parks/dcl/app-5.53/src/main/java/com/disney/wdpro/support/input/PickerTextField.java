package com.disney.wdpro.support.input;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$integer;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PickerTextField<T> extends AbstractFloatLabelTextField {
    protected T[] accesibility;
    private String[] accessibilityText;
    private View.OnFocusChangeListener editTextOnFocusChangeListener;
    protected T[] entries;
    private String[] entriesText;
    private boolean hadFirstFocus;
    private T selectedEntry;
    private int selectedNum;
    private List<OnSelectionChangeListener> selectionChangeListeners;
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

    public PickerTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.selectionChangeListeners = new ArrayList();
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            enablePicker(context);
        }
        setEditTextImportantForAccessibility(2);
    }

    private void enablePicker(final Context context) {
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.input.PickerTextField$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.lambda$enablePicker$0(context, view, motionEvent);
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.PickerTextField$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.lambda$enablePicker$1(context, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$enablePicker$0(Context context, View view, MotionEvent motionEvent) {
        AlertDialog alertDialog;
        if (1 == motionEvent.getAction() && (alertDialog = this.titleDialog) != null && !alertDialog.isShowing()) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            this.titleDialog.show();
            this.editText.requestFocus();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enablePicker$1(Context context, View view, boolean z) {
        AlertDialog alertDialog;
        this.hadFirstFocus = true;
        updateBackground();
        if (z && (alertDialog = this.titleDialog) != null && !alertDialog.isShowing()) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            this.titleDialog.show();
            this.editText.requestFocus();
        }
        displayValidationStatus();
        View.OnFocusChangeListener onFocusChangeListener = this.editTextOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected boolean shouldDisplayErrorWhenHasNoFocus() {
        return this.hadFirstFocus;
    }

    public void addOnEntryChangeListener(OnSelectionChangeListener listener) {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    public void setSelectedEntry(T entry) {
        int i = 0;
        while (true) {
            T[] tArr = this.entries;
            if (i >= tArr.length) {
                return;
            }
            if (tArr[i].equals(entry)) {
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

    public void loadContent(final T[] entries, final String title, Context context) {
        loadContent(entries, null, title, context);
    }

    public void loadContent(final T[] entries, final T[] accesibility, final String title, Context context) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        loadEntries(entries);
        loadAccesibilityDescriptions(accesibility);
        builder.setAdapter(new AccessibilityArrayAdapter(getContext(), R.layout.simple_list_item_1, this.entriesText, this.accessibilityText), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.input.PickerTextField$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$loadContent$2(entries, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.support.input.PickerTextField$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.lambda$loadContent$4(dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadContent$2(Object[] objArr, DialogInterface dialogInterface, int i) {
        this.selectedNum = i;
        this.editText.setText(this.entriesText[i]);
        this.selectedEntry = (T) objArr[i];
        notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadContent$3() {
        sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadContent$4(DialogInterface dialogInterface) {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.input.PickerTextField$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadContent$3();
            }
        }, getContext().getResources().getInteger(R$integer.accessibility_delay_to_focus));
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected String getContentDescriptionForEditText() {
        String[] strArr = this.accessibilityText;
        if (strArr == null || strArr.length == 0 || this.entriesText[this.selectedNum].isEmpty()) {
            return super.getContentDescriptionForEditText();
        }
        return this.accessibilityText[this.selectedNum];
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder builder) {
        super.appendAccessibilityTextBeforeRequired(builder);
        builder.appendWithSeparator(GlueTextUtilKt.asGlueText(getContext().getString(R$string.accessibility_picker_text_field)));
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

    public void setEditTextOnFocusChangeListener(View.OnFocusChangeListener editTextFocusChangeListener) {
        this.editTextOnFocusChangeListener = editTextFocusChangeListener;
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    public void clear() {
        super.clear();
        clearSelectedEntry();
        notifySelectionChanged();
    }

    private void notifySelectionChanged() {
        List<OnSelectionChangeListener> list = this.selectionChangeListeners;
        if (list != null) {
            Iterator<OnSelectionChangeListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onSelectionChanged(this.selectedEntry);
            }
        }
    }
}
