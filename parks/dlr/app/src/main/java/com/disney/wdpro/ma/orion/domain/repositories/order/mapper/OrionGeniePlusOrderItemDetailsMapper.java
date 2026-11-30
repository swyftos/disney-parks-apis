package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.guest.mapper.OrionGuestServiceModelToOrionGuestMapper;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemProduct;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemResource;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderItemDetailsMapper;", "", "guestsMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;)V", "getGuestsMapper", "()Lcom/disney/wdpro/ma/orion/domain/repositories/guest/mapper/OrionGuestServiceModelToOrionGuestMapper;", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "orderItem", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderItemResource;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusOrderItemDetailsMapper {

    @NotNull
    private final OrionGuestServiceModelToOrionGuestMapper guestsMapper;

    @Inject
    public OrionGeniePlusOrderItemDetailsMapper(@NotNull OrionGuestServiceModelToOrionGuestMapper orionGuestServiceModelToOrionGuestMapper) {
        Intrinsics.checkNotNullParameter(orionGuestServiceModelToOrionGuestMapper, "guestsMapper");
        this.guestsMapper = orionGuestServiceModelToOrionGuestMapper;
    }

    @NotNull
    public final OrionGuestServiceModelToOrionGuestMapper getGuestsMapper() {
        return this.guestsMapper;
    }

    @NotNull
    public final OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails invoke(@NotNull OrderItemResource orderItem) {
        Float pricePer;
        Intrinsics.checkNotNullParameter(orderItem, "orderItem");
        String orderItemId = orderItem.getOrderItemId();
        if (orderItemId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrderItemProduct product = orderItem.getProduct();
        String strValueOf = null;
        String productId = product != null ? product.getProductId() : null;
        if (productId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrderItemProduct product2 = orderItem.getProduct();
        String productContentId = product2 != null ? product2.getProductContentId() : null;
        if (productContentId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrderItemProduct product3 = orderItem.getProduct();
        String productDisplayName = product3 != null ? product3.getProductDisplayName() : null;
        if (productDisplayName == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrderItemProduct product4 = orderItem.getProduct();
        if (product4 != null && (pricePer = product4.getPricePer()) != null) {
            strValueOf = String.valueOf(pricePer.floatValue());
        }
        String str = strValueOf;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        LocalDate productDate = orderItem.getProductDate();
        if (productDate == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String displayTotalPrice = orderItem.getDisplayTotalPrice();
        if (displayTotalPrice == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        List guests = orderItem.getGuests();
        if (guests == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String warningStatus = orderItem.getWarningStatus();
        String displaySubTotal = orderItem.getDisplaySubTotal();
        if (displaySubTotal != null) {
            return new OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails(orderItemId, productId, productContentId, productDisplayName, str, productDate, displayTotalPrice, displaySubTotal, guests, warningStatus);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
