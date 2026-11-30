package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models;

import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.VisitDayName;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement;
import com.disney.wdpro.ticket_sales_booking_lib.business.calendar.Name;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.d3;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@SuppressFBWarnings({"NP_PARAMETER_MUST_BE_NONNULL_BUT_MARKED_AS_NULLABLE"})
public final class PurchaseConfirmation implements Serializable {
    private static final long serialVersionUID = 1;
    private final Price amountPaid;
    private final Calendar bookingDate;
    private final BookingStatus bookingStatus;
    private final p<Map<VisitDayName, Name>> calendarNamesMap;
    private final String confirmationEmail;
    private final p<Set<String>> confirmationNumbers;
    private final p<List<ConfirmationPolicy>> confirmationPolicy;
    private final Price monthlyAmount;
    private final String orderId;
    private final v0<TicketOrderResponse.OrderItem> orderItems;
    private final p<PaymentUsed> paymentCard;
    private final p<DeliveryOption> selectedDeliveryOption;
    private final p<v0<TicketEntitlement>> ticketEntitlements;
    private final p<TieredTicketCalendarMap> tieredTicketCalendarMap;

    public static class Builder {
        private Price amountPaid;
        private Calendar bookingDate;
        private BookingStatus bookingStatus;
        private p<Map<VisitDayName, Name>> calendarNamesMap;
        private String confirmationEmail;
        private p<Set<String>> confirmationNumbers;
        private p<List<ConfirmationPolicy>> confirmationPolicy;
        private Price monthlyAmount;
        private String orderId;
        private v0<TicketOrderResponse.OrderItem> orderItems;
        private p<PaymentUsed> paymentCard;
        private p<DeliveryOption> selectedDeliveryOption;
        private p<v0<TicketEntitlement>> ticketEntitlements;
        private p<TieredTicketCalendarMap> tieredTicketCalendarMap;

        private void createListOfConfirmationNumbers() {
            HashSet hashSetG = t2.g();
            d3 d3VarJ = this.orderItems.j();
            while (d3VarJ.hasNext()) {
                TicketOrderResponse.OrderItem orderItem = (TicketOrderResponse.OrderItem) d3VarJ.next();
                if (orderItem.getConfirmationNumber().d()) {
                    hashSetG.add((String) orderItem.getConfirmationNumber().c());
                }
            }
            this.confirmationNumbers = p.e(hashSetG);
        }

        public PurchaseConfirmation build() {
            s.t(this.selectedDeliveryOption, "selectedDeliveryOption == null");
            s.t(this.paymentCard, "paymentCard == null");
            s.t(this.amountPaid, "amountPaid == null");
            s.t(this.bookingDate, "bookingDate == null");
            s.t(this.bookingStatus, "bookingStatus == null");
            s.t(this.ticketEntitlements, "ticketEntitlements == null");
            s.e(!y.b(this.confirmationEmail), "confirmationEmail is null or empty");
            s.e(!y.b(this.orderId), "order id is null or empty");
            s.t(this.tieredTicketCalendarMap, "tieredTicketCalendarMap == null");
            s.t(this.orderItems, "orderItems == null");
            s.t(this.calendarNamesMap, "calendarNamesMap == null");
            createListOfConfirmationNumbers();
            return new PurchaseConfirmation(this);
        }

        public Builder setAmountPaid(Price price) {
            this.amountPaid = price;
            return this;
        }

        public Builder setBookingDate(Calendar calendar) {
            this.bookingDate = calendar;
            return this;
        }

        public Builder setBookingStatus(BookingStatus bookingStatus) {
            this.bookingStatus = bookingStatus;
            return this;
        }

        public Builder setCalendarNamesMap(Map<VisitDayName, Name> map) {
            this.calendarNamesMap = p.b(map);
            return this;
        }

        public Builder setConfirmationEmail(String str) {
            this.confirmationEmail = str;
            return this;
        }

