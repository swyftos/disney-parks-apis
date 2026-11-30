package hp;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lhp/a;", "Ljs/a;", "Lep/w;", "database", "Lep/i;", "channel", "Lqm/n;", "crashHelper", "<init>", "(Lep/w;Lep/i;Lqm/n;)V", "Lgs/a;", "a", "()Lgs/a;", "Lep/w;", "Lep/i;", "Lqm/n;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements js.a {
    private final ln0.i channel;
    private final qm.n crashHelper;
    private final ln0.w database;

    public a(ln0.w wVar, ln0.i iVar, qm.n nVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.database = wVar;
        this.channel = iVar;
        this.crashHelper = nVar;
    }

    @Override // js.a
    public gs.a a() {
        if (!this.database.T()) {
            Database databaseH = this.database.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            if (kp.f.b(databaseH)) {
                try {
                    Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("events")}).from(DataSource.collection(this.database.H().getDefaultCollection())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("analytics-watcher-survey", this.channel))));
                    Intrinsics.checkNotNullExpressionValue(where, "where(...)");
                    return (gs.a) CollectionsKt.getOrNull(new ln0.g(where, gs.a.class, null, null, 12, null), 0);
                } catch (Exception unused) {
                    this.crashHelper.recordHandledException(new Exception("DASH - Error trying to getAnalyticsWatcherEvents, DB is corrupted or null"));
                }
            }
        }
        return null;
    }
}
