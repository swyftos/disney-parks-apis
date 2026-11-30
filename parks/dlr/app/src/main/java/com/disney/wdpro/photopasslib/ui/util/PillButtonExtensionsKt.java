package com.disney.wdpro.photopasslib.ui.util;

import android.content.res.Resources;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.dashboard.PillButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l4.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"enableButton", "", "Lcom/disney/wdpro/support/dashboard/PillButton;", "disableButton", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PillButtonExtensionsKt {
    public static final void disableButton(@NotNull PillButton pillButton) {
        Intrinsics.checkNotNullParameter(pillButton, "<this>");
        pillButton.setEnabled(false);
        pillButton.setDefaultColor(-1);
        pillButton.setBorderColor(h.d(pillButton.getResources(), R.color.primary_disabled_bkg, (Resources.Theme) null));
        pillButton.setBorderFillStyle();
        pillButton.requestLayout();
    }

    public static final void enableButton(@NotNull PillButton pillButton) {
        Intrinsics.checkNotNullParameter(pillButton, "<this>");
        pillButton.setEnabled(true);
        pillButton.setDefaultColor(-1);
        pillButton.setBorderColor(h.d(pillButton.getResources(), R.color.primary_button_default_bkg, (Resources.Theme) null));
        pillButton.setFillColor(h.d(pillButton.getResources(), R.color.primary_focused_bkg, (Resources.Theme) null));
        pillButton.setBorderFillStyle();
        pillButton.requestLayout();
    }
}
