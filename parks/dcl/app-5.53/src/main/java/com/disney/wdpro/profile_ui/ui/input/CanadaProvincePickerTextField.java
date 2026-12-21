package com.disney.wdpro.profile_ui.ui.input;

import android.content.Context;
import android.util.AttributeSet;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.R$array;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.State;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CanadaProvincePickerTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "Lcom/disney/wdpro/profile_ui/model/State;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "loadProvinces", "", "setSelectedProvinceByCode", "code", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCanadaProvincePickerTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanadaProvincePickerTextField.kt\ncom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,42:1\n1282#2,2:43\n23035#2,6:45\n37#3,2:51\n*S KotlinDebug\n*F\n+ 1 CanadaProvincePickerTextField.kt\ncom/disney/wdpro/profile_ui/ui/input/CanadaProvincePickerTextField\n*L\n27#1:43,2\n36#1:45,6\n40#1:51,2\n*E\n"})
public final class CanadaProvincePickerTextField extends PickerTextField<State> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanadaProvincePickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        loadProvinces(context);
    }

    public final void setSelectedProvinceByCode(String code) {
        Object obj;
        Intrinsics.checkNotNullParameter(code, "code");
        Object[] objArr = this.entries;
        Intrinsics.checkNotNullExpressionValue(objArr, "entries");
        int length = objArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = objArr[i];
            if (Intrinsics.areEqual(((State) obj).getCode(), code)) {
                break;
            } else {
                i++;
            }
        }
        State state = (State) obj;
        if (state != null) {
            setSelectedEntry(state);
        }
    }

    private final void loadProvinces(Context context) {
        String[] stringArray = getResources().getStringArray(R$array.canada_province_names);
        Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray…ay.canada_province_names)");
        String[] stringArray2 = getResources().getStringArray(R$array.canada_province_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "resources.getStringArray…ay.canada_province_codes)");
        int iMin = Math.min(stringArray.length, stringArray2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            String str = stringArray[i];
            String str2 = stringArray2[i];
            Intrinsics.checkNotNullExpressionValue(str, "provinceName");
            Intrinsics.checkNotNullExpressionValue(str2, "provinceCode");
            arrayList.add(new State(str, str2));
        }
        loadContent(arrayList.toArray(new State[0]), context.getString(R$string.province_dialog_title), context);
    }
}
