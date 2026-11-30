package com.disney.dpep_database.util.serializers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.x;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\"\n\b\u0000\u0010\u0007*\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/dpep_database/util/serializers/ScheduleMapStringSerializer;", "Lcom/google/gson/TypeAdapterFactory;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", C4Constants.LogDomain.DEFAULT, "T", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/reflect/TypeToken;", "type", "Lcom/google/gson/TypeAdapter;", "create", "(Lcom/google/gson/Gson;Lcom/google/gson/reflect/TypeToken;)Lcom/google/gson/TypeAdapter;", "Lcom/disney/wdpro/commons/x;", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScheduleMapStringSerializer implements TypeAdapterFactory {

    @NotNull
    private final x time;

    public ScheduleMapStringSerializer(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    @Nullable
    public <T> TypeAdapter<T> create(@NotNull Gson gson, @NotNull TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Map.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final TypeAdapter delegateAdapter = gson.getDelegateAdapter(this, type);
        Intrinsics.checkNotNullExpressionValue(delegateAdapter, "getDelegateAdapter(...)");
        return new TypeAdapter<T>() { // from class: com.disney.dpep_database.util.serializers.ScheduleMapStringSerializer.create.1
            public T read(JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                return (T) delegateAdapter.read(reader);
            }

            public void write(JsonWriter writer, T value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Map map = value instanceof Map ? (Map) value : null;
                if (map == null) {
                    writer.nullValue();
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    if (value2 instanceof String) {
                        try {
                            value2 = this.time.h(this.time.b(ScheduleSerializer.ISO_8601_FORMAT).parse((String) value2), ScheduleSerializer.IOS_DATE_TIME_FORMAT);
                        } catch (Exception unused) {
                        }
                    }
                    linkedHashMap.put(str, value2);
                }
                delegateAdapter.write(writer, linkedHashMap);
            }
        }.nullSafe();
    }
}
