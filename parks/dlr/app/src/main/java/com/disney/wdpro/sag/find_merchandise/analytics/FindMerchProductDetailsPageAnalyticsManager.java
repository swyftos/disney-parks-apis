package com.disney.wdpro.sag.find_merchandise.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/commons/x;)V", "", "stateTitle", "", "isProductDetailPageStateEvent", "(Ljava/lang/String;)Z", "", "contextDataMap", "", "trackProductDetailPageState", "(Ljava/lang/String;Ljava/util/Map;)V", "productsValue", "extractSkuFromProducts", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/commons/x;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFindMerchProductDetailsPageAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindMerchProductDetailsPageAnalyticsManager.kt\ncom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,87:1\n216#2,2:88\n*S KotlinDebug\n*F\n+ 1 FindMerchProductDetailsPageAnalyticsManager.kt\ncom/disney/wdpro/sag/find_merchandise/analytics/FindMerchProductDetailsPageAnalyticsManager\n*L\n45#1:88,2\n*E\n"})
public final class FindMerchProductDetailsPageAnalyticsManager {

    @NotNull
    private static final String KEY_PRODUCTS = "&&products";

    @NotNull
    private static final String KEY_SKU = "sku";

    @NotNull
    private static final String KEY_SWID = "swid";

    @NotNull
    private static final String KEY_TIMESTAMP = "timestamp";

    @NotNull
    private static final String PRODUCT_DETAIL_PAGE_ANALYTICS_STATE = "content/findmerchandise/productdetail";

    @NotNull
    private static final String TAG = "FindMerchProductDetailsPageAnalyticsManager";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @NotNull
    private static final Regex SKU_REGEX = new Regex("prod;(\\d+):");

    @Inject
    public FindMerchProductDetailsPageAnalyticsManager(@NotNull k kVar, @NotNull f fVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.authenticationManager = fVar;
        this.time = xVar;
    }

    @Nullable
    public final String extractSkuFromProducts(@Nullable String productsValue) {
        MatchResult matchResultFind$default;
        List groupValues;
        if (productsValue == null || productsValue.length() == 0 || (matchResultFind$default = Regex.find$default(SKU_REGEX, productsValue, 0, 2, (Object) null)) == null || (groupValues = matchResultFind$default.getGroupValues()) == null) {
            return null;
        }
        return (String) CollectionsKt.getOrNull(groupValues, 1);
    }

    public final boolean isProductDetailPageStateEvent(@Nullable String stateTitle) {
        return stateTitle != null && StringsKt.contains(stateTitle, PRODUCT_DETAIL_PAGE_ANALYTICS_STATE, true);
    }

    public final void trackProductDetailPageState(@Nullable String stateTitle, @Nullable Map<String, ? extends Object> contextDataMap) {
        Object obj;
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNullExpressionValue(mapR, "getDefaultContext(...)");
        Map mutableMap = MapsKt.toMutableMap(mapR);
        if (contextDataMap != null) {
            for (Map.Entry<String, ? extends Object> entry : contextDataMap.entrySet()) {
                mutableMap.put(entry.getKey(), ScanAndGoUtilsKt.toStringOrEmpty(entry.getValue()));
            }
        }
        String strExtractSkuFromProducts = extractSkuFromProducts((contextDataMap == null || (obj = contextDataMap.get("&&products")) == null) ? null : obj.toString());
        if (strExtractSkuFromProducts != null) {
        }
        mutableMap.put("swid", a.a(this.authenticationManager));
        mutableMap.put(KEY_TIMESTAMP, String.valueOf(this.time.i().getTimeInMillis()));
        k kVar = this.analyticsHelper;
        if (stateTitle == null) {
            stateTitle = "";
        }
        kVar.d(stateTitle, TAG, mutableMap);
    }
}
