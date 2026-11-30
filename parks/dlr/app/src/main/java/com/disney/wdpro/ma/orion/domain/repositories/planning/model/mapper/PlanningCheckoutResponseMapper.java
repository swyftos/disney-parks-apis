package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PaymentSessionDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PaymentSession;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrder;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderItem;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderProduct;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningCheckoutResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "<init>", "()V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanningCheckoutResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanningCheckoutResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1563#2:59\n1634#2,3:60\n*S KotlinDebug\n*F\n+ 1 PlanningCheckoutResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper\n*L\n21#1:59\n21#1:60,3\n*E\n"})
public final class PlanningCheckoutResponseMapper implements ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanningOrderProduct.ProductType.values().length];
            try {
                iArr[PlanningOrderProduct.ProductType.ULTIMATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanningOrderProduct.ProductType.INDIVIDUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanningOrderProduct.ProductType.MULTI_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PlanningCheckoutResponseMapper() {
    }

    @NotNull
    public PlanningCheckoutResponseDomainModel map(@NotNull PlanningCheckoutResponse input) throws IllegalStateException {
        String id;
        List items;
        Float total;
        Float tax;
        Float subtotal;
        PlanningOrderProductDomainModel.ProductType productType;
        Float pricePer;
        String facilityId;
        String productContentId;
        String productId;
        Intrinsics.checkNotNullParameter(input, "input");
        PlanningOrder order = input.getOrder();
        if (order == null || (id = order.getId()) == null) {
            throw new IllegalStateException("Order ID is null");
        }
        PlanningOrder order2 = input.getOrder();
        if (order2 == null || (items = order2.getItems()) == null) {
            throw new IllegalStateException("Order items are null");
        }
        List list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            float fFloatValue = 0.0f;
            if (!it.hasNext()) {
                PlanningOrder order3 = input.getOrder();
                float fFloatValue2 = (order3 == null || (subtotal = order3.getSubtotal()) == null) ? 0.0f : subtotal.floatValue();
                PlanningOrder order4 = input.getOrder();
                float fFloatValue3 = (order4 == null || (tax = order4.getTax()) == null) ? 0.0f : tax.floatValue();
                PlanningOrder order5 = input.getOrder();
                if (order5 != null && (total = order5.getTotal()) != null) {
                    fFloatValue = total.floatValue();
                }
                PlanningOrderDomainModel planningOrderDomainModel = new PlanningOrderDomainModel(id, arrayList, fFloatValue2, fFloatValue3, fFloatValue);
                PaymentSession paymentSession = input.getPaymentSession();
                if (paymentSession == null) {
                    throw new IllegalStateException("Payment session is null");
                }
                String clientId = paymentSession.getClientId();
                if (clientId == null) {
                    clientId = "";
                }
                String hmacToken = paymentSession.getHmacToken();
                if (hmacToken == null) {
                    hmacToken = "";
                }
                Integer hmacVersion = paymentSession.getHmacVersion();
                int iIntValue = hmacVersion != null ? hmacVersion.intValue() : 0;
                String sessionToken = paymentSession.getSessionToken();
                return new PlanningCheckoutResponseDomainModel(planningOrderDomainModel, new PaymentSessionDomainModel(clientId, sessionToken != null ? sessionToken : "", hmacToken, iIntValue));
            }
            PlanningOrderItem planningOrderItem = (PlanningOrderItem) it.next();
            String id2 = planningOrderItem.getId();
            String str = id2 == null ? "" : id2;
            PlanningOrderProduct planningProduct = planningOrderItem.getPlanningProduct();
            String str2 = (planningProduct == null || (productId = planningProduct.getProductId()) == null) ? "" : productId;
            PlanningOrderProduct planningProduct2 = planningOrderItem.getPlanningProduct();
            String str3 = (planningProduct2 == null || (productContentId = planningProduct2.getProductContentId()) == null) ? "" : productContentId;
            PlanningOrderProduct planningProduct3 = planningOrderItem.getPlanningProduct();
            String str4 = (planningProduct3 == null || (facilityId = planningProduct3.getFacilityId()) == null) ? "" : facilityId;
            PlanningOrderProduct planningProduct4 = planningOrderItem.getPlanningProduct();
            float fFloatValue4 = (planningProduct4 == null || (pricePer = planningProduct4.getPricePer()) == null) ? 0.0f : pricePer.floatValue();
            PlanningOrderProduct planningProduct5 = planningOrderItem.getPlanningProduct();
            PlanningOrderProduct.ProductType productType2 = planningProduct5 != null ? planningProduct5.getProductType() : null;
            int i = productType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productType2.ordinal()];
            if (i == 1) {
                productType = PlanningOrderProductDomainModel.ProductType.ULTIMATE;
            } else if (i == 2) {
                productType = PlanningOrderProductDomainModel.ProductType.INDIVIDUAL;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("Unknown product type");
                }
                productType = PlanningOrderProductDomainModel.ProductType.MULTI_PASS;
            }
            PlanningOrderProductDomainModel planningOrderProductDomainModel = new PlanningOrderProductDomainModel(str2, str3, productType, fFloatValue4, str4);
            List guestIds = planningOrderItem.getGuestIds();
            if (guestIds == null) {
                guestIds = CollectionsKt.emptyList();
            }
            List list2 = guestIds;
            Float pricePer2 = planningOrderItem.getPricePer();
            float fFloatValue5 = pricePer2 != null ? pricePer2.floatValue() : 0.0f;
            Float subtotal2 = planningOrderItem.getSubtotal();
            float fFloatValue6 = subtotal2 != null ? subtotal2.floatValue() : 0.0f;
            LocalDate productDate = planningOrderItem.getProductDate();
            Float total2 = planningOrderItem.getTotal();
            if (total2 != null) {
                fFloatValue = total2.floatValue();
            }
            arrayList.add(new PlanningOrderItemDomainModel(str, productDate, planningOrderProductDomainModel, list2, fFloatValue5, fFloatValue6, fFloatValue, null));
        }
    }
}
