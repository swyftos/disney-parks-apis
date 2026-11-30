package com.adobe.marketing.mobile.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u000f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0010\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0093\u0001\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2<\u0010\u0015\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010\u001e\u001a\u00020\u001d2&\u0010\u001a\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u00192\u0006\u0010\u001b\u001a\u00020\u00052\u000e\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/e;", "", "<init>", "()V", "", "", "from", "to", "", "overwrite", "e", "(Ljava/util/Map;Ljava/util/Map;Z)Ljava/util/Map;", "", "f", "(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;", "g", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "fromValue", "toValue", "overwriteStrategy", "d", "(Ljava/util/Map;Ljava/util/Map;ZLkotlin/jvm/functions/Function2;)Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "targetMap", "wildcardKey", "data", "", "c", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/util/Map;Z)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventDataMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventDataMerger.kt\ncom/adobe/marketing/mobile/internal/util/EventDataMerger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1#2:135\n215#3,2:136\n1855#4,2:138\n*S KotlinDebug\n*F\n+ 1 EventDataMerger.kt\ncom/adobe/marketing/mobile/internal/util/EventDataMerger\n*L\n82#1:136,2\n125#1:138,2\n*E\n"})
public final class e {

    @NotNull
    public static final e a = new e();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<no name provided>", "", "fromValue", "toValue", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function2<Object, Object, Object> {
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z) {
            super(2);
            this.l = z;
        }

        @Nullable
        public final Object invoke(@Nullable Object obj, @Nullable Object obj2) {
            if ((obj instanceof Map) && (obj2 instanceof Map)) {
                return e.a.g((Map) obj, (Map) obj2, this.l);
            }
            if (this.l) {
                return ((obj instanceof Collection) && (obj2 instanceof Collection)) ? e.a.f((Collection) obj, (Collection) obj2) : obj;
            }
            return obj2;
        }
    }

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0003¨\u0006\u0004"}, d2 = {"com/adobe/marketing/mobile/internal/util/e$b", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventDataMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventDataMerger.kt\ncom/adobe/marketing/mobile/internal/util/EventDataMerger$mergeCollection$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
    public static final class b extends ArrayList<Object> {
        b(Collection<?> collection, Collection<?> collection2) {
            if (collection != null) {
                addAll(collection);
            }
            if (collection2 != null) {
                addAll(collection2);
            }
        }

        public /* bridge */ int a() {
            return super.size();
        }

        public /* bridge */ Object d(int i) {
            return super.remove(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ Object remove(int i) {
            return d(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return a();
        }
    }

    private e() {
    }

    private final void c(HashMap<String, Object> targetMap, String wildcardKey, Map<?, ?> data, boolean overwrite) {
        String strDropLast = StringsKt.dropLast(wildcardKey, 3);
        Object obj = targetMap.get(strDropLast);
        if (obj instanceof Collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                Map<?, ?> map = obj2 instanceof Map ? (Map) obj2 : null;
                if (map != null) {
                    arrayList.add(a.g(data, map, overwrite));
                } else {
                    arrayList.add(obj2);
                }
            }
            targetMap.put(strDropLast, arrayList);
        }
    }

    private final Map<String, Object> d(Map<String, ? extends Object> from, Map<String, ? extends Object> to, boolean overwrite, Function2<Object, Object, ? extends Object> overwriteStrategy) {
        HashMap<String, Object> map = new HashMap<>();
        if (to != null) {
            map.putAll(to);
        }
        if (from != null) {
            for (Map.Entry<String, ? extends Object> entry : from.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (map.containsKey(key)) {
                    Object objInvoke = overwriteStrategy.invoke(value, map.get(key));
                    if (objInvoke != null) {
                        map.put(key, objInvoke);
                    } else {
                        map.remove(key);
                    }
                } else if (!StringsKt.endsWith$default(key, "[*]", false, 2, (Object) null)) {
                    map.put(key, value);
                } else if (value instanceof Map) {
                    a.c(map, key, (Map) value, overwrite);
                }
            }
        }
        return map;
    }

    @JvmStatic
    @NotNull
    public static final Map<String, Object> e(@Nullable Map<String, ? extends Object> from, @Nullable Map<String, ? extends Object> to, boolean overwrite) {
        return a.d(from, to, overwrite, new a(overwrite));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<Object> f(Collection<?> from, Collection<?> to) {
        return new b(from, to);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<?, ?> g(Map<?, ?> from, Map<?, ?> to, boolean overwrite) {
        if (from != null && !n.a(from.keySet())) {
            return to;
        }
        if (to != null && !n.a(to.keySet())) {
            return to;
        }
        if (from == null) {
            from = null;
        }
        try {
            return e(from, to != null ? to : null, overwrite);
        } catch (Exception unused) {
            return to;
        }
    }
}
