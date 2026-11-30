package com.disney.wdpro.dash.userEvent;

import android.content.Context;
import android.location.Location;
import com.couchbase.lite.Collection;
import com.couchbase.lite.CouchbaseLiteException;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 l2\u00020\u0001:\u0001>BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJQ\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!\u0018\u00010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!0 2\u0006\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+J'\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020&2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J3\u00103\u001a\u00020/2\u0006\u0010,\u001a\u00020\u00182\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!0 2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u0002052\u0006\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u0018H\u0002¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u0018H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000205H\u0016¢\u0006\u0004\b>\u0010?J-\u0010@\u001a\u0002052\u0006\u0010\u001b\u001a\u00020\u00182\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0016¢\u0006\u0004\b@\u0010AJM\u0010H\u001a\u00020G2\u0018\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!0 0#2\u0006\u0010C\u001a\u00020\u00182\b\u0010D\u001a\u0004\u0018\u00010\u00182\b\u0010E\u001a\u0004\u0018\u00010\u00182\u0006\u0010F\u001a\u00020/H\u0016¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010OR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010PR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010QR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010RR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR\u001d\u0010W\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010\u001aR\u0018\u0010X\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010]\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\u001aR\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001c\u0010c\u001a\n b*\u0004\u0018\u00010a0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u001a¨\u0006m"}, d2 = {"Lcom/disney/wdpro/dash/userEvent/UserEventManagerImpl;", "Lcom/disney/wdpro/dash/userEvent/h;", "Lcom/disney/wdpro/dash/userEvent/a;", "appIdProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "privateDbConfig", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Loo/j;", "experienceRepo", "Landroid/content/Context;", "globalContext", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dash/userEvent/l;", "userEventTimestampFormatter", "<init>", "(Lcom/disney/wdpro/dash/userEvent/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/commons/n;Loo/j;Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dash/userEvent/l;)V", "", "g", "()Ljava/lang/String;", "eventType", "Lcom/disney/wdpro/dash/userEvent/e;", "r", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/userEvent/e;", "docNameWithoutStatus", "", "", "eventData", "", "channels", "swidOverride", "Lcom/disney/wdpro/dash/userEvent/g;", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/dash/userEvent/g;", "doc", "q", "(Lcom/disney/wdpro/dash/userEvent/g;)Ljava/util/Map;", "docId", "Lcom/disney/wdpro/dash/couchbase/w;", "db", "", "t", "(Ljava/lang/String;Lcom/disney/wdpro/dash/userEvent/g;Lcom/disney/wdpro/dash/couchbase/w;)Z", "payload", "u", "(Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/dash/couchbase/w;)Z", "", "p", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;)V", "m", "()Lcom/disney/wdpro/dash/couchbase/w;", "tag", "body", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "()V", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "eventRows", "sessionSyncLogTag", "sessionStartTime", "sessionEndTime", "abnormalTermination", "Lcom/disney/wdpro/dash/userEvent/f;", "b", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/dash/userEvent/f;", "Lcom/disney/wdpro/dash/userEvent/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/dash/dash_secure/e;", "Lcom/disney/wdpro/commons/n;", "Loo/j;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dash/userEvent/l;", "userSwid$delegate", "Lkotlin/properties/ReadOnlyProperty;", "n", "userSwid", "sessionSyncSwidSnapshot", "Ljava/lang/String;", "dbName$delegate", "Lkotlin/Lazy;", "l", "dbName", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "mapType", "Ljava/lang/reflect/Type;", "Ljava/util/concurrent/atomic/AtomicLong;", "docCounter", "Ljava/util/concurrent/atomic/AtomicLong;", "cachedPrivateDb", "Lcom/disney/wdpro/dash/couchbase/w;", "k", "appId", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nUserEventManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserEventManagerImpl.kt\ncom/disney/wdpro/dash/userEvent/UserEventManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1#2:359\n*E\n"})
public final class UserEventManagerImpl implements h {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(UserEventManagerImpl.class, "userSwid", "getUserSwid()Ljava/lang/String;", 0))};

    @NotNull
    private static final String DEVICE_OS = "Android";

    @NotNull
    private static final String TTL_CONFIG_KEY = "eventDocumentTTL";

    @NotNull
    private final a appIdProvider;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Nullable
    private w cachedPrivateDb;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.m dbManager;

    /* JADX INFO: renamed from: dbName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dbName;

    @NotNull
    private final AtomicLong docCounter;

    @NotNull
    private final oo.j experienceRepo;

    @NotNull
    private final Context globalContext;

    @NotNull
    private final Gson gson;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    private final Type mapType;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final DashSecureConfig privateDbConfig;

    @Nullable
    private volatile String sessionSyncSwidSnapshot;

    @NotNull
    private final x time;

    @NotNull
    private final l userEventTimestampFormatter;

    /* JADX INFO: renamed from: userSwid$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty userSwid;

    @Inject
    public UserEventManagerImpl(@NotNull a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.dash.couchbase.m mVar, @NotNull DashSecureConfig dashSecureConfig, @NotNull com.disney.wdpro.commons.n nVar, @NotNull oo.j jVar, @NotNull Context context, @NotNull x xVar, @NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull l lVar2) {
        Intrinsics.checkNotNullParameter(aVar, "appIdProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mVar, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "privateDbConfig");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(jVar, "experienceRepo");
        Intrinsics.checkNotNullParameter(context, "globalContext");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(lVar2, "userEventTimestampFormatter");
        this.appIdProvider = aVar;
        this.authenticationManager = authenticationManager;
        this.dbManager = mVar;
        this.privateDbConfig = dashSecureConfig;
        this.parkAppConfiguration = nVar;
        this.experienceRepo = jVar;
        this.globalContext = context;
        this.time = xVar;
        this.locationMonitor = lVar;
        this.userEventTimestampFormatter = lVar2;
        Duration.Companion companion = Duration.Companion;
        this.userSwid = c.a(DurationKt.toDuration(5, DurationUnit.SECONDS), new Function0() { // from class: com.disney.wdpro.dash.userEvent.i
            public final Object invoke() {
                return UserEventManagerImpl.s(this.a);
            }
        });
        this.dbName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dash.userEvent.j
            public final Object invoke() {
                return UserEventManagerImpl.j(this.a);
            }
        });
        this.gson = new Gson();
        this.mapType = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.dash.userEvent.UserEventManagerImpl$mapType$1
        }.getType();
        this.docCounter = new AtomicLong(xVar.i().toInstant().toEpochMilli());
    }

    private final String g() {
        String strK = k();
        if (strK == null) {
            strK = "";
        }
        return StringsKt.takeLast(strK, 4) + this.docCounter.incrementAndGet();
    }

    private final UserEventDocument h(String docNameWithoutStatus, String eventType, Map<String, ? extends Object> eventData, List<String> channels, String swidOverride) {
        String strN = swidOverride == null ? n() : swidOverride;
        String strK = k();
        if (strK == null) {
            strK = "";
        }
        String str = strK;
        String lowerCase = this.parkAppConfiguration.c().toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strF = this.parkAppConfiguration.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        return new UserEventDocument(str, strN, lowerCase, DEVICE_OS, strF, channels, this.userEventTimestampFormatter.a(), r(eventType), eventType, eventData, new DashMeta("status", docNameWithoutStatus), null, null, 6144, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ UserEventDocument i(UserEventManagerImpl userEventManagerImpl, String str, String str2, Map map, List list, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        return userEventManagerImpl.h(str, str2, map, list, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(UserEventManagerImpl userEventManagerImpl) {
        return userEventManagerImpl.privateDbConfig.getDatabaseName();
    }

    private final String k() {
        return this.appIdProvider.getAppId();
    }

    private final String l() {
        return (String) this.dbName.getValue();
    }

    private final w m() {
        w wVar = this.cachedPrivateDb;
        if (wVar != null && wVar.U().booleanValue()) {
            return wVar;
        }
        w wVarE = this.dbManager.e(l());
        if (wVarE == null) {
            l();
            return null;
        }
        if (wVarE.U().booleanValue()) {
            this.cachedPrivateDb = wVarE;
            return wVarE;
        }
        l();
        return null;
    }

    private final String n() {
        return (String) this.userSwid.getValue(this, $$delegatedProperties[0]);
    }

    private final String o(String tag, String body) {
        if (tag.length() > 0) {
            return tag + body;
        }
        return "UserEventManager.DataSink | " + body;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.couchbase.lite.CouchbaseLiteException */
    private final void p(w db, String docId) {
        Map couchbaseConfig;
        String str;
        Integer intOrNull;
        ExperienceInfo.Config configuration = this.experienceRepo.getConfiguration();
        if (configuration == null || (couchbaseConfig = configuration.getCouchbaseConfig()) == null || (str = (String) couchbaseConfig.get(TTL_CONFIG_KEY)) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return;
        }
        Collection defaultCollection = db.H().getDefaultCollection();
        Intrinsics.checkNotNullExpressionValue(defaultCollection, "getDefaultCollection(...)");
        if (StringsKt.isBlank(docId) || defaultCollection.getDocument(docId) == null) {
            new IllegalStateException("doc not found before setDocumentExpiration");
            l();
        } else {
            try {
                db.j0(defaultCollection, docId, (int) (this.time.i().toInstant().getEpochSecond() + ((long) intOrNull.intValue())));
            } catch (CouchbaseLiteException unused) {
                l();
            }
        }
    }

    private final Map<String, Object> q(UserEventDocument doc) {
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(doc) : GsonInstrumentation.toJson(gson, doc);
        Gson gson2 = this.gson;
        Type type = this.mapType;
        Object objFromJson = gson2 == null ? gson2.fromJson(json, type) : GsonInstrumentation.fromJson(gson2, json, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }

    private final Location r(String eventType) {
        Location locationC;
        if (!Intrinsics.areEqual(eventType, "SESSION_SYNC") || (locationC = this.locationMonitor.c(false)) == null) {
            return null;
        }
        locationC.getLatitude();
        locationC.getLongitude();
        locationC.getProvider();
        return new Location(String.valueOf(locationC.getLatitude()), String.valueOf(locationC.getLongitude()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s(UserEventManagerImpl userEventManagerImpl) {
        return userEventManagerImpl.authenticationManager.getUserSwid();
    }

    private final boolean t(String docId, UserEventDocument doc, w db) {
        return u(docId, q(doc), db);
    }

    private final boolean u(String docId, Map<String, ? extends Object> payload, w db) {
        com.disney.wdpro.commons.utils.x.t(this.globalContext, "LAST_EVENT_SENT", docId);
        return db.q0(docId, payload);
    }

    @Override // com.disney.wdpro.dash.userEvent.h
    public void a() {
        this.sessionSyncSwidSnapshot = this.authenticationManager.getUserSwid();
        h.d(this, "APP_LOGIN", null, 2, null);
    }

    @Override // com.disney.wdpro.dash.userEvent.h
    @NotNull
    public f b(@NotNull List<? extends Map<String, ? extends Object>> eventRows, @NotNull String sessionSyncLogTag, @Nullable String sessionStartTime, @Nullable String sessionEndTime, boolean abnormalTermination) {
        Map<String, Object> mapQ;
        Intrinsics.checkNotNullParameter(eventRows, "eventRows");
        Intrinsics.checkNotNullParameter(sessionSyncLogTag, "sessionSyncLogTag");
        if (eventRows.isEmpty()) {
            return f.b.INSTANCE;
        }
        w wVarM = m();
        if (wVarM == null) {
            return f.a.INSTANCE;
        }
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = this.sessionSyncSwidSnapshot;
        }
        String str = userSwid;
        if (str == null) {
            o(sessionSyncLogTag, "SESSION_SYNC skipped | no swid (auth and private-db snapshot both null)");
            return f.a.INSTANCE;
        }
        com.disney.wdpro.dash.couchbase.i iVarF = wVarM.F(com.disney.wdpro.dash.couchbase.i.a.USERDATA);
        String strG = g();
        String documentMetaId = wVarM.getDocumentMetaId(strG + "-status", iVarF);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        String strN = wVarM.N(iVarF);
        Intrinsics.checkNotNullExpressionValue(strN, "getNameForChannel(...)");
        UserEventDocument userEventDocumentB = UserEventDocument.b(h(strG, "SESSION_SYNC", MapsKt.mapOf(TuplesKt.to("events", eventRows)), CollectionsKt.listOf(strN), str), null, null, null, null, null, null, null, null, null, null, null, sessionStartTime, sessionEndTime, 2047, null);
        if (abnormalTermination) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(q(userEventDocumentB));
            linkedHashMap.put("abnormalTermination", "true");
            mapQ = linkedHashMap;
        } else {
            mapQ = q(userEventDocumentB);
        }
        String strL = l();
        Gson gson = this.gson;
        o(sessionSyncLogTag, strL + " | SESSION_SYNC couch payload JSON docId=" + documentMetaId + " " + (gson == null ? gson.toJson(mapQ) : GsonInstrumentation.toJson(gson, mapQ)));
        String strL2 = l();
        StringBuilder sb = new StringBuilder();
        sb.append(strL2);
        sb.append(" | SESSION_SYNC writing docId=");
        sb.append(documentMetaId);
        o(sessionSyncLogTag, sb.toString());
        boolean zU = u(documentMetaId, mapQ, wVarM);
        if (zU) {
            o(sessionSyncLogTag, l() + " | SESSION_SYNC written docId=" + documentMetaId + " (" + eventRows.size() + " rows)");
        } else {
            o(sessionSyncLogTag, l() + " | SESSION_SYNC write failed docId=" + documentMetaId);
        }
        return zU ? new f.Written(documentMetaId) : f.a.INSTANCE;
    }

    @Override // com.disney.wdpro.dash.userEvent.h
    public void c(@NotNull String eventType, @Nullable Map<String, ? extends Object> eventData) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        w wVarM = m();
        if (wVarM == null || n() == null) {
            return;
        }
        com.disney.wdpro.dash.couchbase.i iVarF = wVarM.F(com.disney.wdpro.dash.couchbase.i.a.USERDATA);
        String strG = g();
        String documentMetaId = wVarM.getDocumentMetaId(strG + "-status", iVarF);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        String strN = wVarM.N(iVarF);
        Intrinsics.checkNotNullExpressionValue(strN, "getNameForChannel(...)");
        UserEventDocument userEventDocumentI = i(this, strG, eventType, eventData, CollectionsKt.listOf(strN), null, 16, null);
        if (Intrinsics.areEqual(eventType, "APP_LOGIN")) {
            Map<String, Object> mapQ = q(userEventDocumentI);
            l();
            Gson gson = this.gson;
            if (gson == null) {
                gson.toJson(mapQ);
            } else {
                GsonInstrumentation.toJson(gson, mapQ);
            }
        }
        l();
        if (!t(documentMetaId, userEventDocumentI, wVarM)) {
            l();
        } else {
            l();
            p(wVarM, documentMetaId);
        }
    }
}
