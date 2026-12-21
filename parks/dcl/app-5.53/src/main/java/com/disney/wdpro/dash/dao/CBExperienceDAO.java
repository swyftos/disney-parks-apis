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
import com.disney.wdpro.dash.util.CBUtilsKt;
import com.disney.wdpro.dash.util.CollectionExtKt;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CBExperienceDAO.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dash/dao/CBExperienceDAO;", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "Lcom/disney/wdpro/dash/couchbase/Database;", "database", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/Database;Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;)V", "Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/model/ExperienceInfo;", "getExperienceInfo", "()Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$Config;", "getConfiguration", "()Lcom/disney/wdpro/facility/model/ExperienceInfo$Config;", "Lcom/disney/wdpro/dash/couchbase/Database;", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "Companion", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCBExperienceDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBExperienceDAO.kt\ncom/disney/wdpro/dash/dao/CBExperienceDAO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,96:1\n1#2:97\n23#3:98\n*S KotlinDebug\n*F\n+ 1 CBExperienceDAO.kt\ncom/disney/wdpro/dash/dao/CBExperienceDAO\n*L\n93#1:98\n*E\n"})
public final class CBExperienceDAO implements ExperienceRepository {
    private final CouchBaseChannel channel;
    private final Database database;

    public CBExperienceDAO(Database database, CouchBaseChannel couchBaseChannel) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(couchBaseChannel, "channel");
        this.database = database;
        this.channel = couchBaseChannel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.disney.wdpro.facility.repository.ExperienceRepository
    public Result<ExperienceInfo> getExperienceInfo() {
        Database database = this.database;
        if (database.isDBCorrupted()) {
            database = null;
        } else {
            com.couchbase.lite.Database database2 = database.getDatabase();
            Intrinsics.checkNotNullExpressionValue(database2, "it.database");
            if (!CBUtilsKt.isOpenForOperations(database2)) {
                database = null;
            }
        }
        if (database == null) {
            return null;
        }
        com.couchbase.lite.Database database3 = database.getDatabase();
        Intrinsics.checkNotNullExpressionValue(database3, "cbDataBase.database");
        Collection safeCollection = CollectionExtKt.getSafeCollection(database3);
        if (safeCollection == null) {
            return null;
        }
        Where where = QueryBuilder.select(SelectResult.property("strings"), SelectResult.property("config"), SelectResult.property("ctas"), SelectResult.property("styles")).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(database.getDocumentMetaId("experience-config", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.prop…etaId(DOC_ID, channel))))");
        return new CBResultList(where, ExperienceInfo.class, null, null, 12, null);
    }

    @Override // com.disney.wdpro.facility.repository.ExperienceRepository
    public ExperienceInfo.Config getConfiguration() {
        com.couchbase.lite.Database database = this.database.getDatabase();
        Intrinsics.checkNotNullExpressionValue(database, "database.database");
        Collection safeCollection = CollectionExtKt.getSafeCollection(database);
        if (safeCollection == null) {
            return new ExperienceInfo.Config();
        }
        Where where = QueryBuilder.select(SelectResult.property("config")).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("experience-config", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.prop…etaId(DOC_ID, channel))))");
        ExperienceInfo experienceInfo = (ExperienceInfo) CollectionsKt.lastOrNull(new CBResultList(where, ExperienceInfo.class, null, null, 12, null));
        if (experienceInfo != null) {
            return experienceInfo.getConfigSection();
        }
        return null;
    }
}
