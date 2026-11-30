package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionCommerceInputMapper;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionPaymentsSession;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionUiNumber;
import com.disney.wdpro.ma.orion.services.ea.models.response.CommerceInput;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItems;
import com.disney.wdpro.ma.orion.services.ea.models.response.PaymentSession;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusV2CheckoutResponseMapper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "commerceInputMapper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderCheckoutResponse;", "checkoutResponse", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "invoke", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderCheckoutResponse;)Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "Lcom/disney/wdpro/commons/x;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2CheckoutResponseMapper {

    @NotNull
    private final OrionCommerceInputMapper commerceInputMapper;

    @NotNull
    private final x time;

    @Inject
    public OrionGeniePlusV2CheckoutResponseMapper(@NotNull OrionCommerceInputMapper orionCommerceInputMapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionCommerceInputMapper, "commerceInputMapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.commerceInputMapper = orionCommerceInputMapper;
        this.time = xVar;
    }

    @NotNull
    public final OrionOrderInformation invoke(@NotNull OrderCheckoutResponse checkoutResponse) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(checkoutResponse, "checkoutResponse");
        OrderWithItems order = checkoutResponse.getOrder();
        if (order == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        PaymentSession paymentSession = checkoutResponse.getPaymentSession();
        if (paymentSession == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String id = order.getId();
        if (id == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Float taxDue = order.getTaxDue();
        if (taxDue == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue = taxDue.floatValue();
        String displayTaxDue = order.getDisplayTaxDue();
        if (displayTaxDue == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber = new OrionUiNumber(fFloatValue, displayTaxDue);
        Float subTotal = order.getSubTotal();
        if (subTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue2 = subTotal.floatValue();
        String displaySubTotal = order.getDisplaySubTotal();
        if (displaySubTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber2 = new OrionUiNumber(fFloatValue2, displaySubTotal);
        Float total = order.getTotal();
        if (total == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue3 = total.floatValue();
        String displayTotal = order.getDisplayTotal();
        if (displayTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber3 = new OrionUiNumber(fFloatValue3, displayTotal);
        OrionCommerceInputMapper orionCommerceInputMapper = this.commerceInputMapper;
        CommerceInput commerceInput = checkoutResponse.getCommerceInput();
        if (commerceInput == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionBasket orionBasketInvoke = orionCommerceInputMapper.invoke(commerceInput);
        String clientId = paymentSession.getClientId();
        if (clientId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String sessionToken = paymentSession.getSessionToken();
        if (sessionToken == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String hmacToken = paymentSession.getHmacToken();
        if (hmacToken == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Integer hmacVersion = paymentSession.getHmacVersion();
        String strValueOf = hmacVersion != null ? String.valueOf(hmacVersion.intValue()) : null;
        if (strValueOf != null) {
            return new OrionOrderInformation(id, orionUiNumber, orionUiNumber2, orionUiNumber3, null, orionBasketInvoke, null, new OrionPaymentsSession(clientId, sessionToken, hmacToken, strValueOf), TimeExtensionsKt.toLocalDateTime(this.time));
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
