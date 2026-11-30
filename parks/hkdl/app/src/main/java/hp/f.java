package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facility.dto.BlockoutDateDocument;
import com.disney.wdpro.facility.model.BlockoutInfo;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"Lhp/f;", "Ljs/b;", "Lep/w;", "database", "Lep/i;", "channel", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lep/w;Lep/i;Lcom/disney/wdpro/commons/x;)V", "", UXProxyConstants.FlowControl.TYPE_KEY, "Lcom/disney/wdpro/facility/model/BlockoutInfo;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/facility/model/BlockoutInfo;", "Lep/w;", "Lep/i;", "Lcom/disney/wdpro/commons/x;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements js.b {
    private final ln0.i channel;
    private final ln0.w database;
    private final com.disney.wdpro.commons.x time;

    public f(ln0.w wVar, ln0.i iVar, com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.database = wVar;
        this.channel = iVar;
        this.time = xVar;
    }

    @Override // js.b
    public BlockoutInfo a(String type) {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new BlockoutInfo(CollectionsKt.emptyList(), CollectionsKt.emptyList(), type);
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("blockoutDates"), SelectResult.property("disneyAnnualPasses")}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.channel).and(Expression.property(NotificationCenterActivity.NOTIFICATION_ID).equalTo(Expression.string("blockout"))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        BlockoutInfo blockoutInfo = ((BlockoutDateDocument) new ln0.c(where, BlockoutDateDocument.class, null, null, 12, null).get(0)).getBlockoutInfo(this.time, type);
        Intrinsics.checkNotNullExpressionValue(blockoutInfo, "getBlockoutInfo(...)");
        return blockoutInfo;
    }
}
