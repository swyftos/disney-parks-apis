package com.disney.wdpro.ma.orion.domain.repositories.pam.payment;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionCommerceInputMapper;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionPaymentsSession;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionUiNumber;
import com.disney.wdpro.ma.orion.services.ea.models.response.Basket;
import com.disney.wdpro.ma.orion.services.ea.models.response.CommerceInput;
import com.disney.wdpro.ma.orion.services.ea.models.response.Order;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PaymentSession;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/pam/payment/OrionOrderInformationFromOrderResponseMapper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "commerceInputMapper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "orderResponse", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "invoke", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;)Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "Lcom/disney/wdpro/commons/x;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOrderInformationFromOrderResponseMapper {

    @NotNull
    private final OrionCommerceInputMapper commerceInputMapper;

    @NotNull
    private final x time;

    @Inject
    public OrionOrderInformationFromOrderResponseMapper(@NotNull OrionCommerceInputMapper orionCommerceInputMapper, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(orionCommerceInputMapper, "commerceInputMapper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.commerceInputMapper = orionCommerceInputMapper;
        this.time = xVar;
    }

    @NotNull
    public final OrionOrderInformation invoke(@NotNull OrderResponse orderResponse) throws IllegalArgumentException {
        Integer hmacVersion;
        Intrinsics.checkNotNullParameter(orderResponse, "orderResponse");
        Order order = orderResponse.getOrder();
        String strValueOf = null;
        String id = order != null ? order.getId() : null;
        if (id == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Order order2 = orderResponse.getOrder();
        Float taxDue = order2 != null ? order2.getTaxDue() : null;
        if (taxDue == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue = taxDue.floatValue();
        Order order3 = orderResponse.getOrder();
        String displayTaxDue = order3 != null ? order3.getDisplayTaxDue() : null;
        if (displayTaxDue == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber = new OrionUiNumber(fFloatValue, displayTaxDue);
        Order order4 = orderResponse.getOrder();
        Float subTotal = order4 != null ? order4.getSubTotal() : null;
        if (subTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue2 = subTotal.floatValue();
        Order order5 = orderResponse.getOrder();
        String displaySubTotal = order5 != null ? order5.getDisplaySubTotal() : null;
        if (displaySubTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber2 = new OrionUiNumber(fFloatValue2, displaySubTotal);
        Order order6 = orderResponse.getOrder();
        Float total = order6 != null ? order6.getTotal() : null;
        if (total == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        float fFloatValue3 = total.floatValue();
        Order order7 = orderResponse.getOrder();
        String displayTotal = order7 != null ? order7.getDisplayTotal() : null;
        if (displayTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionUiNumber orionUiNumber3 = new OrionUiNumber(fFloatValue3, displayTotal);
        Basket basket = orderResponse.getBasket();
        String id2 = basket != null ? basket.getId() : null;
        OrionCommerceInputMapper orionCommerceInputMapper = this.commerceInputMapper;
        CommerceInput commerceInput = orderResponse.getCommerceInput();
        if (commerceInput == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionBasket orionBasketInvoke = orionCommerceInputMapper.invoke(commerceInput);
        Basket basket2 = orderResponse.getBasket();
        LocalDateTime expirationDateTime = basket2 != null ? basket2.getExpirationDateTime() : null;
        PaymentSession paymentSession = orderResponse.getPaymentSession();
        String clientId = paymentSession != null ? paymentSession.getClientId() : null;
        if (clientId == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        PaymentSession paymentSession2 = orderResponse.getPaymentSession();
        String sessionToken = paymentSession2 != null ? paymentSession2.getSessionToken() : null;
        if (sessionToken == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        PaymentSession paymentSession3 = orderResponse.getPaymentSession();
        String hmacToken = paymentSession3 != null ? paymentSession3.getHmacToken() : null;
        if (hmacToken == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        PaymentSession paymentSession4 = orderResponse.getPaymentSession();
        if (paymentSession4 != null && (hmacVersion = paymentSession4.getHmacVersion()) != null) {
            strValueOf = String.valueOf(hmacVersion.intValue());
        }
        if (strValueOf != null) {
            return new OrionOrderInformation(id, orionUiNumber, orionUiNumber2, orionUiNumber3, id2, orionBasketInvoke, expirationDateTime, new OrionPaymentsSession(clientId, sessionToken, hmacToken, strValueOf), TimeExtensionsKt.toLocalDateTime(this.time));
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
