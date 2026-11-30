package com.disney.wdpro.eservices_ui.commons.address.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.dto.Country;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/CountryPickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "Lcom/disney/wdpro/eservices_ui/commons/dto/Country;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setSelectedCountryByCode", "", CheckInServiceConstantsKt.PROPERTY_CODE, "", "loadCountries", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCountryPickerTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CountryPickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/CountryPickerTextField\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,53:1\n1400#2,2:54\n11561#2:56\n11896#2,3:57\n37#3,2:60\n*S KotlinDebug\n*F\n+ 1 CountryPickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/CountryPickerTextField\n*L\n28#1:54,2\n38#1:56\n38#1:57,3\n48#1:60,2\n*E\n"})
public final class CountryPickerTextField extends PickerTextField<Country> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountryPickerTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        loadCountries(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadCountries(Context context) {
        String[] stringArray = getResources().getStringArray(R.array.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String string = getResources().getString(R.string.profile_default_country);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        Country country = null;
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            List listSplit$default = StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
            Country country2 = new Country((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2));
            if (Intrinsics.areEqual(country2.getCode(), string)) {
                country = country2;
            }
            arrayList.add(country2);
        }
        loadContent(arrayList.toArray(new Country[0]), GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.country_dialog_title)), context);
        setSelectedEntry(country);
    }

    public final void setSelectedCountryByCode(@NotNull String code) {
        Object obj;
        Intrinsics.checkNotNullParameter(code, CheckInServiceConstantsKt.PROPERTY_CODE);
        Object[] objArr = ((PickerTextField) this).entries;
        Intrinsics.checkNotNullExpressionValue(objArr, "entries");
        int length = objArr.length;
        int i = 0;
        while (true) {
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
        } else {
            getEditText().setText("");
        }
    }
}
