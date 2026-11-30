package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalogKt;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationUseCase;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getPoiInformation", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/PoiInformationEntity;", "context", "Landroid/content/Context;", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getShowInformationSummaryList", "Lcom/disney/commerce/hkdlcommercelib/domain/ShowInformationSummaryEntity;", "poiInfoList", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PoiInformationUseCase {
    public static final int $stable = 0;

    @Inject
    public PoiInformationUseCase() {
    }

    public final Map<String, List<PoiInformationEntity>> getPoiInformation(Context context, HKDLProductCatalog product) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Item item = product.getItem();
        if (item == null) {
            return null;
        }
        List<POIInfo> poiList = item.getItemDetail().getPoiList();
        if (poiList.size() < 2) {
            return null;
        }
        return HKDLProductCatalogKt.mapToPoiInformationEntityList(poiList, context);
    }

    public final List<ShowInformationSummaryEntity> getShowInformationSummaryList(Context context, List<POIInfo> poiInfoList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiInfoList, "poiInfoList");
        return HKDLProductCatalogKt.mapToShowInformationSummaryEntityList(poiInfoList, context);
    }
}
