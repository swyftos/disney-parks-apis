package com.disney.wdpro.eservices_ui.commons.data.couchbase.base;

import com.disney.wdpro.dash.couchbase.b0;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0016\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0011B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/couchbase/base/SelectAllDeserializer;", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/Class;)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "objectMapper", "", "", "", "value", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Ljava/lang/Class;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class SelectAllDeserializer<T> implements b0<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final Class<T> clazz;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/couchbase/base/SelectAllDeserializer$Companion;", "", "<init>", "()V", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "create", "()Lcom/disney/wdpro/dash/couchbase/b0;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ <T> b0<T> create() {
            Intrinsics.reifiedOperationMarker(4, "T");
            return new SelectAllDeserializer(Object.class);
        }

        private Companion() {
        }
    }

    public SelectAllDeserializer(@NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        this.clazz = cls;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @NotNull
    public List<T> deserialize(@Nullable ObjectMapper objectMapper, @Nullable Map<String, ? extends Object> value) {
        List<T> listEmptyList;
        Collection<? extends Object> collectionValues;
        Object objFirst = (value == null || (collectionValues = value.values()) == null) ? null : CollectionsKt.first(collectionValues);
        Map map = objFirst instanceof Map ? (Map) objFirst : null;
        if (map != null) {
            if (objectMapper != null) {
                objectMapper.enable(DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT);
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
