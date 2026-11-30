package com.disney.wdpro.eservices_ui.commons.address.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.input.PickerTextField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ur.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/ui/StatePickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "Lur/f;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "loadStates", "(Landroid/content/Context;)V", "", SensitiveDataObfuscator.SharedKeys.CODE, "setSelectedStateByCode", "(Ljava/lang/String;)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatePickerTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatePickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/StatePickerTextField\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,43:1\n1400#2,2:44\n24212#2,6:46\n37#3,2:52\n*S KotlinDebug\n*F\n+ 1 StatePickerTextField.kt\ncom/disney/wdpro/eservices_ui/commons/address/ui/StatePickerTextField\n*L\n27#1:44,2\n36#1:46,6\n40#1:52,2\n*E\n"})
public final class StatePickerTextField extends PickerTextField<f> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatePickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        loadStates(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadStates(Context context) {
        String[] stringArray = getResources().getStringArray(R.array.us_state_names);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = getResources().getStringArray(R.array.us_state_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        int iMin = Math.min(stringArray.length, stringArray2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            String str = stringArray[i];
            String str2 = stringArray2[i];
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNull(str2);
            arrayList.add(new f(str, str2));
        }
        loadContent(arrayList.toArray(new f[0]), vr.b.a(context.getString(R.string.state_dialog_title)), context);
    }

    public final void setSelectedStateByCode(String code) {
        Object obj;
        Intrinsics.checkNotNullParameter(code, SensitiveDataObfuscator.SharedKeys.CODE);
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
            if (Intrinsics.areEqual(((f) obj).getCode(), code)) {
                break;
            } else {
                i++;
            }
        }
        f fVar = (f) obj;
        if (fVar != null) {
            setSelectedEntry(fVar);
        }
    }
}
