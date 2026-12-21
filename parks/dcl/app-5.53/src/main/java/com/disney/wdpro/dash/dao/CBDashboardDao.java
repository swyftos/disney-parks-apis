package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dash.ResultList;
import com.disney.wdpro.dash.couchbase.CBResultList;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.util.CollectionExtKt;
import com.disney.wdpro.facility.dto.DashboardModuleId$DashboardConfigurations;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.repository.DashboardRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CBDashboardDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dash/dao/CBDashboardDao;", "Lcom/disney/wdpro/facility/repository/DashboardRepository;", "Lcom/disney/wdpro/dash/couchbase/Database;", "database", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "channel", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/dash/couchbase/Database;Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;Lcom/disney/wdpro/commons/utils/AppVersionUtils;)V", "", "", "", "map", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "Lcom/disney/wdpro/facility/dto/DashboardModuleId$DashboardConfigurations;", "mapConfigurations", "(Ljava/util/Map;Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/disney/wdpro/facility/dto/DashboardModuleId$DashboardConfigurations;", "Lcom/couchbase/lite/Query;", "makeQueryOrder", "()Lcom/couchbase/lite/Query;", "Lcom/disney/wdpro/dash/couchbase/CBResultList;", "", "isOnPropertyByDefault", "()Lcom/disney/wdpro/dash/couchbase/CBResultList;", "Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/model/DashboardConfiguration;", "getDashboardConfiguration", "()Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/dash/couchbase/Database;", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "Lcom/disney/wdpro/commons/utils/AppVersionUtils;", "Companion", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCBDashboardDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDashboardDao.kt\ncom/disney/wdpro/dash/dao/CBDashboardDao\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n23#2:222\n1#3:223\n1#3:234\n1603#4,9:224\n1855#4:233\n1856#4:235\n1612#4:236\n1855#4,2:237\n1238#4,4:239\n*S KotlinDebug\n*F\n+ 1 CBDashboardDao.kt\ncom/disney/wdpro/dash/dao/CBDashboardDao\n*L\n165#1:222\n73#1:234\n73#1:224,9\n73#1:233\n73#1:235\n73#1:236\n95#1:237,2\n107#1:239,4\n*E\n"})
public final class CBDashboardDao implements DashboardRepository {
    private final AppVersionUtils appVersionUtils;
    private final CouchBaseChannel channel;
    private final Database database;

    public CBDashboardDao(Database database, CouchBaseChannel couchBaseChannel, AppVersionUtils appVersionUtils) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(couchBaseChannel, "channel");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        this.database = database;
        this.channel = couchBaseChannel;
        this.appVersionUtils = appVersionUtils;
    }

    @Override // com.disney.wdpro.facility.repository.DashboardRepository
    public CBResultList<Boolean> isOnPropertyByDefault() {
        return new CBResultList<>(makeQueryOrder(), null, new CBDashboardDao$$ExternalSyntheticLambda0(this), null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List isOnPropertyByDefault$lambda$2(CBDashboardDao cBDashboardDao, ObjectMapper objectMapper, Map map) {
        Intrinsics.checkNotNullParameter(cBDashboardDao, "this$0");
        Intrinsics.checkNotNullExpressionValue(map, "map");
        Intrinsics.checkNotNullExpressionValue(objectMapper, "objectMapper");
        DashboardModuleId$DashboardConfigurations dashboardModuleId$DashboardConfigurationsMapConfigurations = cBDashboardDao.mapConfigurations(map, objectMapper);
        return CollectionsKt.listOf(Boolean.valueOf(cBDashboardDao.appVersionUtils.lowerThanAppVersion(dashboardModuleId$DashboardConfigurationsMapConfigurations != null ? dashboardModuleId$DashboardConfigurationsMapConfigurations.getMinAppVersionForNoLocationIsOnProperty() : null, true)));
    }

    @Override // com.disney.wdpro.facility.repository.DashboardRepository
    public Result<DashboardConfiguration> getDashboardConfiguration() {
        com.couchbase.lite.Database database = this.database.getDatabase();
        Intrinsics.checkNotNullExpressionValue(database, "database.database");
        Collection safeCollection = CollectionExtKt.getSafeCollection(database);
        if (safeCollection == null) {
            return new ResultList();
        }
        Where where = QueryBuilder.select(SelectResult.property("dashboard-config"), SelectResult.property("config"), SelectResult.property("strings")).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("dashboard-config", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.prop…ST_CONFIG_ID, channel))))");
        return new CBResultList(where, DashboardConfiguration.class, null, null, 12, null);
    }

    private final DashboardModuleId$DashboardConfigurations mapConfigurations(Map<String, ? extends Object> map, ObjectMapper objectMapper) {
        if (map.isEmpty()) {
            return null;
        }
        return (DashboardModuleId$DashboardConfigurations) objectMapper.convertValue(map.get("configurations"), DashboardModuleId$DashboardConfigurations.class);
    }

    private final Query makeQueryOrder() {
        String documentMetaId = this.database.getDocumentMetaId("dashboard-order", this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "database.getDocumentMeta…ORDERING_DOC_ID, channel)");
        Where where = QueryBuilder.select(SelectResult.property("configurations"), SelectResult.property("modules")).from(DataSource.collection(this.database.getDatabase().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(documentMetaId)));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.prop….string(documentMetaId)))");
        return where;
    }
}
