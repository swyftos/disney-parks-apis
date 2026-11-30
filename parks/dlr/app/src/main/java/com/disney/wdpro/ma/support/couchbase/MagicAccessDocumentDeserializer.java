package com.disney.wdpro.ma.support.couchbase;

import com.disney.wdpro.dash.couchbase.b0;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDeserializer;", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/Class;", "clazz", "<init>", "(Lcom/google/gson/Gson;Ljava/lang/Class;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", "value", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Lcom/google/gson/Gson;", "Ljava/lang/Class;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class MagicAccessDocumentDeserializer<T> implements b0<T> {

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final Gson gson;

    public MagicAccessDocumentDeserializer(@NotNull Gson gson, @NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.gson = gson;
        this.clazz = cls;
    }

    @NotNull
    public List<T> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, Object> value) {
        ObjectMapper objectMapperCopy;
        Set<Map.Entry<String, Object>> setEntrySet;
        Map.Entry entry;
        if (objectMapper == null || (objectMapperCopy = objectMapper.copy()) == null) {
            return new ArrayList();
        }
        Object value2 = (value == null || (setEntrySet = value.entrySet()) == null || (entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet)) == null) ? null : entry.getValue();
        Map map = TypeIntrinsics.isMutableMap(value2) ? (Map) value2 : null;
        if (map == null) {
            return new ArrayList();
        }
        String strWriteValueAsString = objectMapperCopy.writeValueAsString(map);
        objectMapperCopy.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        try {
            Gson gson = this.gson;
            Class<T> cls = this.clazz;
            return CollectionsKt.mutableListOf(new Object[]{gson == null ? gson.fromJson(strWriteValueAsString, cls) : GsonInstrumentation.fromJson(gson, strWriteValueAsString, cls)});
        } catch (JSONException unused) {
            return new ArrayList();
        } catch (Exception unused2) {
            return new ArrayList();
        }
    }
}
