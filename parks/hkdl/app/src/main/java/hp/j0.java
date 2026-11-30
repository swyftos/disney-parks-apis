package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.DoubleCardModule;
import com.disney.wdpro.facility.model.SingleVideoModule;
import com.disney.wdpro.facility.model.VideoModule;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lhp/j0;", "Ljs/b0;", "Lep/w;", "database", "Lep/i;", "mobileNetworkChannel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/disney/wdpro/facility/model/VideoModule;", "c", "()Lcom/disney/wdpro/facility/model/VideoModule;", "Lcom/disney/wdpro/facility/model/SingleVideoModule;", "b", "()Lcom/disney/wdpro/facility/model/SingleVideoModule;", "", "Lcom/disney/wdpro/facility/model/DoubleCardModule;", "a", "()Ljava/util/List;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMobileNetworkDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMobileNetworkDAO.kt\ncom/disney/wdpro/dash/dao/CBMobileNetworkDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CBUtils.kt\ncom/disney/wdpro/dash/util/CBUtilsKt\n*L\n1#1,148:1\n1#2:149\n33#3:150\n*S KotlinDebug\n*F\n+ 1 CBMobileNetworkDAO.kt\ncom/disney/wdpro/dash/dao/CBMobileNetworkDAO\n*L\n60#1:150\n*E\n"})
public final class j0 implements js.b0 {
    private final ln0.w database;
    private final ln0.i mobileNetworkChannel;

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"hp/j0$b", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "Lcom/disney/wdpro/facility/model/DoubleCardModule;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends TypeReference<List<? extends DoubleCardModule>> {
        b() {
        }
    }

    public j0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "mobileNetworkChannel");
        this.database = wVar;
        this.mobileNetworkChannel = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(ObjectMapper objectMapper, Map map) {
        return map.isEmpty() ? CollectionsKt.emptyList() : (List) objectMapper.convertValue(map.get("modules"), new b());
    }

    @Override // js.b0
    public List<DoubleCardModule> a() {
        if (!this.database.T()) {
            Database databaseH = this.database.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            if (kp.f.b(databaseH)) {
                Database databaseH2 = this.database.H();
                Intrinsics.checkNotNullExpressionValue(databaseH2, "getDatabase(...)");
                Collection collectionA = kp.g.a(databaseH2);
                if (collectionA == null) {
                    return new ArrayList();
                }
                String documentMetaId = this.database.getDocumentMetaId("dashboard-double-card-module", this.mobileNetworkChannel);
                Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
                Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property("modules")}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(documentMetaId)));
                Intrinsics.checkNotNullExpressionValue(where, "where(...)");
                return new ln0.g(where, null, new i0(), null, 10, null);
            }
        }
        return new ArrayList();
    }

    @Override // js.b0
    public SingleVideoModule b() {
        ln0.w wVar = this.database;
        String documentMetaId = wVar.getDocumentMetaId("dashboard-media-content", this.mobileNetworkChannel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        dp.g document = wVar.getDocument(documentMetaId, SingleVideoModule.class, new c1());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (SingleVideoModule) CollectionsKt.firstOrNull(document);
    }

    @Override // js.b0
    public VideoModule c() {
        Object obj;
        ln0.w wVar = this.database;
        dp.g document = wVar.getDocument(wVar.getDocumentMetaId("dashboard-cards-module", this.mobileNetworkChannel), VideoModule.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl((VideoModule) CollectionsKt.firstOrNull(document));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.exceptionOrNull-impl(obj);
        return (VideoModule) (Result.isFailure-impl(obj) ? null : obj);
    }
}
