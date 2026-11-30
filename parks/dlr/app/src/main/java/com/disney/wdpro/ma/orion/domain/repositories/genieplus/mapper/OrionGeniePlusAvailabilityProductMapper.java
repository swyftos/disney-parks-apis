package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.services.ea.models.response.Product;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityProductMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/Product;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusAvailabilityProductMapper {
    @Inject
    public OrionGeniePlusAvailabilityProductMapper() {
    }

    @NotNull
    public final OrionGeniePlusAvailabilityProduct invoke(@NotNull Product response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String productId = response.getProductId();
        if (productId == null) {
            productId = "";
        }
        String productContentId = response.getProductContentId();
        if (productContentId == null) {
            productContentId = "";
        }
        String productDisplayName = response.getProductDisplayName();
        if (productDisplayName == null) {
            productDisplayName = "";
        }
        List parkIds = response.getParkIds();
        if (parkIds == null) {
            parkIds = CollectionsKt.emptyList();
        }
        Float pricePer = response.getPricePer();
        float fFloatValue = pricePer != null ? pricePer.floatValue() : 0.0f;
        String displayPricePer = response.getDisplayPricePer();
        if (displayPricePer == null) {
            displayPricePer = "";
        }
        Boolean available = response.getAvailable();
        boolean zBooleanValue = available != null ? available.booleanValue() : false;
        Boolean selected = response.getSelected();
        return new OrionGeniePlusAvailabilityProduct(productId, productContentId, productDisplayName, parkIds, fFloatValue, displayPricePer, zBooleanValue, selected != null ? selected.booleanValue() : false);
    }
}
