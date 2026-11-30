package com.disney.dpep_database.util.managers;

import com.couchbase.lite.Collection;
import com.couchbase.lite.ConcurrencyControl;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.MutableDocument;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.DpepDatabaseUtils;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.google.common.base.s;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\nj\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003`\u000b\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0015\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\nj\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003`\u000b\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0017\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\nj\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003`\u000b\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001f2\u001e\u0010\u001e\u001a\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\nj\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u0001`\u000bH\u0000¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/dpep_database/util/managers/DashManagerUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, MethodChannelParams.CHANNEL_NAME, "docId", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/g;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "fetchDocument", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/couchbase/g;", "Lcom/disney/wdpro/commons/n$b;", "dbNameProvider", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", C4Constants.LogDomain.DEFAULT, "init", "(Lcom/disney/wdpro/commons/n$b;Lcom/disney/wdpro/dash/couchbase/m;)V", "getPublicDocument", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dash/couchbase/g;", "getPrivateDocument", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "savePrivateDocument", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;Lcom/disney/wdpro/dash/couchbase/m;)V", "map", C4Constants.LogDomain.DEFAULT, "parseDoc$dpep_database_release", "(Ljava/util/LinkedHashMap;)Ljava/util/Map;", "parseDoc", "Ljava/util/concurrent/Executor;", "executors", "Ljava/util/concurrent/Executor;", "Lcom/disney/wdpro/commons/n$b;", "Ljava/lang/ref/WeakReference;", "dbManagerRef", "Ljava/lang/ref/WeakReference;", "CbDocumentsCallback", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDashManagerUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashManagerUtils.kt\ncom/disney/dpep_database/util/managers/DashManagerUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,234:1\n13805#2,2:235\n*S KotlinDebug\n*F\n+ 1 DashManagerUtils.kt\ncom/disney/dpep_database/util/managers/DashManagerUtils\n*L\n105#1:235,2\n*E\n"})
public final class DashManagerUtils {

    @NotNull
    public static final DashManagerUtils INSTANCE = new DashManagerUtils();

    @Nullable
    private static WeakReference<m> dbManagerRef;
    private static n.b dbNameProvider;

