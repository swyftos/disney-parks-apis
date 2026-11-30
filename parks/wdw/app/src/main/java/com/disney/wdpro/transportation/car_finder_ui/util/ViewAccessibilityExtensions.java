package com.disney.wdpro.transportation.car_finder_ui.util;

import android.view.View;
import androidx.core.view.r0;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y4.j;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/util/ViewAccessibilityExtensions;", "", "setRoleDescription", "", "Landroid/view/View;", "roleDescription", "", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface ViewAccessibilityExtensions {

    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setRoleDescription(@NotNull ViewAccessibilityExtensions viewAccessibilityExtensions, @NotNull View view, @NotNull String str) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            Intrinsics.checkNotNullParameter(str, "roleDescription");
            ViewAccessibilityExtensions.super.setRoleDescription(view, str);
        }
    }

    default void setRoleDescription(@NotNull View view, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        r0.n0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.ViewAccessibilityExtensions.setRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View v, j info) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(v, info);
                info.q0("button");
                info.S0(str);
            }
        });
    }
}
