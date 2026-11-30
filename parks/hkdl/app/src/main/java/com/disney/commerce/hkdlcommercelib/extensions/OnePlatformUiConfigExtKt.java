package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0001¨\u0006\u0007"}, d2 = {"getUiConfigByListingId", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "isDPAListing", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOnePlatformUiConfigExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnePlatformUiConfigExt.kt\ncom/disney/commerce/hkdlcommercelib/extensions/OnePlatformUiConfigExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,15:1\n295#2,2:16\n*S KotlinDebug\n*F\n+ 1 OnePlatformUiConfigExt.kt\ncom/disney/commerce/hkdlcommercelib/extensions/OnePlatformUiConfigExtKt\n*L\n10#1:16,2\n*E\n"})
public final class OnePlatformUiConfigExtKt {
    public static final OnePlatformListing getUiConfigByListingId(OnePlatformUiConfig onePlatformUiConfig, String str) {
        List<OnePlatformListing> listings;
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Object obj = null;
        if (onePlatformUiConfig == null || (listings = onePlatformUiConfig.getListings()) == null) {
            return null;
        }
        for (Object obj2 : listings) {
            if (Intrinsics.areEqual(((OnePlatformListing) obj2).getId(), str)) {
                obj = obj2;
                break;
            }
        }
        return (OnePlatformListing) obj;
    }

    public static final boolean isDPAListing(OnePlatformListing onePlatformListing) {
        Intrinsics.checkNotNullParameter(onePlatformListing, "<this>");
        return Intrinsics.areEqual(onePlatformListing.getStoreCode(), "DPA");
    }
}
