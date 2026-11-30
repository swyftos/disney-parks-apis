package com.disney.hkdlar.utils;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARAnalyticsUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARAnalyticsUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LOG_TAG = "HKDLARAnalyticsUtils";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlar/utils/HKDLARAnalyticsUtils$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lqm/j;", "analyticsHelper", C4Constants.LogDomain.DEFAULT, "state", "className", C4Constants.LogDomain.DEFAULT, "context", C4Constants.LogDomain.DEFAULT, "trackState", "(Lqm/j;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "action", "trackAction", "(Lqm/j;Ljava/lang/String;Ljava/util/Map;)V", "LOG_TAG", "Ljava/lang/String;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void trackAction(j analyticsHelper, String action, Map<String, String> context) {
            Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(context, "context");
            Map mapO = analyticsHelper.o();
            Intrinsics.checkNotNull(mapO);
            Map mapPlus = MapsKt.plus(mapO, context);
            StringBuilder sb = new StringBuilder();
            sb.append("trackAction: ");
            sb.append(action);
            sb.append(", context: ");
            sb.append(mapPlus);
            analyticsHelper.b(action, MapsKt.plus(mapO, context));
        }

        public final void trackState(j analyticsHelper, String state, String className, Map<String, String> context) {
            Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(context, "context");
            Map mapO = analyticsHelper.o();
            Intrinsics.checkNotNull(mapO);
            Map mapPlus = MapsKt.plus(mapO, context);
            StringBuilder sb = new StringBuilder();
            sb.append("trackState: ");
            sb.append(state);
            sb.append(", context: ");
            sb.append(mapPlus);
            analyticsHelper.d(state, className, MapsKt.plus(mapO, context));
        }

        private Companion() {
        }
    }
}
