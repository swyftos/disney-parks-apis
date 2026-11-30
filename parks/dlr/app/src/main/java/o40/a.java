package o40;

import com.disney.wdpro.dash.couchbase.b0;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, d2 = {"Lo40/a;", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/Class;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", "value", "a", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/lang/Object;", "", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/Class;", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassCBDeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassCBDeserializer.kt\ncom/disney/wdpro/photopasscommons/ext/cb/PhotoPassCBDeserializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class a<T> implements b0<T> {

    @NotNull
    private final Class<T> clazz;

    public a(@NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.clazz = cls;
    }

    private final T a(ObjectMapper objectMapper, Map<String, ? extends Object> value) {
        if (objectMapper == null) {
            return null;
        }
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.registerModule(new KotlinModule());
        objectMapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        return (T) objectMapper.convertValue(value, this.clazz);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @NotNull
    public List<T> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, Object> value) {
        Object objA;
        Collection<Object> collectionValues;
        Object objFirst = (value == null || (collectionValues = value.values()) == null) ? null : CollectionsKt.first(collectionValues);
        Map<String, ? extends Object> map = objFirst instanceof Map ? (Map) objFirst : null;
        if (map != null) {
            Class<T> cls = this.clazz;
            if (Intrinsics.areEqual(cls, String.class)) {
                if (objectMapper != null) {
                    objA = objectMapper.writeValueAsString(map);
                } else {
                    objA = null;
                }
            } else if (!Intrinsics.areEqual(cls, byte[].class)) {
                objA = a(objectMapper, map);
            } else if (objectMapper != null) {
                objA = objectMapper.writeValueAsBytes(map);
            } else {
                objA = null;
            }
            List<T> listMutableListOf = objA != null ? CollectionsKt.mutableListOf(new Object[]{objA}) : null;
            if (listMutableListOf != null) {
                return listMutableListOf;
            }
        }
        return CollectionsKt.emptyList();
    }
}
