package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0001¨\u0006\u0003"}, d2 = {"getStorePropertyUrl", C4Constants.LogDomain.DEFAULT, "getPoiLocationConfigUrl", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OnePlatformUiConfigKt {
    public static final String getPoiLocationConfigUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.isBlank(str)) {
            return null;
        }
        String str2 = String.format(NetworkDomain.WEBC_STORE.getPath() + "/one-platform/poi-location/%s.json", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static final String getStorePropertyUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.isBlank(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = String.format(NetworkDomain.WEBC_STORE.getPath() + "/property/ui-%s/%s_store/property.json", Arrays.copyOf(new Object[]{lowerCase, lowerCase}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
