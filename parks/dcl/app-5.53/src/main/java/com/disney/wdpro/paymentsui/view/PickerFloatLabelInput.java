package com.disney.wdpro.paymentsui.view;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import com.disney.wdpro.support.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickerFloatLabelInput.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00018B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0004¢\u0006\u0004\b\u001b\u0010\u000bJ\u001b\u0010\u001e\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u000bJ\u000f\u0010%\u001a\u00020\tH\u0004¢\u0006\u0004\b%\u0010\u000bR\"\u0010'\u001a\u00020&8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R0\u00106\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c04j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c`58\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput;", "T", "Lcom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "displayPicker", "()V", "Landroid/view/View;", "child", "", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "position", "setSelection", "(I)V", "entry", "", "getEntryDisplay", "(Ljava/lang/Object;)Ljava/lang/String;", "notifySelectionChanged", "Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput$OnSelectionChangeListener;", "listener", "addOnSelectionChangedListener", "(Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput$OnSelectionChangeListener;)V", "getSelection", "()Ljava/lang/Object;", "getInputType", "()I", "initializeAccessibility", "requestAccessibilityFocus", "Landroid/app/AlertDialog;", "pickerDialog", "Landroid/app/AlertDialog;", "getPickerDialog", "()Landroid/app/AlertDialog;", "setPickerDialog", "(Landroid/app/AlertDialog;)V", "", "entries", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "selection", "Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "selectionChangeListeners", "Ljava/util/ArrayList;", "OnSelectionChangeListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PickerFloatLabelInput<T> extends AbstractFloatLabelInput {
    public Map<Integer, View> _$_findViewCache;
    private final List<T> entries;
    protected AlertDialog pickerDialog;
    private T selection;
    private final ArrayList<OnSelectionChangeListener<T>> selectionChangeListeners;

    /* JADX INFO: compiled from: PickerFloatLabelInput.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput$OnSelectionChangeListener;", "T", "", "onSelectionChanged", "", "entry", "(Ljava/lang/Object;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T entry);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput
    public void initializeAccessibility() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final AlertDialog getPickerDialog() throws UninitializedPropertyAccessException {
        AlertDialog alertDialog = this.pickerDialog;
        if (alertDialog != null) {
            return alertDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pickerDialog");
        return null;
    }

    protected final void setPickerDialog(AlertDialog alertDialog) {
        Intrinsics.checkNotNullParameter(alertDialog, "<set-?>");
        this.pickerDialog = alertDialog;
    }

    protected final List<T> getEntries() {
        return this.entries;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerFloatLabelInput(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this._$_findViewCache = new LinkedHashMap();
        this.entries = new ArrayList();
        this.selectionChangeListeners = new ArrayList<>();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput, android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public void addView(View child, int index, ViewGroup.LayoutParams params) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        super.addView(child, index, params);
        if (child instanceof EditText) {
            getLabelTextView().setImportantForAccessibility(2);
            getEditText().setImportantForAccessibility(2);
            setImportantForAccessibility(1);
            getEditText().setInputType(0);
            getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.view.PickerFloatLabelInput$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return PickerFloatLabelInput.addView$lambda$0(this.f$0, view, motionEvent);
                }
            });
            getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.PickerFloatLabelInput$$ExternalSyntheticLambda1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) throws UninitializedPropertyAccessException {
                    PickerFloatLabelInput.addView$lambda$1(this.f$0, view, z);
                }
            });
            createContentDescription();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addView$lambda$0(PickerFloatLabelInput this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (1 != motionEvent.getAction() || this$0.getPickerDialog().isShowing()) {
            return false;
        }
        this$0.displayPicker();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void addView$lambda$1(PickerFloatLabelInput this$0, View view, boolean z) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setDirty(true);
        if (z && !this$0.getPickerDialog().isShowing()) {
            this$0.displayPicker();
        } else {
            if (z) {
                return;
            }
            this$0.displayValidationStatus();
        }
    }

    private final void displayPicker() {
        getEditText().requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getEditText().getWindowToken(), 0);
        getPickerDialog().show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final void setSelection(int position) throws UninitializedPropertyAccessException {
        T t = this.entries.get(position);
        this.selection = t;
        if (t != null) {
            getEditText().setText(getEntryDisplay(t));
        }
        createContentDescription();
    }

    protected String getEntryDisplay(T entry) {
        return String.valueOf(entry);
    }

    protected final void notifySelectionChanged() {
        for (OnSelectionChangeListener<T> onSelectionChangeListener : this.selectionChangeListeners) {
            T t = this.selection;
            if (t != null) {
                onSelectionChangeListener.onSelectionChanged(t);
            }
        }
    }

    public final void addOnSelectionChangedListener(OnSelectionChangeListener<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.selectionChangeListeners.add(listener);
    }

    public final T getSelection() {
        return this.selection;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput
    public int getInputType() {
        return R.string.accessibility_picker_text_field;
    }

    protected final void requestAccessibilityFocus() {
        getEditText().setImportantForAccessibility(1);
        setImportantForAccessibility(1);
        getEditText().sendAccessibilityEvent(8);
        sendAccessibilityEvent(8);
        getEditText().setImportantForAccessibility(2);
    }
}
