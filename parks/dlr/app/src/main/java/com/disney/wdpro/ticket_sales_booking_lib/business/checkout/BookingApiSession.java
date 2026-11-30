package com.disney.wdpro.ticket_sales_booking_lib.business.checkout;

import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedDeliveryOptions;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.GuestInOrder;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.google.common.base.p;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class BookingApiSession implements Serializable {
    private static final long serialVersionUID = 1;
    private BookingStatus bookingStatus = BookingStatus.UNKNOWN;
    private TicketOrderResponse createTicketOrderResponse;
    private SupportedDeliveryOptions deliveryOptions;
    private final long formId;
    private final String orderId;
    private TicketOrderResponse purchaseTicketOrderResponse;
    private HashMap<Integer, TicketOrderResponse.OrderItem> ticketItemLocalIdToServerLineItemMap;

    public BookingApiSession(TicketOrderResponse ticketOrderResponse, TicketOrderForm ticketOrderForm) {
        this.createTicketOrderResponse = ticketOrderResponse;
        this.orderId = ticketOrderResponse.getOrderId();
        this.formId = ticketOrderForm.getFormId();
    }

    public String getBookingTermsAndConditionsId() {
        return this.createTicketOrderResponse.getBookingTermsAndConditionsId();
    }

    public p<String> getCalendarIds() {
        return this.createTicketOrderResponse.getCalendarIds();
    }

    public TicketOrderResponse getCreateOrderResponse() {
        return this.createTicketOrderResponse;
    }

    public BookingStatus getCurrentBookingStatus() {
        return this.bookingStatus;
    }

    public long getFormId() {
        return this.formId;
    }

    public Map<String, GuestInOrder> getGuestsInOrder() {
        return this.createTicketOrderResponse.getGuestsInOrder();
    }

    public String[] getNameTitles() {
        return this.createTicketOrderResponse.getNameTitles();
    }

    public String getOrderId() {
        return this.orderId;
    }

    public List<TicketOrderResponse.OrderItem> getOrderItems() {
        return this.createTicketOrderResponse.getOrderItems();
    }

    public TicketOrderResponse getPurchaseTicketOrderResponse() {
        return this.purchaseTicketOrderResponse;
    }

    public String getRemoteOrderItemIdForLocalTicketItem(TicketItem ticketItem) {
        return this.ticketItemLocalIdToServerLineItemMap.get(Integer.valueOf(ticketItem.getLocalId())).getOrderItemId();
    }

    public DeliveryOption getSelectedDeliveryOption() {
        return this.purchaseTicketOrderResponse.getSelectedDeliveryOption();
    }

    public String getTitleGender(String str) {
        return this.createTicketOrderResponse.getTitleGender(str);
    }

    public Map<String, String> getTitleToGenderMap() {
        return this.createTicketOrderResponse.getTitleToGenderMap();
    }

    public boolean mapOrderItemsToLocalTickets(TicketOrderForm ticketOrderForm) {
        int ticketCount;
        TicketOrderResponse createOrderResponse = getCreateOrderResponse();
        v0<TicketOrderResponse.OrderItem> orderItems = createOrderResponse.getOrderItems();
        if (orderItems == null || (ticketCount = ticketOrderForm.getTicketCount()) != createOrderResponse.getTicketsQuantity()) {
            return false;
        }
        this.ticketItemLocalIdToServerLineItemMap = q1.t();
        for (int i = 0; i < ticketOrderForm.getTicketCount(); i++) {
            TicketItem ticket = ticketOrderForm.getTicket(i);
            int localId = ticket.getLocalId();
            for (TicketOrderResponse.OrderItem orderItem : orderItems) {
                if (!this.ticketItemLocalIdToServerLineItemMap.containsKey(Integer.valueOf(localId)) && orderItem.getProductInstanceIds().contains(ticket.getProductInstanceId())) {
                    this.ticketItemLocalIdToServerLineItemMap.put(Integer.valueOf(localId), orderItem);
                    break;
                }
            }
        }
        return this.ticketItemLocalIdToServerLineItemMap.size() == ticketCount;
    }

    public void setCurrentBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public void setPurchaseTicketOrderResponse(TicketOrderResponse ticketOrderResponse) {
        this.purchaseTicketOrderResponse = ticketOrderResponse;
    }
}
