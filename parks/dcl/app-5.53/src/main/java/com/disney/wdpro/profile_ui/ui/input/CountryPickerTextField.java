package com.disney.wdpro.profile_ui.ui.input;

import android.content.Context;
import android.util.AttributeSet;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.R$array;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.Country;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CountryPickerTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "Lcom/disney/wdpro/profile_ui/model/Country;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "loadCountries", "", "setSelectedCountryByCode", "code", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCountryPickerTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountryPickerTextField.kt\ncom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,52:1\n1282#2,2:53\n11065#2:55\n11400#2,3:56\n37#3,2:59\n*S KotlinDebug\n*F\n+ 1 CountryPickerTextField.kt\ncom/disney/wdpro/profile_ui/ui/input/CountryPickerTextField\n*L\n28#1:53,2\n38#1:55\n38#1:56,3\n48#1:59,2\n*E\n"})
public final class CountryPickerTextField extends PickerTextField<Country> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountryPickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        loadCountries(context);
    }

    public final void setSelectedCountryByCode(String code) {
        Unit unit;
        Object obj;
        Intrinsics.checkNotNullParameter(code, "code");
        Object[] objArr = this.entries;
        Intrinsics.checkNotNullExpressionValue(objArr, "entries");
        int length = objArr.length;
        int i = 0;
        while (true) {
            unit = null;
            if (i >= length) {
                obj = null;
                break;
            }
            obj = objArr[i];
            if (Intrinsics.areEqual(((Country) obj).getCode(), code)) {
                break;
            } else {
                i++;
            }
        }
        Country country = (Country) obj;
        if (country != null) {
            setSelectedEntry(country);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            getEditText().setText("");
        }
    }

    private final void loadCountries(Context context) {
        String[] stringArray = getResources().getStringArray(R$array.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray…codes_names_and_prefixes)");
        String string = getResources().getString(R$string.profile_default_country);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st….profile_default_country)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        Country country = null;
        for (String str : stringArray) {
            Intrinsics.checkNotNullExpressionValue(str, "it");
            List listSplit$default = StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
            Country country2 = new Country((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2));
            if (Intrinsics.areEqual(country2.getCode(), string)) {
                country = country2;
            }
            arrayList.add(country2);
        }
        loadContent(arrayList.toArray(new Country[0]), context.getString(R$string.country_dialog_title), context);
        setSelectedEntry(country);
    }
}
