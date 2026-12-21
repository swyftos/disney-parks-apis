package com.go.disney.disneycruise.onboard.feature.analytics;

import android.net.Uri;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VirtualQueueAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bJK\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics;", "", "dclOnBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackState", "", "pageName", "", "contextDataMap", "", "trackAction", OnBoardMetricsAnalyticsConstants.ACTION, "linkCategory", "assetId", "positionNumber", "", "partySize", "entityType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DclOnBoardVirtualQueueScope
@SourceDebugExtension({"SMAP\nVirtualQueueAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueAnalytics.kt\ncom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class VirtualQueueAnalytics {
    public static final String CARD = "Card";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FORWARD_SLASH = "/";
    private static final String FRONT_OF_QUEUE = "FrontOfQueue";
    private static final String FULL_COLON = ":";
    private static final String IN_QUEUE = "InQueue";
    private static final String QUEUE_CLOSED = "QueueClosed";
    private static final String QUEUE_OPEN = "QueueOpen";
    private static final String QUEUE_PENDING = "QueuePending";
    private static final String TOOLS = "tools";
    private static final String UNDER_SCORE = "_";
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper;

    @Inject
    public VirtualQueueAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalyticsHelper");
        this.dclOnBoardAnalyticsHelper = dclOnBoardAnalyticsHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackState$default(VirtualQueueAnalytics virtualQueueAnalytics, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        virtualQueueAnalytics.trackState(str, map);
    }

    public final void trackState(String pageName, Map<String, String> contextDataMap) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.dclOnBoardAnalyticsHelper.newAnalytics().addContextData(contextDataMap).trackState(pageName);
    }

    public static /* synthetic */ void trackAction$default(VirtualQueueAnalytics virtualQueueAnalytics, String str, String str2, String str3, Integer num, Integer num2, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        virtualQueueAnalytics.trackAction(str, str2, str3, num, num2, str4);
    }

    public final void trackAction(String action, String linkCategory, String assetId, Integer positionNumber, Integer partySize, String entityType) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.dclOnBoardAnalyticsHelper.newAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AnalyticsConstants.LINK_CATEGORY_KEY, linkCategory);
        if (positionNumber != null) {
            linkedHashMap.put("waittime", String.valueOf(positionNumber.intValue()));
        }
        if (assetId != null) {
            linkedHashMap.put("assetid", assetId);
        }
        if (partySize != null) {
            linkedHashMap.put(AnalyticsConstants.TOTAL_PARTYSIZE, String.valueOf(partySize.intValue()));
        }
        if (entityType != null) {
            linkedHashMap.put("entity.type", entityType);
        }
        analyticsBuilderNewAnalytics.addContextData(linkedHashMap);
        analyticsBuilderNewAnalytics.trackAction(action);
    }

    /* JADX INFO: compiled from: VirtualQueueAnalytics.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics$Companion;", "", "<init>", "()V", "QUEUE_OPEN", "", "QUEUE_CLOSED", "QUEUE_PENDING", "IN_QUEUE", "FRONT_OF_QUEUE", "CARD", "UNDER_SCORE", "TOOLS", "FORWARD_SLASH", "FULL_COLON", "getQueueName", "queueName", "getQueueNameFromPath", "path", "getAssetId", "state", "positionNumber", "", "getTrackState", "pageName", "getDetailName", "title", "startTime", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nVirtualQueueAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueAnalytics.kt\ncom/go/disney/disneycruise/onboard/feature/analytics/VirtualQueueAnalytics$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getQueueName(String queueName) {
            Intrinsics.checkNotNullParameter(queueName, "queueName");
            String strReplace$default = StringsKt.replace$default(queueName, VirtualQueueAnalytics.UNDER_SCORE, "", false, 4, (Object) null);
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strReplace$default.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }

        public final String getQueueNameFromPath(String path) {
            String queryParameter;
            String str;
            Intrinsics.checkNotNullParameter(path, "path");
            Uri uri = Uri.parse(path);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames == null || (str = (String) CollectionsKt.firstOrNull(queryParameterNames)) == null || (queryParameter = uri.getQueryParameter(str)) == null) {
                queryParameter = "";
            }
            return getQueueName(queryParameter);
        }

        public static /* synthetic */ String getAssetId$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.getAssetId(str, i);
        }

        public final String getAssetId(String state, int positionNumber) {
            Intrinsics.checkNotNullParameter(state, "state");
            switch (state) {
                case "QUEUE_FULL":
                    return VirtualQueueAnalytics.QUEUE_CLOSED;
                case "IN_QUEUE":
                    return positionNumber > 0 ? VirtualQueueAnalytics.IN_QUEUE : VirtualQueueAnalytics.FRONT_OF_QUEUE;
                case "ACTIVE":
                    return VirtualQueueAnalytics.QUEUE_OPEN;
                case "CLOSED":
                    return VirtualQueueAnalytics.QUEUE_CLOSED;
                case "UPCOMING":
                    return VirtualQueueAnalytics.QUEUE_PENDING;
                default:
                    return null;
            }
        }

        public final String getTrackState(String queueName, String pageName) {
            Intrinsics.checkNotNullParameter(queueName, "queueName");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return "tools/" + getQueueName(queueName) + VirtualQueueAnalytics.FORWARD_SLASH + pageName;
        }

        public final String getDetailName(String title, String startTime) {
            if (title == null) {
                title = "";
            }
            if (startTime == null) {
                startTime = "";
            }
            return title + VirtualQueueAnalytics.FULL_COLON + startTime;
        }
    }
}
