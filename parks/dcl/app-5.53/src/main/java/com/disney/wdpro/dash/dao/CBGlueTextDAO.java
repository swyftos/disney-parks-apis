package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dash.Result;
import com.disney.wdpro.dash.couchbase.CBResultList;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.util.CollectionExtKt;
import com.disney.wdpro.dash.util.SelectAllDeserializer;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.facility.repository.GlueTextRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CBGlueTextDAO.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dash/dao/CBGlueTextDAO;", "Lcom/disney/wdpro/facility/repository/GlueTextRepository;", "database", "Lcom/disney/wdpro/dash/couchbase/Database;", "channel", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "(Lcom/disney/wdpro/dash/couchbase/Database;Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;)V", "getGlueTextData", "Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/localization/GlueTextModel;", "Companion", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCBGlueTextDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBGlueTextDAO.kt\ncom/disney/wdpro/dash/dao/CBGlueTextDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,43:1\n23#2:44\n*S KotlinDebug\n*F\n+ 1 CBGlueTextDAO.kt\ncom/disney/wdpro/dash/dao/CBGlueTextDAO\n*L\n40#1:44\n*E\n"})
public final class CBGlueTextDAO implements GlueTextRepository {
    private final CouchBaseChannel channel;
    private final Database database;

    public CBGlueTextDAO(Database database, CouchBaseChannel couchBaseChannel) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(couchBaseChannel, "channel");
        this.database = database;
        this.channel = couchBaseChannel;
    }

    @Override // com.disney.wdpro.facility.repository.GlueTextRepository
    public Result<GlueTextModel> getGlueTextData() {
        com.couchbase.lite.Database database = this.database.getDatabase();
        Intrinsics.checkNotNullExpressionValue(database, "database.database");
        Collection safeCollection = CollectionExtKt.getSafeCollection(database);
        if (safeCollection == null) {
            return null;
        }
        Where where = QueryBuilder.select(SelectResult.all()).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("exp-glue-text", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.all(…etaId(DOC_ID, channel))))");
        return new CBResultList(where, GlueTextModel.class, new SelectAllDeserializer(GlueTextModel.class), null, 8, null);
    }
}
