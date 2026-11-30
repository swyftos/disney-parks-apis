package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a0\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0000\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0000¨\u0006\u0007"}, d2 = {"isEqualTo", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "other", "toHashCode", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMapExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapExtensions.kt\ncom/disney/id/android/core/utilities/MapExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1869#2,2:25\n1869#2,2:27\n*S KotlinDebug\n*F\n+ 1 MapExtensions.kt\ncom/disney/id/android/core/utilities/MapExtensionsKt\n*L\n9#1:25,2\n20#1:27,2\n*E\n"})
public final class MapExtensionsKt {
    public static final boolean isEqualTo(@Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        Set<String> setKeySet;
        Set<String> setKeySet2;
        Set<String> setKeySet3;
        if (!Intrinsics.areEqual((map == null || (setKeySet3 = map.keySet()) == null) ? null : Integer.valueOf(setKeySet3.size()), (map2 == null || (setKeySet2 = map2.keySet()) == null) ? null : Integer.valueOf(setKeySet2.size()))) {
            return false;
        }
        if (map == null || (setKeySet = map.keySet()) == null) {
            return true;
        }
        for (String str : setKeySet) {
            if (!Intrinsics.areEqual(MapsKt.getValue(map, str), map2 != null ? (String) MapsKt.getValue(map2, str) : null)) {
                return false;
            }
        }
        return true;
    }

    public static final int toHashCode(@Nullable Map<String, String> map) {
        Set<String> setKeySet;
        List<String> listSorted = (map == null || (setKeySet = map.keySet()) == null) ? null : CollectionsKt.sorted(setKeySet);
        int iHashCode = 0;
        if (listSorted != null) {
            for (String str : listSorted) {
                iHashCode = (iHashCode * 31) + (str + MapsKt.getValue(map, str)).hashCode();
            }
        }
        return iHashCode;
    }
}
