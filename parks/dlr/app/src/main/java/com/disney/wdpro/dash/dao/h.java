package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.dto.ClosedRestaurantDocument;
import com.disney.wdpro.facility.model.ClosedRestaurantEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dash/dao/h;", "Lyn/d;", "Lcom/disney/wdpro/dash/couchbase/w;", "cbDatabase", "Lcom/disney/wdpro/dash/couchbase/i;", "couchBaseChannel", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/commons/x;)V", "", "restaurantId", "", "Lcom/disney/wdpro/facility/model/ClosedRestaurantEntry;", "a", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/commons/x;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements yn.d {

    @NotNull
    private static final String CLOSED_RESTAURANTS = "closedrestaurants";

    @NotNull
    private static final String RESTAURANTS_PROPERTY = "restaurants";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w cbDatabase;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i couchBaseChannel;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    public h(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(wVar, "cbDatabase");
        Intrinsics.checkNotNullParameter(iVar, "couchBaseChannel");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.cbDatabase = wVar;
        this.couchBaseChannel = iVar;
        this.time = xVar;
    }

    @NotNull
    public List<ClosedRestaurantEntry> a(@NotNull String restaurantId) {
        Intrinsics.checkNotNullParameter(restaurantId, "restaurantId");
        Database databaseH = this.cbDatabase.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = com.disney.wdpro.dash.util.g.a(databaseH);
        if (collectionA == null) {
            return new com.disney.wdpro.dash.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(RESTAURANTS_PROPERTY)}).from(DataSource.collection(collectionA)).where(com.disney.wdpro.dash.util.f.a(this.cbDatabase, this.couchBaseChannel).and(Expression.property("id").equalTo(Expression.string(CLOSED_RESTAURANTS))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        List<ClosedRestaurantEntry> closedRestaurantEntriesForRestaurant = ((ClosedRestaurantDocument) new com.disney.wdpro.dash.couchbase.c(where, ClosedRestaurantDocument.class, null, null, 12, null).get(0)).getClosedRestaurantEntriesForRestaurant(this.time, restaurantId);
        Intrinsics.checkNotNullExpressionValue(closedRestaurantEntriesForRestaurant, "getClosedRestaurantEntriesForRestaurant(...)");
        return closedRestaurantEntriesForRestaurant;
    }
}
