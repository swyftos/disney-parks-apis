package com.disney.wdpro.hawkeye.ui.common;

import android.view.View;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "", "a", "(Landroid/view/View;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final void a(@NotNull View view, @NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        if (mAAccessibilityManager.isScreenReaderOn()) {
            view.requestFocus();
            view.sendAccessibilityEvent(8);
            view.sendAccessibilityEvent(32768);
        }
    }
}
