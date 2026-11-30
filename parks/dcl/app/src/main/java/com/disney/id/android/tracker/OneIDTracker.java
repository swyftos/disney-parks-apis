package com.disney.id.android.tracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Base64;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.Config;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.Connectivity;
import com.disney.id.android.Guest;
import com.disney.id.android.GuestHandler;
import com.disney.id.android.MigrationHandler;
import com.disney.id.android.MigrationInfo;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDError;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.SCALPConfigHandler;
import com.disney.id.android.SWID;
import com.disney.id.android.Token;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneIDTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0015\b\u0000\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b!\u0010\u001dJa\u0010+\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010,J=\u0010.\u001a\u00020-2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b.\u0010/J=\u00100\u001a\u00020-2\b\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b0\u0010/JE\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020-2\u0006\u0010*\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\t2\b\u0010)\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u00103J%\u00107\u001a\u00020\u00062\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010504H\u0016¢\u0006\u0004\b7\u00108J\u001b\u00109\u001a\u0004\u0018\u00010\u000e2\b\u00101\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u0004\u0018\u00010-2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020\u0006H\u0000¢\u0006\u0004\b>\u0010\bJ#\u0010D\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u000e2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u0018H\u0000¢\u0006\u0004\bE\u0010\u001bR\"\u0010H\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010&\u001a\u00020N8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b&\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R5\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000e0\u0081\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0005\b\u0086\u0001\u00108R\u0019\u0010\u0087\u0001\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R*\u0010\u008b\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u0088\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0005\b\u008e\u0001\u0010\u001dR*\u0010\u008f\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0088\u0001\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001\"\u0005\b\u0091\u0001\u0010\u001dR*\u0010\u0092\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u0088\u0001\u001a\u0006\b\u0093\u0001\u0010\u008d\u0001\"\u0005\b\u0094\u0001\u0010\u001d¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/id/android/tracker/OneIDTracker;", "Lcom/disney/id/android/tracker/Tracker;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "checkIfFirstInstallAndTrack", "()V", "", "uiVersion", "externalRefreshToken", "buildLaunchTrackerInfoColumn", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "addInitialEventData", "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "lastChanceDataChecks", "", "disableThrottling", "finalizeEventAndSend", "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;Z)V", "removeProcessedTrackerEvent", "Lcom/disney/id/android/OptionalConfigs;", ConfigurationDownloader.CONFIG_CACHE_NAME, "generateBase64ReportingValues", "(Lcom/disney/id/android/OptionalConfigs;)Ljava/lang/String;", "launchCheck", "(Ljava/lang/String;)V", "version", "setLightboxVersion", "browser", "setBrowser", "conversationId", "addTransactionId", "Lcom/disney/id/android/tracker/EventAction;", "action", "swid", AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE, "codes", "info", "problem", "trackInstantEvent", "(Ljava/lang/String;ZLcom/disney/id/android/tracker/EventAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "startConversationEvent", "(Ljava/lang/String;Lcom/disney/id/android/tracker/EventAction;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/tracker/TrackerEventKey;", "startTransactionEvent", "trackerEventKey", "finishEvent", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "", "", "webEvent", "trackWebEvent", "(Ljava/util/Map;)V", "getEvent", "(Lcom/disney/id/android/tracker/TrackerEventKey;)Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "actionName", "getEventFromConversationIdAndEventType", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/id/android/tracker/TrackerEventKey;", "removeStaleTrackerEvents$OneID_release", "removeStaleTrackerEvents", "trackerEvent", "optionalConfig", "addReportingEventData$OneID_release", "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;Lcom/disney/id/android/OptionalConfigs;)V", "addReportingEventData", "generateReportingValueString$OneID_release", "generateReportingValueString", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/SWID;", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/tracker/EventQueue;", "eventQueue", "Lcom/disney/id/android/tracker/EventQueue;", "getEventQueue$OneID_release", "()Lcom/disney/id/android/tracker/EventQueue;", "setEventQueue$OneID_release", "(Lcom/disney/id/android/tracker/EventQueue;)V", "Lcom/disney/id/android/MigrationHandler;", "migrationHandler", "Lcom/disney/id/android/MigrationHandler;", "getMigrationHandler$OneID_release", "()Lcom/disney/id/android/MigrationHandler;", "setMigrationHandler$OneID_release", "(Lcom/disney/id/android/MigrationHandler;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/GuestHandler;", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "Lcom/disney/id/android/SCALPConfigHandler;", "scalpConfigHandler", "Lcom/disney/id/android/SCALPConfigHandler;", "getScalpConfigHandler$OneID_release", "()Lcom/disney/id/android/SCALPConfigHandler;", "setScalpConfigHandler$OneID_release", "(Lcom/disney/id/android/SCALPConfigHandler;)V", "Lcom/disney/id/android/Connectivity;", "conn", "Lcom/disney/id/android/Connectivity;", "getConn$OneID_release", "()Lcom/disney/id/android/Connectivity;", "setConn$OneID_release", "(Lcom/disney/id/android/Connectivity;)V", "Landroid/content/SharedPreferences;", "sharedPrefs", "Landroid/content/SharedPreferences;", "", "trackerEventMap", "Ljava/util/Map;", "getTrackerEventMap$OneID_release", "()Ljava/util/Map;", "setTrackerEventMap$OneID_release", "mobileInstallId", "Ljava/lang/String;", "mobileLaunchID", "reportingValueBase64", "reportingValueString", "getReportingValueString$OneID_release", "()Ljava/lang/String;", "setReportingValueString$OneID_release", "reportingSource", "getReportingSource$OneID_release", "setReportingSource$OneID_release", "reportingContext", "getReportingContext$OneID_release", "setReportingContext$OneID_release", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOneIDTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDTracker.kt\ncom/disney/id/android/tracker/OneIDTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,609:1\n1#2:610\n215#3,2:611\n215#3,2:627\n494#4,7:613\n494#4,7:620\n*S KotlinDebug\n*F\n+ 1 OneIDTracker.kt\ncom/disney/id/android/tracker/OneIDTracker\n*L\n415#1:611,2\n597#1:627,2\n465#1:613,7\n469#1:620,7\n*E\n"})
public final class OneIDTracker implements Tracker {
    private static final String TAG = OneIDTracker.class.getSimpleName();

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Connectivity conn;

