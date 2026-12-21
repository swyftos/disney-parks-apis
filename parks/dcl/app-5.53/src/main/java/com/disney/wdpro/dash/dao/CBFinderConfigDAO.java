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
import com.disney.wdpro.dash.ResultList;
import com.disney.wdpro.dash.couchbase.CBResultList;
import com.disney.wdpro.dash.couchbase.CouchBaseChannel;
import com.disney.wdpro.dash.couchbase.Database;
import com.disney.wdpro.dash.util.CollectionExtKt;
import com.disney.wdpro.dash.util.SelectAllDeserializer;
import com.disney.wdpro.facility.model.Facility$FacilityDataType;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facility.repository.FinderConfigurationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CBFinderConfigDAO.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dash/dao/CBFinderConfigDAO;", "Lcom/disney/wdpro/facility/repository/FinderConfigurationRepository;", "database", "Lcom/disney/wdpro/dash/couchbase/Database;", "channel", "Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;", "(Lcom/disney/wdpro/dash/couchbase/Database;Lcom/disney/wdpro/dash/couchbase/CouchBaseChannel;)V", "getFinderConfiguration", "Lcom/disney/wdpro/dash/Result;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "Companion", "FinderConfigDeserializer", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CBFinderConfigDAO implements FinderConfigurationRepository {
    private final CouchBaseChannel channel;
    private final Database database;

    public CBFinderConfigDAO(Database database, CouchBaseChannel couchBaseChannel) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(couchBaseChannel, "channel");
        this.database = database;
        this.channel = couchBaseChannel;
    }

    @Override // com.disney.wdpro.facility.repository.FinderConfigurationRepository
    public Result<FinderConfigurationModel> getFinderConfiguration() {
        com.couchbase.lite.Database database = this.database.getDatabase();
        Intrinsics.checkNotNullExpressionValue(database, "database.database");
        Collection safeCollection = CollectionExtKt.getSafeCollection(database);
        if (safeCollection == null) {
            return new ResultList();
        }
        Where where = QueryBuilder.select(SelectResult.all()).from(DataSource.collection(safeCollection)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("finder-config", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "select(SelectResult.all(…etaId(DOC_ID, channel))))");
        return new CBResultList(where, FinderConfigurationModel.class, new FinderConfigDeserializer(), null, 8, null);
    }

    /* JADX INFO: compiled from: CBFinderConfigDAO.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J.\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dash/dao/CBFinderConfigDAO$FinderConfigDeserializer;", "Lcom/disney/wdpro/dash/util/SelectAllDeserializer;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "()V", "deserialize", "", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "value", "", "", "", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nCBFinderConfigDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFinderConfigDAO.kt\ncom/disney/wdpro/dash/dao/CBFinderConfigDAO$FinderConfigDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,56:1\n1549#2:57\n1620#2,2:58\n1238#2,2:62\n1549#2:64\n1620#2,3:65\n1241#2:68\n1622#2:69\n442#3:60\n392#3:61\n*S KotlinDebug\n*F\n+ 1 CBFinderConfigDAO.kt\ncom/disney/wdpro/dash/dao/CBFinderConfigDAO$FinderConfigDeserializer\n*L\n42#1:57\n42#1:58,2\n45#1:62,2\n46#1:64\n46#1:65,3\n45#1:68\n42#1:69\n45#1:60\n45#1:61\n*E\n"})
    public static class FinderConfigDeserializer extends SelectAllDeserializer<FinderConfigurationModel> {
        public FinderConfigDeserializer() {
            super(FinderConfigurationModel.class);
        }

        @Override // com.disney.wdpro.dash.util.SelectAllDeserializer, com.disney.wdpro.dash.couchbase.DocumentDeserializer
        public List<FinderConfigurationModel> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> value) {
            List<FinderConfigurationModel> listDeserialize = super.deserialize(objectMapper, value);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDeserialize, 10));
            for (FinderConfigurationModel finderConfigurationModel : listDeserialize) {
                Map<String, String> availabilityMapper = finderConfigurationModel.getConfig().getAvailabilityMapper();
                if (availabilityMapper != null) {
                    Intrinsics.checkNotNullExpressionValue(availabilityMapper, "availabilityMapper");
                    FinderConfigurationModel.FinderConfig config = finderConfigurationModel.getConfig();
                    Map<String, String> availabilityMapper2 = finderConfigurationModel.getConfig().getAvailabilityMapper();
                    Intrinsics.checkNotNullExpressionValue(availabilityMapper2, "config.availabilityMapper");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(availabilityMapper2.size()));
                    Iterator<T> it = availabilityMapper2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value2 = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "it.value");
                        List listSplit$default = StringsKt.split$default((CharSequence) value2, new String[]{","}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                        Iterator it2 = listSplit$default.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Facility$FacilityDataType.findByType((String) it2.next()));
                        }
                        linkedHashMap.put(key, arrayList2);
                    }
                    config.setAvailabilityTypesMap(linkedHashMap);
                }
                arrayList.add(finderConfigurationModel);
            }
            return arrayList;
        }
    }
}
