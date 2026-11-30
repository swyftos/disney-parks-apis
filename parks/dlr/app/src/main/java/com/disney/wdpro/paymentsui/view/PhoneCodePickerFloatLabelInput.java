package com.disney.wdpro.paymentsui.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput;", "Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput;", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "dialCode", "getFormattedDialCode", "(Ljava/lang/String;)Ljava/lang/String;", "", "countries", "title", "", "loadContent", "(Ljava/util/List;Ljava/lang/String;)V", "country", "setSelectedCountry", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)V", "entry", "getEntryDisplay", "(Lcom/disney/wdpro/support/international_phone_numbers/e;)Ljava/lang/String;", "countryCode", "setSelectedCountryByCountryCode", "(Ljava/lang/String;)V", "CountryCodePickerAdapter", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneCodePickerFloatLabelInput extends PickerFloatLabelInput<com.disney.wdpro.support.international_phone_numbers.e> {

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0004\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput$CountryCodePickerAdapter;", "Landroid/widget/BaseAdapter;", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput;Landroid/content/Context;)V", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countries", "(Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput;Landroid/content/Context;Ljava/util/List;)V", "", "", "setValues", "(Ljava/util/List;)V", "", "getCount", "()I", "position", "getItem", "(I)Lcom/disney/wdpro/support/international_phone_numbers/e;", "", "getItemId", "(I)J", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "values", "Ljava/util/List;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CountryCodePickerAdapter extends BaseAdapter {

        @Nullable
        private LayoutInflater inflater;
        final /* synthetic */ PhoneCodePickerFloatLabelInput this$0;

        @NotNull
        private List<com.disney.wdpro.support.international_phone_numbers.e> values;

        public CountryCodePickerAdapter(@NotNull PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = phoneCodePickerFloatLabelInput;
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
        @NotNull
        public View getView(int position, @Nullable View convertView, @NotNull ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                LayoutInflater layoutInflater = this.inflater;
                Intrinsics.checkNotNull(layoutInflater);
                convertView = layoutInflater.inflate(h70.i.view_picker_phone_pop_up, parent, false);
            }
            Intrinsics.checkNotNull(convertView);
            TextView textView = (TextView) convertView.findViewById(h70.g.tv_spinner_country_name);
            textView.setText(this.values.get(position).c());
            androidx.core.widget.i.n(textView, com.disney.wdpro.k.DpayInspireFontStyleRoman);
            TextView textView2 = (TextView) convertView.findViewById(h70.g.tv_spinner_country_code);
            PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput = this.this$0;
            String strB = this.values.get(position).b();
            Intrinsics.checkNotNullExpressionValue(strB, "getDialCode(...)");
            textView2.setText(phoneCodePickerFloatLabelInput.getFormattedDialCode(strB));
            androidx.core.widget.i.n(textView2, com.disney.wdpro.k.DpayInspireFontStyleRoman_G);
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

        public CountryCodePickerAdapter(@NotNull PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput, @NotNull Context context, List<? extends com.disney.wdpro.support.international_phone_numbers.e> list) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(list, "countries");
            this.this$0 = phoneCodePickerFloatLabelInput;
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            this.values = arrayListI;
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.inflater = (LayoutInflater) systemService;
            this.values.clear();
            this.values.addAll(list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneCodePickerFloatLabelInput(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFormattedDialCode(String dialCode) {
        if (com.google.common.base.y.b(dialCode)) {
            return "";
        }
        String string = getContext().getString(h70.l.dsl_country_code_placeholder, dialCode);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$0(PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput, DialogInterface dialogInterface, int i) {
        phoneCodePickerFloatLabelInput.setSelection(i);
        phoneCodePickerFloatLabelInput.notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$1(final PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput, DialogInterface dialogInterface) {
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.view.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.requestAccessibilityFocus();
            }
        }, phoneCodePickerFloatLabelInput.getResources().getInteger(h70.h.accessibility_delay_to_focus));
    }

    @Override // com.disney.wdpro.paymentsui.view.PickerFloatLabelInput
    public void loadContent(@NotNull List<? extends com.disney.wdpro.support.international_phone_numbers.e> countries, @NotNull String title) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(title, "title");
        getEntries().addAll(countries);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CountryCodePickerAdapter countryCodePickerAdapter = new CountryCodePickerAdapter(this, context, getEntries());
        View viewInflate = View.inflate(getContext(), h70.i.view_picker_phone_title, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(title);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(countryCodePickerAdapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PhoneCodePickerFloatLabelInput.loadContent$lambda$0(this.a, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        setPickerDialog(alertDialogCreate);
        getPickerDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.m
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PhoneCodePickerFloatLabelInput.loadContent$lambda$1(this.a, dialogInterface);
            }
        });
    }

    public final void setSelectedCountry(@NotNull com.disney.wdpro.support.international_phone_numbers.e country) {
        Intrinsics.checkNotNullParameter(country, "country");
        int size = getEntries().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(getEntries().get(i), country)) {
                setSelection(i);
                return;
            }
        }
    }

    public final void setSelectedCountryByCountryCode(@NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        for (com.disney.wdpro.support.international_phone_numbers.e eVar : getEntries()) {
            if (StringsKt.equals(eVar.a(), countryCode, true)) {
                setSelectedCountry(eVar);
                return;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneCodePickerFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.paymentsui.view.PickerFloatLabelInput
    @NotNull
    public String getEntryDisplay(@NotNull com.disney.wdpro.support.international_phone_numbers.e entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String strB = entry.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getDialCode(...)");
        return getFormattedDialCode(strB);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneCodePickerFloatLabelInput(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }
}
