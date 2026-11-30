package com.disney.wdpro.support.dashboard;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ActionHandler;", "", "handleAction", "", "action", "Lcom/disney/wdpro/support/dashboard/Action;", "analytics", "", "", "forceAnalyticsKeys", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ActionHandler {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void handleAction(@NotNull ActionHandler actionHandler, @NotNull Action action, @Nullable Map<String, String> map, @NotNull Set<String> set) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(set, "forceAnalyticsKeys");
            ActionHandler.super.handleAction(action, map, set);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void handleAction$default(ActionHandler actionHandler, Action action, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        actionHandler.handleAction(action, map);
    }

    void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics);

    default void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics, @NotNull Set<String> forceAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        handleAction(action, analytics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void handleAction$default(ActionHandler actionHandler, Action action, Map map, Set set, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            set = SetsKt.emptySet();
        }
        actionHandler.handleAction(action, map, set);
    }
}
