package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.flex.GlobalNavDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lhp/d0;", "Ljs/s;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Ldp/g;", "Lcom/disney/wdpro/facility/flex/GlobalNavDTO;", "a", "()Ldp/g;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBGlobalNavDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBGlobalNavDAO.kt\ncom/disney/wdpro/dash/dao/CBGlobalNavDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,62:1\n1#2:63\n23#3:64\n*S KotlinDebug\n*F\n+ 1 CBGlobalNavDAO.kt\ncom/disney/wdpro/dash/dao/CBGlobalNavDAO\n*L\n58#1:64\n*E\n"})
public final class d0 implements js.s {
    private final ln0.i channel;
    private final ln0.w database;

    public d0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.s
    public dp.g<GlobalNavDTO> a() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            dp.h hVar = new dp.h();
            hVar.a(false);
            return hVar;
        }
        String documentMetaId = this.database.getDocumentMetaId("global-nav", this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(documentMetaId)));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ln0.g(where, GlobalNavDTO.class, new kp.j(GlobalNavDTO.class), null, 8, null);
    }
}
