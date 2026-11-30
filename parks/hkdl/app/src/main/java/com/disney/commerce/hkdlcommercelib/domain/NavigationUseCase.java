package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.DeeplinkConstants;
import com.disney.commerce.hkdlcommercelib.constants.HKDLConfigInfoSdkConstants;
import com.disney.commerce.hkdlcommercelib.domain.entity.ListingsInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoHelper;
import com.disney.hkdlcore.couchbase.Navigation;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/NavigationUseCase;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getNativeListingsInfo", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;", "configInfo", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "keySubFeature", C4Constants.LogDomain.DEFAULT, "keyType", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NavigationUseCase {
    public static final int $stable = 0;

    @Inject
    public NavigationUseCase() {
    }

    public final ListingsInfo getNativeListingsInfo(HKDLConfigInfo configInfo, String keySubFeature, String keyType) {
        Intrinsics.checkNotNullParameter(configInfo, "configInfo");
        HKDLConfigInfoHelper hKDLConfigInfoHelper = new HKDLConfigInfoHelper(configInfo);
        String field = HKDLConfigInfoSdkConstants.Commerce.getField();
        if (keySubFeature == null) {
            keySubFeature = C4Constants.LogDomain.DEFAULT;
        }
        Navigation hkdlConfigNavigation = hKDLConfigInfoHelper.getHkdlConfigNavigation(field, keySubFeature, keyType);
        if (hkdlConfigNavigation == null || !Intrinsics.areEqual(hkdlConfigNavigation.getType(), DeeplinkConstants.KEY_NATIVE)) {
            return null;
        }
        String key = hkdlConfigNavigation.getKey();
        if (Intrinsics.areEqual(key, DeeplinkConstants.KEY_PRODUCT_LISTING_ID)) {
            return new ListingsInfo(hkdlConfigNavigation.getValue(), null);
        }
        if (!Intrinsics.areEqual(key, DeeplinkConstants.KEY_PRODUCT_LISTING_ID_WITH_TAB)) {
            return null;
        }
        List listSplit$default = StringsKt.split$default(hkdlConfigNavigation.getValue(), new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() >= 2) {
            return new ListingsInfo((String) listSplit$default.get(0), (String) listSplit$default.get(1));
        }
        return null;
    }
}