        public Builder setConfirmationPolicy(List<ConfirmationPolicy> list) {
            this.confirmationPolicy = p.b(list);
            return this;
        }

        public Builder setMonthlyPrice(Price price) {
            this.monthlyAmount = price;
            return this;
        }

        public Builder setOrderId(String str) {
            this.orderId = str;
            return this;
        }

        public Builder setOrderItems(v0<TicketOrderResponse.OrderItem> v0Var) {
            this.orderItems = v0Var;
            return this;
        }

        public Builder setPaymentCard(PaymentUsed paymentUsed) {
            this.paymentCard = p.b(paymentUsed);
            return this;
        }

        public Builder setSelectedDeliveryOption(DeliveryOption deliveryOption) {
            this.selectedDeliveryOption = p.b(deliveryOption);
            return this;
        }

        public Builder setTicketEntitlements(v0<TicketEntitlement> v0Var) {
            this.ticketEntitlements = p.b(v0Var);
            return this;
        }

        public Builder setTieredTicketCalendarMap(TieredTicketCalendarMap tieredTicketCalendarMap) {
            this.tieredTicketCalendarMap = p.b(tieredTicketCalendarMap);
            return this;
        }
    }

    public Price getAmountPaid() {
        return this.amountPaid;
    }

    public Calendar getBookingDate() {
        return Calendar.getInstance(this.bookingDate.getTimeZone());
    }

    public p<Map<VisitDayName, Name>> getCalendarNamesMap() {
        return this.calendarNamesMap;
    }

    public String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    public p<Set<String>> getConfirmationNumbers() {
        return this.confirmationNumbers;
    }

    public p<List<ConfirmationPolicy>> getConfirmationPolicy() {
        return this.confirmationPolicy.d() ? this.confirmationPolicy : p.a();
    }

    public p<String> getFinePrint() {
        return this.selectedDeliveryOption.d() ? ((DeliveryOption) this.selectedDeliveryOption.c()).getFinePrint() : p.a();
    }

    public Price getMonthlyAmount() {
        return this.monthlyAmount;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public v0<TicketOrderResponse.OrderItem> getOrderItems() {
        return this.orderItems;
    }

    public BookingStatus getOrderStatus() {
        return this.bookingStatus;
    }

    public p<PaymentUsed> getPaymentUsed() {
        return this.paymentCard;
    }

    public p<v0<TicketEntitlement>> getTicketEntitlements() {
        return (!this.ticketEntitlements.d() || ((v0) this.ticketEntitlements.c()).isEmpty()) ? p.a() : this.ticketEntitlements;
    }

    public p<TieredTicketCalendarMap> getTieredTicketCalendarMap() {
        return this.tieredTicketCalendarMap;
    }

    public p<DeliveryOption.DisplayDeliveryMethodDescription> getWillCallDeliveryMethodDescription() {
        return this.selectedDeliveryOption.d() ? p.b(((DeliveryOption) this.selectedDeliveryOption.c()).getDisplayDeliveryMethodDescriptionMobile()) : p.a();
    }

    public boolean isGuestOnMonthlyPlan() {
        return this.monthlyAmount != null;
    }

    private PurchaseConfirmation(Builder builder) {
        this.selectedDeliveryOption = builder.selectedDeliveryOption;
        this.confirmationNumbers = builder.confirmationNumbers;
        this.paymentCard = builder.paymentCard;
        this.amountPaid = builder.amountPaid;
        this.bookingDate = builder.bookingDate;
        this.bookingStatus = builder.bookingStatus;
        this.ticketEntitlements = builder.ticketEntitlements;
        this.confirmationEmail = builder.confirmationEmail;
        this.orderId = builder.orderId;
        this.tieredTicketCalendarMap = builder.tieredTicketCalendarMap;
        this.orderItems = builder.orderItems;
        this.calendarNamesMap = builder.calendarNamesMap;
        this.monthlyAmount = builder.monthlyAmount;
        this.confirmationPolicy = builder.confirmationPolicy;
    }
}
