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
import androidx.core.widget.TextViewCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhoneCodePickerFloatLabelInput.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\u00102\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput;", "Lcom/disney/wdpro/paymentsui/view/PickerFloatLabelInput;", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dialCode", "getFormattedDialCode", "(Ljava/lang/String;)Ljava/lang/String;", "", "countries", "title", "", "loadContent", "(Ljava/util/List;Ljava/lang/String;)V", "country", "setSelectedCountry", "(Lcom/disney/wdpro/support/international_phone_numbers/UICountry;)V", "entry", "getEntryDisplay", "(Lcom/disney/wdpro/support/international_phone_numbers/UICountry;)Ljava/lang/String;", "countryCode", "setSelectedCountryByCountryCode", "(Ljava/lang/String;)V", "CountryCodePickerAdapter", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PhoneCodePickerFloatLabelInput extends PickerFloatLabelInput<UICountry> {
    public Map<Integer, View> _$_findViewCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneCodePickerFloatLabelInput(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this._$_findViewCache = new LinkedHashMap();
    }

    public void loadContent(List<? extends UICountry> countries, String title) {
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(title, "title");
        getEntries().addAll(countries);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        CountryCodePickerAdapter countryCodePickerAdapter = new CountryCodePickerAdapter(this, context, getEntries());
        View viewInflate = View.inflate(getContext(), R.layout.view_picker_phone_title, null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        textView.setText(title);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setCustomTitle(textView);
        builder.setAdapter(countryCodePickerAdapter, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.PhoneCodePickerFloatLabelInput$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws UninitializedPropertyAccessException {
                PhoneCodePickerFloatLabelInput.loadContent$lambda$0(this.f$0, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "builder.create()");
        setPickerDialog(alertDialogCreate);
        getPickerDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.paymentsui.view.PhoneCodePickerFloatLabelInput$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PhoneCodePickerFloatLabelInput.loadContent$lambda$2(this.f$0, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void loadContent$lambda$0(PhoneCodePickerFloatLabelInput this$0, DialogInterface dialogInterface, int i) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setSelection(i);
        this$0.notifySelectionChanged();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$2(final PhoneCodePickerFloatLabelInput this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.paymentsui.view.PhoneCodePickerFloatLabelInput$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PhoneCodePickerFloatLabelInput.loadContent$lambda$2$lambda$1(this.f$0);
            }
        }, this$0.getResources().getInteger(R.integer.accessibility_delay_to_focus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadContent$lambda$2$lambda$1(PhoneCodePickerFloatLabelInput this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestAccessibilityFocus();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void setSelectedCountry(UICountry country) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(country, "country");
        int size = getEntries().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(getEntries().get(i), country)) {
                setSelection(i);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.paymentsui.view.PickerFloatLabelInput
    public String getEntryDisplay(UICountry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String dialCode = entry.getDialCode();
        Intrinsics.checkNotNullExpressionValue(dialCode, "entry.dialCode");
        return getFormattedDialCode(dialCode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final void setSelectedCountryByCountryCode(String countryCode) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        for (UICountry uICountry : getEntries()) {
            if (StringsKt.equals(uICountry.getCode(), countryCode, true)) {
                setSelectedCountry(uICountry);
                return;
            }
        }
    }

    /* JADX INFO: compiled from: PhoneCodePickerFloatLabelInput.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput$CountryCodePickerAdapter;", "Landroid/widget/BaseAdapter;", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "countries", "<init>", "(Lcom/disney/wdpro/paymentsui/view/PhoneCodePickerFloatLabelInput;Landroid/content/Context;Ljava/util/List;)V", "", "getCount", "()I", "position", "getItem", "(I)Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "", "getItemId", "(I)J", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "", "values", "Ljava/util/List;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class CountryCodePickerAdapter extends BaseAdapter {
        private LayoutInflater inflater;
        final /* synthetic */ PhoneCodePickerFloatLabelInput this$0;
        private List<UICountry> values;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public CountryCodePickerAdapter(PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput, Context context, List<? extends UICountry> countries) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(countries, "countries");
            this.this$0 = phoneCodePickerFloatLabelInput;
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList()");
            this.values = arrayListNewArrayList;
            Object systemService = context.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            this.inflater = (LayoutInflater) systemService;
            this.values.clear();
            this.values.addAll(countries);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.values.size();
        }

        @Override // android.widget.Adapter
        public UICountry getItem(int position) {
            return this.values.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (convertView == null) {
                LayoutInflater layoutInflater = this.inflater;
                Intrinsics.checkNotNull(layoutInflater);
                convertView = layoutInflater.inflate(R.layout.view_picker_phone_pop_up, parent, false);
            }
            Intrinsics.checkNotNull(convertView);
            TextView textView = (TextView) convertView.findViewById(R.id.tv_spinner_country_name);
            textView.setText(this.values.get(position).getName());
            TextViewCompat.setTextAppearance(textView, com.disney.wdpro.R.style.DpayInspireFontStyleRoman);
            TextView textView2 = (TextView) convertView.findViewById(R.id.tv_spinner_country_code);
            PhoneCodePickerFloatLabelInput phoneCodePickerFloatLabelInput = this.this$0;
            String dialCode = this.values.get(position).getDialCode();
            Intrinsics.checkNotNullExpressionValue(dialCode, "values[position].dialCode");
            textView2.setText(phoneCodePickerFloatLabelInput.getFormattedDialCode(dialCode));
            TextViewCompat.setTextAppearance(textView2, com.disney.wdpro.R.style.DpayInspireFontStyleRoman_G);
            return convertView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFormattedDialCode(String dialCode) {
        if (Strings.isNullOrEmpty(dialCode)) {
            return "";
        }
        String string = getContext().getString(R.string.dsl_country_code_placeholder, dialCode);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…de_placeholder, dialCode)");
        return string;
    }
}
