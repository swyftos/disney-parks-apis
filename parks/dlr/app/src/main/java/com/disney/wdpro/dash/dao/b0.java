package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.ForecastedWaitTime;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/dao/b0;", "Lyn/q;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "", "facilityId", "Lcom/disney/wdpro/facility/model/ForecastedWaitTime;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/ForecastedWaitTime;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBForecastedWaitTimeDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBForecastedWaitTimeDAO.kt\ncom/disney/wdpro/dash/dao/CBForecastedWaitTimeDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,38:1\n23#2:39\n*S KotlinDebug\n*F\n+ 1 CBForecastedWaitTimeDAO.kt\ncom/disney/wdpro/dash/dao/CBForecastedWaitTimeDAO\n*L\n34#1:39\n*E\n"})
public final class b0 implements yn.q {

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    public b0(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Nullable
    public ForecastedWaitTime a(@Nullable String facilityId) {
        if (facilityId == null) {
            return null;
        }
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return null;
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.channel).and(Expression.property("id").equalTo(Expression.string(facilityId))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (ForecastedWaitTime) CollectionsKt.firstOrNull(new com.disney.wdpro.dash.couchbase.g(where, null, new com.disney.wdpro.dash.util.j(ForecastedWaitTime.class), null, 10, null));
    }
}
