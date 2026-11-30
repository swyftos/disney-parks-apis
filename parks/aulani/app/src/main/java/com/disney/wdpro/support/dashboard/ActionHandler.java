package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.util.AnalyticsConstants;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ActionHandler;", "", "handleAction", "", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/dashboard/Action;", "analytics", "", "", "forceAnalyticsKeys", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ActionHandler {
    void handleAction(Action action, Map<String, String> analytics);

    void handleAction(Action action, Map<String, String> analytics, Set<String> forceAnalyticsKeys);

    /* JADX INFO: compiled from: CardAdapter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void handleAction$default(ActionHandler actionHandler, Action action, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
            }
            if ((i & 2) != 0) {
                map = null;
            }
            actionHandler.handleAction(action, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void handleAction$default(ActionHandler actionHandler, Action action, Map map, Set set, int i, Object obj) {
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

        public static void handleAction(ActionHandler actionHandler, Action action, Map<String, String> map, Set<String> set) {
            Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
            Intrinsics.checkNotNullParameter(set, "forceAnalyticsKeys");
            actionHandler.handleAction(action, map);
        }
    }
}
