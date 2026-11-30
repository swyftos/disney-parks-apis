package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PaymentResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderExperienceDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningShowTimeInfoDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PaymentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningFulfilledOrder;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningFulfilledOrderItem;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningFulfilledProductExperience;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderProduct;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningShowTimeInfo;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderFulfillmentResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "<init>", "()V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanningFulfillResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanningFulfillResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1563#2:76\n1634#2,2:77\n1563#2:79\n1634#2,3:80\n1636#2:83\n1563#2:84\n1634#2,3:85\n*S KotlinDebug\n*F\n+ 1 PlanningFulfillResponseMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper\n*L\n22#1:76\n22#1:77,2\n42#1:79\n42#1:80,3\n22#1:83\n61#1:84\n61#1:85,3\n*E\n"})
public final class PlanningFulfillResponseMapper implements ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> {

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
    public PlanningFulfillResponseMapper() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public PlanningOrderFulfillmentResponseDomainModel map(@NotNull PlanningOrderFulfillmentResponse input) throws NoWhenBranchMatchedException {
        String id;
        List items;
        Float total;
        Float tax;
        Float subtotal;
        PlanningOrderProductDomainModel.ProductType productType;
        LocalTime localTimeNow;
        LocalTime localTimeNow2;
        Integer showTimeDurationSeconds;
        Float pricePer;
        String facilityId;
        String productContentId;
        String productId;
        Intrinsics.checkNotNullParameter(input, "input");
        PlanningFulfilledOrder order = input.getOrder();
        if (order == null || (id = order.getId()) == null) {
            throw new IllegalStateException("Order ID is null");
        }
        PlanningFulfilledOrder order2 = input.getOrder();
        if (order2 == null || (items = order2.getItems()) == null) {
            throw new IllegalStateException("Order items are null");
        }
        List list = items;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            ArrayList arrayList2 = null;
            if (!it.hasNext()) {
                PlanningFulfilledOrder order3 = input.getOrder();
                float fFloatValue = (order3 == null || (subtotal = order3.getSubtotal()) == null) ? 0.0f : subtotal.floatValue();
                PlanningFulfilledOrder order4 = input.getOrder();
                float fFloatValue2 = (order4 == null || (tax = order4.getTax()) == null) ? 0.0f : tax.floatValue();
                PlanningFulfilledOrder order5 = input.getOrder();
                PlanningOrderDomainModel planningOrderDomainModel = new PlanningOrderDomainModel(id, arrayList, fFloatValue, fFloatValue2, (order5 == null || (total = order5.getTotal()) == null) ? 0.0f : total.floatValue());
                List paymentsUsed = input.getPaymentsUsed();
                if (paymentsUsed != null) {
                    List<PaymentResponse> list2 = paymentsUsed;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (PaymentResponse paymentResponse : list2) {
                        String issuer = paymentResponse.getIssuer();
                        String str = issuer == null ? "" : issuer;
                        Float amount = paymentResponse.getAmount();
                        float fFloatValue3 = amount != null ? amount.floatValue() : 0.0f;
                        String maskedCardNumber = paymentResponse.getMaskedCardNumber();
                        String str2 = maskedCardNumber == null ? "" : maskedCardNumber;
                        String authCode = paymentResponse.getAuthCode();
                        String str3 = authCode == null ? "" : authCode;
                        String rrn = paymentResponse.getRrn();
                        String str4 = rrn == null ? "" : rrn;
                        String displayAmount = paymentResponse.getDisplayAmount();
                        arrayList2.add(new PaymentResponseDomainModel(str, str2, str3, str4, fFloatValue3, displayAmount == null ? "" : displayAmount));
                    }
                }
                return new PlanningOrderFulfillmentResponseDomainModel(planningOrderDomainModel, arrayList2);
            }
            PlanningFulfilledOrderItem planningFulfilledOrderItem = (PlanningFulfilledOrderItem) it.next();
            String id2 = planningFulfilledOrderItem.getId();
            String str5 = id2 == null ? "" : id2;
            PlanningOrderProduct planningProduct = planningFulfilledOrderItem.getPlanningProduct();
            String str6 = (planningProduct == null || (productId = planningProduct.getProductId()) == null) ? "" : productId;
            PlanningOrderProduct planningProduct2 = planningFulfilledOrderItem.getPlanningProduct();
            String str7 = (planningProduct2 == null || (productContentId = planningProduct2.getProductContentId()) == null) ? "" : productContentId;
            PlanningOrderProduct planningProduct3 = planningFulfilledOrderItem.getPlanningProduct();
            String str8 = (planningProduct3 == null || (facilityId = planningProduct3.getFacilityId()) == null) ? "" : facilityId;
            PlanningOrderProduct planningProduct4 = planningFulfilledOrderItem.getPlanningProduct();
            float fFloatValue4 = (planningProduct4 == null || (pricePer = planningProduct4.getPricePer()) == null) ? 0.0f : pricePer.floatValue();
            PlanningOrderProduct planningProduct5 = planningFulfilledOrderItem.getPlanningProduct();
            PlanningOrderProduct.ProductType productType2 = planningProduct5 != null ? planningProduct5.getProductType() : null;
            int i2 = productType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productType2.ordinal()];
            if (i2 == -1) {
                productType = PlanningOrderProductDomainModel.ProductType.MULTI_PASS;
            } else if (i2 == 1) {
                productType = PlanningOrderProductDomainModel.ProductType.ULTIMATE;
            } else if (i2 == 2) {
                productType = PlanningOrderProductDomainModel.ProductType.INDIVIDUAL;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                productType = PlanningOrderProductDomainModel.ProductType.MULTI_PASS;
            }
            PlanningOrderProductDomainModel planningOrderProductDomainModel = new PlanningOrderProductDomainModel(str6, str7, productType, fFloatValue4, str8);
            List guestIds = planningFulfilledOrderItem.getGuestIds();
            if (guestIds == null) {
                guestIds = CollectionsKt.emptyList();
            }
            List list3 = guestIds;
            Float pricePer2 = planningFulfilledOrderItem.getPricePer();
            float fFloatValue5 = pricePer2 != null ? pricePer2.floatValue() : 0.0f;
            Float subtotal2 = planningFulfilledOrderItem.getSubtotal();
            float fFloatValue6 = subtotal2 != null ? subtotal2.floatValue() : 0.0f;
            Float total2 = planningFulfilledOrderItem.getTotal();
            float fFloatValue7 = total2 != null ? total2.floatValue() : 0.0f;
            LocalDate date = planningFulfilledOrderItem.getDate();
            List experiences = planningFulfilledOrderItem.getExperiences();
            if (experiences != null) {
                List<PlanningFulfilledProductExperience> list4 = experiences;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, i));
                for (PlanningFulfilledProductExperience planningFulfilledProductExperience : list4) {
                    String facilityId2 = planningFulfilledProductExperience.getFacilityId();
                    if (facilityId2 == null) {
                        facilityId2 = "";
                    }
                    String startDateTime = planningFulfilledProductExperience.getStartDateTime();
                    if (startDateTime == null) {
                        startDateTime = "";
                    }
                    String endDateTime = planningFulfilledProductExperience.getEndDateTime();
                    if (endDateTime == null) {
                        endDateTime = "";
                    }
                    PlanningShowTimeInfo showTimeInfo = planningFulfilledProductExperience.getShowTimeInfo();
                    if (showTimeInfo == null || (localTimeNow = showTimeInfo.getShowStartTime()) == null) {
                        localTimeNow = LocalTime.now();
                    }
                    Iterator it2 = it;
                    LocalTime localTime = localTimeNow;
                    PlanningShowTimeInfo showTimeInfo2 = planningFulfilledProductExperience.getShowTimeInfo();
                    if (showTimeInfo2 == null || (localTimeNow2 = showTimeInfo2.getShowEndTime()) == null) {
                        localTimeNow2 = LocalTime.now();
                    }
                    LocalTime localTime2 = localTimeNow2;
                    PlanningShowTimeInfo showTimeInfo3 = planningFulfilledProductExperience.getShowTimeInfo();
                    arrayList2.add(new PlanningOrderExperienceDomainModel(facilityId2, startDateTime, endDateTime, new PlanningShowTimeInfoDomainModel(localTime, localTime2, Integer.valueOf((showTimeInfo3 == null || (showTimeDurationSeconds = showTimeInfo3.getShowTimeDurationSeconds()) == null) ? 0 : showTimeDurationSeconds.intValue()))));
                    it = it2;
                }
            }
            arrayList.add(new PlanningOrderItemDomainModel(str5, date, planningOrderProductDomainModel, list3, fFloatValue5, fFloatValue6, fFloatValue7, arrayList2));
            it = it;
            i = 10;
        }
    }
}
