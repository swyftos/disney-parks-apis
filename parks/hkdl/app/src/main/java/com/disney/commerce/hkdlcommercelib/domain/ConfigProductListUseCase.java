package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;", C4Constants.LogDomain.DEFAULT, "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "productListUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;", "<init>", "(Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductListUseCase;)V", "getLocalConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "productListingsId", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nConfigProductListUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigProductListUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n295#2,2:30\n*S KotlinDebug\n*F\n+ 1 ConfigProductListUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase\n*L\n17#1:30,2\n*E\n"})
public final class ConfigProductListUseCase {
    public static final int $stable = NetworkManager.$stable | UiConfigUseCase.$stable;
    private final ProductListUseCase productListUseCase;
    private final UiConfigUseCase uiConfigUseCase;

    @Inject
    public ConfigProductListUseCase(UiConfigUseCase uiConfigUseCase, ProductListUseCase productListUseCase) {
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        this.uiConfigUseCase = uiConfigUseCase;
        this.productListUseCase = productListUseCase;
    }

    public final OnePlatformListing getLocalConfig(String productListingsId) {
        List<OnePlatformListing> listings;
        Intrinsics.checkNotNullParameter(productListingsId, "productListingsId");
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        Object obj = null;
        if (uiConfig == null || (listings = uiConfig.getListings()) == null) {
            return null;
        }
        for (Object obj2 : listings) {
            if (Intrinsics.areEqual(((OnePlatformListing) obj2).getId(), productListingsId)) {
                obj = obj2;
                break;
            }
        }
        return (OnePlatformListing) obj;
    }
}
