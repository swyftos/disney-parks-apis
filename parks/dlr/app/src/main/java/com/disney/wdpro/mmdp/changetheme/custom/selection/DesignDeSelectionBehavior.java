package com.disney.wdpro.mmdp.changetheme.custom.selection;

import com.disney.wdpro.mmdp.changetheme.adapter.ThemeCategoryListDelegate;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/selection/DesignDeSelectionBehavior;", "", "<init>", "()V", "onDesignDeselected", "", "selectionData", "Lcom/disney/wdpro/mmdp/changetheme/adapter/ThemeCategoryListDelegate$SelectionData;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DesignDeSelectionBehavior {
    @Inject
    public DesignDeSelectionBehavior() {
    }

    public final void onDesignDeselected(@Nullable ThemeCategoryListDelegate.SelectionData selectionData) {
        ThemeDeselectionListener deselectionListener;
        if (selectionData == null || (deselectionListener = selectionData.getDeselectionListener()) == null) {
            return;
        }
        deselectionListener.onThemeDeselected(selectionData.getSelectedTheme());
    }
}
