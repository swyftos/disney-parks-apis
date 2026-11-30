package hp;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\n\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u0010"}, d2 = {"Lhp/b0;", "Ljs/q;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Ldp/g;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "a", "()Ldp/g;", "Lep/w;", "Lep/i;", "Companion", "b", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements js.q {
    private final ln0.i channel;
    private final ln0.w database;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lhp/b0$b;", "Lkp/j;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", "value", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBFinderConfigDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFinderConfigDAO.kt\ncom/disney/wdpro/dash/dao/CBFinderConfigDAO$FinderConfigDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,56:1\n1563#2:57\n1634#2,2:58\n1252#2,2:62\n1563#2:64\n1634#2,3:65\n1255#2:68\n1636#2:69\n463#3:60\n413#3:61\n*S KotlinDebug\n*F\n+ 1 CBFinderConfigDAO.kt\ncom/disney/wdpro/dash/dao/CBFinderConfigDAO$FinderConfigDeserializer\n*L\n42#1:57\n42#1:58,2\n45#1:62,2\n46#1:64\n46#1:65,3\n45#1:68\n42#1:69\n45#1:60\n45#1:61\n*E\n"})
    public static class b extends kp.j<FinderConfigurationModel> {
        public b() {
            super(FinderConfigurationModel.class);
        }

        @Override // kp.j, ln0.b0
        public List<FinderConfigurationModel> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> value) {
            List<FinderConfigurationModel> listDeserialize = super.deserialize(objectMapper, value);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDeserialize, 10));
            for (FinderConfigurationModel finderConfigurationModel : listDeserialize) {
                if (finderConfigurationModel.getConfig().getAvailabilityMapper() != null) {
                    FinderConfigurationModel.FinderConfig config = finderConfigurationModel.getConfig();
                    Map<String, String> availabilityMapper = finderConfigurationModel.getConfig().getAvailabilityMapper();
                    Intrinsics.checkNotNullExpressionValue(availabilityMapper, "getAvailabilityMapper(...)");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(availabilityMapper.size()));
                    Iterator<T> it = availabilityMapper.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value2 = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                        List listSplit$default = StringsKt.split$default((CharSequence) value2, new String[]{","}, false, 0, 6, (Object) null);
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                        Iterator it2 = listSplit$default.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Facility.FacilityDataType.findByType((String) it2.next()));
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

    public b0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.q
    public dp.g<FinderConfigurationModel> a() {
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        Collection collectionA = kp.g.a(databaseH);
        if (collectionA == null) {
            return new dp.h();
        }
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(collectionA)).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId("finder-config", this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return new ln0.g(where, FinderConfigurationModel.class, new b(), null, 8, null);
    }
}
