package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.ma.orion.services.ea.models.response.EaOrderConfiguration;
import com.disney.wdpro.ma.orion.services.ea.models.response.GpOrderConfiguration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "commerceInput", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/CommerceInput;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommerceInputMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommerceInputMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1563#2:95\n1634#2,2:96\n1563#2:98\n1634#2,3:99\n1563#2:102\n1634#2,3:103\n1563#2:107\n1634#2,3:108\n1636#2:111\n1#3:106\n*S KotlinDebug\n*F\n+ 1 OrionCommerceInputMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper\n*L\n31#1:95\n31#1:96,2\n33#1:98\n33#1:99,3\n44#1:102\n44#1:103,3\n73#1:107\n73#1:108,3\n31#1:111\n*E\n"})
public final class OrionCommerceInputMapper {
    @Inject
    public OrionCommerceInputMapper() {
    }

    @NotNull
    public final OrionBasket invoke(@NotNull com.disney.wdpro.ma.orion.services.ea.models.response.CommerceInput commerceInput) {
        EAOrderConfig eAOrderConfig;
        GPOrderConfig gPOrderConfig;
        ArrayList arrayList;
        ArrayList arrayList2;
        OrderItemConfiguration gpOrderItemConfiguration;
        OrderItem.OrderItemType orderItemTypeValueOf;
        int i;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List experiences;
        List guests;
        GpOrderConfiguration gp;
        EaOrderConfiguration ea;
        Intrinsics.checkNotNullParameter(commerceInput, "commerceInput");
        com.disney.wdpro.ma.orion.services.ea.models.response.BusinessContext businessContext = commerceInput.getBusinessContext();
        if (businessContext == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        com.disney.wdpro.ma.orion.services.ea.models.response.OrderConfiguration orderConfiguration = commerceInput.getOrderConfiguration();
        if (orderConfiguration == null || (ea = orderConfiguration.getEa()) == null) {
            eAOrderConfig = null;
        } else {
            String basketId = ea.getBasketId();
            if (basketId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            com.disney.wdpro.ma.orion.services.ea.models.response.PricingSummary pricingSummary = ea.getPricingSummary();
            Float subtotal = pricingSummary != null ? pricingSummary.getSubtotal() : null;
            if (subtotal == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            eAOrderConfig = new EAOrderConfig(basketId, new PricingSummary(subtotal.floatValue()));
        }
        com.disney.wdpro.ma.orion.services.ea.models.response.OrderConfiguration orderConfiguration2 = commerceInput.getOrderConfiguration();
        if (orderConfiguration2 == null || (gp = orderConfiguration2.getGp()) == null) {
            gPOrderConfig = null;
        } else {
            String checkoutId = gp.getCheckoutId();
            if (checkoutId == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            com.disney.wdpro.ma.orion.services.ea.models.response.PricingSummary pricingSummary2 = gp.getPricingSummary();
            Float subtotal2 = pricingSummary2 != null ? pricingSummary2.getSubtotal() : null;
            if (subtotal2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            gPOrderConfig = new GPOrderConfig(checkoutId, new PricingSummary(subtotal2.floatValue()));
        }
        OrderConfiguration orderConfiguration3 = new OrderConfiguration(eAOrderConfig, gPOrderConfig);
        List items = commerceInput.getItems();
        if (items != null) {
            List<com.disney.wdpro.ma.orion.services.ea.models.response.OrderItem> list = items;
            int i2 = 10;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (com.disney.wdpro.ma.orion.services.ea.models.response.OrderItem orderItem : list) {
                com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration = orderItem.getConfiguration();
                if (configuration == null || (guests = configuration.getGuests()) == null) {
                    arrayList2 = null;
                } else {
                    List<com.disney.wdpro.ma.orion.services.ea.models.response.GuestIdentifier> list2 = guests;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i2));
                    for (com.disney.wdpro.ma.orion.services.ea.models.response.GuestIdentifier guestIdentifier : list2) {
                        String value = guestIdentifier.getValue();
                        if (value == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        String type = guestIdentifier.getType();
                        if (type == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        arrayList2.add(new GuestIdentifier(value, type));
                    }
                }
                if (arrayList2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (eAOrderConfig != null) {
                    com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration2 = orderItem.getConfiguration();
                    if (configuration2 == null || (experiences = configuration2.getExperiences()) == null) {
                        arrayList4 = null;
                    } else {
                        List<com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfigurationExperience> list3 = experiences;
                        arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, i2));
                        for (com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfigurationExperience orderItemConfigurationExperience : list3) {
                            com.disney.wdpro.ma.orion.services.ea.models.response.ExperienceIdWrapper experience = orderItemConfigurationExperience.getExperience();
                            String id = experience != null ? experience.getId() : null;
                            if (id == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            com.disney.wdpro.ma.orion.services.ea.models.response.ExperienceIdWrapper experience2 = orderItemConfigurationExperience.getExperience();
                            String type2 = experience2 != null ? experience2.getType() : null;
                            if (type2 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            ExperienceIdWrapper experienceIdWrapper = new ExperienceIdWrapper(id, type2);
                            com.disney.wdpro.ma.orion.services.ea.models.response.ParkIdWrapper park = orderItemConfigurationExperience.getPark();
                            String id2 = park != null ? park.getId() : null;
                            if (id2 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            arrayList4.add(new OrderItemConfigurationExperience(experienceIdWrapper, new ParkIdWrapper(id2)));
                        }
                    }
                    if (arrayList4 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration3 = orderItem.getConfiguration();
                    LocalDate startDate = configuration3 != null ? configuration3.getStartDate() : null;
                    if (startDate == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration4 = orderItem.getConfiguration();
                    LocalTime startTime = configuration4 != null ? configuration4.getStartTime() : null;
                    if (startTime == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration5 = orderItem.getConfiguration();
                    LocalTime endTime = configuration5 != null ? configuration5.getEndTime() : null;
                    if (endTime == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    gpOrderItemConfiguration = new OrderItemConfiguration.EaOrderItemConfiguration(arrayList2, arrayList4, startDate, startTime, endTime);
                } else {
                    if (gPOrderConfig == null) {
                        throw new IllegalStateException("No item config found");
                    }
                    com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemConfiguration configuration6 = orderItem.getConfiguration();
                    LocalDate validityDate = configuration6 != null ? configuration6.getValidityDate() : null;
                    if (validityDate == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    gpOrderItemConfiguration = new OrderItemConfiguration.GpOrderItemConfiguration(arrayList2, validityDate);
                }
                OrderItemConfiguration orderItemConfiguration = gpOrderItemConfiguration;
                com.disney.wdpro.ma.orion.services.ea.models.response.OrderItem.Type type3 = orderItem.getType();
                if (type3 == null || (orderItemTypeValueOf = OrderItem.OrderItemType.valueOf(type3.name())) == null) {
                    orderItemTypeValueOf = OrderItem.OrderItemType.UNKNOWN;
                }
                OrderItem.OrderItemType orderItemType = orderItemTypeValueOf;
                com.disney.wdpro.ma.orion.services.ea.models.response.ProductIdWrapper productId = orderItem.getProductId();
                String value2 = productId != null ? productId.getValue() : null;
                if (value2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                ProductIdWrapper productIdWrapper = new ProductIdWrapper(value2);
                String quantity = orderItem.getQuantity();
                if (quantity == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String price = orderItem.getPrice();
                if (price == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                List partyMix = orderItem.getPartyMix();
                if (partyMix != null) {
                    List<com.disney.wdpro.ma.orion.services.ea.models.response.PartyMix> list4 = partyMix;
                    i = 10;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    for (com.disney.wdpro.ma.orion.services.ea.models.response.PartyMix partyMix2 : list4) {
                        com.disney.wdpro.ma.orion.services.ea.models.response.PartyMix.AgeGroup ageGroup = partyMix2.getAgeGroup();
                        if (ageGroup == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        String string = ageGroup.toString();
                        Integer quantity2 = partyMix2.getQuantity();
                        if (quantity2 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        arrayList6.add(new PartyMix(string, quantity2.intValue()));
                    }
                    arrayList3 = arrayList6;
                } else {
                    i = 10;
                    arrayList3 = null;
                }
                if (arrayList3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                arrayList5.add(new OrderItem(orderItemType, productIdWrapper, quantity, price, arrayList3, orderItemConfiguration));
                i2 = i;
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String destinationId = businessContext.getDestinationId();
        if (destinationId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String storeId = businessContext.getStoreId();
        if (storeId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String salesFlow = businessContext.getSalesFlow();
        if (salesFlow != null) {
            return new OrionBasket(new BasketWrapper(new CommerceInput(orderConfiguration3, arrayList, new BusinessContext(destinationId, storeId, salesFlow))));
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
