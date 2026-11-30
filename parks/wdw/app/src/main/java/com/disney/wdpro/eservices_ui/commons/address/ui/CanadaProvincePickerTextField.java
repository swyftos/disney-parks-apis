package com.disney.wdpro.eservices_ui.commons.address.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.State;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/CanadaProvincePickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "Lcom/disney/wdpro/profile_ui/model/State;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setSelectedProvinceByCode", "", CheckInServiceConstantsKt.PROPERTY_CODE, "", "loadProvinces", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanadaProvincePickerTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CanadaProvincePickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/CanadaProvincePickerTextField\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,43:1\n1400#2,2:44\n24212#2,6:46\n37#3,2:52\n*S KotlinDebug\n*F\n+ 1 CanadaProvincePickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/CanadaProvincePickerTextField\n*L\n27#1:44,2\n36#1:46,6\n40#1:52,2\n*E\n"})
public final class CanadaProvincePickerTextField extends PickerTextField<State> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanadaProvincePickerTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        loadProvinces(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadProvinces(Context context) {
        String[] stringArray = getResources().getStringArray(R.array.canada_province_names);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = getResources().getStringArray(R.array.canada_province_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        int iMin = Math.min(stringArray.length, stringArray2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            String str = stringArray[i];
            String str2 = stringArray2[i];
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            arrayList.add(new State(str, str2));
        }
        loadContent(arrayList.toArray(new State[0]), GlueTextUtilKt.asEServicesGlueText(context.getString(R.string.province_dialog_title)), context);
    }

    public final void setSelectedProvinceByCode(@NotNull String code) {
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
}
