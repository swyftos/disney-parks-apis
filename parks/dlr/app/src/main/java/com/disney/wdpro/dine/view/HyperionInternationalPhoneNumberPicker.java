package com.disney.wdpro.dine.view;

import android.annotation.SuppressLint;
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
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002DEB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"J\u001b\u0010&\u001a\u00020\n2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\n2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030#¢\u0006\u0004\b(\u0010'J\u0015\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0017¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\n2\b\u0010.\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b/\u0010-J\u0017\u00102\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00104R$\u00105\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010+R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00104R\u0018\u0010<\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001c\u0010B\u001a\b\u0018\u00010AR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;", "Lcom/disney/wdpro/dine/view/HyperionAbstractFloatLabelTextField;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enablePicker", "(Landroid/content/Context;)V", "notifySelectionChanged", "()V", "", "dialCode", "getFormattedDialCode", "(Ljava/lang/String;)Ljava/lang/String;", "position", "setSelection", "(I)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countries", "title", "loadContent", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/accessibility/d;", "builder", "appendAccessibilityTextAtTheEnd", "(Lcom/disney/wdpro/support/accessibility/d;)V", "clear", "getEditTextImportantForAccessibilityOnFocus", "()I", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$OnSelectionChangeListener;", "", "listener", "addOnEntryChangeListener", "(Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$OnSelectionChangeListener;)V", "removeOnEntryChangeListener", "country", "setSelectedCountry", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)V", "setSelectedCountryByDialCode", "(Ljava/lang/String;)V", "countryCode", "setSelectedCountryByCountryCode", "Landroid/view/View$OnFocusChangeListener;", "editTextFocusChangeListener", "setEditTextOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Ljava/util/List;", "mSelectedCountry", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "getMSelectedCountry", "()Lcom/disney/wdpro/support/international_phone_numbers/e;", "setMSelectedCountry", "", "selectionChangeListeners", "editTextOnFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "Landroid/app/AlertDialog;", "titleDialog", "Landroid/app/AlertDialog;", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$PhonePickerAdapter;", "adapter", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$PhonePickerAdapter;", "OnSelectionChangeListener", "PhonePickerAdapter", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHyperionInternationalPhoneNumberPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionInternationalPhoneNumberPicker.kt\ncom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,313:1\n1#2:314\n*E\n"})
public final class HyperionInternationalPhoneNumberPicker extends HyperionAbstractFloatLabelTextField {

    @Nullable
    private PhonePickerAdapter adapter;

    @Nullable
    private List<? extends com.disney.wdpro.support.international_phone_numbers.e> countries;

    @Nullable
    private View.OnFocusChangeListener editTextOnFocusChangeListener;

    @Nullable
    private com.disney.wdpro.support.international_phone_numbers.e mSelectedCountry;

    @NotNull
    private final List<OnSelectionChangeListener<Object>> selectionChangeListeners;

