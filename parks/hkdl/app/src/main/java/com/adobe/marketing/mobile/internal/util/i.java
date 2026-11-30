package com.adobe.marketing.mobile.internal.util;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "", "", "prefix", "", "a", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "", "b", "([Ljava/lang/Object;Ljava/lang/String;)Ljava/util/Map;", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nListExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListExtensions.kt\ncom/adobe/marketing/mobile/internal/util/ListExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1864#2,3:56\n*S KotlinDebug\n*F\n+ 1 ListExtensions.kt\ncom/adobe/marketing/mobile/internal/util/ListExtensionsKt\n*L\n33#1:56,3\n*E\n"})
public final class i {
    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    public static final /* synthetic */ Map a(List list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String strValueOf = str.length() > 0 ? str + '.' + i : String.valueOf(i);
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (n.a(map.keySet())) {
                    linkedHashMap.putAll(j.b(map, strValueOf, false, 2, null));
                } else if (obj instanceof List) {
                    linkedHashMap.putAll(a((List) obj, strValueOf));
                } else if (obj instanceof Object[]) {
                    linkedHashMap.putAll(b((Object[]) obj, strValueOf));
                } else {
                    linkedHashMap.put(strValueOf, obj);
                }
            } else if (obj instanceof List) {
                linkedHashMap.putAll(a((List) obj, strValueOf));
            } else if (obj instanceof Object[]) {
                linkedHashMap.putAll(b((Object[]) obj, strValueOf));
            } else {
                linkedHashMap.put(strValueOf, obj);
            }
            i = i2;
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ Map b(Object[] objArr, String str) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        return a(ArraysKt.toList(objArr), str);
    }
}
