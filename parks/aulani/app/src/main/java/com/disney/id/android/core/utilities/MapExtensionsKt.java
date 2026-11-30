package com.disney.id.android.core.utilities;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u0006*\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¨\u0006\u0007"}, d2 = {"isEqualTo", "", "", "", "other", "toHashCode", "", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MapExtensionsKt {
    public static final boolean isEqualTo(Map<String, String> map, Map<String, String> map2) {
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

    public static final int toHashCode(Map<String, String> map) {
        Set<String> setKeySet;
        List<String> listSorted = (map == null || (setKeySet = map.keySet()) == null) ? null : CollectionsKt.sorted(setKeySet);
        int iHashCode = 0;
        if (listSorted != null) {
            for (String str : listSorted) {
                iHashCode = (iHashCode * 31) + (str + (map != null ? (String) MapsKt.getValue(map, str) : null)).hashCode();
            }
        }
        return iHashCode;
    }
}
