package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.dto.BlockoutDateDocument;
import com.disney.wdpro.facility.model.BlockoutInfo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dash/dao/f;", "Lyn/b;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/commons/x;)V", "", DineCrashHelper.DINE_RESERVATION_TYPE, "Lcom/disney/wdpro/facility/model/BlockoutInfo;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/BlockoutInfo;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/commons/x;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements yn.b {

    @NotNull
    public static final String BLOCKOUT_PROPERTY = "blockoutDates";

    @NotNull
    public static final String BLOCKOUT_PROPERTY_VAL = "blockout";

    @NotNull
    public static final String DISNEY_ANNUAL_PASSES_PROPERTY = "disneyAnnualPasses";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    public f(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.database = wVar;
        this.channel = iVar;
        this.time = xVar;
    }

    @NotNull
    public BlockoutInfo a(@Nullable String type) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new BlockoutInfo(CollectionsKt.emptyList(), CollectionsKt.emptyList(), type);
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(BLOCKOUT_PROPERTY), SelectResult.property(DISNEY_ANNUAL_PASSES_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.database, this.channel).and(Expression.property("id").equalTo(Expression.string(BLOCKOUT_PROPERTY_VAL))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        BlockoutInfo blockoutInfo = ((BlockoutDateDocument) new com.disney.wdpro.dash.couchbase.c(where, BlockoutDateDocument.class, null, null, 12, null).get(0)).getBlockoutInfo(this.time, type);
        Intrinsics.checkNotNullExpressionValue(blockoutInfo, "getBlockoutInfo(...)");
        return blockoutInfo;
    }
}
