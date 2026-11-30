package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a3\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0002\u0010\u0006\u001a,\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0000¨\u0006\b"}, d2 = {"flattening", "", "", "", "", "prefix", "([Ljava/lang/Object;Ljava/lang/String;)Ljava/util/Map;", "", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ListExtensionsKt {
    public static /* synthetic */ Map flattening$default(List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return flattening(list, str);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    public static final /* synthetic */ Map flattening(List list, String str) {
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
                if (SetExtensionsKt.isAllString(map.keySet())) {
                    linkedHashMap.putAll(MapExtensionsKt.flattening$default(map, strValueOf, false, 2, null));
                } else if (obj instanceof List) {
                    linkedHashMap.putAll(flattening((List) obj, strValueOf));
                } else if (obj instanceof Object[]) {
                    linkedHashMap.putAll(flattening((Object[]) obj, strValueOf));
                } else {
                    linkedHashMap.put(strValueOf, obj);
                }
            } else if (obj instanceof List) {
                linkedHashMap.putAll(flattening((List) obj, strValueOf));
            } else if (obj instanceof Object[]) {
                linkedHashMap.putAll(flattening((Object[]) obj, strValueOf));
            } else {
                linkedHashMap.put(strValueOf, obj);
            }
            i = i2;
        }
        return linkedHashMap;
    }

    public static final /* synthetic */ Map flattening(Object[] objArr, String str) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        return flattening(ArraysKt.toList(objArr), str);
    }

    public static /* synthetic */ Map flattening$default(Object[] objArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return flattening(objArr, str);
    }
}
