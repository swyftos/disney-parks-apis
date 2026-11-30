package com.disney.wdpro.ma.support.view;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"getVisibitity", "Lcom/disney/wdpro/ma/support/view/ComponentVisibility;", "Landroid/view/View;", "getVisibility", "Landroidx/fragment/app/Fragment;", "ma-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VisibilityUtilsKt {
    @NotNull
    public static final ComponentVisibility getVisibility(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment.isVisible()) {
            return ComponentVisibility.Visible;
        }
        if (fragment.isHidden()) {
            return ComponentVisibility.Invisible;
        }
        return fragment.isDetached() ? ComponentVisibility.Gone : ComponentVisibility.Unknown;
    }

    @NotNull
    public static final ComponentVisibility getVisibitity(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int visibility = view.getVisibility();
        if (visibility == 0) {
            return ComponentVisibility.Visible;
        }
        if (visibility != 4) {
            return visibility != 8 ? ComponentVisibility.Unknown : ComponentVisibility.Gone;
        }
        return ComponentVisibility.Invisible;
    }
}
