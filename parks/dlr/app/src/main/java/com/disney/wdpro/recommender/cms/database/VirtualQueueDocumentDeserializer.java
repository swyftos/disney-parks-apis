package com.disney.wdpro.recommender.cms.database;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.recommender.cms.database.dto.VirtualQueueDocument;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.CommonData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.NonAttractionData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.PositionData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.ProgressData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u000e\u001a\u00020\r2\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0012\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0010\u0018\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0006\b\u0000\u0010\u0010\u0018\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\u0015\u001a\u00020\u0007H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J9\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00052\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/VirtualQueueDocumentDeserializer;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "<init>", "()V", "", "", "", "", "modules", "queueDocument", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objMapper", "", "deserializeModulesIntoQueueDocument", "(Ljava/util/List;Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "T", "values", "deserializeData", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/lang/Object;", "list", "key", "deserializeList", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "deserializeAnimList", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "deserializeWebLink", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "objectMapper", "value", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVirtualQueueDocumentDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueDocumentDeserializer.kt\ncom/disney/wdpro/recommender/cms/database/VirtualQueueDocumentDeserializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n61#1:90\n61#1:91\n61#1:92\n66#1:93\n67#1:97\n61#1:102\n216#2,2:87\n1869#3:89\n774#3:94\n865#3,2:95\n1563#3:98\n1634#3,3:99\n1870#3:103\n774#3:104\n865#3,2:105\n1563#3:107\n1634#3,3:108\n774#3:111\n865#3,2:112\n1563#3:114\n1634#3,3:115\n774#3:118\n865#3,2:119\n1563#3:121\n1634#3,3:122\n295#3,2:125\n*S KotlinDebug\n*F\n+ 1 VirtualQueueDocumentDeserializer.kt\ncom/disney/wdpro/recommender/cms/database/VirtualQueueDocumentDeserializer\n*L\n41#1:90\n45#1:91\n46#1:92\n47#1:93\n47#1:97\n53#1:102\n18#1:87,2\n32#1:89\n47#1:94\n47#1:95,2\n47#1:98\n47#1:99,3\n32#1:103\n66#1:104\n66#1:105,2\n67#1:107\n67#1:108,3\n73#1:111\n73#1:112,2\n74#1:114\n74#1:115,3\n81#1:118\n81#1:119,2\n82#1:121\n82#1:122,3\n83#1:125,2\n*E\n"})
public final class VirtualQueueDocumentDeserializer implements b0<VirtualQueueDocument> {
    private final List<String> deserializeAnimList(List<? extends Map<String, ? extends Object>> list, String key) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Object obj = ((Map) next).get(RecommenderConstants.ID);
            if (Intrinsics.areEqual(obj instanceof String ? (String) obj : null, key)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object obj2 = ((Map) it2.next()).get("sections");
            Map mapEmptyMap = obj2 instanceof Map ? (Map) obj2 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj3 = mapEmptyMap.get(key);
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                str = "";
            }
            arrayList2.add(str);
        }
        return arrayList2;
    }

    private final /* synthetic */ <T> T deserializeData(ObjectMapper objMapper, Map<String, ? extends Object> values) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) objMapper.convertValue(values, Object.class);
    }

    private final /* synthetic */ <T> List<T> deserializeList(ObjectMapper objMapper, List<? extends Map<String, ? extends Object>> list, String key) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Object obj = ((Map) next).get(RecommenderConstants.ID);
            if (Intrinsics.areEqual(obj instanceof String ? (String) obj : null, key)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object obj2 = ((Map) it2.next()).get("sections");
            Map mapEmptyMap = obj2 instanceof Map ? (Map) obj2 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Intrinsics.reifiedOperationMarker(4, "T");
            arrayList2.add(objMapper.convertValue(mapEmptyMap, Object.class));
        }
        return arrayList2;
    }

    private final void deserializeModulesIntoQueueDocument(List<? extends Map<String, ? extends Object>> modules, VirtualQueueDocument queueDocument, ObjectMapper objMapper) {
        Iterator<T> it = modules.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get(RecommenderConstants.ID);
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "";
            }
            Object obj2 = map.get("sections");
            Map mapEmptyMap = obj2 instanceof Map ? (Map) obj2 : null;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            Object obj3 = map.get("descriptions");
            List<? extends Map<String, ? extends Object>> listEmptyList = obj3 instanceof List ? (List) obj3 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Object obj4 = map.get("configurations");
            Map mapEmptyMap2 = obj4 instanceof Map ? (Map) obj4 : null;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = MapsKt.emptyMap();
            }
            Object obj5 = map.get("webLinks");
            List<? extends Map<String, ? extends Object>> listEmptyList2 = obj5 instanceof List ? (List) obj5 : null;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1354814997) {
                if (iHashCode != 747804969) {
                    if (iHashCode == 1672226022 && str.equals(NonAttractionData.KEY)) {
                        queueDocument.setNonAttractionEvent((NonAttractionData) objMapper.convertValue(mapEmptyMap, NonAttractionData.class));
                    }
                } else if (str.equals(PositionData.KEY)) {
                    queueDocument.setPosition((PositionData) objMapper.convertValue(mapEmptyMap, PositionData.class));
                    queueDocument.getPosition().setIcons((PositionData.PositionIcons) objMapper.convertValue(mapEmptyMap2, PositionData.PositionIcons.class));
                    PositionData position = queueDocument.getPosition();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : listEmptyList) {
                        Object obj7 = ((Map) obj6).get(RecommenderConstants.ID);
                        if (Intrinsics.areEqual(obj7 instanceof String ? (String) obj7 : null, ProgressData.KEY)) {
                            arrayList.add(obj6);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object obj8 = ((Map) it2.next()).get("sections");
                        Map mapEmptyMap3 = obj8 instanceof Map ? (Map) obj8 : null;
                        if (mapEmptyMap3 == null) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        arrayList2.add(objMapper.convertValue(mapEmptyMap3, ProgressData.class));
                    }
                    position.setProgress(arrayList2);
                    queueDocument.getPosition().setHumorAnimUrls(deserializeAnimList(listEmptyList, PositionData.HUMOR_ANIM_URLS_KEY));
                    queueDocument.getPosition().setIdleAnimUrls(deserializeAnimList(listEmptyList, PositionData.IDLE_ANIM_URLS_KEY));
                }
            } else if (str.equals(CommonData.KEY)) {
                queueDocument.setCommon((CommonData) objMapper.convertValue(mapEmptyMap, CommonData.class));
                queueDocument.getCommon().setBaseAssetPath(deserializeWebLink(objMapper, listEmptyList2, "baseAssetPath"));
            }
        }
    }

    private final String deserializeWebLink(ObjectMapper objMapper, List<? extends Map<String, ? extends Object>> list, String key) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Object obj2 = ((Map) next).get(RecommenderConstants.ID);
            if (Intrinsics.areEqual(obj2 instanceof String ? (String) obj2 : null, key)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            Object obj3 = ((Map) it2.next()).get("href");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 != null) {
                str = str2;
            }
            arrayList2.add(str);
        }
        for (Object obj4 : arrayList2) {
            if (!StringsKt.isBlank((String) obj4)) {
                obj = obj4;
                break;
            }
        }
        String str3 = (String) obj;
        return str3 == null ? "" : str3;
    }

    @NotNull
    public List<VirtualQueueDocument> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, ? extends Object> value) {
        VirtualQueueDocument virtualQueueDocument = new VirtualQueueDocument();
        if (objectMapper != null && value != null) {
            Iterator<Map.Entry<String, ? extends Object>> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Object value2 = it.next().getValue();
                Map map = value2 instanceof Map ? (Map) value2 : null;
                if (map != null) {
                    Object obj = map.get("modules");
                    List<? extends Map<String, ? extends Object>> listEmptyList = obj instanceof List ? (List) obj : null;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    deserializeModulesIntoQueueDocument(listEmptyList, virtualQueueDocument, objectMapper);
                }
            }
        }
        return CollectionsKt.listOf(virtualQueueDocument);
    }
}
