package com.disney.wdpro.ma.support.list_ui.adapter.config;

import android.view.ViewGroup;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u0005"}, d2 = {"applyContainerConfig", "", "Landroid/view/ViewGroup;", "config", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "ma-list-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAContainerConfigKt {
    @Deprecated(message = "Replaced with applyContainerConfig under MAViewExtensions in the view-commons lib", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions", imports = {}))
    public static final void applyContainerConfig(@NotNull ViewGroup viewGroup, @Nullable MAContainerConfig mAContainerConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (mAContainerConfig != null) {
            viewGroup.setPadding(mAContainerConfig.getPadding().getLeftPx(), mAContainerConfig.getPadding().getTopPx(), mAContainerConfig.getPadding().getRightPx(), mAContainerConfig.getPadding().getBottomPx());
        }
    }
}
