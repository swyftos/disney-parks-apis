package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderProduct;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderProductModelMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderProduct;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", "<init>", "()V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningOrderProductModelMapper implements Mapper<PlanningOrderProduct, PlanningOrderProductDomainModel> {
    @Inject
    public PlanningOrderProductModelMapper() {
    }

    @NotNull
    public PlanningOrderProductDomainModel map(@NotNull PlanningOrderProduct input) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(input, "input");
        String productId = input.getProductId();
        if (productId == null) {
            throw new IllegalArgumentException("productId is required");
        }
        String productContentId = input.getProductContentId();
        if (productContentId == null) {
            throw new IllegalArgumentException("productContentId is required");
        }
        Float pricePer = input.getPricePer();
        if (pricePer == null) {
            throw new IllegalArgumentException("pricePer is required");
        }
        float fFloatValue = pricePer.floatValue();
        String facilityId = input.getFacilityId();
        if (facilityId == null) {
            throw new IllegalArgumentException("facilityId is required");
        }
        PlanningOrderProduct.ProductType productType = input.getProductType();
        if (productType != null) {
            return new PlanningOrderProductDomainModel(productId, productContentId, PlanningOrderProductDomainModel.ProductType.valueOf(productType.name()), fFloatValue, facilityId);
        }
        throw new IllegalArgumentException("productType is required");
    }
}
