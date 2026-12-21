package com.adobe.marketing.mobile.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EventDataMerger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u0005\u001a\u00020\u00062&\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t2\u0006\u0010\n\u001a\u00020\u00042\u000e\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u008c\u0001\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2<\u0010\u0012\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0002JN\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J,\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\f\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0002J>\u0010\u001b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0010\u0010\u0010\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0010\u0010\u0011\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/EventDataMerger;", "", "()V", "WILD_CARD_SUFFIX_FOR_LIST", "", "handleWildcardMerge", "", "targetMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "wildcardKey", "data", "", "overwrite", "", "innerMerge", "from", "to", "overwriteStrategy", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "fromValue", "toValue", "merge", "mergeCollection", "", "mergeWildcardMaps", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventDataMerger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventDataMerger.kt\ncom/adobe/marketing/mobile/internal/util/EventDataMerger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1#2:135\n215#3,2:136\n1855#4,2:138\n*S KotlinDebug\n*F\n+ 1 EventDataMerger.kt\ncom/adobe/marketing/mobile/internal/util/EventDataMerger\n*L\n82#1:136,2\n125#1:138,2\n*E\n"})
public final class EventDataMerger {
    public static final EventDataMerger INSTANCE = new EventDataMerger();
    private static final String WILD_CARD_SUFFIX_FOR_LIST = "[*]";

    private EventDataMerger() {
    }

    @JvmStatic
    public static final Map<String, Object> merge(Map<String, ? extends Object> from, Map<String, ? extends Object> to, final boolean overwrite) {
        return INSTANCE.innerMerge(from, to, overwrite, new Function2<Object, Object, Object>() { // from class: com.adobe.marketing.mobile.internal.util.EventDataMerger.merge.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final Object invoke(Object obj, Object obj2) {
                if ((obj instanceof Map) && (obj2 instanceof Map)) {
                    return EventDataMerger.INSTANCE.mergeWildcardMaps((Map) obj, (Map) obj2, overwrite);
                }
                if (overwrite) {
                    return ((obj instanceof Collection) && (obj2 instanceof Collection)) ? EventDataMerger.INSTANCE.mergeCollection((Collection) obj, (Collection) obj2) : obj;
                }
                return obj2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection<Object> mergeCollection(Collection<?> from, Collection<?> to) {
        return new ArrayList<Object>(from, to) { // from class: com.adobe.marketing.mobile.internal.util.EventDataMerger.mergeCollection.1
            {
                if (from != null) {
                    addAll(from);
                }
                if (to != null) {
                    addAll(to);
                }
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ Object remove(int i) {
                return removeAt(i);
            }

            public /* bridge */ Object removeAt(int i) {
                return super.remove(i);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                return getSize();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<?, ?> mergeWildcardMaps(Map<?, ?> from, Map<?, ?> to, boolean overwrite) {
        if (from != null && !SetExtensionsKt.isAllString(from.keySet())) {
            return to;
        }
        if (to != null && !SetExtensionsKt.isAllString(to.keySet())) {
            return to;
        }
        if (from == null) {
            from = null;
        }
        try {
            return merge(from, to != null ? to : null, overwrite);
        } catch (Exception unused) {
            return to;
        }
    }

    private final Map<String, Object> innerMerge(Map<String, ? extends Object> from, Map<String, ? extends Object> to, boolean overwrite, Function2<Object, Object, ? extends Object> overwriteStrategy) {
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
                } else if (StringsKt.endsWith$default(key, WILD_CARD_SUFFIX_FOR_LIST, false, 2, (Object) null)) {
                    if (value instanceof Map) {
                        INSTANCE.handleWildcardMerge(map, key, (Map) value, overwrite);
                    }
                } else {
                    map.put(key, value);
                }
            }
        }
        return map;
    }

    private final void handleWildcardMerge(HashMap<String, Object> targetMap, String wildcardKey, Map<?, ?> data, boolean overwrite) {
        String strDropLast = StringsKt.dropLast(wildcardKey, 3);
        Object obj = targetMap.get(strDropLast);
        if (obj instanceof Collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                Map<?, ?> map = obj2 instanceof Map ? (Map) obj2 : null;
                if (map != null) {
                    arrayList.add(INSTANCE.mergeWildcardMaps(data, map, overwrite));
                } else {
                    arrayList.add(obj2);
                }
            }
            targetMap.put(strDropLast, arrayList);
        }
    }
}