    @Nullable
    private AlertDialog titleDialog;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$OnSelectionChangeListener;", "T", "", "onSelectionChanged", "", "entry", "(Ljava/lang/Object;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnSelectionChangeListener<T> {
        void onSelectionChanged(T entry);
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker$PhonePickerAdapter;", "Landroid/widget/BaseAdapter;", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;Landroid/content/Context;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countries", "(Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;Landroid/content/Context;Ljava/util/List;)V", "", "", "setValues", "(Ljava/util/List;)V", "", "getCount", "()I", "position", "getItem", "(I)Lcom/disney/wdpro/support/international_phone_numbers/e;", "", "getItemId", "(I)J", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "values", "Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PhonePickerAdapter extends BaseAdapter {

        @NotNull
        private LayoutInflater inflater;
        final /* synthetic */ HyperionInternationalPhoneNumberPicker this$0;

        @NotNull
        private List<com.disney.wdpro.support.international_phone_numbers.e> values;

        public PhonePickerAdapter(@NotNull HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = hyperionInternationalPhoneNumberPicker;
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            this.values = arrayListI;
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.inflater = (LayoutInflater) systemService;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.values.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        @Nullable
        public View getView(int position, @Nullable View convertView, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                convertView = this.inflater.inflate(R.layout.view_picker_phone_pop_up, parent, false);
            }
            TextView textView = convertView != null ? (TextView) convertView.findViewById(R.id.tv_spinner_country_name) : null;
            if (textView != null) {
                textView.setText(this.values.get(position).c());
                androidx.core.widget.i.n(textView, R.style.TWDCFont_Light_B2_B);
            }
            TextView textView2 = convertView != null ? (TextView) convertView.findViewById(R.id.tv_spinner_country_code) : null;
            if (textView2 != null) {
                HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker = this.this$0;
                String strB = this.values.get(position).b();
                Intrinsics.checkNotNullExpressionValue(strB, "getDialCode(...)");
                textView2.setText(hyperionInternationalPhoneNumberPicker.getFormattedDialCode(strB));
                androidx.core.widget.i.n(textView2, R.style.TWDCFont_Light_B2_G);
            }
            return convertView;
        }

        public final void setValues(@NotNull List<com.disney.wdpro.support.international_phone_numbers.e> countries) {
            Intrinsics.checkNotNullParameter(countries, "countries");
            this.values = countries;
        }

        @Override // android.widget.Adapter
        @NotNull
        public com.disney.wdpro.support.international_phone_numbers.e getItem(int position) {
            return this.values.get(position);
        }

        public PhonePickerAdapter(@NotNull HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, @Nullable Context context, List<? extends com.disney.wdpro.support.international_phone_numbers.e> list) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = hyperionInternationalPhoneNumberPicker;
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            this.values = arrayListI;
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.inflater = (LayoutInflater) systemService;
            this.values.clear();
            List<com.disney.wdpro.support.international_phone_numbers.e> list2 = this.values;
            Intrinsics.checkNotNull(list);
            list2.addAll(list);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumberPicker(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void enablePicker(final Context context) {
        getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.dine.view.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HyperionInternationalPhoneNumberPicker.enablePicker$lambda$0(this.a, context, view, motionEvent);
            }
        });
        getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dine.view.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                HyperionInternationalPhoneNumberPicker.enablePicker$lambda$1(this.a, context, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enablePicker$lambda$0(HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, Context context, View view, MotionEvent motionEvent) {
        AlertDialog alertDialog;
        if (1 == motionEvent.getAction() && (alertDialog = hyperionInternationalPhoneNumberPicker.titleDialog) != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (!alertDialog.isShowing()) {
                Object systemService = context.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(hyperionInternationalPhoneNumberPicker.getEditText().getWindowToken(), 0);
                AlertDialog alertDialog2 = hyperionInternationalPhoneNumberPicker.titleDialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.show();
                hyperionInternationalPhoneNumberPicker.getEditText().requestFocus();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enablePicker$lambda$1(HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, Context context, View view, boolean z) {
        AlertDialog alertDialog;
        hyperionInternationalPhoneNumberPicker.updateBackground();
        if (z && (alertDialog = hyperionInternationalPhoneNumberPicker.titleDialog) != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (!alertDialog.isShowing()) {
                Object systemService = context.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(hyperionInternationalPhoneNumberPicker.getEditText().getWindowToken(), 0);
                AlertDialog alertDialog2 = hyperionInternationalPhoneNumberPicker.titleDialog;
                Intrinsics.checkNotNull(alertDialog2);
                alertDialog2.show();
                hyperionInternationalPhoneNumberPicker.getEditText().requestFocus();
            }
        }
        View.OnFocusChangeListener onFocusChangeListener = hyperionInternationalPhoneNumberPicker.editTextOnFocusChangeListener;
        if (onFocusChangeListener != null) {
            Intrinsics.checkNotNull(onFocusChangeListener);
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFormattedDialCode(String dialCode) {
        if (y.b(dialCode)) {
            return "";
        }
        String string = getContext().getString(R.string.dsl_country_code_placeholder, dialCode);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$0(HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, DialogInterface dialogInterface, int i) {
        hyperionInternationalPhoneNumberPicker.setSelection(i);
        hyperionInternationalPhoneNumberPicker.notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$1(HyperionInternationalPhoneNumberPicker hyperionInternationalPhoneNumberPicker, DialogInterface dialogInterface) {
        com.disney.wdpro.support.util.b.r(hyperionInternationalPhoneNumberPicker.getContext()).x(hyperionInternationalPhoneNumberPicker, hyperionInternationalPhoneNumberPicker.getResources().getInteger(R.integer.accessibility_delay_to_focus));
        if (com.disney.wdpro.support.util.b.r(hyperionInternationalPhoneNumberPicker.getContext()).t()) {
            hyperionInternationalPhoneNumberPicker.getEditText().clearFocus();
        }
    }

    private final void notifySelectionChanged() {
        for (OnSelectionChangeListener<Object> onSelectionChangeListener : this.selectionChangeListeners) {
            com.disney.wdpro.support.international_phone_numbers.e eVar = this.mSelectedCountry;
            if (eVar != null) {
                onSelectionChangeListener.onSelectionChanged(eVar);
            }
        }
    }

    private final void setSelection(int position) {
        List<? extends com.disney.wdpro.support.international_phone_numbers.e> list = this.countries;
        Intrinsics.checkNotNull(list);
        this.mSelectedCountry = list.get(position);
        EditText editText = getEditText();
        com.disney.wdpro.support.international_phone_numbers.e eVar = this.mSelectedCountry;
        Intrinsics.checkNotNull(eVar);
        String strB = eVar.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getDialCode(...)");
        editText.setText(getFormattedDialCode(strB));
    }

    public final void addOnEntryChangeListener(@NotNull OnSelectionChangeListener<Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.selectionChangeListeners.add(listener);
    }

    @Override // com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheEnd(@Nullable com.disney.wdpro.support.accessibility.d builder) {
        super.appendAccessibilityTextAtTheEnd(builder);
        if (builder != null) {
            builder.k(R.string.accessibility_picker_text_field);
        }
    }

    @Override // com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField
    public void clear() {
        super.clear();
        this.mSelectedCountry = null;
        notifySelectionChanged();
    }

    @Override // com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    @Nullable
    public final com.disney.wdpro.support.international_phone_numbers.e getMSelectedCountry() {
        return this.mSelectedCountry;
    }

    public final void loadContent(@NotNull List<? extends com.disney.wdpro.support.international_phone_numbers.e> countries, @Nullable String title) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        s.u(countries, getContext().getString(R.string.dsl_international_phone_numbers_empty_list_error), new Object[0]);
        this.countries = countries;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.adapter = new PhonePickerAdapter(this, context, this.countries);
        View viewInflate = View.inflate(getContext(), R.layout.view_picker_phone_title, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(title);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(this.adapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dine.view.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HyperionInternationalPhoneNumberPicker.loadContent$lambda$0(this.a, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.titleDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.dine.view.l
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    HyperionInternationalPhoneNumberPicker.loadContent$lambda$1(this.a, dialogInterface);
                }
            });
        }
    }

    public final void removeOnEntryChangeListener(@NotNull OnSelectionChangeListener<?> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TypeIntrinsics.asMutableCollection(this.selectionChangeListeners).remove(listener);
    }

    public final void setEditTextOnFocusChangeListener(@Nullable View.OnFocusChangeListener editTextFocusChangeListener) {
        this.editTextOnFocusChangeListener = editTextFocusChangeListener;
    }

    public final void setMSelectedCountry(@Nullable com.disney.wdpro.support.international_phone_numbers.e eVar) {
        this.mSelectedCountry = eVar;
    }

    public final void setSelectedCountry(@NotNull com.disney.wdpro.support.international_phone_numbers.e country) {
        Intrinsics.checkNotNullParameter(country, "country");
        List<? extends com.disney.wdpro.support.international_phone_numbers.e> list = this.countries;
        Intrinsics.checkNotNull(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<? extends com.disney.wdpro.support.international_phone_numbers.e> list2 = this.countries;
            Intrinsics.checkNotNull(list2);
            if (Intrinsics.areEqual(list2.get(i), country)) {
                setSelection(i);
                return;
            }
        }
    }

    public final void setSelectedCountryByCountryCode(@Nullable String countryCode) {
        List<? extends com.disney.wdpro.support.international_phone_numbers.e> list = this.countries;
        Intrinsics.checkNotNull(list);
        for (com.disney.wdpro.support.international_phone_numbers.e eVar : list) {
            if (StringsKt.equals(eVar.a(), countryCode, true)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    public final void setSelectedCountryByDialCode(@Nullable String dialCode) {
        List<? extends com.disney.wdpro.support.international_phone_numbers.e> list = this.countries;
        Intrinsics.checkNotNull(list);
        for (com.disney.wdpro.support.international_phone_numbers.e eVar : list) {
            if (StringsKt.equals(eVar.b(), dialCode, true)) {
                setSelectedCountry(eVar);
                return;
            }
        }
        setSelectedCountryByCountryCode(DineConstants.DEFAULT_COUNTRY_CODE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HyperionInternationalPhoneNumberPicker(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.selectionChangeListeners = new ArrayList();
        setFloatingLabelEnable(false);
        this.countries = n1.i();
        if (!isInEditMode()) {
            getEditText().setInputType(0);
            enablePicker(context);
        }
        setImportantForAccessibility(2);
    }

    public /* synthetic */ HyperionInternationalPhoneNumberPicker(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
