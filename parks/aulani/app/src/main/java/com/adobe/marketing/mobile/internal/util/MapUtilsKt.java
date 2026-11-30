package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"convertMapToFnv1aHash", "", "map", "", "", "", "masks", "", "(Ljava/util/Map;[Ljava/lang/String;)J", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MapUtilsKt {
    public static final long convertMapToFnv1aHash(Map<String, ? extends Object> map, String[] strArr) {
        if (map != null) {
            return MapExtensionsKt.fnv1a32(map, strArr);
        }
        return 0L;
    }
}
