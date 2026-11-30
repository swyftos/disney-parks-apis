package com.disney.wdpro.recommender.cms.database;

import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayRawContent;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/RecommenderReminderCardDocumentDeserializer;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGenieDayRawContent;", "<init>", "()V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", "value", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderReminderCardDocumentDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderReminderCardDocumentDeserializer.kt\ncom/disney/wdpro/recommender/cms/database/RecommenderReminderCardDocumentDeserializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,24:1\n216#2,2:25\n*S KotlinDebug\n*F\n+ 1 RecommenderReminderCardDocumentDeserializer.kt\ncom/disney/wdpro/recommender/cms/database/RecommenderReminderCardDocumentDeserializer\n*L\n14#1:25,2\n*E\n"})
public final class RecommenderReminderCardDocumentDeserializer implements b0<RecommenderGenieDayRawContent> {
    @NotNull
    public List<RecommenderGenieDayRawContent> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, ? extends Object> value) {
        Object recommenderGenieDayRawContent = new RecommenderGenieDayRawContent(null, 1, null);
        if (objectMapper != null && value != null) {
            Iterator<Map.Entry<String, ? extends Object>> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Object value2 = it.next().getValue();
                Map map = value2 instanceof Map ? (Map) value2 : null;
                if (map != null) {
                    recommenderGenieDayRawContent = objectMapper.convertValue(map, RecommenderGenieDayRawContent.class);
                    Intrinsics.checkNotNullExpressionValue(recommenderGenieDayRawContent, "convertValue(...)");
                }
            }
        }
        return CollectionsKt.listOf(recommenderGenieDayRawContent);
    }
}