    @NotNull
    private static final Executor executors;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/dpep_database/util/managers/DashManagerUtils$CbDocumentsCallback;", C4Constants.LogDomain.DEFAULT, "onDocumentFetched", C4Constants.LogDomain.DEFAULT, "document", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface CbDocumentsCallback {
        void onDocumentFetched(@Nullable Object document);
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        executors = executorServiceNewCachedThreadPool;
    }

    private DashManagerUtils() {
    }

    private final com.disney.wdpro.dash.couchbase.g<LinkedHashMap<?, ?>> fetchDocument(String channelName, String docId, w database) {
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils.getTaggedLog("database.dbName is: " + database.I());
        dpepDatabaseUtils.getTaggedLog("channelName is: " + channelName + ", docId is: " + docId);
        String strK = database.K(channelName, docId);
        if (strK == null) {
            dpepDatabaseUtils.getTaggedLog("Unable to resolve channel: " + channelName);
            return null;
        }
        dpepDatabaseUtils.getTaggedLog("desiredDocumentId: " + strK);
        Where where = QueryBuilder.select(SelectResult.all()).from(DataSource.collection(database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(strK)));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new com.disney.wdpro.dash.couchbase.g<>(where, LinkedHashMap.class, (b0) null, Long.valueOf(database.P()), 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void savePrivateDocument$lambda$0(MethodCall methodCall, m mVar, MethodChannel.Result result) throws CouchbaseLiteException {
        Database databaseH;
        Collection defaultCollection;
        MutableDocument mutableDocument;
        MutableDocument mutable;
        String str = (String) methodCall.argument(MethodChannelParams.CHANNEL_NAME);
        String str2 = (String) methodCall.argument(MethodChannelParams.ID);
        Object objArgument = methodCall.argument("data");
        if (str == null || str2 == null) {
            return;
        }
        n.b bVar = dbNameProvider;
        com.disney.wdpro.dash.couchbase.i iVarF = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
            bVar = null;
        }
        boolean zSave = false;
        s.u(bVar.a(), "privateDatabaseName must be set in [" + Reflection.getOrCreateKotlinClass(n.class).getQualifiedName() + "] to use DpepDatabase plugin.", new Object[0]);
        n.b bVar2 = dbNameProvider;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
            bVar2 = null;
        }
        w wVarE = mVar.e(bVar2.a());
        if (wVarE == null) {
            DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
            com.disney.wdpro.dash.couchbase.i iVar = dbNameProvider;
            if (iVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
            } else {
                iVarF = iVar;
            }
            dpepDatabaseUtils.getTaggedLog("savePrivateDocument(): Private DB with name: " + iVarF.a() + " is not present");
            return;
        }
        DpepDatabaseUtils dpepDatabaseUtils2 = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils2.getTaggedLog("database.dbName is: " + wVarE.I());
        dpepDatabaseUtils2.getTaggedLog("channelName is: \"" + str + "\", docId is: \"" + str2 + "\"");
        StringBuilder sb = new StringBuilder();
        sb.append("data is: ");
        sb.append(objArgument);
        dpepDatabaseUtils2.getTaggedLog(sb.toString());
        com.disney.wdpro.dash.couchbase.i.a aVar = null;
        for (com.disney.wdpro.dash.couchbase.i.a aVar2 : com.disney.wdpro.dash.couchbase.i.a.values()) {
            com.disney.wdpro.dash.couchbase.i iVarF2 = wVarE.F(aVar2);
            if (iVarF2 != null) {
                String simplifiedName = iVarF2.getSimplifiedName();
                Intrinsics.checkNotNullExpressionValue(simplifiedName, "getSimplifiedName(...)");
                if (StringsKt.endsWith$default(simplifiedName, str, false, 2, (Object) null)) {
                    aVar = aVar2;
                }
            }
        }
        iVarF = aVar != null ? wVarE.F(aVar) : null;
        if (iVarF == null) {
            DpepDatabaseUtils.INSTANCE.getTaggedLog("savePrivateDocument(): No matching channel for docChannel: \"" + str + "\"");
            return;
        }
        DpepDatabaseUtils dpepDatabaseUtils3 = DpepDatabaseUtils.INSTANCE;
        dpepDatabaseUtils3.getTaggedLog("************** Complete channel name " + wVarE.N(iVarF) + " **************");
        Map map = (Map) objArgument;
        if (map != null) {
            if (map.containsKey("channels")) {
                dpepDatabaseUtils3.getTaggedLog("************** channels key already exists, no changes made **************");
            } else {
                Map mutableMap = MapsKt.toMutableMap(map);
                mutableMap.put("channels", CollectionsKt.listOf(wVarE.N(iVarF)));
                objArgument = MapsKt.toMap(mutableMap);
                dpepDatabaseUtils3.getTaggedLog("************** channels added to mutableDataMap **************");
            }
        }
        String documentMetaId = wVarE.getDocumentMetaId(str2, iVarF);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        Map<String, Object> map2 = (Map) objArgument;
        if (map2 != null && (databaseH = wVarE.H()) != null && (defaultCollection = databaseH.getDefaultCollection()) != null) {
            Document document = defaultCollection.getDocument(documentMetaId);
            if (document == null || (mutable = document.toMutable()) == null || (mutableDocument = mutable.setData(map2)) == null) {
                mutableDocument = new MutableDocument(documentMetaId, map2);
            }
            zSave = defaultCollection.save(mutableDocument, ConcurrencyControl.LAST_WRITE_WINS);
        }
        result.success(Boolean.valueOf(zSave));
    }

    @Nullable
    public final com.disney.wdpro.dash.couchbase.g<LinkedHashMap<?, ?>> getPrivateDocument(@NotNull String channelName, @NotNull String docId) throws Exception {
        w wVarE;
        m mVar;
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        n.b bVar = dbNameProvider;
        n.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
            bVar = null;
        }
        s.u(bVar.a(), "privateDatabaseName must be set in [" + Reflection.getOrCreateKotlinClass(n.class).getQualifiedName() + "] to use DpepDatabase plugin.", new Object[0]);
        WeakReference<m> weakReference = dbManagerRef;
        if (weakReference == null || (mVar = weakReference.get()) == null) {
            wVarE = null;
        } else {
            n.b bVar3 = dbNameProvider;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
                bVar3 = null;
            }
            wVarE = mVar.e(bVar3.a());
        }
        if (wVarE != null) {
            return fetchDocument(channelName, docId, wVarE);
        }
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        n.b bVar4 = dbNameProvider;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
        } else {
            bVar2 = bVar4;
        }
        throw new Exception(dpepDatabaseUtils.getTaggedLog("handlePrivateDocumentFetching(): Private DB with name: " + bVar2.a() + " is not present"));
    }

    @Nullable
    public final com.disney.wdpro.dash.couchbase.g<LinkedHashMap<?, ?>> getPublicDocument(@NotNull String channelName, @NotNull String docId) throws Exception {
        w wVarE;
        m mVar;
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        n.b bVar = dbNameProvider;
        n.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
            bVar = null;
        }
        s.u(bVar.b(), "publicDatabaseName must be set in [" + Reflection.getOrCreateKotlinClass(n.class).getQualifiedName() + "] to use DpepDatabase plugin.", new Object[0]);
        WeakReference<m> weakReference = dbManagerRef;
        if (weakReference == null || (mVar = weakReference.get()) == null) {
            wVarE = null;
        } else {
            n.b bVar3 = dbNameProvider;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
                bVar3 = null;
            }
            wVarE = mVar.e(bVar3.b());
        }
        if (wVarE != null) {
            return fetchDocument(channelName, docId, wVarE);
        }
        DpepDatabaseUtils dpepDatabaseUtils = DpepDatabaseUtils.INSTANCE;
        n.b bVar4 = dbNameProvider;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbNameProvider");
        } else {
            bVar2 = bVar4;
        }
        throw new Exception(dpepDatabaseUtils.getTaggedLog("handlePublicDocumentFetching(): Public DB with name: " + bVar2.b() + " is not present"));
    }

    public final void init(@NotNull n.b dbNameProvider2, @NotNull m dbManager) {
        Intrinsics.checkNotNullParameter(dbNameProvider2, "dbNameProvider");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        dbNameProvider = dbNameProvider2;
        dbManagerRef = new WeakReference<>(dbManager);
    }

    @NotNull
    public final Map<String, Object> parseDoc$dpep_database_release(@Nullable LinkedHashMap<?, ?> map) {
        Map<String, Object> mapEmptyMap = map;
        if (map == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        DpepDatabaseUtils.INSTANCE.getTaggedLog("Retrieved Doc is: " + mapEmptyMap);
        return mapEmptyMap;
    }

    public final void savePrivateDocument(@NotNull final MethodCall call, @NotNull final MethodChannel.Result result, @NotNull final m dbManager) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        executors.execute(new Runnable() { // from class: com.disney.dpep_database.util.managers.a
            @Override // java.lang.Runnable
            public final void run() throws CouchbaseLiteException {
                DashManagerUtils.savePrivateDocument$lambda$0(call, dbManager, result);
            }
        });
    }
}
