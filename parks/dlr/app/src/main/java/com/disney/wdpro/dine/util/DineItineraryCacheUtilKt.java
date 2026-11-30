package com.disney.wdpro.dine.util;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.ItineraryCacheDiningModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.DiningItemExtKt;
import com.disney.wdpro.dine.mvvm.common.model.DiningOrderAddOnsUtil;
import com.disney.wdpro.dine.mvvm.common.model.FinderItemUtils;
import com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestSelectionModel;
import com.disney.wdpro.dine.service.manager.SubmitDineOrderModel;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.disney.wdpro.service.model.dining.Prepaid;
import com.disney.wdpro.service.model.dining.PrepaidAgeGroupType;
import com.disney.wdpro.service.model.dining.Pricing;
import com.disney.wdpro.service.model.dining.addons.DiningItemAddOns;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.service.model.itinerary.Allergy;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.Link;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.itinerary.SpecialRequest;
import com.disney.wdpro.service.model.itinerary.SpecialRequestType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001\u001a\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u001a0\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u001a&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002\u001a\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 \u001a\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 \u001a\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(\"\u0016\u0010\u0000\u001a\u00020\u00018\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006)"}, d2 = {"TYPE_DINING", "", "getTYPE_DINING$annotations", "()V", "createDiningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "model", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/ItineraryCacheDiningModel;", "diningAsset", "updatePartyInDiningItem", "diningItem", "newParty", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "createUpdatedDiningItem", "confirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "modifySession", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", DineConstants.PARTICIPANTS, "modifyFlowAddOns", "Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "appendDiningAssetInDinningItem", "originalDiningItem", "addDiningAsset", "", "builder", "Lcom/disney/wdpro/service/model/dining/DiningItem$Builder;", "createAllergies", "", "Lcom/disney/wdpro/service/model/itinerary/Allergy;", "specialRequestsModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "createSpecialRequests", "Lcom/disney/wdpro/service/model/itinerary/SpecialRequest;", "createPrepaid", "Lcom/disney/wdpro/service/model/dining/Prepaid;", "isPrepaid", "", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineItineraryCacheUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineItineraryCacheUtil.kt\ncom/disney/wdpro/dine/util/DineItineraryCacheUtilKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n37#2,2:274\n777#3:276\n873#3,2:277\n1915#3,2:279\n777#3:281\n873#3,2:282\n1915#3,2:284\n1915#3,2:287\n1#4:286\n*S KotlinDebug\n*F\n+ 1 DineItineraryCacheUtil.kt\ncom/disney/wdpro/dine/util/DineItineraryCacheUtilKt\n*L\n31#1:274,2\n221#1:276\n221#1:277,2\n221#1:279,2\n229#1:281\n229#1:282,2\n229#1:284,2\n248#1:287,2\n*E\n"})
public final class DineItineraryCacheUtilKt {

    @NotNull
    public static final String TYPE_DINING = ";type=DINING";

    private static final void addDiningAsset(DiningItem.Builder builder, String str, ModifySession modifySession) {
        if (str != null) {
            builder.setDiningAsset(str);
            return;
        }
        if ((modifySession != null ? modifySession.getDiningAsset() : null) != null) {
            builder.setDiningAsset(modifySession.getDiningAsset());
        } else {
            builder.setDiningAsset(DiningItemExtKt.TABLE_SERVICES);
        }
    }

    static /* synthetic */ void addDiningAsset$default(DiningItem.Builder builder, String str, ModifySession modifySession, int i, Object obj) {
        if ((i & 4) != 0) {
            modifySession = null;
        }
        addDiningAsset(builder, str, modifySession);
    }

    @NotNull
    public static final DiningItem appendDiningAssetInDinningItem(@NotNull DiningItem diningItem, @Nullable String str) {
        Intrinsics.checkNotNullParameter(diningItem, "originalDiningItem");
        DiningItem.Builder builder = new DiningItem.Builder();
        addDiningAsset$default(builder, str, null, 4, null);
        builder.confirmationNumber(diningItem.getConfirmationNumber()).isPreOrderEligible(diningItem.isPreOrderEligible()).addOns(diningItem.getAddOns()).hasSpecialRequests(diningItem.isHasSpecialRequests()).hasAllergies(diningItem.isHasAllergies()).allergies(diningItem.getAllergies()).specialRequests(diningItem.getSpecialRequests()).setPrepaid(diningItem.getPrepaid()).mealPeriod(diningItem.getMealPeriod()).dineEvent(diningItem.getDineEvent()).creditCardGuaranteed(diningItem.isCreditCardGuaranteed()).facilityName(diningItem.getFacilityName()).facilityId(diningItem.getFacilityId()).resortArea(diningItem.getResortArea()).land(diningItem.getLand()).location(diningItem.getLocation()).setFacilityAvatarUrl(diningItem.getFacilityAvatarUrl()).linkModels(diningItem.getLinkModels()).id(diningItem.getId()).type(diningItem.getType()).partyMix(diningItem.getPartyMix()).guests(diningItem.getGuests()).manageable(diningItem.isManageable()).ownerId(diningItem.getOwnerId()).startDateTime(diningItem.getStartDateTime()).endDateTime(diningItem.getEndDateTime()).build();
        DiningItem diningItemBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(diningItemBuild, "build(...)");
        return diningItemBuild;
    }

    @NotNull
    public static final List<Allergy> createAllergies(@Nullable SpecialRequestsModel specialRequestsModel) {
        List<SpecialRequestSelectionModel> dietaryRequests;
        ArrayList arrayList = new ArrayList();
        if (specialRequestsModel != null && (dietaryRequests = specialRequestsModel.getDietaryRequests()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : dietaryRequests) {
                SpecialRequestSelectionModel specialRequestSelectionModel = (SpecialRequestSelectionModel) obj;
                if (specialRequestSelectionModel.isPreSelected() || specialRequestSelectionModel.isSelected()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Allergy allergyBuild = new Allergy.Builder(new ItineraryDTO.AllergyDTO()).code(((SpecialRequestSelectionModel) it.next()).getName()).build();
                Intrinsics.checkNotNullExpressionValue(allergyBuild, "build(...)");
                arrayList.add(allergyBuild);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final DiningItem createDiningItem(@NotNull ItineraryCacheDiningModel itineraryCacheDiningModel, @Nullable String str) {
        Intrinsics.checkNotNullParameter(itineraryCacheDiningModel, "model");
        SubmitDineOrderModel submitDineOrderModel = itineraryCacheDiningModel.getSubmitDineOrderModel();
        if (submitDineOrderModel == null) {
            return null;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(submitDineOrderModel.getGuest());
        spreadBuilder.addSpread(submitDineOrderModel.getParticipants().toArray(new Guest[0]));
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(spreadBuilder.toArray(new Guest[spreadBuilder.size()]));
        DiningItem.Builder builder = new DiningItem.Builder();
        DiningOrderAddOns diningOrderAddOns = itineraryCacheDiningModel.getDiningOrderAddOns();
        if (diningOrderAddOns != null) {
            builder.addOns(DiningOrderAddOnsUtil.toDiningItemAddOns(diningOrderAddOns));
        }
        addDiningAsset$default(builder, str, null, 4, null);
        Map<String, Link> confirmationLinks = itineraryCacheDiningModel.getConfirmationLinks();
        if (confirmationLinks != null) {
            builder.linkModels(confirmationLinks);
        }
        DiningItem.Builder builderConfirmationNumber = builder.confirmationNumber(itineraryCacheDiningModel.getConfirmationNumber());
        DineOrderConfirmation.PreOrder preOrder = itineraryCacheDiningModel.getPreOrder();
        builderConfirmationNumber.isPreOrderEligible(preOrder != null ? preOrder.isEligible() : false).allergies(itineraryCacheDiningModel.getAllergies()).specialRequests(itineraryCacheDiningModel.getSpecialRequests()).setPrepaid(itineraryCacheDiningModel.getPrepaid()).mealPeriod(submitDineOrderModel.getMealPeriodMealType()).dineEvent(itineraryCacheDiningModel.getDineEventFacilityId()).creditCardGuaranteed(Intrinsics.areEqual(submitDineOrderModel.getIsPrepaymentRequired(), Boolean.FALSE)).land(submitDineOrderModel.getFacilityLandArea()).facilityId(submitDineOrderModel.getFacilityId()).facilityName(submitDineOrderModel.getFacilityName()).setFacilityAvatarUrl(submitDineOrderModel.getFacilityImageUrl()).location(submitDineOrderModel.getFacilityParkName()).startDateTime(submitDineOrderModel.getOrderDateTime()).manageable(true).type(submitDineOrderModel.getOrderItemType()).id(itineraryCacheDiningModel.getConfirmationNumber() + TYPE_DINING).ownerId(submitDineOrderModel.getGuest().getXid()).guests(arrayListArrayListOf).partyMix(new PartyMix.Builder().adult(submitDineOrderModel.getPartySize()).build());
        return builder.build();
    }

    public static /* synthetic */ DiningItem createDiningItem$default(ItineraryCacheDiningModel itineraryCacheDiningModel, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return createDiningItem(itineraryCacheDiningModel, str);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    @NotNull
    public static final Prepaid createPrepaid(boolean z, @Nullable DiningItemsOrder diningItemsOrder) {
        DiningItemsOrder.DiningItemsOrderPricing pricing;
        List<DiningItemsOrder.DiningItemsOrderPricing.LineItem> lineItems;
        String total;
        String subtotal;
        DiningItemsOrder.DiningItemsOrderPricing pricing2;
        Pricing totalPrice;
        String total2;
        DiningItemsOrder.DiningItemsOrderPricing pricing3;
        Pricing totalPrice2;
        String gratuity;
        DiningItemsOrder.DiningItemsOrderPricing pricing4;
        Pricing totalPrice3;
        String tax;
        DiningItemsOrder.DiningItemsOrderPricing pricing5;
        Pricing totalPrice4;
        String subtotal2;
        DiningItemsOrder.DiningItemsOrderPricing pricing6;
        Pricing totalPrice5;
        Prepaid.Builder builder = new Prepaid.Builder(new ItineraryDTO.PrepaidDTO());
        ArrayList arrayList = new ArrayList();
        if (z) {
            builder.currency((diningItemsOrder == null || (pricing6 = diningItemsOrder.getPricing()) == null || (totalPrice5 = pricing6.getTotalPrice()) == null) ? null : totalPrice5.getCurrency());
            if (diningItemsOrder != null && (pricing5 = diningItemsOrder.getPricing()) != null && (totalPrice4 = pricing5.getTotalPrice()) != null && (subtotal2 = totalPrice4.getSubtotal()) != null) {
                builder.subTotal(Float.parseFloat(subtotal2));
            }
            if (diningItemsOrder != null && (pricing4 = diningItemsOrder.getPricing()) != null && (totalPrice3 = pricing4.getTotalPrice()) != null && (tax = totalPrice3.getTax()) != null) {
                builder.tax(Float.parseFloat(tax));
            }
            if (diningItemsOrder != null && (pricing3 = diningItemsOrder.getPricing()) != null && (totalPrice2 = pricing3.getTotalPrice()) != null && (gratuity = totalPrice2.getGratuity()) != null) {
                builder.gratuity(Float.parseFloat(gratuity));
            }
            if (diningItemsOrder != null && (pricing2 = diningItemsOrder.getPricing()) != null && (totalPrice = pricing2.getTotalPrice()) != null && (total2 = totalPrice.getTotal()) != null) {
                builder.total(Float.parseFloat(total2));
            }
            if (diningItemsOrder != null && (pricing = diningItemsOrder.getPricing()) != null && (lineItems = pricing.getLineItems()) != null) {
                for (DiningItemsOrder.DiningItemsOrderPricing.LineItem lineItem : lineItems) {
                    Prepaid.Item.Builder builder2 = new Prepaid.Item.Builder(new ItineraryDTO.DineInnerItemDTO());
                    String type = lineItem.getType();
                    if (type == null) {
                        builder2.ageGroup(PrepaidAgeGroupType.OTHER);
                    } else {
                        int iHashCode = type.hashCode();
                        if (iHashCode != -1184183706) {
                            if (iHashCode != 92676538) {
                                if (iHashCode == 94631196 && type.equals(DineConstants.KEY_TYPE_PERSON_CHILD)) {
                                    builder2.ageGroup(PrepaidAgeGroupType.CHILD);
                                } else {
                                    builder2.ageGroup(PrepaidAgeGroupType.OTHER);
                                }
                            } else if (type.equals(DineConstants.KEY_TYPE_PERSON_ADULT)) {
                                builder2.ageGroup(PrepaidAgeGroupType.ADULT);
                            } else {
                                builder2.ageGroup(PrepaidAgeGroupType.OTHER);
                            }
                        } else if (type.equals(DineConstants.KEY_TYPE_PERSON_INFANT)) {
                            builder2.ageGroup(PrepaidAgeGroupType.INFANT);
                        } else {
                            builder2.ageGroup(PrepaidAgeGroupType.OTHER);
                        }
                    }
                    builder2.quantity(lineItem.getQuantity());
                    Pricing extendedPrice = lineItem.getExtendedPrice();
                    if (extendedPrice != null && (subtotal = extendedPrice.getSubtotal()) != null) {
                        builder2.subTotal(Float.parseFloat(subtotal));
                    }
                    Pricing extendedPrice2 = lineItem.getExtendedPrice();
                    if (extendedPrice2 != null && (total = extendedPrice2.getTotal()) != null) {
                        builder2.total(Float.parseFloat(total));
                    }
                    Prepaid.Item itemBuild = builder2.build();
                    Intrinsics.checkNotNullExpressionValue(itemBuild, "build(...)");
                    arrayList.add(itemBuild);
                }
            }
        }
        builder.items(arrayList);
        Prepaid prepaidBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(prepaidBuild, "build(...)");
        return prepaidBuild;
    }

    @NotNull
    public static final List<SpecialRequest> createSpecialRequests(@Nullable SpecialRequestsModel specialRequestsModel) {
        List<SpecialRequestSelectionModel> accessibilityRequests;
        ArrayList arrayList = new ArrayList();
        if (specialRequestsModel != null && (accessibilityRequests = specialRequestsModel.getAccessibilityRequests()) != null) {
            ArrayList<SpecialRequestSelectionModel> arrayList2 = new ArrayList();
            for (Object obj : accessibilityRequests) {
                SpecialRequestSelectionModel specialRequestSelectionModel = (SpecialRequestSelectionModel) obj;
                if (specialRequestSelectionModel.isPreSelected() || specialRequestSelectionModel.isSelected()) {
                    arrayList2.add(obj);
                }
            }
            for (SpecialRequestSelectionModel specialRequestSelectionModel2 : arrayList2) {
                SpecialRequest specialRequestBuild = new SpecialRequest.Builder(new ItineraryDTO.SpecialRequestDTO()).code(specialRequestSelectionModel2.getId()).name(specialRequestSelectionModel2.getName()).type(SpecialRequestType.GUEST_REQUEST).build();
                Intrinsics.checkNotNullExpressionValue(specialRequestBuild, "build(...)");
                arrayList.add(specialRequestBuild);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final DiningItem createUpdatedDiningItem(@NotNull DineConfirmModel dineConfirmModel, @NotNull ModifySession modifySession, @NotNull List<? extends Guest> list, @Nullable ModifyFlowAddOnsModel modifyFlowAddOnsModel) {
        Intrinsics.checkNotNullParameter(dineConfirmModel, "confirmModel");
        Intrinsics.checkNotNullParameter(modifySession, "modifySession");
        Intrinsics.checkNotNullParameter(list, DineConstants.PARTICIPANTS);
        x finderItem = modifySession.getFinderItem();
        DiningItem diningItem = modifySession.getDiningItem();
        DiningOrder diningOrder = dineConfirmModel.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        DiningOrderItem item = diningOrder.getItem();
        DiningItem.Builder builder = new DiningItem.Builder();
        if (modifyFlowAddOnsModel != null) {
            builder.addOns(modifyFlowAddOnsModel.toDiningItemAddOns());
        }
        ExplorerDiningProduct selectedProduct = dineConfirmModel.getSelectedProduct();
        addDiningAsset(builder, selectedProduct != null ? selectedProduct.getId() : null, modifySession);
        builder.confirmationNumber(diningItem.getConfirmationNumber()).isPreOrderEligible(diningItem.isPreOrderEligible()).hasSpecialRequests(diningItem.isHasSpecialRequests()).hasAllergies(diningItem.isHasAllergies()).setPrepaid(diningItem.getPrepaid()).allergies(diningItem.getAllergies()).specialRequests(diningItem.getSpecialRequests()).mealPeriod(dineConfirmModel.getSelectedMealType()).dineEvent(diningItem.getDineEvent()).creditCardGuaranteed(diningItem.isCreditCardGuaranteed()).facilityName(dineConfirmModel.getReservationName()).facilityId(finderItem.getId()).resortArea(finderItem.getAncestorResortArea()).land(FinderItemUtils.getAncestorLandOrEmpty(finderItem)).location(FinderItemUtils.getAncestorParkOrEmpty(finderItem)).setFacilityAvatarUrl(finderItem.S0()).linkModels(diningItem.getLinkModels()).id(diningItem.getConfirmationNumber() + TYPE_DINING).type(diningItem.getType()).partyMix(new PartyMix.Builder().adult(item.getPartySize()).build()).guests(list).manageable(diningItem.isManageable()).ownerId(diningItem.getOwnerId()).startDateTime(item.getReservationDateTime());
        DiningItem diningItemBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(diningItemBuild, "build(...)");
        return diningItemBuild;
    }

    public static /* synthetic */ void getTYPE_DINING$annotations() {
    }

    @NotNull
    public static final DiningItem updatePartyInDiningItem(@NotNull DiningItem diningItem, @NotNull List<? extends Guest> list) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(list, "newParty");
        if (list.isEmpty()) {
            return diningItem;
        }
        DiningItem.Builder builder = new DiningItem.Builder();
        String diningAsset = diningItem.getDiningAsset();
        if (diningAsset != null) {
            builder.setDiningAsset(diningAsset);
        }
        DiningItemAddOns addOns = diningItem.getAddOns();
        if (addOns != null) {
            builder.addOns(addOns);
        }
        addDiningAsset$default(builder, diningItem.getDiningAsset(), null, 4, null);
        builder.confirmationNumber(diningItem.getConfirmationNumber()).isPreOrderEligible(diningItem.isPreOrderEligible()).hasSpecialRequests(diningItem.isHasSpecialRequests()).hasAllergies(diningItem.isHasAllergies()).allergies(diningItem.getAllergies()).specialRequests(diningItem.getSpecialRequests()).setPrepaid(diningItem.getPrepaid()).mealPeriod(diningItem.getMealPeriod()).dineEvent(diningItem.getDineEvent()).creditCardGuaranteed(diningItem.isCreditCardGuaranteed()).facilityName(diningItem.getFacilityName()).facilityId(diningItem.getFacilityId()).resortArea(diningItem.getResortArea()).setFacilityAvatarUrl(diningItem.getFacilityAvatarUrl()).land(diningItem.getLand()).linkModels(diningItem.getLinkModels()).partyMix(diningItem.getPartyMix()).id(diningItem.getConfirmationNumber() + TYPE_DINING).type(diningItem.getType()).startDateTime(diningItem.getStartDateTime()).manageable(diningItem.isManageable()).ownerId(diningItem.getOwnerId()).guests(list);
        DiningItem diningItemBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(diningItemBuild, "build(...)");
        return diningItemBuild;
    }
}
