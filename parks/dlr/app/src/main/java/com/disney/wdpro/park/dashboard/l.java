package com.disney.wdpro.park.dashboard;

import com.disney.wdpro.support.dashboard.Action;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/dashboard/l;", "", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "", "forceAnalyticsKeys", "", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/util/Set;)V", "", "isOnProperty", "()Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface l {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void c(l lVar, Action action, Map map, Set set, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAction");
        }
        if ((i & 4) != 0) {
            set = SetsKt.emptySet();
        }
        lVar.handleAction(action, map, set);
    }

    void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics, @NotNull Set<String> forceAnalyticsKeys);

    boolean isOnProperty();
}
