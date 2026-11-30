package com.disney.wdpro.ma.accessibility.model;

import android.view.View;
import android.widget.Button;
import androidx.core.view.a;
import androidx.core.view.r0;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"updateAccessibilityConfiguration", "", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibleViewType;", "view", "Landroid/view/View;", "ma-accessibility_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MAAccessibleViewTypeKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void updateAccessibilityConfiguration(@NotNull MAAccessibleViewType mAAccessibleViewType, @NotNull View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mAAccessibleViewType, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Header.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            r0.o0(view, true);
        } else if (Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Standard.INSTANCE)) {
            mAAccessibleViewType.setRoleDescription(view, "");
            r0.o0(view, false);
        } else {
            if (!Intrinsics.areEqual(mAAccessibleViewType, MAAccessibleViewType.Button.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            r0.n0(view, new a() { // from class: com.disney.wdpro.ma.accessibility.model.MAAccessibleViewTypeKt.updateAccessibilityConfiguration.1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            r0.o0(view, false);
        }
    }
}
