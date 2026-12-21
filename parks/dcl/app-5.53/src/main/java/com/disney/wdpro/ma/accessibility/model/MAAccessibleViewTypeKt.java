package com.disney.wdpro.ma.accessibility.model;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.ma.accessibility.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAAccessibleViewType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"updateAccessibilityConfiguration", "", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "view", "Landroid/view/View;", "ma-accessibility_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MAAccessibleViewTypeKt {
    public static final void updateAccessibilityConfiguration(MAAccessibleViewType mAAccessibleViewType, View view) {
        Intrinsics.checkNotNullParameter(mAAccessibleViewType, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Header.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            ViewCompat.setAccessibilityHeading(view, true);
        } else if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Standard.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            ViewCompat.setAccessibilityHeading(view, false);
        } else if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Button.INSTANCE)) {
            String string = view.getContext().getResources().getString(R$string.ma_button_accessibility_role);
            Intrinsics.checkNotNullExpressionValue(string, "view.context.resources.g…utton_accessibility_role)");
            mAAccessibleViewType.setRoleDescription(view, string);
            ViewCompat.setAccessibilityHeading(view, false);
        }
    }
}
