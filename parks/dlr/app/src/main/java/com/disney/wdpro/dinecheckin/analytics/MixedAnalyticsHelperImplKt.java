package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"buildNotificationS2List", "", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MixedAnalyticsHelperImplKt {
    @Nullable
    public static final String buildNotificationS2List(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "<this>");
        StringBuilder sb = new StringBuilder();
        if (checkInSession.getIsTextMessageSelected()) {
            sb.append(MixedAnalyticsHelperImpl.TEXT_MESSAGE_RECEIVE);
        }
        if (checkInSession.getIsNotificationEnabledFlow()) {
            StringExtKt.appendCommaSeparated(sb, MixedAnalyticsHelperImpl.PUSH_NOTIFICATION_RECEIVE, false);
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }
}
