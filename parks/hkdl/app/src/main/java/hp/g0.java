package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.LinkToAccount;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lhp/g0;", "Ljs/z;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/disney/wdpro/facility/model/LinkToAccount;", "a", "()Lcom/disney/wdpro/facility/model/LinkToAccount;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBLinkToAccountDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLinkToAccountDAO.kt\ncom/disney/wdpro/dash/dao/CBLinkToAccountDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class g0 implements js.z {
    private final ln0.i channel;
    private final ln0.w database;

    public g0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.z
    public LinkToAccount a() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new LinkToAccount();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("rows"), SelectResult.property("name"), SelectResult.property("analytics"), SelectResult.property("header")}).from(DataSource.collection(collectionA)).where(kp.f.a(this.database, this.channel).and(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("feature-link-account", this.channel)))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ln0.g gVar = new ln0.g(where, LinkToAccount.class, null, null, 12, null);
        return (LinkToAccount) (gVar.size() > 0 ? gVar.get(0) : new LinkToAccount());
    }
}
