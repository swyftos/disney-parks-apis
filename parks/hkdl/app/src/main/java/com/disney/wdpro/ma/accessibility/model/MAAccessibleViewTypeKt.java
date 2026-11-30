package com.disney.wdpro.ma.accessibility.model;

import android.view.View;
import android.widget.Button;
import androidx.core.view.a;
import androidx.core.view.q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import u4.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"updateAccessibilityConfiguration", "", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "view", "Landroid/view/View;", "ma-accessibility_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAAccessibleViewTypeKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void updateAccessibilityConfiguration(MAAccessibleViewType mAAccessibleViewType, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mAAccessibleViewType, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Header.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            q0.m0(view, true);
        } else if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Standard.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            q0.m0(view, false);
        } else {
            if (!Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Button.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            q0.l0(view, new a() { // from class: com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt.updateAccessibilityConfiguration.1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.o0(Button.class.getName());
                }
            });
            q0.m0(view, false);
        }
    }
}
