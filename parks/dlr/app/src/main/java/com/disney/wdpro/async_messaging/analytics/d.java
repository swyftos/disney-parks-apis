package com.disney.wdpro.async_messaging.analytics;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.async_messaging.salesforce.SalesForceActivity;
import com.google.common.collect.q1;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010'\n\u0000\n\u0002\u0010&\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014RZ\u0010\u0018\u001aB\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u000f0\u000f \u0016* \u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u000f0\u000f\u0018\u00010\u00170\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/async_messaging/analytics/d;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Lcom/disney/wdpro/analytics/k;Landroid/content/Context;)V", "", "c", "()V", "a", "b", "f", "e", "", PassesResourceConstants.AffiliationConstants.NAME, "d", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/k;", "Landroid/content/Context;", "", "kotlin.jvm.PlatformType", "", "ASYNC_MESSAGE_LINK_CATEGORY_CONTEXT_ENTRY", "Ljava/util/Map$Entry;", "getASYNC_MESSAGE_LINK_CATEGORY_CONTEXT_ENTRY$async_messaging_release", "()Ljava/util/Map$Entry;", "Companion", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class d {

    @NotNull
    public static final String ACTION_BACK = "Back";

    @NotNull
    public static final String ACTION_CONVERSATION_ENDED = "ConversationEnd";

    @NotNull
    public static final String ACTION_CONVERSATION_STARTED = "ConversationStart";

    @NotNull
    public static final String ACTION_EXIT_SURVEY = "ExitSurvey";

    @NotNull
    public static final String ACTION_OPTIONS = "Options";

    @NotNull
    public static final String ACTION_PUSH_MESSAGE = "PushMessage";

    @NotNull
    public static final String ACTION_RESOLVED = "MarkResolved";

    @NotNull
    public static final String ACTION_SESSION_TIME = "LeaveChat";

    @NotNull
    public static final String ACTION_SUBMIT_SURVEY = "SubmitSurvey";

    @NotNull
    public static final String ALERT_MESSAGE = "Alert.message";

    @NotNull
    public static final String ALERT_TITLE = "Alert.title";

    @NotNull
    public static final String ALERT_TITLE_MESSAGE = "AsyncMessaging";

    @NotNull
    public static final String ALERT_TYPE = "Alert.type";

    @NotNull
    public static final String ALERT_TYPE_MESSAGE = "messageid";

    @NotNull
    public static final String ASYNC_MESSAGE_LINK_CATEGORY = "AsyncMessage";

    @NotNull
    public static final String ENTER_FLOW_EVENT_NAME = "LiveChatScreen";

    @NotNull
    public static final String ENTER_FLOW_EVENT_TYPE = "ChatScreenDisplayTracking";

    @NotNull
    public static final String SESSION_ID = "backend.sessionid";

    @NotNull
    public static final String STATE_ASYNC_CHAT = "/tools/asyncmessage/chat";

    @NotNull
    public static final String STATE_ASYNC_SURVEY = "/tools/asyncmessage/survey";

    @NotNull
    public static final String SURVEY_RATING = "survey.Rating";
    private final Map.Entry<String, String> ASYNC_MESSAGE_LINK_CATEGORY_CONTEXT_ENTRY;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Inject
    public d(@NotNull k kVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.analyticsHelper = kVar;
        this.context = context;
        this.ASYNC_MESSAGE_LINK_CATEGORY_CONTEXT_ENTRY = q1.m("link.category", ASYNC_MESSAGE_LINK_CATEGORY);
    }

    public final void a() {
        this.analyticsHelper.e("Back", new Map.Entry[]{this.ASYNC_MESSAGE_LINK_CATEGORY_CONTEXT_ENTRY});
    }

    public final void b() {
        this.analyticsHelper.i(STATE_ASYNC_SURVEY, SalesForceActivity.class.getSimpleName(), new Map.Entry[0]);
    }

    public final void c() {
        this.analyticsHelper.i(STATE_ASYNC_CHAT, SalesForceActivity.class.getSimpleName(), new Map.Entry[0]);
    }

    public final void d(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        this.analyticsHelper.e(ENTER_FLOW_EVENT_TYPE, new Map.Entry[]{q1.m(ENTER_FLOW_EVENT_NAME, name)});
    }

    public final void e() {
        this.analyticsHelper.trackTimedActionEnd(ACTION_SESSION_TIME);
    }

    public final void f() {
        this.analyticsHelper.trackTimedActionStart(ACTION_SESSION_TIME, MapsKt.mapOf(TuplesKt.to("link.category", ASYNC_MESSAGE_LINK_CATEGORY)));
    }
}
