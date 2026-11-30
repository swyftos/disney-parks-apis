package com.disney.dpep_database;

import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.event_channels.FacilityDataEventHandler;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.dpep_database.util.managers.DashManagerUtils;
import com.disney.dpep_database.util.managers.DocumentObservationManager;
import com.disney.dpep_database.util.managers.FacilityInfoDao;
import com.disney.dpep_database.util.managers.FacilityManagerUtils;
import com.disney.dpep_database.util.objects.Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.di.p;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.g;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dash_secure.j;
import com.disney.wdpro.dash.dash_secure.k;
import com.disney.wdpro.dash.e;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002NOB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J#\u0010!\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0006R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/disney/dpep_database/DpepDatabasePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lcom/disney/wdpro/dash/dash_secure/j;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "initPrivateDBStateListeners", "Lcom/disney/wdpro/dash/couchbase/w$f;", "state", "Lcom/disney/dpep_database/DpepDatabasePlugin$DatabaseStatus;", "mapDatabaseStateToStatus", "(Lcom/disney/wdpro/dash/couchbase/w$f;)Lcom/disney/dpep_database/DpepDatabasePlugin$DatabaseStatus;", "dbDatabaseStatus", "sendPrivateDbStatus", "(Lcom/disney/dpep_database/DpepDatabasePlugin$DatabaseStatus;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", C4Constants.LogDomain.DEFAULT, "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "onDatabaseAvailable", "onDatabaseRemoved", "onFailedDatabaseInitialization", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/concurrent/Executor;", "Lcom/disney/dpep_database/util/managers/DocumentObservationManager;", "documentObservationManager", "Lcom/disney/dpep_database/util/managers/DocumentObservationManager;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "Lcom/disney/wdpro/dash/dash_secure/k;", "Lcom/disney/wdpro/dash/couchbase/w;", "privateDatabase", "Lcom/disney/wdpro/dash/couchbase/w;", "privateDBStatus", "Lcom/disney/dpep_database/DpepDatabasePlugin$DatabaseStatus;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/EventChannel;", "eventChannel", "Lio/flutter/plugin/common/EventChannel;", "eventSink", "Lio/flutter/plugin/common/EventChannel$EventSink;", "facilityFetchEventChannel", "Lcom/disney/dpep_database/event_channels/FacilityDataEventHandler;", "facilityFetchHandler", "Lcom/disney/dpep_database/event_channels/FacilityDataEventHandler;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/m;", "Ljo/a;", "facilityServicesComponentProvider", "Ljo/a;", "Lcom/disney/wdpro/commons/b;", "androidRefCommonsProvider", "Lcom/disney/wdpro/commons/b;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "Companion", "DatabaseStatus", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepDatabasePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, EventChannel.StreamHandler, j {

    @NotNull
    public static final String DOCUMENT_CHANGED = "documentChanged";

    @NotNull
    public static final String HEADER_PROPERTY = "header";

    @NotNull
    public static final String PRIVATE_DOCUMENT_CHANGED = "privateDocumentChanged";

    @NotNull
    public static final String SECTIONS_PROPERTY = "sections";

    @NotNull
    public static final String SIGN_OUT_PROPERTY = "sign_out";
    private com.disney.wdpro.commons.b androidRefCommonsProvider;
    private k dashSecureManager;
    private m dbManager;
    private DocumentObservationManager documentObservationManager;
    private EventChannel eventChannel;

    @Nullable
    private EventChannel.EventSink eventSink;

    @NotNull
    private final Executor executor;
    private EventChannel facilityFetchEventChannel;

    @Nullable
    private FacilityDataEventHandler facilityFetchHandler;
    private jo.a facilityServicesComponentProvider;
    private MethodChannel methodChannel;

    @Nullable
    private DatabaseStatus privateDBStatus;

    @Nullable
    private w privateDatabase;
    private x time;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/dpep_database/DpepDatabasePlugin$DatabaseStatus;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "PRIV_DB_STATUS_READY", "PRIV_DB_STATUS_SYNCING", "PRIV_DB_STATUS_UNAVAILABLE", "PRIV_DB_STATUS_FAILED", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    enum DatabaseStatus {
        PRIV_DB_STATUS_READY,
        PRIV_DB_STATUS_SYNCING,
        PRIV_DB_STATUS_UNAVAILABLE,
        PRIV_DB_STATUS_FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<DatabaseStatus> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[w.f.values().length];
            try {
                iArr[w.f.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.f.SYNCYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.f.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w.f.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[w.f.OFFLINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        try {
            System.loadLibrary("dpep_database_ffi");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public DpepDatabasePlugin() {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        this.executor = executorServiceNewCachedThreadPool;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initPrivateDBStateListeners() throws NoWhenBranchMatchedException {
        w.f fVarO;
        if (this.privateDatabase == null) {
            com.disney.wdpro.commons.b bVar = this.androidRefCommonsProvider;
            DatabaseStatus databaseStatusMapDatabaseStateToStatus = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("androidRefCommonsProvider");
                bVar = null;
            }
            n.b bVarG = bVar.r().d().g();
            m mVar = this.dbManager;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbManager");
                mVar = null;
            }
            w wVarE = mVar.e(bVarG.a());
            this.privateDatabase = wVarE;
            if (wVarE != null && (fVarO = wVarE.O()) != null) {
                databaseStatusMapDatabaseStateToStatus = mapDatabaseStateToStatus(fVarO);
            }
            this.privateDBStatus = databaseStatusMapDatabaseStateToStatus;
            w wVar = this.privateDatabase;
            if (wVar != null) {
                wVar.w(new w.g() { // from class: com.disney.dpep_database.d
                    public final void a(w.f fVar) {
                        DpepDatabasePlugin.initPrivateDBStateListeners$lambda$1(this.a, fVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPrivateDBStateListeners$lambda$1(DpepDatabasePlugin dpepDatabasePlugin, w.f fVar) {
        DatabaseStatus databaseStatusMapDatabaseStateToStatus = fVar != null ? dpepDatabasePlugin.mapDatabaseStateToStatus(fVar) : null;
        if (databaseStatusMapDatabaseStateToStatus != null) {
            String strName = databaseStatusMapDatabaseStateToStatus.name();
            DatabaseStatus databaseStatus = dpepDatabasePlugin.privateDBStatus;
            if (Intrinsics.areEqual(strName, databaseStatus != null ? databaseStatus.name() : null)) {
                return;
            }
            dpepDatabasePlugin.sendPrivateDbStatus(databaseStatusMapDatabaseStateToStatus);
            dpepDatabasePlugin.privateDBStatus = databaseStatusMapDatabaseStateToStatus;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DatabaseStatus mapDatabaseStateToStatus(w.f state) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            return DatabaseStatus.PRIV_DB_STATUS_READY;
        }
        if (i == 2) {
            return DatabaseStatus.PRIV_DB_STATUS_SYNCING;
        }
        if (i == 3) {
            return DatabaseStatus.PRIV_DB_STATUS_UNAVAILABLE;
        }
        if (i == 4) {
            return DatabaseStatus.PRIV_DB_STATUS_FAILED;
        }
        if (i == 5) {
            return DatabaseStatus.PRIV_DB_STATUS_UNAVAILABLE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x025f, code lost:
    
        if (r3.equals("fetchAndObservePrivateDocument") == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0262, code lost:
    
        r2 = r16.argument(com.disney.dpep_database.util.objects.MethodChannelParams.CHANNEL_NAME);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type kotlin.String");
        r2 = (java.lang.String) r2;
        r0 = r16.argument(com.disney.dpep_database.util.objects.MethodChannelParams.ID);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, "null cannot be cast to non-null type kotlin.String");
        r0 = (java.lang.String) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0274, code lost:
    
        r3 = com.disney.dpep_database.util.managers.DashManagerUtils.INSTANCE;
        r0 = r3.getPrivateDocument(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x027a, code lost:
    
        if (r0 == null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x027c, code lost:
    
        r15 = (java.util.LinkedHashMap) kotlin.collections.CollectionsKt.firstOrNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0284, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0286, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0287, code lost:
    
        r17.success(r3.parseDoc$dpep_database_release(r15).get(com.disney.dpep_database.util.objects.Constants.INSTANCE.getDEFAULT()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0299, code lost:
    
        r2 = com.disney.dpep_database.util.DpepDatabaseUtils.INSTANCE;
        r3 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x029f, code lost:
    
        if (r3 != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02a2, code lost:
    
        r9 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02a3, code lost:
    
        r2.getTaggedLog(r9);
        r17.error("Exception->DpepDatabasePlugin->fetchDocument", r0.getMessage(), kotlin.ExceptionsKt.stackTraceToString(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c4, code lost:
    
        if (r3.equals("fetchPrivateDocument") == false) goto L161;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void onMethodCall$lambda$0(MethodCall methodCall, final MethodChannel.Result result, DpepDatabasePlugin dpepDatabasePlugin) {
        DocumentObservationManager documentObservationManager;
        DocumentObservationManager documentObservationManager2;
        m mVar;
        DocumentObservationManager documentObservationManager3;
        DocumentObservationManager documentObservationManager4;
        String str = methodCall.method;
        if (str != null) {
            String str2 = "fetchDocument error";
            switch (str.hashCode()) {
                case -2019308513:
                    break;
                case -1702170187:
                    if (str.equals("removeDocumentObserver")) {
                        try {
                            Object obj = methodCall.arguments;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj;
                            DocumentObservationManager documentObservationManager5 = dpepDatabasePlugin.documentObservationManager;
                            if (documentObservationManager5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("documentObservationManager");
                                documentObservationManager = null;
                            } else {
                                documentObservationManager = documentObservationManager5;
                            }
                            documentObservationManager.onCancel(str3);
                        } catch (Exception e) {
                            result.error("Exception->DpepDatabasePlugin", "Missing or invalid arguments", e.getMessage());
                            return;
                        }
                    }
                    break;
                case -1199597614:
                    if (str.equals("addDocumentObserver")) {
                        try {
                            Object obj2 = methodCall.arguments;
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            Map map = (Map) obj2;
                            Object obj3 = map.get(MethodChannelParams.CHANNEL_NAME);
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj3;
                            Object obj4 = map.get(MethodChannelParams.ID);
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj4;
                            Object obj5 = map.get(MethodChannelParams.ROUTING_ID);
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj5;
                            DocumentObservationManager documentObservationManager6 = dpepDatabasePlugin.documentObservationManager;
                            if (documentObservationManager6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("documentObservationManager");
                                documentObservationManager2 = null;
                            } else {
                                documentObservationManager2 = documentObservationManager6;
                            }
                            documentObservationManager2.onListen(str4, str5, str6);
                        } catch (Exception e2) {
                            result.error("Exception->DpepDatabasePlugin", "Missing or invalid arguments", e2.getMessage());
                            return;
                        }
                    }
                    break;
                case -423340927:
                    if (str.equals("savePrivateDocument")) {
                        DashManagerUtils dashManagerUtils = DashManagerUtils.INSTANCE;
                        m mVar2 = dpepDatabasePlugin.dbManager;
                        if (mVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dbManager");
                            mVar = null;
                        } else {
                            mVar = mVar2;
                        }
                        dashManagerUtils.savePrivateDocument(methodCall, result, mVar);
                    }
                    break;
                case -117408321:
                    if (str.equals("fetchFacilitySchedules")) {
                        try {
                            Object obj6 = methodCall.arguments;
                            Map map2 = obj6 instanceof Map ? (Map) obj6 : null;
                            Intrinsics.checkNotNull(map2);
                            Object obj7 = map2.get(MethodChannelParams.FACILITY_ID);
                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                            result.success(FacilityManagerUtils.INSTANCE.getFacilitySchedulesById((String) obj7));
                        } catch (Exception e3) {
                            DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
                            String message = e3.getMessage();
                            if (message == null) {
                                message = "fetchFacilitySchedules error";
                            }
                            dpepDatabaseUtils.getTaggedLog(message);
                            result.error("Exception->DpepDatabasePlugin->fetchFacilitySchedules", e3.getMessage(), ExceptionsKt.stackTraceToString(e3));
                            return;
                        }
                    }
                    break;
                case 56048585:
                    if (str.equals("fetchFacilitySchedulesAndOperatingStatuses")) {
                        try {
                            Object obj8 = methodCall.arguments;
                            Map map3 = obj8 instanceof Map ? (Map) obj8 : null;
                            Intrinsics.checkNotNull(map3);
                            Object obj9 = map3.get(MethodChannelParams.FACILITY_ID);
                            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                            result.success(FacilityManagerUtils.INSTANCE.getSchedulesAndOpStatusById((String) obj9));
                        } catch (Exception e4) {
                            DpepDatabaseUtils dpepDatabaseUtils2 = DpepDatabaseUtils.INSTANCE;
                            String message2 = e4.getMessage();
                            if (message2 == null) {
                                message2 = "fetchFacilitySchedulesAndOperatingStatuses error";
                            }
                            dpepDatabaseUtils2.getTaggedLog(message2);
                            result.error("Exception->DpepDatabasePlugin-> fetchFacilitySchedulesAndOperatingStatuses", e4.getMessage(), ExceptionsKt.stackTraceToString(e4));
                            return;
                        }
                    }
                    break;
                case 179725531:
                    if (str.equals("fetchFacilities")) {
                        Object obj10 = methodCall.arguments;
                        Map map4 = obj10 instanceof Map ? (Map) obj10 : null;
                        if (map4 != null) {
                            Object obj11 = map4.get(MethodChannelParams.FILTERS);
                            final Map map5 = obj11 instanceof Map ? (Map) obj11 : null;
                            if (map5 != null) {
                                dpepDatabasePlugin.executor.execute(new Runnable() { // from class: com.disney.dpep_database.b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DpepDatabasePlugin.onMethodCall$lambda$0$2(map5, result);
                                    }
                                });
                                break;
                            }
                        }
                    }
                    break;
                case 528251603:
                    if (str.equals("addPrivateDocumentObserver")) {
                        try {
                            Object obj12 = methodCall.arguments;
                            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            Map map6 = (Map) obj12;
                            Object obj13 = map6.get(MethodChannelParams.CHANNEL_NAME);
                            Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj13;
                            Object obj14 = map6.get(MethodChannelParams.ID);
                            Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = map6.get(MethodChannelParams.ROUTING_ID);
                            Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj15;
                            DocumentObservationManager documentObservationManager7 = dpepDatabasePlugin.documentObservationManager;
                            if (documentObservationManager7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("documentObservationManager");
                                documentObservationManager3 = null;
                            } else {
                                documentObservationManager3 = documentObservationManager7;
                            }
                            documentObservationManager3.onListenPrivate(str7, str8, str9);
                        } catch (Exception e5) {
                            result.error("Exception->DpepDatabasePlugin", "Missing or invalid arguments", e5.getMessage());
                            return;
                        }
                    }
                    break;
                case 819744164:
                    break;
                case 1347799952:
                    if (str.equals("removePrivateDocumentObserver")) {
                        try {
                            Object obj16 = methodCall.arguments;
                            Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj16;
                            DocumentObservationManager documentObservationManager8 = dpepDatabasePlugin.documentObservationManager;
                            if (documentObservationManager8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("documentObservationManager");
                                documentObservationManager4 = null;
                            } else {
                                documentObservationManager4 = documentObservationManager8;
                            }
                            documentObservationManager4.onCancelPrivate(str10);
                        } catch (Exception e6) {
                            result.error("Exception->DpepDatabasePlugin", "Missing or invalid arguments", e6.getMessage());
                            return;
                        }
                    }
                    break;
                case 1371106656:
                    if (str.equals("fetchFacilitiesByDate")) {
                        FacilityManagerUtils.INSTANCE.fetchFacilitiesByDate(methodCall, result);
                    }
                    break;
                case 1951850997:
                    if (str.equals("fetchDocument")) {
                        Object objArgument = methodCall.argument(MethodChannelParams.CHANNEL_NAME);
                        Intrinsics.checkNotNull(objArgument, "null cannot be cast to non-null type kotlin.String");
                        String str11 = (String) objArgument;
                        Object objArgument2 = methodCall.argument(MethodChannelParams.ID);
                        Intrinsics.checkNotNull(objArgument2, "null cannot be cast to non-null type kotlin.String");
                        String str12 = (String) objArgument2;
                        try {
                            DashManagerUtils dashManagerUtils2 = DashManagerUtils.INSTANCE;
                            g<LinkedHashMap<?, ?>> publicDocument = dashManagerUtils2.getPublicDocument(str11, str12);
                            result.success(dashManagerUtils2.parseDoc$dpep_database_release(publicDocument != null ? (LinkedHashMap) CollectionsKt.firstOrNull(publicDocument) : null).get(Constants.INSTANCE.getDEFAULT()));
                        } catch (Exception e7) {
                            DpepDatabaseUtils dpepDatabaseUtils3 = DpepDatabaseUtils.INSTANCE;
                            String message3 = e7.getMessage();
                            dpepDatabaseUtils3.getTaggedLog(message3 != null ? message3 : "fetchDocument error");
                            result.error("Exception->DpepDatabasePlugin->fetchDocument", e7.getMessage(), ExceptionsKt.stackTraceToString(e7));
                            return;
                        }
                    }
                    break;
            }
            return;
        }
        result.notImplemented();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCall$lambda$0$2(Map map, final MethodChannel.Result result) {
        FacilityManagerUtils.fetchFacilities$default(FacilityManagerUtils.INSTANCE, map, false, new FacilityManagerUtils.FacilityDataCallback() { // from class: com.disney.dpep_database.DpepDatabasePlugin$onMethodCall$1$3$1
            @Override // com.disney.dpep_database.util.managers.FacilityManagerUtils.FacilityDataCallback
            public void onFacilitiesLookup(List<Object> facilitiesData) {
                Intrinsics.checkNotNullParameter(facilitiesData, "facilitiesData");
                result.success(facilitiesData);
            }
        }, 2, null);
    }

    private final void sendPrivateDbStatus(final DatabaseStatus dbDatabaseStatus) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.dpep_database.c
            @Override // java.lang.Runnable
            public final void run() {
                DpepDatabasePlugin.sendPrivateDbStatus$lambda$0(this.a, dbDatabaseStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendPrivateDbStatus$lambda$0(DpepDatabasePlugin dpepDatabasePlugin, DatabaseStatus databaseStatus) {
        EventChannel.EventSink eventSink = dpepDatabasePlugin.eventSink;
        if (eventSink != null) {
            eventSink.success(databaseStatus.name());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        DpepDatabaseUtils.INSTANCE.getTaggedLog("Attaching Engine");
        com.disney.wdpro.commons.b applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        try {
            this.dbManager = ((e) applicationContext).x().b();
            this.androidRefCommonsProvider = applicationContext;
        } catch (Exception e) {
            DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
            String string = applicationContext.getString(R.string.dpep_database_error_log, Reflection.getOrCreateKotlinClass(e.class).getQualifiedName(), e.getMessage());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dpepDatabaseUtils.getTaggedLog(string);
        }
        MethodChannel methodChannel = null;
        try {
            k kVarA = ((e) applicationContext).x().a();
            this.dashSecureManager = kVarA;
            if (kVarA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dashSecureManager");
                kVarA = null;
            }
            kVarA.a(this);
        } catch (Exception e2) {
            DpepDatabaseUtils dpepDatabaseUtils2 = DpepDatabaseUtils.INSTANCE;
            String string2 = applicationContext.getString(R.string.dpep_database_error_log, Reflection.getOrCreateKotlinClass(e.class).getQualifiedName(), e2.getMessage());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dpepDatabaseUtils2.getTaggedLog(string2);
        }
        try {
            x time = ((p) applicationContext).getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            this.time = time;
        } catch (Exception e3) {
            DpepDatabaseUtils dpepDatabaseUtils3 = DpepDatabaseUtils.INSTANCE;
            String string3 = applicationContext.getString(R.string.dpep_database_error_log, Reflection.getOrCreateKotlinClass(p.class).getQualifiedName(), e3.getMessage());
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            dpepDatabaseUtils3.getTaggedLog(string3);
        }
        try {
            this.facilityServicesComponentProvider = (jo.a) applicationContext;
        } catch (Exception e4) {
            DpepDatabaseUtils dpepDatabaseUtils4 = DpepDatabaseUtils.INSTANCE;
            String string4 = applicationContext.getString(R.string.dpep_database_error_log, Reflection.getOrCreateKotlinClass(jo.a.class).getQualifiedName(), e4.getMessage());
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            dpepDatabaseUtils4.getTaggedLog(string4);
        }
        try {
            com.disney.wdpro.commons.b bVar = this.androidRefCommonsProvider;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("androidRefCommonsProvider");
                bVar = null;
            }
            n.b bVarG = bVar.r().d().g();
            String strB = bVarG.b();
            String strA = bVarG.a();
            DpepDatabaseUtils.INSTANCE.getTaggedLog("******** publicDbName: " + strB + ", privateDbName: " + strA + " ************");
            initPrivateDBStateListeners();
            DashManagerUtils dashManagerUtils = DashManagerUtils.INSTANCE;
            Intrinsics.checkNotNull(bVarG);
            m mVar = this.dbManager;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbManager");
                mVar = null;
            }
            dashManagerUtils.init(bVarG, mVar);
            FacilityManagerUtils facilityManagerUtils = FacilityManagerUtils.INSTANCE;
            jo.a aVar = this.facilityServicesComponentProvider;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityServicesComponentProvider");
                aVar = null;
            }
            x xVar = this.time;
            if (xVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("time");
                xVar = null;
            }
            m mVar2 = this.dbManager;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbManager");
                mVar2 = null;
            }
            facilityManagerUtils.init(aVar, xVar, mVar2, bVarG);
            FacilityInfoDao facilityInfoDao = FacilityInfoDao.INSTANCE;
            jo.a aVar2 = this.facilityServicesComponentProvider;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("facilityServicesComponentProvider");
                aVar2 = null;
            }
            x xVar2 = this.time;
            if (xVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("time");
                xVar2 = null;
            }
            facilityInfoDao.init(aVar2, xVar2);
        } catch (Exception e5) {
            DpepDatabaseUtils dpepDatabaseUtils5 = DpepDatabaseUtils.INSTANCE;
            String string5 = applicationContext.getString(R.string.dpep_database_error_log, Reflection.getOrCreateKotlinClass(com.disney.wdpro.commons.b.class).getQualifiedName(), e5.getMessage());
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            dpepDatabaseUtils5.getTaggedLog(string5);
        }
        MethodChannel methodChannel2 = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_database");
        this.methodChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this);
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_database/event");
        this.eventChannel = eventChannel;
        eventChannel.setStreamHandler(this);
        this.facilityFetchHandler = new FacilityDataEventHandler();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        FacilityDataEventHandler facilityDataEventHandler = this.facilityFetchHandler;
        EventChannel eventChannel2 = new EventChannel(binaryMessenger, facilityDataEventHandler != null ? facilityDataEventHandler.getName() : null);
        this.facilityFetchEventChannel = eventChannel2;
        eventChannel2.setStreamHandler(this.facilityFetchHandler);
        MethodChannel methodChannel3 = this.methodChannel;
        if (methodChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
        } else {
            methodChannel = methodChannel3;
        }
        this.documentObservationManager = new DocumentObservationManager(methodChannel);
        DpepDatabaseUtils.INSTANCE.getTaggedLog("Engine Attached successfully");
    }

    public void onCancel(@Nullable Object arguments) {
        this.eventSink = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onDatabaseAvailable() throws NoWhenBranchMatchedException {
        initPrivateDBStateListeners();
    }

    public void onDatabaseRemoved() {
        this.privateDatabase = null;
        this.privateDBStatus = null;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils.getTaggedLog("Detaching Engine");
        MethodChannel methodChannel = this.methodChannel;
        DocumentObservationManager documentObservationManager = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        EventChannel eventChannel = this.facilityFetchEventChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("facilityFetchEventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        this.facilityFetchHandler = null;
        DocumentObservationManager documentObservationManager2 = this.documentObservationManager;
        if (documentObservationManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("documentObservationManager");
        } else {
            documentObservationManager = documentObservationManager2;
        }
        documentObservationManager.dispose();
        dpepDatabaseUtils.getTaggedLog("Engine Detached successfully");
    }

    public void onFailedDatabaseInitialization() {
        this.privateDatabase = null;
        this.privateDBStatus = null;
    }

    public void onListen(@Nullable Object arguments, @Nullable EventChannel.EventSink events) {
        this.eventSink = events;
        DatabaseStatus databaseStatus = this.privateDBStatus;
        if (databaseStatus != null) {
            sendPrivateDbStatus(databaseStatus);
        }
    }

    public void onMethodCall(@NotNull final MethodCall call, @NotNull final MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        this.executor.execute(new Runnable() { // from class: com.disney.dpep_database.a
            @Override // java.lang.Runnable
            public final void run() {
                DpepDatabasePlugin.onMethodCall$lambda$0(call, result, this);
            }
        });
    }
}
