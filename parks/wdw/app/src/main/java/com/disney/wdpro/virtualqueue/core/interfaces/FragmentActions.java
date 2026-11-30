package com.disney.wdpro.virtualqueue.core.interfaces;

import android.view.View;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J4\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/FragmentActions;", "", "showHyperlink", "", ImagesContract.URL, "", "pageLoadTimeTracking", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "screenName", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;", "view", "Landroid/view/View;", "isInitialLoad", "", "isSummoned", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FragmentActions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void pageLoadTimeTracking$default(FragmentActions fragmentActions, PerformanceTracking performanceTracking, PerformanceTrackingScreenName performanceTrackingScreenName, View view, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pageLoadTimeTracking");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        fragmentActions.pageLoadTimeTracking(performanceTracking, performanceTrackingScreenName, view, z, z2);
    }

    void pageLoadTimeTracking(@NotNull PerformanceTracking performanceTracking, @NotNull PerformanceTrackingScreenName screenName, @NotNull View view, boolean isInitialLoad, boolean isSummoned);

    void showHyperlink(@NotNull String url);
}
