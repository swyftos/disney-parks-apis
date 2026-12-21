package com.disney.wdpro.dash.util;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dash.couchbase.DocumentDeserializer;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectAllDeserializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0010\u0018\u0000 \u000e*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u000eB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dash/util/SelectAllDeserializer;", "T", "Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "deserialize", "", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "value", "", "", "", "Companion", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class SelectAllDeserializer<T> implements DocumentDeserializer<T> {
    private final Class<T> clazz;

    public SelectAllDeserializer(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.clazz = cls;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    @Override // com.disney.wdpro.dash.couchbase.DocumentDeserializer
    public List<T> deserialize(ObjectMapper objectMapper, Map<String, ? extends Object> value) {
        List<T> listEmptyList;
        Collection<? extends Object> collectionValues;
        Object objFirst = (value == null || (collectionValues = value.values()) == null) ? null : CollectionsKt.first(collectionValues);
        Map map = objFirst instanceof Map ? (Map) objFirst : null;
        if (map != null) {
            if (objectMapper != null) {
                objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                objectMapper.registerModule(new KotlinModule());
                objectMapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
                listEmptyList = CollectionsKt.listOf(objectMapper.convertValue(map, this.clazz));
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
