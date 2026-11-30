package com.disney.wdpro.paymentsui.view;

import android.R;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#H\u0017J\b\u0010$\u001a\u00020\u001eH\u0002J\u001e\u0010%\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u000bH\u0004J\u0015\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u001eH\u0004J\u0014\u00100\u001a\u00020\u001e2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\r\u00102\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u00103J\b\u00104\u001a\u00020\u000bH\u0016J\b\u00105\u001a\u00020\u001eH\u0016J\b\u00106\u001a\u00020\u001eH\u0004R\u001a\u0010\r\u001a\u00020\u000eX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R*\u0010\u0019\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0\u001aj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput;", "T", "Lcom/disney/wdpro/paymentsui/view/input/AbstractFloatLabelInput;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "pickerDialog", "Landroid/app/AlertDialog;", "getPickerDialog", "()Landroid/app/AlertDialog;", "setPickerDialog", "(Landroid/app/AlertDialog;)V", "entries", "", "getEntries", "()Ljava/util/List;", "selection", "Ljava/lang/Object;", "selectionChangeListeners", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput$OnSelectionChangeListener;", "Lkotlin/collections/ArrayList;", "addView", "", "child", "Landroid/view/View;", "index", "params", "Landroid/view/ViewGroup$LayoutParams;", "displayPicker", "loadContent", "countries", "", "title", "", "setSelection", "position", "getEntryDisplay", "entry", "(Ljava/lang/Object;)Ljava/lang/String;", "notifySelectionChanged", "addOnSelectionChangedListener", "listener", "getSelection", "()Ljava/lang/Object;", "getInputType", "initializeAccessibility", "requestAccessibilityFocus", "OnSelectionChangeListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PickerFloatLabelInput<T> extends AbstractFloatLabelInput {

    @NotNull
    private final List<T> entries;
    protected AlertDialog pickerDialog;

    @Nullable
    private T selection;

    @NotNull
    private final ArrayList<OnSelectionChangeListener<T>> selectionChangeListeners;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput$OnSelectionChangeListener;", "T", "", "onSelectionChanged", "", "entry", "(Ljava/lang/Object;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T entry);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerFloatLabelInput(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.entries = new ArrayList();
        this.selectionChangeListeners = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addView$lambda$0(PickerFloatLabelInput pickerFloatLabelInput, View view, MotionEvent motionEvent) {
        if (1 != motionEvent.getAction() || pickerFloatLabelInput.getPickerDialog().isShowing()) {
            return false;
        }
        pickerFloatLabelInput.displayPicker();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addView$lambda$1(PickerFloatLabelInput pickerFloatLabelInput, View view, boolean z) {
        pickerFloatLabelInput.setDirty$dpay_ui_release(true);
        if (z && !pickerFloatLabelInput.getPickerDialog().isShowing()) {
            pickerFloatLabelInput.displayPicker();
        } else {
            if (z) {
                return;
            }
            pickerFloatLabelInput.displayValidationStatus();
        }
    }

    private final void displayPicker() {
        getEditText().requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getEditText().getWindowToken(), 0);
        getPickerDialog().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$0(PickerFloatLabelInput pickerFloatLabelInput, DialogInterface dialogInterface, int i) {
        pickerFloatLabelInput.setSelection(i);
        pickerFloatLabelInput.notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$1(final PickerFloatLabelInput pickerFloatLabelInput, DialogInterface dialogInterface) {
        pickerFloatLabelInput.postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.view.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.requestAccessibilityFocus();
            }
        }, 450L);
    }

    public final void addOnSelectionChangedListener(@NotNull OnSelectionChangeListener<T> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.selectionChangeListeners.add(listener);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput, android.view.ViewGroup
    @SuppressLint({"ClickableViewAccessibility"})
    public void addView(@NotNull View child, int index, @NotNull ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        super.addView(child, index, params);
        if (child instanceof EditText) {
            getLabelTextView().setImportantForAccessibility(2);
            getEditText().setImportantForAccessibility(2);
            setImportantForAccessibility(1);
            getEditText().setInputType(0);
            getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.view.r
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return PickerFloatLabelInput.addView$lambda$0(this.a, view, motionEvent);
                }
            });
            getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.paymentsui.view.s
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    PickerFloatLabelInput.addView$lambda$1(this.a, view, z);
                }
            });
            createContentDescription();
        }
    }

    @NotNull
    protected final List<T> getEntries() {
        return this.entries;
    }

    @NotNull
    protected String getEntryDisplay(T entry) {
        return String.valueOf(entry);
    }

    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput
    public int getInputType() {
        return h70.l.accessibility_picker_text_field;
    }

    @NotNull
    protected final AlertDialog getPickerDialog() {
        AlertDialog alertDialog = this.pickerDialog;
        if (alertDialog != null) {
            return alertDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pickerDialog");
        return null;
    }

    @Nullable
    public final T getSelection() {
        return this.selection;
    }

    @Override // com.disney.wdpro.paymentsui.view.input.AbstractFloatLabelInput
    public void initializeAccessibility() {
    }

    public void loadContent(@NotNull List<? extends T> countries, @NotNull String title) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(title, "title");
        this.entries.addAll(countries);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), R.layout.simple_list_item_1, this.entries);
        View viewInflate = View.inflate(getContext(), h70.i.view_picker_phone_title, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(title);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PickerFloatLabelInput.loadContent$lambda$0(this.a, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        setPickerDialog(alertDialogCreate);
        getPickerDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.p
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PickerFloatLabelInput.loadContent$lambda$1(this.a, dialogInterface);
            }
        });
    }

    protected final void notifySelectionChanged() {
        Iterator<OnSelectionChangeListener<T>> it = this.selectionChangeListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            OnSelectionChangeListener<T> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            OnSelectionChangeListener<T> onSelectionChangeListener = next;
            T t = this.selection;
            if (t != null) {
                onSelectionChangeListener.onSelectionChanged(t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void requestAccessibilityFocus() {
        getEditText().setImportantForAccessibility(1);
        setImportantForAccessibility(1);
        getEditText().sendAccessibilityEvent(8);
        sendAccessibilityEvent(8);
        getEditText().setImportantForAccessibility(2);
    }

    protected final void setPickerDialog(@NotNull AlertDialog alertDialog) {
        Intrinsics.checkNotNullParameter(alertDialog, "<set-?>");
        this.pickerDialog = alertDialog;
    }

    protected final void setSelection(int position) {
        T t = this.entries.get(position);
        this.selection = t;
        if (t != null) {
            getEditText().setText(getEntryDisplay(t));
        }
        createContentDescription();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.entries = new ArrayList();
        this.selectionChangeListeners = new ArrayList<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.entries = new ArrayList();
        this.selectionChangeListeners = new ArrayList<>();
    }
}
