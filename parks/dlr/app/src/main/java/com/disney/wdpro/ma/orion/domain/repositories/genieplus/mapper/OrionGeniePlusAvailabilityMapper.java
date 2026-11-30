package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.services.ea.models.response.DynamicValue;
import com.disney.wdpro.ma.orion.services.ea.models.response.Product;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductsResponse;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper;", "", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityProductMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityProductMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse;", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusAvailabilityMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusAvailabilityMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1563#2:56\n1634#2,3:57\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusAvailabilityMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/genieplus/mapper/OrionGeniePlusAvailabilityMapper\n*L\n27#1:56\n27#1:57,3\n*E\n"})
public final class OrionGeniePlusAvailabilityMapper {

    @NotNull
    public static final String KEY_SALES_START_DATE_TIME = "SALES_START_DATE_TIME";

    @NotNull
    private final OrionGeniePlusAvailabilityProductMapper mapper;

    @Inject
    public OrionGeniePlusAvailabilityMapper(@NotNull OrionGeniePlusAvailabilityProductMapper orionGeniePlusAvailabilityProductMapper) {
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityProductMapper, "mapper");
        this.mapper = orionGeniePlusAvailabilityProductMapper;
    }

    @NotNull
    public final OrionGeniePlusAvailability invoke(@NotNull ProductsResponse response) {
        OrionGeniePlusAvailability.GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue;
        List listEmptyList;
        DynamicValue dynamicValue;
        Intrinsics.checkNotNullParameter(response, "response");
        LocalDateTime dateTime = response.getDateTime();
        Map dynamicData = response.getDynamicData();
        if (dynamicData == null || (dynamicValue = (DynamicValue) dynamicData.get(KEY_SALES_START_DATE_TIME)) == null) {
            genieProductSalesStartDateTimeValue = null;
        } else {
            DynamicValue.Type type = dynamicValue.getType();
            genieProductSalesStartDateTimeValue = new OrionGeniePlusAvailability.GenieProductSalesStartDateTimeValue(type != null ? type.name() : null, dynamicValue.getValue());
        }
        OrionGeniePlusAvailability.GenieProductDynamicData genieProductDynamicData = new OrionGeniePlusAvailability.GenieProductDynamicData(genieProductSalesStartDateTimeValue);
        List products = response.getProducts();
        if (products != null) {
            List list = products;
            OrionGeniePlusAvailabilityProductMapper orionGeniePlusAvailabilityProductMapper = this.mapper;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                listEmptyList.add(orionGeniePlusAvailabilityProductMapper.invoke((Product) it.next()));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        Boolean boolIsMultiProducts = response.isMultiProducts();
        boolean zBooleanValue = boolIsMultiProducts != null ? boolIsMultiProducts.booleanValue() : false;
        ProductsResponse.UnavailableReason unavailableReason = response.getUnavailableReason();
        return new OrionGeniePlusAvailability(dateTime, genieProductDynamicData, listEmptyList, zBooleanValue, unavailableReason != null ? unavailableReason.name() : null);
    }
}
