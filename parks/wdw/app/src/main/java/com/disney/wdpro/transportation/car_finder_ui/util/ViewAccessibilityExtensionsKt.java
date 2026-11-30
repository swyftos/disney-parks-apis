package com.disney.wdpro.transportation.car_finder_ui.util;

import android.view.View;
import androidx.core.view.r0;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"BUTTON_ROLE", "", "setAsAccessibilityHeading", "", "Landroid/view/View;", "isHeading", "", "car-locator-ui_release"}, k = 2, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class ViewAccessibilityExtensionsKt {

    @NotNull
    private static final String BUTTON_ROLE = "button";

    public static final void setAsAccessibilityHeading(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        r0.o0(view, z);
    }

    public static /* synthetic */ void setAsAccessibilityHeading$default(View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        setAsAccessibilityHeading(view, z);
    }
}
