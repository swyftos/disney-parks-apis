package com.disney.wdpro.support.dashboard;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardSource;", "", "onRefreshRequested", "", "writer", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "newConstraints", "Lcom/disney/wdpro/support/dashboard/Constraints;", "onStopRefresh", "getMinAppVersion", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CardSource {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static String getMinAppVersion(@NotNull CardSource cardSource, @NotNull Constraints constraints) {
            Intrinsics.checkNotNullParameter(constraints, "newConstraints");
            return CardSource.super.getMinAppVersion(constraints);
        }

        @Deprecated
        public static void onStopRefresh(@NotNull CardSource cardSource) {
            CardSource.super.onStopRefresh();
        }
    }

    @NotNull
    default String getMinAppVersion(@NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        return "0";
    }

    void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints);

    default void onStopRefresh() {
    }
}