    @Inject
    public EventQueue eventQueue;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public Logger logger;

    @Inject
    public MigrationHandler migrationHandler;
    private String mobileInstallId;
    private String mobileLaunchID;
    private String reportingContext;
    private String reportingSource;
    private String reportingValueBase64;
    private String reportingValueString;

    @Inject
    public SCALPConfigHandler scalpConfigHandler;
    private SharedPreferences sharedPrefs;

    @Inject
    public SWID swid;
    private Map<TrackerEventKey, OneIDTrackerEvent> trackerEventMap;

    public OneIDTracker(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.trackerEventMap = new ConcurrentHashMap();
        OneIDDagger.getComponent().inject(this);
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("OneIDTracker", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPrefs = sharedPreferences;
        MigrationInfo migrationInfoMigrate = getMigrationHandler$OneID_release().migrate();
        this.mobileLaunchID = UUID.randomUUID().toString();
        checkIfFirstInstallAndTrack();
        String info = migrationInfoMigrate.getInfo();
        if (info != null) {
            Tracker.DefaultImpls.trackInstantEvent$default(this, null, false, EventAction.LOG_MIGRATE, getSwid$OneID_release().get(), migrationInfoMigrate.getCategory(), migrationInfoMigrate.getCodes(), info, null, migrationInfoMigrate.getProblem(), 131, null);
        }
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final EventQueue getEventQueue$OneID_release() {
        EventQueue eventQueue = this.eventQueue;
        if (eventQueue != null) {
            return eventQueue;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventQueue");
        return null;
    }

    public final MigrationHandler getMigrationHandler$OneID_release() {
        MigrationHandler migrationHandler = this.migrationHandler;
        if (migrationHandler != null) {
            return migrationHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("migrationHandler");
        return null;
    }

    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final SCALPConfigHandler getScalpConfigHandler$OneID_release() {
        SCALPConfigHandler sCALPConfigHandler = this.scalpConfigHandler;
        if (sCALPConfigHandler != null) {
            return sCALPConfigHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpConfigHandler");
        return null;
    }

    public final Connectivity getConn$OneID_release() {
        Connectivity connectivity = this.conn;
        if (connectivity != null) {
            return connectivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conn");
        return null;
    }

    private final void checkIfFirstInstallAndTrack() {
        String str = null;
        String string = this.sharedPrefs.getString("install_id_key", null);
        if (string != null) {
            this.mobileInstallId = string;
            return;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        this.mobileInstallId = string2;
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        String str2 = this.mobileInstallId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobileInstallId");
        } else {
            str = str2;
        }
        editorEdit.putString("install_id_key", str);
        editorEdit.apply();
        Tracker.DefaultImpls.trackInstantEvent$default(this, null, false, EventAction.LOG_INSTALL, getSwid$OneID_release().get(), null, null, null, null, false, 499, null);
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void launchCheck(String uiVersion) {
        long j = this.sharedPrefs.getLong("init_event_last_fired_time_key", -1L);
        String externalRefreshToken = getGuestHandler$OneID_release().getExternalRefreshToken();
        if (j < 0 || 86400000 < System.currentTimeMillis() - j || externalRefreshToken != null) {
            Tracker.DefaultImpls.trackInstantEvent$default(this, null, false, EventAction.API_INIT, getSwid$OneID_release().get(), null, null, buildLaunchTrackerInfoColumn(uiVersion, externalRefreshToken), null, false, 435, null);
            this.sharedPrefs.edit().putLong("init_event_last_fired_time_key", System.currentTimeMillis()).apply();
        }
    }

    private final String buildLaunchTrackerInfoColumn(String uiVersion, String externalRefreshToken) {
        String str;
        if (uiVersion != null) {
            str = "forced(" + uiVersion + ")";
        } else {
            str = null;
        }
        return (externalRefreshToken == null || str != null) ? str : "externalsession(true)";
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void setLightboxVersion(String version) {
        if (version != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = version.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                EventQueue eventQueue$OneID_release = getEventQueue$OneID_release();
                if (StringsKt.startsWith$default((CharSequence) lowerCase, 'v', false, 2, (Object) null)) {
                    lowerCase = StringsKt.drop(lowerCase, 1);
                }
                eventQueue$OneID_release.addToBaseParameters("lightbox_version", lowerCase);
            }
        }
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void setBrowser(String browser) {
        if (browser != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.i$default(logger$OneID_release, TAG2, "WebView User Agent: " + browser, null, 4, null);
            getEventQueue$OneID_release().addToBaseParameters("browser", browser);
        }
    }

    private final void addInitialEventData(OneIDTrackerEvent event) {
        String upperCase;
        long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - event.getInitialElapsedTimeInMillis());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(WebConstants.TIME_ZONE));
        if (!event.getCurrentStateParam$OneID_release().containsKey("timestamp")) {
            String str = simpleDateFormat.format(new Date(jCurrentTimeMillis));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            event.setParameter$OneID_release("timestamp", str);
        }
        if (!event.getCurrentStateParam$OneID_release().containsKey("device_timestamp")) {
            event.setParameter$OneID_release("device_timestamp", String.valueOf(jCurrentTimeMillis));
        }
        if (!event.getCurrentStateParam$OneID_release().containsKey("connection_type")) {
            event.setParameter$OneID_release("connection_type", getConn$OneID_release().networkType());
        }
        Config config = getConfigHandler$OneID_release().get();
        if (OneID.Environment.STG == config.getEnvironment()) {
            upperCase = "STAGE";
        } else {
            String string = config.getEnvironment().toString();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            upperCase = string.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        String detectedCountry = getScalpConfigHandler$OneID_release().getDetectedCountry();
        if (detectedCountry != null) {
            event.setParameter$OneID_release("detected_country", detectedCountry);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s-%s", Arrays.copyOf(new Object[]{config.getClientId(), upperCase}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        event.setParameter$OneID_release("client_id", str2);
        String str3 = this.mobileInstallId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mobileInstallId");
            str3 = null;
        }
        event.setParameter$OneID_release("mobile_install_id", str3);
        String str4 = this.mobileLaunchID;
        if (str4 != null) {
            event.setParameter$OneID_release("mobile_launch_id", str4);
        }
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void trackInstantEvent(String conversationId, boolean addTransactionId, EventAction action, String swid, String category, String codes, String info, OptionalConfigs config, boolean problem) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(swid, "swid");
        OneIDTrackerEvent oneIDTrackerEvent = new OneIDTrackerEvent(conversationId, addTransactionId, action, swid, info, problem);
        addInitialEventData(oneIDTrackerEvent);
        addReportingEventData$OneID_release(oneIDTrackerEvent, config);
        OneIDTrackerEvent.appendCodes$OneID_release$default(oneIDTrackerEvent, codes, category, null, 4, null);
        finalizeEventAndSend$default(this, oneIDTrackerEvent, false, 2, null);
    }

    @Override // com.disney.id.android.tracker.Tracker
    public TrackerEventKey startConversationEvent(String conversationId, EventAction action, String swid, String info, OptionalConfigs config) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(swid, "swid");
        OneIDTrackerEvent oneIDTrackerEvent = new OneIDTrackerEvent(conversationId, false, action, swid, info, false, 32, null);
        addInitialEventData(oneIDTrackerEvent);
        addReportingEventData$OneID_release(oneIDTrackerEvent, config);
        TrackerEventKey key$OneID_release = oneIDTrackerEvent.getKey$OneID_release();
        this.trackerEventMap.put(key$OneID_release, oneIDTrackerEvent);
        return key$OneID_release;
    }

    @Override // com.disney.id.android.tracker.Tracker
    public TrackerEventKey startTransactionEvent(String conversationId, EventAction action, String swid, String info, OptionalConfigs config) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(swid, "swid");
        OneIDTrackerEvent oneIDTrackerEvent = new OneIDTrackerEvent(conversationId, true, action, swid, info, false, 32, null);
        addInitialEventData(oneIDTrackerEvent);
        addReportingEventData$OneID_release(oneIDTrackerEvent, config);
        TrackerEventKey key$OneID_release = oneIDTrackerEvent.getKey$OneID_release();
        this.trackerEventMap.put(key$OneID_release, oneIDTrackerEvent);
        return key$OneID_release;
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void finishEvent(TrackerEventKey trackerEventKey, boolean problem, String codes, String category, String info, boolean disableThrottling) {
        Token token$OneID_release;
        Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
        OneIDTrackerEvent oneIDTrackerEvent = this.trackerEventMap.get(trackerEventKey);
        if (oneIDTrackerEvent == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - oneIDTrackerEvent.getInitialElapsedTimeInMillis();
        oneIDTrackerEvent.appendCodes$OneID_release(codes, category, info);
        Guest guest = getGuestHandler$OneID_release().get();
        oneIDTrackerEvent.setIdToken$OneID_release((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getIdToken());
        oneIDTrackerEvent.getCurrentStateParam$OneID_release().put("problem", String.valueOf(problem));
        oneIDTrackerEvent.getCurrentStateParam$OneID_release().put("process_time", String.valueOf(jElapsedRealtime));
        if (disableThrottling || problem) {
            oneIDTrackerEvent.setThrottleLevel$OneID_release("overridden (was " + oneIDTrackerEvent.getThrottleLevel$OneID_release() + ")");
        }
        finalizeEventAndSend(oneIDTrackerEvent, disableThrottling);
    }

    @Override // com.disney.id.android.tracker.Tracker
    public void trackWebEvent(Map<String, ? extends Object> webEvent) {
        String string;
        Intrinsics.checkNotNullParameter(webEvent, "webEvent");
        if (webEvent.isEmpty()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, "Dropping empty log event from web", null, 4, null);
            return;
        }
        Object obj = webEvent.get("action_name");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        if (StringsKt.isBlank(str)) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            String TAG3 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release2, TAG3, "Dropping log event from web with no action name", null, 4, null);
            return;
        }
        String str2 = (String) webEvent.get("conversation_id");
        String str3 = str2 != null ? str2 : "";
        if (!StringsKt.isBlank(str3)) {
            OneIDTrackerEvent oneIDTrackerEvent = this.trackerEventMap.get(new TrackerEventKey(str3, str));
            if (oneIDTrackerEvent != null) {
                oneIDTrackerEvent.appendCodes$OneID_release((String) webEvent.get("error_codes"), (String) webEvent.get("error_category"), (String) webEvent.get("info"));
                Object obj2 = webEvent.get("process_time");
                double d = (obj2 == null || (string = obj2.toString()) == null) ? FolioConstants.AMOUNT_ZERO : Double.parseDouble(string);
                String str4 = oneIDTrackerEvent.getCurrentStateParam$OneID_release().get("process_time");
                oneIDTrackerEvent.getCurrentStateParam$OneID_release().put("process_time", String.valueOf((str4 != null ? Long.parseLong(str4) : 0L) + ((long) d)));
                if (webEvent.containsKey("success")) {
                    oneIDTrackerEvent.getCurrentStateParam$OneID_release().put("success", String.valueOf(Boolean.parseBoolean(String.valueOf(webEvent.get("success")))));
                }
                for (Map.Entry<String, ? extends Object> entry : webEvent.entrySet()) {
                    if (!Intrinsics.areEqual("transaction_id", entry.getKey())) {
                        Map<String, String> currentStateParam$OneID_release = oneIDTrackerEvent.getCurrentStateParam$OneID_release();
                        if (!currentStateParam$OneID_release.containsKey(entry.getKey()) || Intrinsics.areEqual(entry.getKey(), "device_timestamp")) {
                            Object value = entry.getValue();
                            if (value != null) {
                                String string2 = value.toString();
                                if (!StringsKt.isBlank(string2)) {
                                    currentStateParam$OneID_release.put(entry.getKey(), string2);
                                }
                            }
                        }
                    }
                }
            } else {
                oneIDTrackerEvent = new OneIDTrackerEvent(webEvent);
                addInitialEventData(oneIDTrackerEvent);
                String str5 = oneIDTrackerEvent.getCurrentStateParam$OneID_release().get("anon");
                if (str5 != null ? Boolean.parseBoolean(str5) : false) {
                    oneIDTrackerEvent.getCurrentStateParam$OneID_release().put("swid", getSwid$OneID_release().get());
                }
            }
            finalizeEventAndSend$default(this, oneIDTrackerEvent, false, 2, null);
            return;
        }
        Logger logger$OneID_release3 = getLogger$OneID_release();
        String TAG4 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
        Logger.DefaultImpls.wtf$default(logger$OneID_release3, TAG4, "Dropping log event from web with no event ID's", null, 4, null);
    }

    @Override // com.disney.id.android.tracker.Tracker
    public OneIDTrackerEvent getEvent(TrackerEventKey trackerEventKey) {
        if (trackerEventKey != null) {
            return this.trackerEventMap.get(trackerEventKey);
        }
        return null;
    }

    @Override // com.disney.id.android.tracker.Tracker
    public TrackerEventKey getEventFromConversationIdAndEventType(String conversationId, String actionName) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Map<TrackerEventKey, OneIDTrackerEvent> map = this.trackerEventMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TrackerEventKey, OneIDTrackerEvent> entry : map.entrySet()) {
            OneIDTrackerEvent value = entry.getValue();
            if (Intrinsics.areEqual(value.getConversationId$OneID_release(), conversationId) && StringsKt.contains$default((CharSequence) value.getKey$OneID_release().getActionName(), (CharSequence) actionName, false, 2, (Object) null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (TrackerEventKey) CollectionsKt.firstOrNull(linkedHashMap.keySet());
    }

    private final void lastChanceDataChecks(OneIDTrackerEvent event) {
        Token token$OneID_release;
        String detectedCountry;
        if (event.getDetectedCountry$OneID_release() == null && (detectedCountry = getScalpConfigHandler$OneID_release().getDetectedCountry()) != null) {
            event.setParameter$OneID_release("detected_country", detectedCountry);
        }
        if (event.getIdToken$OneID_release() == null) {
            Guest guest = getGuestHandler$OneID_release().get();
            event.setIdToken$OneID_release((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getIdToken());
        }
    }

    static /* synthetic */ void finalizeEventAndSend$default(OneIDTracker oneIDTracker, OneIDTrackerEvent oneIDTrackerEvent, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        oneIDTracker.finalizeEventAndSend(oneIDTrackerEvent, z);
    }

    private final void finalizeEventAndSend(OneIDTrackerEvent event, boolean disableThrottling) {
        lastChanceDataChecks(event);
        if (event.getProblem$OneID_release() || event.getThrottle().getShouldNotThrottle() || disableThrottling) {
            getEventQueue$OneID_release().enqueue(event);
            removeProcessedTrackerEvent(event);
            removeStaleTrackerEvents$OneID_release();
            return;
        }
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.i$default(logger$OneID_release, TAG2, "**THROTTLED** " + ((Object) event.getCurrentStateParam$OneID_release().get("action_name")), null, 4, null);
        removeProcessedTrackerEvent(event);
    }

    private final void removeProcessedTrackerEvent(OneIDTrackerEvent event) {
        this.trackerEventMap.remove(event.getKey$OneID_release());
    }

    public final void removeStaleTrackerEvents$OneID_release() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<TrackerEventKey, OneIDTrackerEvent>> it = this.trackerEventMap.entrySet().iterator();
        while (it.hasNext()) {
            OneIDTrackerEvent value = it.next().getValue();
            long initialElapsedTimeInMillis = jElapsedRealtime - value.getInitialElapsedTimeInMillis();
            if (initialElapsedTimeInMillis > 60000) {
                value.getCurrentStateParam$OneID_release().put("process_time", String.valueOf(initialElapsedTimeInMillis));
                OneIDTrackerEvent.appendCodes$OneID_release$default(value, "LOGGING_CONTEXT_FAILURE", OneIDError.TIMED_OUT, null, 4, null);
                getEventQueue$OneID_release().enqueue(value);
                it.remove();
            }
        }
    }

    public final void addReportingEventData$OneID_release(OneIDTrackerEvent trackerEvent, OptionalConfigs optionalConfig) {
        Intrinsics.checkNotNullParameter(trackerEvent, "trackerEvent");
        if (optionalConfig != null) {
            trackerEvent.setReportBase64$OneID_release(generateBase64ReportingValues(optionalConfig));
            trackerEvent.setReportingData$OneID_release(generateReportingValueString$OneID_release(optionalConfig));
            trackerEvent.setReportingSource$OneID_release(optionalConfig.getReportingSource());
            trackerEvent.setReportingContext$OneID_release(optionalConfig.getReportingContext());
            return;
        }
        trackerEvent.setReportBase64$OneID_release(this.reportingValueBase64);
        trackerEvent.setReportingData$OneID_release(this.reportingValueString);
        trackerEvent.setReportingSource$OneID_release(this.reportingSource);
        trackerEvent.setReportingContext$OneID_release(this.reportingContext);
    }

    private final String generateBase64ReportingValues(OptionalConfigs config) {
        JSONObject reportingValuesJson$OneID_release = config.getReportingValuesJson$OneID_release();
        if (reportingValuesJson$OneID_release.length() <= 0) {
            return null;
        }
        String string = JSONObjectInstrumentation.toString(reportingValuesJson$OneID_release);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return Base64.encodeToString(bytes, 2);
    }

    public final String generateReportingValueString$OneID_release(OptionalConfigs optionalConfig) {
        Intrinsics.checkNotNullParameter(optionalConfig, "optionalConfig");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : optionalConfig.getReportingValues().entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.areEqual(key, "source") && !Intrinsics.areEqual(key, "context")) {
                sb.append(entry.getKey());
                sb.append("(");
                sb.append(entry.getValue());
                sb.append("),");
            }
        }
        return StringsKt.removeSuffix(sb, AnalyticsConstants.ANALYTICS_DELIMITER).toString();
    }
}
