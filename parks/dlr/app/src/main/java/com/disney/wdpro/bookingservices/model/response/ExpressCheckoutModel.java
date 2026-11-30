package com.disney.wdpro.bookingservices.model.response;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.BookingType;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.VisitDayName;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0007NOPQRSTB©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0013\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0013\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\u0015\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\t\u0010B\u001a\u00020\u0016HÆ\u0003J\u0015\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0013HÆ\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0013HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u001dHÆ\u0003JÇ\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u00132\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b8\u00107¨\u0006U"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "", "bookingStatus", "Lcom/disney/wdpro/bookingservices/model/BookingStatus;", "bookingType", "Lcom/disney/wdpro/bookingservices/model/BookingType;", CheckoutConstants.ANALYTICS_ORDER_ID, "", "confirmationEmail", "paymentUsed", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "bookingDate", "Ljava/util/Date;", "pricing", "Lcom/disney/wdpro/bookingservices/model/Pricing;", "orderItems", "", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$OrderItem;", "guestsInOrder", "", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder;", "selectedDeliveryOption", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;", "calendarItems", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar;", "calendarNameItems", "Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$CalendarName;", "monthlyPaymentAmount", "Lcom/disney/wdpro/bookingservices/model/Price;", "downPaymentAmount", "<init>", "(Lcom/disney/wdpro/bookingservices/model/BookingStatus;Lcom/disney/wdpro/bookingservices/model/BookingType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;Ljava/util/Date;Lcom/disney/wdpro/bookingservices/model/Pricing;Ljava/util/List;Ljava/util/Map;Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/bookingservices/model/Price;Lcom/disney/wdpro/bookingservices/model/Price;)V", "getBookingStatus", "()Lcom/disney/wdpro/bookingservices/model/BookingStatus;", "getBookingType", "()Lcom/disney/wdpro/bookingservices/model/BookingType;", "getOrderId", "()Ljava/lang/String;", "getConfirmationEmail", "getPaymentUsed", "()Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "getBookingDate", "()Ljava/util/Date;", "getPricing", "()Lcom/disney/wdpro/bookingservices/model/Pricing;", "getOrderItems", "()Ljava/util/List;", "getGuestsInOrder", "()Ljava/util/Map;", "getSelectedDeliveryOption", "()Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;", "getCalendarItems", "getCalendarNameItems", "getMonthlyPaymentAmount", "()Lcom/disney/wdpro/bookingservices/model/Price;", "getDownPaymentAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "PaymentUsed", "OrderItem", "GuestInOrder", "DeliveryOption", "TieredTicketsCalendar", "CalendarName", "GuestProfile", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExpressCheckoutModel {

    @Nullable
    private final Date bookingDate;

    @NotNull
    private final BookingStatus bookingStatus;

    @NotNull
    private final BookingType bookingType;

    @NotNull
    private final Map<String, TieredTicketsCalendar> calendarItems;

    @NotNull
    private final Map<VisitDayName, CalendarName> calendarNameItems;

    @NotNull
    private final String confirmationEmail;

    @Nullable
    private final Price downPaymentAmount;

    @NotNull
    private final Map<String, GuestInOrder> guestsInOrder;

    @Nullable
    private final Price monthlyPaymentAmount;

    @NotNull
    private final String orderId;

    @NotNull
    private final List<OrderItem> orderItems;

    @Nullable
    private final PaymentUsed paymentUsed;

    @NotNull
    private final Pricing pricing;

    @NotNull
    private final DeliveryOption selectedDeliveryOption;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$CalendarName;", "", "text", "", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHtml", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CalendarName {

        @Nullable
        private final String html;

        @NotNull
        private final String text;

        public CalendarName(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "text");
            this.text = str;
            this.html = str2;
        }

        public static /* synthetic */ CalendarName copy$default(CalendarName calendarName, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = calendarName.text;
            }
            if ((i & 2) != 0) {
                str2 = calendarName.html;
            }
            return calendarName.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getHtml() {
            return this.html;
        }

        @NotNull
        public final CalendarName copy(@NotNull String text, @Nullable String html) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new CalendarName(text, html);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CalendarName)) {
                return false;
            }
            CalendarName calendarName = (CalendarName) other;
            return Intrinsics.areEqual(this.text, calendarName.text) && Intrinsics.areEqual(this.html, calendarName.html);
        }

        @Nullable
        public final String getHtml() {
            return this.html;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.html;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CalendarName(text=" + this.text + ", html=" + this.html + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;", "", "displayDeliveryMethodDescription", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption$DisplayDeliveryMethodDescription;", "finePrint", "", "disclaimerFinePrint", "eTicketDescriptionMobile", "<init>", "(Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption$DisplayDeliveryMethodDescription;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayDeliveryMethodDescription", "()Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption$DisplayDeliveryMethodDescription;", "getFinePrint", "()Ljava/lang/String;", "getDisclaimerFinePrint", "getETicketDescriptionMobile", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "DisplayDeliveryMethodDescription", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DeliveryOption {

        @Nullable
        private final String disclaimerFinePrint;

        @NotNull
        private final DisplayDeliveryMethodDescription displayDeliveryMethodDescription;

        @NotNull
        private final String eTicketDescriptionMobile;

        @Nullable
        private final String finePrint;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption$DisplayDeliveryMethodDescription;", "", "header", "", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getBody", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DisplayDeliveryMethodDescription {

            @Nullable
            private final String body;

            @Nullable
            private final String header;

            public DisplayDeliveryMethodDescription(@Nullable String str, @Nullable String str2) {
                this.header = str;
                this.body = str2;
            }

            public static /* synthetic */ DisplayDeliveryMethodDescription copy$default(DisplayDeliveryMethodDescription displayDeliveryMethodDescription, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = displayDeliveryMethodDescription.header;
                }
                if ((i & 2) != 0) {
                    str2 = displayDeliveryMethodDescription.body;
                }
                return displayDeliveryMethodDescription.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBody() {
                return this.body;
            }

            @NotNull
            public final DisplayDeliveryMethodDescription copy(@Nullable String header, @Nullable String body) {
                return new DisplayDeliveryMethodDescription(header, body);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DisplayDeliveryMethodDescription)) {
                    return false;
                }
                DisplayDeliveryMethodDescription displayDeliveryMethodDescription = (DisplayDeliveryMethodDescription) other;
                return Intrinsics.areEqual(this.header, displayDeliveryMethodDescription.header) && Intrinsics.areEqual(this.body, displayDeliveryMethodDescription.body);
            }

            @Nullable
            public final String getBody() {
                return this.body;
            }

            @Nullable
            public final String getHeader() {
                return this.header;
            }

            public int hashCode() {
                String str = this.header;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.body;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "DisplayDeliveryMethodDescription(header=" + this.header + ", body=" + this.body + ")";
            }
        }

        public DeliveryOption(@NotNull DisplayDeliveryMethodDescription displayDeliveryMethodDescription, @Nullable String str, @Nullable String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(displayDeliveryMethodDescription, "displayDeliveryMethodDescription");
            Intrinsics.checkNotNullParameter(str3, "eTicketDescriptionMobile");
            this.displayDeliveryMethodDescription = displayDeliveryMethodDescription;
            this.finePrint = str;
            this.disclaimerFinePrint = str2;
            this.eTicketDescriptionMobile = str3;
        }

        public static /* synthetic */ DeliveryOption copy$default(DeliveryOption deliveryOption, DisplayDeliveryMethodDescription displayDeliveryMethodDescription, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                displayDeliveryMethodDescription = deliveryOption.displayDeliveryMethodDescription;
            }
            if ((i & 2) != 0) {
                str = deliveryOption.finePrint;
            }
            if ((i & 4) != 0) {
                str2 = deliveryOption.disclaimerFinePrint;
            }
            if ((i & 8) != 0) {
                str3 = deliveryOption.eTicketDescriptionMobile;
            }
            return deliveryOption.copy(displayDeliveryMethodDescription, str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DisplayDeliveryMethodDescription getDisplayDeliveryMethodDescription() {
            return this.displayDeliveryMethodDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFinePrint() {
            return this.finePrint;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDisclaimerFinePrint() {
            return this.disclaimerFinePrint;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getETicketDescriptionMobile() {
            return this.eTicketDescriptionMobile;
        }

        @NotNull
        public final DeliveryOption copy(@NotNull DisplayDeliveryMethodDescription displayDeliveryMethodDescription, @Nullable String finePrint, @Nullable String disclaimerFinePrint, @NotNull String eTicketDescriptionMobile) {
            Intrinsics.checkNotNullParameter(displayDeliveryMethodDescription, "displayDeliveryMethodDescription");
            Intrinsics.checkNotNullParameter(eTicketDescriptionMobile, "eTicketDescriptionMobile");
            return new DeliveryOption(displayDeliveryMethodDescription, finePrint, disclaimerFinePrint, eTicketDescriptionMobile);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeliveryOption)) {
                return false;
            }
            DeliveryOption deliveryOption = (DeliveryOption) other;
            return Intrinsics.areEqual(this.displayDeliveryMethodDescription, deliveryOption.displayDeliveryMethodDescription) && Intrinsics.areEqual(this.finePrint, deliveryOption.finePrint) && Intrinsics.areEqual(this.disclaimerFinePrint, deliveryOption.disclaimerFinePrint) && Intrinsics.areEqual(this.eTicketDescriptionMobile, deliveryOption.eTicketDescriptionMobile);
        }

        @Nullable
        public final String getDisclaimerFinePrint() {
            return this.disclaimerFinePrint;
        }

        @NotNull
        public final DisplayDeliveryMethodDescription getDisplayDeliveryMethodDescription() {
            return this.displayDeliveryMethodDescription;
        }

        @NotNull
        public final String getETicketDescriptionMobile() {
            return this.eTicketDescriptionMobile;
        }

        @Nullable
        public final String getFinePrint() {
            return this.finePrint;
        }

        public int hashCode() {
            int iHashCode = this.displayDeliveryMethodDescription.hashCode() * 31;
            String str = this.finePrint;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.disclaimerFinePrint;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eTicketDescriptionMobile.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeliveryOption(displayDeliveryMethodDescription=" + this.displayDeliveryMethodDescription + ", finePrint=" + this.finePrint + ", disclaimerFinePrint=" + this.disclaimerFinePrint + ", eTicketDescriptionMobile=" + this.eTicketDescriptionMobile + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder;", "", "name", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder$PersonName;", "participantId", "", "age", "", "<init>", "(Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder$PersonName;Ljava/lang/String;I)V", "getName", "()Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder$PersonName;", "getParticipantId", "()Ljava/lang/String;", "getAge", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "PersonName", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestInOrder {
        private final int age;

        @Nullable
        private final PersonName name;

        @NotNull
        private final String participantId;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder$PersonName;", "", "firstName", "", "lastName", "fullName", "primary", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getFullName", "getPrimary", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PersonName {

            @NotNull
            private final String firstName;

            @NotNull
            private final String fullName;

            @NotNull
            private final String lastName;
            private final boolean primary;

            public PersonName(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z) {
                Intrinsics.checkNotNullParameter(str, "firstName");
                Intrinsics.checkNotNullParameter(str2, "lastName");
                Intrinsics.checkNotNullParameter(str3, "fullName");
                this.firstName = str;
                this.lastName = str2;
                this.fullName = str3;
                this.primary = z;
            }

            public static /* synthetic */ PersonName copy$default(PersonName personName, String str, String str2, String str3, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = personName.firstName;
                }
                if ((i & 2) != 0) {
                    str2 = personName.lastName;
                }
                if ((i & 4) != 0) {
                    str3 = personName.fullName;
                }
                if ((i & 8) != 0) {
                    z = personName.primary;
                }
                return personName.copy(str, str2, str3, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLastName() {
                return this.lastName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getFullName() {
                return this.fullName;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getPrimary() {
                return this.primary;
            }

            @NotNull
            public final PersonName copy(@NotNull String firstName, @NotNull String lastName, @NotNull String fullName, boolean primary) {
                Intrinsics.checkNotNullParameter(firstName, "firstName");
                Intrinsics.checkNotNullParameter(lastName, "lastName");
                Intrinsics.checkNotNullParameter(fullName, "fullName");
                return new PersonName(firstName, lastName, fullName, primary);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PersonName)) {
                    return false;
                }
                PersonName personName = (PersonName) other;
                return Intrinsics.areEqual(this.firstName, personName.firstName) && Intrinsics.areEqual(this.lastName, personName.lastName) && Intrinsics.areEqual(this.fullName, personName.fullName) && this.primary == personName.primary;
            }

            @NotNull
            public final String getFirstName() {
                return this.firstName;
            }

            @NotNull
            public final String getFullName() {
                return this.fullName;
            }

            @NotNull
            public final String getLastName() {
                return this.lastName;
            }

            public final boolean getPrimary() {
                return this.primary;
            }

            public int hashCode() {
                return (((((this.firstName.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.fullName.hashCode()) * 31) + Boolean.hashCode(this.primary);
            }

            @NotNull
            public String toString() {
                return "PersonName(firstName=" + this.firstName + ", lastName=" + this.lastName + ", fullName=" + this.fullName + ", primary=" + this.primary + ")";
            }
        }

        public GuestInOrder(@Nullable PersonName personName, @NotNull String str, int i) {
            Intrinsics.checkNotNullParameter(str, "participantId");
            this.name = personName;
            this.participantId = str;
            this.age = i;
        }

        public static /* synthetic */ GuestInOrder copy$default(GuestInOrder guestInOrder, PersonName personName, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                personName = guestInOrder.name;
            }
            if ((i2 & 2) != 0) {
                str = guestInOrder.participantId;
            }
            if ((i2 & 4) != 0) {
                i = guestInOrder.age;
            }
            return guestInOrder.copy(personName, str, i);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PersonName getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        @NotNull
        public final GuestInOrder copy(@Nullable PersonName name, @NotNull String participantId, int age) {
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            return new GuestInOrder(name, participantId, age);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestInOrder)) {
                return false;
            }
            GuestInOrder guestInOrder = (GuestInOrder) other;
            return Intrinsics.areEqual(this.name, guestInOrder.name) && Intrinsics.areEqual(this.participantId, guestInOrder.participantId) && this.age == guestInOrder.age;
        }

        public final int getAge() {
            return this.age;
        }

        @Nullable
        public final PersonName getName() {
            return this.name;
        }

        @NotNull
        public final String getParticipantId() {
            return this.participantId;
        }

        public int hashCode() {
            PersonName personName = this.name;
            return ((((personName == null ? 0 : personName.hashCode()) * 31) + this.participantId.hashCode()) * 31) + Integer.hashCode(this.age);
        }

        @NotNull
        public String toString() {
            return "GuestInOrder(name=" + this.name + ", participantId=" + this.participantId + ", age=" + this.age + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestProfile;", "", "name", "", "lastName", "fullName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getLastName", "getFullName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GuestProfile {

        @NotNull
        private final String fullName;

        @NotNull
        private final String lastName;

        @NotNull
        private final String name;

        public GuestProfile(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "lastName");
            Intrinsics.checkNotNullParameter(str3, "fullName");
            this.name = str;
            this.lastName = str2;
            this.fullName = str3;
        }

        public static /* synthetic */ GuestProfile copy$default(GuestProfile guestProfile, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guestProfile.name;
            }
            if ((i & 2) != 0) {
                str2 = guestProfile.lastName;
            }
            if ((i & 4) != 0) {
                str3 = guestProfile.fullName;
            }
            return guestProfile.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFullName() {
            return this.fullName;
        }

        @NotNull
        public final GuestProfile copy(@NotNull String name, @NotNull String lastName, @NotNull String fullName) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(lastName, "lastName");
            Intrinsics.checkNotNullParameter(fullName, "fullName");
            return new GuestProfile(name, lastName, fullName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuestProfile)) {
                return false;
            }
            GuestProfile guestProfile = (GuestProfile) other;
            return Intrinsics.areEqual(this.name, guestProfile.name) && Intrinsics.areEqual(this.lastName, guestProfile.lastName) && Intrinsics.areEqual(this.fullName, guestProfile.fullName);
        }

        @NotNull
        public final String getFullName() {
            return this.fullName;
        }

        @NotNull
        public final String getLastName() {
            return this.lastName;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.fullName.hashCode();
        }

        @NotNull
        public String toString() {
            return "GuestProfile(name=" + this.name + ", lastName=" + this.lastName + ", fullName=" + this.fullName + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003Jm\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$OrderItem;", "", "confirmationNumber", "", "productInstanceIds", "", "newEntitlementIds", "", "entitlementIds", "calendarId", "guestParticipantIdsWithThisOrderItem", CheckoutConstants.COMPONENT_ANNUAL_PASS, "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;)V", "getConfirmationNumber", "()Ljava/lang/String;", "getProductInstanceIds", "()Ljava/util/Set;", "getNewEntitlementIds", "()Ljava/util/List;", "getEntitlementIds", "getCalendarId", "getGuestParticipantIdsWithThisOrderItem", "getAnnualPass", "()Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem {

        @Nullable
        private final AnnualPass annualPass;

        @NotNull
        private final String calendarId;

        @Nullable
        private final String confirmationNumber;

        @Nullable
        private final List<String> entitlementIds;

        @NotNull
        private final List<String> guestParticipantIdsWithThisOrderItem;

        @NotNull
        private final List<String> newEntitlementIds;

        @NotNull
        private final Set<String> productInstanceIds;

        public OrderItem(@Nullable String str, @NotNull Set<String> set, @NotNull List<String> list, @Nullable List<String> list2, @NotNull String str2, @NotNull List<String> list3, @Nullable AnnualPass annualPass) {
            Intrinsics.checkNotNullParameter(set, "productInstanceIds");
            Intrinsics.checkNotNullParameter(list, "newEntitlementIds");
            Intrinsics.checkNotNullParameter(str2, "calendarId");
            Intrinsics.checkNotNullParameter(list3, "guestParticipantIdsWithThisOrderItem");
            this.confirmationNumber = str;
            this.productInstanceIds = set;
            this.newEntitlementIds = list;
            this.entitlementIds = list2;
            this.calendarId = str2;
            this.guestParticipantIdsWithThisOrderItem = list3;
            this.annualPass = annualPass;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, String str, Set set, List list, List list2, String str2, List list3, AnnualPass annualPass, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderItem.confirmationNumber;
            }
            if ((i & 2) != 0) {
                set = orderItem.productInstanceIds;
            }
            if ((i & 4) != 0) {
                list = orderItem.newEntitlementIds;
            }
            if ((i & 8) != 0) {
                list2 = orderItem.entitlementIds;
            }
            if ((i & 16) != 0) {
                str2 = orderItem.calendarId;
            }
            if ((i & 32) != 0) {
                list3 = orderItem.guestParticipantIdsWithThisOrderItem;
            }
            if ((i & 64) != 0) {
                annualPass = orderItem.annualPass;
            }
            List list4 = list3;
            AnnualPass annualPass2 = annualPass;
            String str3 = str2;
            List list5 = list;
            return orderItem.copy(str, set, list5, list2, str3, list4, annualPass2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final Set<String> component2() {
            return this.productInstanceIds;
        }

        @NotNull
        public final List<String> component3() {
            return this.newEntitlementIds;
        }

        @Nullable
        public final List<String> component4() {
            return this.entitlementIds;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getCalendarId() {
            return this.calendarId;
        }

        @NotNull
        public final List<String> component6() {
            return this.guestParticipantIdsWithThisOrderItem;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final AnnualPass getAnnualPass() {
            return this.annualPass;
        }

        @NotNull
        public final OrderItem copy(@Nullable String confirmationNumber, @NotNull Set<String> productInstanceIds, @NotNull List<String> newEntitlementIds, @Nullable List<String> entitlementIds, @NotNull String calendarId, @NotNull List<String> guestParticipantIdsWithThisOrderItem, @Nullable AnnualPass annualPass) {
            Intrinsics.checkNotNullParameter(productInstanceIds, "productInstanceIds");
            Intrinsics.checkNotNullParameter(newEntitlementIds, "newEntitlementIds");
            Intrinsics.checkNotNullParameter(calendarId, "calendarId");
            Intrinsics.checkNotNullParameter(guestParticipantIdsWithThisOrderItem, "guestParticipantIdsWithThisOrderItem");
            return new OrderItem(confirmationNumber, productInstanceIds, newEntitlementIds, entitlementIds, calendarId, guestParticipantIdsWithThisOrderItem, annualPass);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.confirmationNumber, orderItem.confirmationNumber) && Intrinsics.areEqual(this.productInstanceIds, orderItem.productInstanceIds) && Intrinsics.areEqual(this.newEntitlementIds, orderItem.newEntitlementIds) && Intrinsics.areEqual(this.entitlementIds, orderItem.entitlementIds) && Intrinsics.areEqual(this.calendarId, orderItem.calendarId) && Intrinsics.areEqual(this.guestParticipantIdsWithThisOrderItem, orderItem.guestParticipantIdsWithThisOrderItem) && Intrinsics.areEqual(this.annualPass, orderItem.annualPass);
        }

        @Nullable
        public final AnnualPass getAnnualPass() {
            return this.annualPass;
        }

        @NotNull
        public final String getCalendarId() {
            return this.calendarId;
        }

        @Nullable
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @Nullable
        public final List<String> getEntitlementIds() {
            return this.entitlementIds;
        }

        @NotNull
        public final List<String> getGuestParticipantIdsWithThisOrderItem() {
            return this.guestParticipantIdsWithThisOrderItem;
        }

        @NotNull
        public final List<String> getNewEntitlementIds() {
            return this.newEntitlementIds;
        }

        @NotNull
        public final Set<String> getProductInstanceIds() {
            return this.productInstanceIds;
        }

        public int hashCode() {
            String str = this.confirmationNumber;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.productInstanceIds.hashCode()) * 31) + this.newEntitlementIds.hashCode()) * 31;
            List<String> list = this.entitlementIds;
            int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.calendarId.hashCode()) * 31) + this.guestParticipantIdsWithThisOrderItem.hashCode()) * 31;
            AnnualPass annualPass = this.annualPass;
            return iHashCode2 + (annualPass != null ? annualPass.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrderItem(confirmationNumber=" + this.confirmationNumber + ", productInstanceIds=" + this.productInstanceIds + ", newEntitlementIds=" + this.newEntitlementIds + ", entitlementIds=" + this.entitlementIds + ", calendarId=" + this.calendarId + ", guestParticipantIdsWithThisOrderItem=" + this.guestParticipantIdsWithThisOrderItem + ", annualPass=" + this.annualPass + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "", "maskedCardNumber", "", "cardSubType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMaskedCardNumber", "()Ljava/lang/String;", "getCardSubType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentUsed {

        @Nullable
        private final String cardSubType;

        @Nullable
        private final String maskedCardNumber;

        public PaymentUsed(@Nullable String str, @Nullable String str2) {
            this.maskedCardNumber = str;
            this.cardSubType = str2;
        }

        public static /* synthetic */ PaymentUsed copy$default(PaymentUsed paymentUsed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paymentUsed.maskedCardNumber;
            }
            if ((i & 2) != 0) {
                str2 = paymentUsed.cardSubType;
            }
            return paymentUsed.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMaskedCardNumber() {
            return this.maskedCardNumber;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCardSubType() {
            return this.cardSubType;
        }

        @NotNull
        public final PaymentUsed copy(@Nullable String maskedCardNumber, @Nullable String cardSubType) {
            return new PaymentUsed(maskedCardNumber, cardSubType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentUsed)) {
                return false;
            }
            PaymentUsed paymentUsed = (PaymentUsed) other;
            return Intrinsics.areEqual(this.maskedCardNumber, paymentUsed.maskedCardNumber) && Intrinsics.areEqual(this.cardSubType, paymentUsed.cardSubType);
        }

        @Nullable
        public final String getCardSubType() {
            return this.cardSubType;
        }

        @Nullable
        public final String getMaskedCardNumber() {
            return this.maskedCardNumber;
        }

        public int hashCode() {
            String str = this.maskedCardNumber;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.cardSubType;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaymentUsed(maskedCardNumber=" + this.maskedCardNumber + ", cardSubType=" + this.cardSubType + ")";
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar;", "", "timeZone", "Ljava/util/TimeZone;", "dateToTicketTierNameMap", "", "Ljava/util/Calendar;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar$TieredTicketDate;", "<init>", "(Ljava/util/TimeZone;Ljava/util/Map;)V", "getTimeZone", "()Ljava/util/TimeZone;", "getDateToTicketTierNameMap", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "TieredTicketDate", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TieredTicketsCalendar {

        @NotNull
        private final Map<Calendar, TieredTicketDate> dateToTicketTierNameMap;

        @NotNull
        private final TimeZone timeZone;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar$TieredTicketDate;", "", DineHybridActivity.BUNDLE_DATE, "Ljava/util/Calendar;", "ticketTierName", "", "calendarName", "Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "<init>", "(Ljava/util/Calendar;Ljava/lang/String;Lcom/disney/wdpro/bookingservices/model/VisitDayName;)V", "getDate", "()Ljava/util/Calendar;", "getTicketTierName", "()Ljava/lang/String;", "getCalendarName", "()Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TieredTicketDate {

            @NotNull
            private final VisitDayName calendarName;

            @NotNull
            private final Calendar date;

            @NotNull
            private final String ticketTierName;

            public TieredTicketDate(@NotNull Calendar calendar, @NotNull String str, @NotNull VisitDayName visitDayName) {
                Intrinsics.checkNotNullParameter(calendar, DineHybridActivity.BUNDLE_DATE);
                Intrinsics.checkNotNullParameter(str, "ticketTierName");
                Intrinsics.checkNotNullParameter(visitDayName, "calendarName");
                this.date = calendar;
                this.ticketTierName = str;
                this.calendarName = visitDayName;
            }

            public static /* synthetic */ TieredTicketDate copy$default(TieredTicketDate tieredTicketDate, Calendar calendar, String str, VisitDayName visitDayName, int i, Object obj) {
                if ((i & 1) != 0) {
                    calendar = tieredTicketDate.date;
                }
                if ((i & 2) != 0) {
                    str = tieredTicketDate.ticketTierName;
                }
                if ((i & 4) != 0) {
                    visitDayName = tieredTicketDate.calendarName;
                }
                return tieredTicketDate.copy(calendar, str, visitDayName);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Calendar getDate() {
                return this.date;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTicketTierName() {
                return this.ticketTierName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final VisitDayName getCalendarName() {
                return this.calendarName;
            }

            @NotNull
            public final TieredTicketDate copy(@NotNull Calendar date, @NotNull String ticketTierName, @NotNull VisitDayName calendarName) {
                Intrinsics.checkNotNullParameter(date, DineHybridActivity.BUNDLE_DATE);
                Intrinsics.checkNotNullParameter(ticketTierName, "ticketTierName");
                Intrinsics.checkNotNullParameter(calendarName, "calendarName");
                return new TieredTicketDate(date, ticketTierName, calendarName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TieredTicketDate)) {
                    return false;
                }
                TieredTicketDate tieredTicketDate = (TieredTicketDate) other;
                return Intrinsics.areEqual(this.date, tieredTicketDate.date) && Intrinsics.areEqual(this.ticketTierName, tieredTicketDate.ticketTierName) && this.calendarName == tieredTicketDate.calendarName;
            }

            @NotNull
            public final VisitDayName getCalendarName() {
                return this.calendarName;
            }

            @NotNull
            public final Calendar getDate() {
                return this.date;
            }

            @NotNull
            public final String getTicketTierName() {
                return this.ticketTierName;
            }

            public int hashCode() {
                return (((this.date.hashCode() * 31) + this.ticketTierName.hashCode()) * 31) + this.calendarName.hashCode();
            }

            @NotNull
            public String toString() {
                return "TieredTicketDate(date=" + this.date + ", ticketTierName=" + this.ticketTierName + ", calendarName=" + this.calendarName + ")";
            }
        }

        public TieredTicketsCalendar(@NotNull TimeZone timeZone, @NotNull Map<Calendar, TieredTicketDate> map) {
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            Intrinsics.checkNotNullParameter(map, "dateToTicketTierNameMap");
            this.timeZone = timeZone;
            this.dateToTicketTierNameMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TieredTicketsCalendar copy$default(TieredTicketsCalendar tieredTicketsCalendar, TimeZone timeZone, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                timeZone = tieredTicketsCalendar.timeZone;
            }
            if ((i & 2) != 0) {
                map = tieredTicketsCalendar.dateToTicketTierNameMap;
            }
            return tieredTicketsCalendar.copy(timeZone, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TimeZone getTimeZone() {
            return this.timeZone;
        }

        @NotNull
        public final Map<Calendar, TieredTicketDate> component2() {
            return this.dateToTicketTierNameMap;
        }

        @NotNull
        public final TieredTicketsCalendar copy(@NotNull TimeZone timeZone, @NotNull Map<Calendar, TieredTicketDate> dateToTicketTierNameMap) {
            Intrinsics.checkNotNullParameter(timeZone, "timeZone");
            Intrinsics.checkNotNullParameter(dateToTicketTierNameMap, "dateToTicketTierNameMap");
            return new TieredTicketsCalendar(timeZone, dateToTicketTierNameMap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TieredTicketsCalendar)) {
                return false;
            }
            TieredTicketsCalendar tieredTicketsCalendar = (TieredTicketsCalendar) other;
            return Intrinsics.areEqual(this.timeZone, tieredTicketsCalendar.timeZone) && Intrinsics.areEqual(this.dateToTicketTierNameMap, tieredTicketsCalendar.dateToTicketTierNameMap);
        }

        @NotNull
        public final Map<Calendar, TieredTicketDate> getDateToTicketTierNameMap() {
            return this.dateToTicketTierNameMap;
        }

        @NotNull
        public final TimeZone getTimeZone() {
            return this.timeZone;
        }

        public int hashCode() {
            return (this.timeZone.hashCode() * 31) + this.dateToTicketTierNameMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "TieredTicketsCalendar(timeZone=" + this.timeZone + ", dateToTicketTierNameMap=" + this.dateToTicketTierNameMap + ")";
        }
    }

    public ExpressCheckoutModel(@NotNull BookingStatus bookingStatus, @NotNull BookingType bookingType, @NotNull String str, @NotNull String str2, @Nullable PaymentUsed paymentUsed, @Nullable Date date, @NotNull Pricing pricing, @NotNull List<OrderItem> list, @NotNull Map<String, GuestInOrder> map, @NotNull DeliveryOption deliveryOption, @NotNull Map<String, TieredTicketsCalendar> map2, @NotNull Map<VisitDayName, CalendarName> map3, @Nullable Price price, @Nullable Price price2) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        Intrinsics.checkNotNullParameter(bookingType, "bookingType");
        Intrinsics.checkNotNullParameter(str, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(str2, "confirmationEmail");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(list, "orderItems");
        Intrinsics.checkNotNullParameter(map, "guestsInOrder");
        Intrinsics.checkNotNullParameter(deliveryOption, "selectedDeliveryOption");
        Intrinsics.checkNotNullParameter(map2, "calendarItems");
        Intrinsics.checkNotNullParameter(map3, "calendarNameItems");
        this.bookingStatus = bookingStatus;
        this.bookingType = bookingType;
        this.orderId = str;
        this.confirmationEmail = str2;
        this.paymentUsed = paymentUsed;
        this.bookingDate = date;
        this.pricing = pricing;
        this.orderItems = list;
        this.guestsInOrder = map;
        this.selectedDeliveryOption = deliveryOption;
        this.calendarItems = map2;
        this.calendarNameItems = map3;
        this.monthlyPaymentAmount = price;
        this.downPaymentAmount = price2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DeliveryOption getSelectedDeliveryOption() {
        return this.selectedDeliveryOption;
    }

    @NotNull
    public final Map<String, TieredTicketsCalendar> component11() {
        return this.calendarItems;
    }

    @NotNull
    public final Map<VisitDayName, CalendarName> component12() {
        return this.calendarNameItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Price getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Price getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BookingType getBookingType() {
        return this.bookingType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaymentUsed getPaymentUsed() {
        return this.paymentUsed;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getBookingDate() {
        return this.bookingDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Pricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final List<OrderItem> component8() {
        return this.orderItems;
    }

    @NotNull
    public final Map<String, GuestInOrder> component9() {
        return this.guestsInOrder;
    }

    @NotNull
    public final ExpressCheckoutModel copy(@NotNull BookingStatus bookingStatus, @NotNull BookingType bookingType, @NotNull String orderId, @NotNull String confirmationEmail, @Nullable PaymentUsed paymentUsed, @Nullable Date bookingDate, @NotNull Pricing pricing, @NotNull List<OrderItem> orderItems, @NotNull Map<String, GuestInOrder> guestsInOrder, @NotNull DeliveryOption selectedDeliveryOption, @NotNull Map<String, TieredTicketsCalendar> calendarItems, @NotNull Map<VisitDayName, CalendarName> calendarNameItems, @Nullable Price monthlyPaymentAmount, @Nullable Price downPaymentAmount) {
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        Intrinsics.checkNotNullParameter(bookingType, "bookingType");
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(confirmationEmail, "confirmationEmail");
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        Intrinsics.checkNotNullParameter(orderItems, "orderItems");
        Intrinsics.checkNotNullParameter(guestsInOrder, "guestsInOrder");
        Intrinsics.checkNotNullParameter(selectedDeliveryOption, "selectedDeliveryOption");
        Intrinsics.checkNotNullParameter(calendarItems, "calendarItems");
        Intrinsics.checkNotNullParameter(calendarNameItems, "calendarNameItems");
        return new ExpressCheckoutModel(bookingStatus, bookingType, orderId, confirmationEmail, paymentUsed, bookingDate, pricing, orderItems, guestsInOrder, selectedDeliveryOption, calendarItems, calendarNameItems, monthlyPaymentAmount, downPaymentAmount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpressCheckoutModel)) {
            return false;
        }
        ExpressCheckoutModel expressCheckoutModel = (ExpressCheckoutModel) other;
        return this.bookingStatus == expressCheckoutModel.bookingStatus && this.bookingType == expressCheckoutModel.bookingType && Intrinsics.areEqual(this.orderId, expressCheckoutModel.orderId) && Intrinsics.areEqual(this.confirmationEmail, expressCheckoutModel.confirmationEmail) && Intrinsics.areEqual(this.paymentUsed, expressCheckoutModel.paymentUsed) && Intrinsics.areEqual(this.bookingDate, expressCheckoutModel.bookingDate) && Intrinsics.areEqual(this.pricing, expressCheckoutModel.pricing) && Intrinsics.areEqual(this.orderItems, expressCheckoutModel.orderItems) && Intrinsics.areEqual(this.guestsInOrder, expressCheckoutModel.guestsInOrder) && Intrinsics.areEqual(this.selectedDeliveryOption, expressCheckoutModel.selectedDeliveryOption) && Intrinsics.areEqual(this.calendarItems, expressCheckoutModel.calendarItems) && Intrinsics.areEqual(this.calendarNameItems, expressCheckoutModel.calendarNameItems) && Intrinsics.areEqual(this.monthlyPaymentAmount, expressCheckoutModel.monthlyPaymentAmount) && Intrinsics.areEqual(this.downPaymentAmount, expressCheckoutModel.downPaymentAmount);
    }

    @Nullable
    public final Date getBookingDate() {
        return this.bookingDate;
    }

    @NotNull
    public final BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    @NotNull
    public final BookingType getBookingType() {
        return this.bookingType;
    }

    @NotNull
    public final Map<String, TieredTicketsCalendar> getCalendarItems() {
        return this.calendarItems;
    }

    @NotNull
    public final Map<VisitDayName, CalendarName> getCalendarNameItems() {
        return this.calendarNameItems;
    }

    @NotNull
    public final String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    @Nullable
    public final Price getDownPaymentAmount() {
        return this.downPaymentAmount;
    }

    @NotNull
    public final Map<String, GuestInOrder> getGuestsInOrder() {
        return this.guestsInOrder;
    }

    @Nullable
    public final Price getMonthlyPaymentAmount() {
        return this.monthlyPaymentAmount;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final List<OrderItem> getOrderItems() {
        return this.orderItems;
    }

    @Nullable
    public final PaymentUsed getPaymentUsed() {
        return this.paymentUsed;
    }

    @NotNull
    public final Pricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final DeliveryOption getSelectedDeliveryOption() {
        return this.selectedDeliveryOption;
    }

    public int hashCode() {
        int iHashCode = ((((((this.bookingStatus.hashCode() * 31) + this.bookingType.hashCode()) * 31) + this.orderId.hashCode()) * 31) + this.confirmationEmail.hashCode()) * 31;
        PaymentUsed paymentUsed = this.paymentUsed;
        int iHashCode2 = (iHashCode + (paymentUsed == null ? 0 : paymentUsed.hashCode())) * 31;
        Date date = this.bookingDate;
        int iHashCode3 = (((((((((((((iHashCode2 + (date == null ? 0 : date.hashCode())) * 31) + this.pricing.hashCode()) * 31) + this.orderItems.hashCode()) * 31) + this.guestsInOrder.hashCode()) * 31) + this.selectedDeliveryOption.hashCode()) * 31) + this.calendarItems.hashCode()) * 31) + this.calendarNameItems.hashCode()) * 31;
        Price price = this.monthlyPaymentAmount;
        int iHashCode4 = (iHashCode3 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.downPaymentAmount;
        return iHashCode4 + (price2 != null ? price2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpressCheckoutModel(bookingStatus=" + this.bookingStatus + ", bookingType=" + this.bookingType + ", orderId=" + this.orderId + ", confirmationEmail=" + this.confirmationEmail + ", paymentUsed=" + this.paymentUsed + ", bookingDate=" + this.bookingDate + ", pricing=" + this.pricing + ", orderItems=" + this.orderItems + ", guestsInOrder=" + this.guestsInOrder + ", selectedDeliveryOption=" + this.selectedDeliveryOption + ", calendarItems=" + this.calendarItems + ", calendarNameItems=" + this.calendarNameItems + ", monthlyPaymentAmount=" + this.monthlyPaymentAmount + ", downPaymentAmount=" + this.downPaymentAmount + ")";
    }
}
