package com.disney.hkdlcore.couchbase;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.couchbase.lite.internal.core.C4Constants;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import dp.g;
import ep.b0;
import ep.i;
import ep.w;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoDao;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lep/w;", "Lep/i;", "Ldp/g;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "getHkdlConfig", "()Ldp/g;", "hkdlConfig", "Companion", "HKDLConfigDeserializer", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLConfigInfoDao implements HKDLConfigInfoRepository {
    public static final String DOC_ID = "hkdl-config";
    private final i channel;
    private final w database;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoDao$HKDLConfigDeserializer;", "Lep/b0;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static class HKDLConfigDeserializer implements b0<HKDLConfigInfo> {
        public static final int $stable = 0;

        /* JADX WARN: Code duplicated, block: B:15:0x002f  */
        public List<HKDLConfigInfo> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> value) {
            List<HKDLConfigInfo> listEmptyList;
            Collection<? extends Object> collectionValues;
            Object objFirstOrNull = (value == null || (collectionValues = value.values()) == null) ? null : CollectionsKt.firstOrNull(collectionValues);
            Map<String, ? extends Object> map = objFirstOrNull instanceof Map ? (Map) objFirstOrNull : null;
            if (map != null) {
                if (objectMapper != null) {
                    objectMapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
                    HKDLConfigInfo hKDLConfigInfo = new HKDLConfigInfo();
                    hKDLConfigInfo.setData(map);
                    listEmptyList = CollectionsKt.listOf(hKDLConfigInfo);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList != null) {
                    return listEmptyList;
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    public HKDLConfigInfoDao(w wVar, i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository
    public g<HKDLConfigInfo> getHkdlConfig() {
        Where where = QueryBuilder.select(SelectResult.all()).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ep.g(where, HKDLConfigInfo.class, new HKDLConfigDeserializer(), (Long) null, 8, (DefaultConstructorMarker) null);
    }
}
