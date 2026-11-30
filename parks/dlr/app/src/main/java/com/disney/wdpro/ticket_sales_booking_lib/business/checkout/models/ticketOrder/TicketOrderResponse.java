package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.TotalDepositDue;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketsCalendar;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.VisitDayName;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.DeliveryOption;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlement;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketEntitlementImpl;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketSalesAddressDeserializer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.MonthlyPaymentAmount;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierNameDescription;
import com.disney.wdpro.ticket_sales_base_lib.utils.JsonUtils;
import com.disney.wdpro.ticket_sales_booking_lib.business.calendar.Name;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ConfirmationPolicy;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.annualPass.AnnualPassOrderItemComponent;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.generalSales.TicketOrderItemComponent;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import edu.umd.cs.findbugs.annotations.SuppressWarnings;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@SuppressWarnings(justification = "The fields in this class are written using gson.", value = {"UWF_UNWRITTEN_FIELD"})
public class TicketOrderResponse implements Serializable {
    private static final SimpleDateFormat DATE_PARSER = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final Map<ProductCategoryType, Class<? extends OrderItemComponent>> ORDER_ITEM_COMPONENT_MODEL_MAP = createOrderItemComponentModel();
    private static final String TERM_TYPE_DLR_FLEX = "dlr-flex-annual";
    private static final long serialVersionUID = 1;
    private Calendar bookingDate;
    private BookingStatus bookingStatus;
    private String bookingTermsAndConditions;
    private p<String> calendarIds;
    private Map<VisitDayName, Name> calendarNames;
    private String confirmationEmail;
    private List<ConfirmationPolicy> confirmationPolicies;
    private String flexPassTermsAndCondition;
    private Map<String, GuestInOrder> guestsInOrder;
    private String id;
    private MonthlyPaymentAmount monthlyPaymentAmount;
    private String[] nameTitles;
    private List<OrderItem> orderItems;
    private PaymentUsed paymentUsedMasked;
    private Pricing pricing;
    private DeliveryOption selectedDeliveryOption;
    private Calendar sellableOnDate;
    private String sessionId;
    private String storeId;
    private String supportedDeliveryOptionsLink;
    private LinkedHashSet<TicketEntitlement> ticketEntitlements;
    private TieredTicketCalendarMap tieredTicketCalendarMap;
    private Map<String, String> titleToGenderMap;
    private TotalDepositDue totalDepositDue;
    private int totalNumberOfItems;

    private static class BookingServiceResponseDeserializer implements JsonDeserializer<TicketOrderResponse> {
        private final ProductCategoryType categoryType;
        private final Calendar sellableOnDate;
        private final String sessionId;

        BookingServiceResponseDeserializer(String str, Calendar calendar, ProductCategoryType productCategoryType) {
            this.sessionId = str;
            this.sellableOnDate = calendar;
            this.categoryType = productCategoryType;
        }

        private static String getUrlFromLinks(JsonObject jsonObject, String str) {
            return jsonObject.getAsJsonObject(str).get("href").getAsString();
        }

        private static String idFromLinks(JsonObject jsonObject, String str) {
            return TicketOrderResponse.getLastSegment(getUrlFromLinks(jsonObject.getAsJsonObject("links"), str));
        }

        private void parseAmountToPay(JsonDeserializationContext jsonDeserializationContext, TicketOrderResponse ticketOrderResponse, JsonObject jsonObject) {
            if (jsonObject.has("monthlyPaymentAmount")) {
                ticketOrderResponse.totalDepositDue = (TotalDepositDue) jsonDeserializationContext.deserialize(jsonObject.get("totalDepositDue"), TotalDepositDue.class);
                ticketOrderResponse.monthlyPaymentAmount = (MonthlyPaymentAmount) jsonDeserializationContext.deserialize(jsonObject.get("monthlyPaymentAmount"), MonthlyPaymentAmount.class);
            }
            ticketOrderResponse.pricing = (Pricing) jsonDeserializationContext.deserialize(jsonObject.get("pricing"), Pricing.class);
        }

        private void parseCalendarInformation(TicketOrderResponse ticketOrderResponse, JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement;
            if (jsonObject.has("calendarIds") && (jsonElement = jsonObject.get("calendarIds")) != null) {
                ticketOrderResponse.calendarIds = p.b(jsonElement.getAsString());
            }
            JsonElement jsonElement2 = jsonObject.get("calendars");
            if (jsonElement2 != null) {
                ticketOrderResponse.tieredTicketCalendarMap = (TieredTicketCalendarMap) jsonDeserializationContext.deserialize(jsonElement2, TieredTicketCalendarMap.class);
            }
            JsonElement jsonElement3 = jsonObject.get("calendarNames");
            if (jsonElement3 != null) {
                ticketOrderResponse.calendarNames = q1.t();
                JsonUtils.populateMapFromJson(jsonElement3.getAsJsonObject(), jsonDeserializationContext, new JsonUtils.KeyDeserializer<VisitDayName>() { // from class: com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder.TicketOrderResponse.BookingServiceResponseDeserializer.1
                    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
                    public VisitDayName m269deserialize(String str) {
                        return VisitDayName.findById(str);
                    }
                }, Name.class, ticketOrderResponse.calendarNames);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        private void parseGuestsInOrder(ProductCategoryType productCategoryType, TicketOrderResponse ticketOrderResponse, JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonArray asJsonArray = jsonObject.getAsJsonArray(CheckInServiceConstantsKt.PATH_GUESTS);
            if (asJsonArray == null) {
                if (productCategoryType == ProductCategoryType.ANNUAL_PASS_RENEWALS || productCategoryType == ProductCategoryType.ANNUAL_PASS_UPGRADE) {
                    throw new JsonParseException("Guests not returned in AnnualPass renewals/upgrades");
                }
            } else {
                ticketOrderResponse.guestsInOrder = q1.t();
                for (int i = 0; i < asJsonArray.size(); i++) {
                    GuestInOrder guestInOrder = (GuestInOrder) jsonDeserializationContext.deserialize(asJsonArray.get(i), GuestInOrder.class);
                    ticketOrderResponse.guestsInOrder.put(guestInOrder.getParticipantId(), guestInOrder);
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        private void parseNameTitles(TicketOrderResponse ticketOrderResponse, JsonObject jsonObject) throws JsonParseException {
            ProductCategoryType productCategoryType = this.categoryType;
            if (productCategoryType == ProductCategoryType.ANNUAL_PASS_UPGRADE || productCategoryType == ProductCategoryType.ANNUAL_PASS_SALES) {
                try {
                    JsonArray asJsonArray = jsonObject.getAsJsonObject("orderItems").getAsJsonArray("entries");
                    JsonArray asJsonArray2 = asJsonArray.get(0).getAsJsonObject().getAsJsonObject("guestInfoForm").getAsJsonObject("form").getAsJsonObject("guestInfo1").getAsJsonObject("prefix").getAsJsonArray("options");
                    if (asJsonArray2 == null || asJsonArray2.size() == 0) {
                        throw new JsonParseException("Prefix name titles are missing");
                    }
                    ArrayList arrayListI = n1.i();
                    for (int i = 0; i < asJsonArray2.size(); i++) {
                        JsonObject asJsonObject = asJsonArray2.get(i).getAsJsonObject();
                        String strReplace = asJsonObject.get("text").toString().replace("\"", "");
                        if (!y.b(strReplace)) {
                            arrayListI.add(strReplace);
                            JsonElement jsonElement = asJsonObject.get("info");
                            if (jsonElement == null || jsonElement.getAsJsonObject().get("gender") == null) {
                                throw new JsonParseException("Gender not found, corresponding to the title: " + strReplace);
                            }
                            ticketOrderResponse.titleToGenderMap.put(strReplace, jsonElement.getAsJsonObject().get("gender").getAsString());
                        }
                    }
                    ticketOrderResponse.nameTitles = new String[arrayListI.size()];
                    arrayListI.toArray(ticketOrderResponse.nameTitles);
                } catch (Exception unused) {
                    throw new JsonParseException("Exception trying to parse the name titles");
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        private void parseTermsAndCondition(TicketOrderResponse ticketOrderResponse, JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            String asString = null;
            if (jsonObject.has("termsAndConditionsAdditional")) {
                Iterator it = jsonObject.getAsJsonArray("termsAndConditionsAdditional").iterator();
                while (it.hasNext()) {
                    JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
                    if (asJsonObject.has("termType") && asJsonObject.get("termType").getAsString().equals(TicketOrderResponse.TERM_TYPE_DLR_FLEX)) {
                        asString = asJsonObject.get("policyIds").getAsJsonArray().get(0).getAsString();
                    }
                }
            }
            if (!jsonObject.has("termsAndConditions")) {
                throw new JsonParseException("termsAndConditions missing");
            }
            JsonElement jsonElement = jsonObject.get("termsAndConditions");
            JsonArray asJsonArray = jsonElement.getAsJsonObject().getAsJsonArray("confirmationPolicies");
            if (asJsonArray != null) {
                ticketOrderResponse.confirmationPolicies = n1.i();
                Iterator it2 = asJsonArray.iterator();
                while (it2.hasNext()) {
                    ticketOrderResponse.confirmationPolicies.add((ConfirmationPolicy) jsonDeserializationContext.deserialize((JsonElement) it2.next(), ConfirmationPolicy.class));
                }
            }
            Iterator it3 = jsonElement.getAsJsonObject().getAsJsonArray("policies").iterator();
            while (it3.hasNext()) {
                JsonObject asJsonObject2 = ((JsonElement) it3.next()).getAsJsonObject();
                if (asJsonObject2.has(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID) && asJsonObject2.has("descriptions") && asJsonObject2.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID).getAsString().equals(asString)) {
                    JsonArray asJsonArray2 = asJsonObject2.get("descriptions").getAsJsonArray();
                    if (asJsonArray2.size() > 0) {
                        JsonObject asJsonObject3 = asJsonArray2.get(0).getAsJsonObject();
                        if (asJsonObject3.has("description")) {
                            ticketOrderResponse.flexPassTermsAndCondition = asJsonObject3.get("description").getAsJsonObject().get("text").getAsString();
                        }
                    }
                }
            }
        }

        private void parseTheOrderItems(TicketOrderResponse ticketOrderResponse, JsonObject jsonObject, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            ticketOrderResponse.orderItems = n1.i();
            ticketOrderResponse.totalNumberOfItems = jsonObject.get("totalNumberOfItems").getAsInt();
            JsonArray asJsonArray = jsonObject.getAsJsonObject("orderItems").getAsJsonArray("entries");
            for (int i = 0; i < asJsonArray.size(); i++) {
                JsonObject asJsonObject = asJsonArray.get(i).getAsJsonObject();
                OrderItem orderItem = new OrderItem();
                if (asJsonObject.has(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
                    orderItem.confirmationNumber = asJsonObject.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER).getAsString();
                }
                orderItem.id = idFromLinks(asJsonObject, "self");
                orderItem.orderItemComponent = (OrderItemComponent) jsonDeserializationContext.deserialize(asJsonObject.get("components"), (Type) TicketOrderResponse.ORDER_ITEM_COMPONENT_MODEL_MAP.get(this.categoryType));
                orderItem.orderItemComponent.toString();
                boolean z = true;
                s.e(orderItem.getQuantity() > 0, "Should have at least 1 order item.");
                if (((ParticipantComponents) jsonDeserializationContext.deserialize(asJsonObject.get("participants"), ParticipantComponents.class)).getParticipants().size() <= 0) {
                    z = false;
                }
                s.e(z, "(participantComponents.getParticipants().size() == 0)");
                orderItem.entitlementAssignment = (OrderItem.GuestsWithThisOrderItem) jsonDeserializationContext.deserialize(asJsonObject.get("entitlementAssignment"), OrderItem.GuestsWithThisOrderItem.class);
                ticketOrderResponse.orderItems.add(orderItem);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public TicketOrderResponse m268deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            try {
                TicketOrderResponse ticketOrderResponse = new TicketOrderResponse();
                ticketOrderResponse.sessionId = this.sessionId;
                ticketOrderResponse.sellableOnDate = this.sellableOnDate;
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                ticketOrderResponse.id = idFromLinks(asJsonObject, "self");
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("links");
                if (asJsonObject2.has("supportedDeliveryOptions")) {
                    ticketOrderResponse.supportedDeliveryOptionsLink = getUrlFromLinks(asJsonObject2, "supportedDeliveryOptions");
                } else if (asJsonObject2.has("deliveryOption")) {
                    ticketOrderResponse.selectedDeliveryOption = (DeliveryOption) jsonDeserializationContext.deserialize(asJsonObject.get("deliveryOption"), DeliveryOption.class);
                }
                parseAmountToPay(jsonDeserializationContext, ticketOrderResponse, asJsonObject);
                ticketOrderResponse.bookingStatus = (BookingStatus) jsonDeserializationContext.deserialize(asJsonObject.get(EventConstantsKt.CHECK_IN_STATUS), BookingStatus.class);
                if (ticketOrderResponse.bookingStatus == BookingStatus.BOOKED && asJsonObject.has("ticketAssignments")) {
                    try {
                        TicketOrderResponse.parseTicketEntitlements(jsonDeserializationContext, ticketOrderResponse, asJsonObject);
                    } catch (Exception unused) {
                    }
                }
                if (asJsonObject.has("payments")) {
                    ArrayList arrayListI = n1.i();
                    for (JsonElement jsonElement2 : asJsonObject.getAsJsonArray("payments")) {
                        if (jsonElement2.getAsJsonObject().has("paymentCard") && jsonElement2.getAsJsonObject().has("paymentReference")) {
                            throw new JsonParseException("More then one payment was found.");
                        }
                        if (jsonElement2.getAsJsonObject().has("paymentCard")) {
                            arrayListI.add((PaymentUsed) jsonDeserializationContext.deserialize(jsonElement2.getAsJsonObject().get("paymentCard"), PaymentUsed.class));
                        } else if (jsonElement2.getAsJsonObject().has("paymentReference")) {
                            arrayListI.add((PaymentUsed) jsonDeserializationContext.deserialize(jsonElement2.getAsJsonObject().get("paymentReference"), PaymentUsed.class));
                        }
                    }
                    if (arrayListI.size() > 0) {
                        ticketOrderResponse.paymentUsedMasked = (PaymentUsed) arrayListI.get(0);
                    }
                }
                if (asJsonObject.has("storeId")) {
                    ticketOrderResponse.storeId = asJsonObject.get("storeId").getAsString();
                }
                if (asJsonObject.has("bookingDate")) {
                    try {
                        Date date = TicketOrderResponse.DATE_PARSER.parse(asJsonObject.get("bookingDate").getAsString());
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        ticketOrderResponse.bookingDate = calendar;
                    } catch (ParseException e) {
                        throw new JsonParseException(e);
                    }
                }
                if (asJsonObject.has("confirmationEmails")) {
                    JsonArray asJsonArray = asJsonObject.getAsJsonArray("confirmationEmails");
                    if (asJsonArray.size() > 0) {
                        ticketOrderResponse.confirmationEmail = asJsonArray.get(0).getAsJsonObject().get("emailAddress").getAsString();
                    }
                }
                parseTermsAndCondition(ticketOrderResponse, asJsonObject, jsonDeserializationContext);
                JsonElement jsonElement3 = asJsonObject.get("bookingTermsAndConditions");
                if (jsonElement3 == null || jsonElement3.isJsonNull()) {
                    throw new JsonParseException("Booking T&C Id missing");
                }
                ticketOrderResponse.bookingTermsAndConditions = jsonElement3.getAsString();
                parseCalendarInformation(ticketOrderResponse, asJsonObject, jsonDeserializationContext);
                parseTheOrderItems(ticketOrderResponse, asJsonObject, jsonDeserializationContext);
                parseNameTitles(ticketOrderResponse, asJsonObject);
                parseGuestsInOrder(this.categoryType, ticketOrderResponse, asJsonObject, jsonDeserializationContext);
                return ticketOrderResponse;
            } catch (NullPointerException e2) {
                throw new JsonParseException(e2);
            }
        }
    }

    public static final class OrderItem implements Serializable {
        private static final long serialVersionUID = 1;
        private String confirmationNumber;
        private GuestsWithThisOrderItem entitlementAssignment;
        private String id;
        private OrderItemComponent orderItemComponent;

        private static class GuestsWithThisOrderItem implements Serializable {
            private static final long serialVersionUID = 1;
            private List<String> guestReferenceIds;

            private GuestsWithThisOrderItem() {
            }
        }

        public p<String> getCalendarId() {
            return this.orderItemComponent.getCalendarId();
        }

        public p<String> getConfirmationNumber() {
            String strA = y.a(this.confirmationNumber);
            this.confirmationNumber = strA;
            return p.b(strA);
        }

        public List<String> getGuestParticipantIdsWithThisOrderItem() {
            GuestsWithThisOrderItem guestsWithThisOrderItem = this.entitlementAssignment;
            if (guestsWithThisOrderItem != null) {
                return guestsWithThisOrderItem.guestReferenceIds;
            }
            return null;
        }

        public p<String> getItemName() {
            return p.b(this.orderItemComponent.getItemName());
        }

        public OrderItemComponent getOrderItemComponent() {
            return this.orderItemComponent;
        }

        public String getOrderItemId() {
            return this.id;
        }

        public Set<String> getProductInstanceIds() {
            return this.orderItemComponent.getProductInstanceIds();
        }

        public int getQuantity() {
            return this.orderItemComponent.getQuantity();
        }

        public String toString() {
            return "Order Item = " + this.id + " PIBI = " + getProductInstanceIds();
        }

        private OrderItem() {
        }
    }

    private static final class ParticipantComponents implements Serializable {
        private static final long serialVersionUID = 1;
        private List<ParticipantEntry> entries;
        private Links links;

        private static final class ParticipantEntry implements Serializable {
            private static final long serialVersionUID = 1;
            private Links links;
            private Participant participant;

            private static final class Participant implements Serializable {
                private static final long serialVersionUID = 1;
                private String participantId;

                private Participant() {
                }
            }

            private ParticipantEntry() {
            }

            private Participant getParticipant() {
                return this.participant;
            }
        }

        private ParticipantComponents() {
        }

        private Links getLinks() {
            return this.links;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public v0<ParticipantEntry> getParticipants() {
            return v0.r(this.entries);
        }
    }

    public static final class TermsAndConditionsLink implements Serializable {
        private static final long serialVersionUID = 1;
        private String termsAndConditionsId;
        private String ticketStoreLink;

        private TermsAndConditionsLink() {
        }

        public String getTermsAndConditionsId() {
            return this.termsAndConditionsId;
        }

        public String getTicketStoreLink() {
            return this.ticketStoreLink;
        }
    }

    private static Map<ProductCategoryType, Class<? extends OrderItemComponent>> createOrderItemComponentModel() {
        HashMap mapT = q1.t();
        mapT.put(ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS, TicketOrderItemComponent.class);
        mapT.put(ProductCategoryType.MAX_PASS, TicketOrderItemComponent.class);
        mapT.put(ProductCategoryType.MEMORY_MAKER, TicketOrderItemComponent.class);
        mapT.put(ProductCategoryType.PHOTO_PASS, TicketOrderItemComponent.class);
        mapT.put(ProductCategoryType.ANNUAL_PASS_RENEWALS, AnnualPassOrderItemComponent.class);
        mapT.put(ProductCategoryType.ANNUAL_PASS_UPGRADE, AnnualPassOrderItemComponent.class);
        mapT.put(ProductCategoryType.ANNUAL_PASS_SALES, AnnualPassOrderItemComponent.class);
        if (mapT.size() == ProductCategoryType.values().length) {
            return mapT;
        }
        throw new IllegalStateException("Not all product category types are mapped to OrderItemComponent.");
    }

    public static h getDecoder(String str, Calendar calendar, ProductCategoryType productCategoryType) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(TicketOrderResponse.class, new BookingServiceResponseDeserializer(str, calendar, productCategoryType));
        gsonBuilder.registerTypeAdapter(BookingStatus.class, new BookingStatus.BookingStatusDeserializer());
        gsonBuilder.registerTypeAdapter(Pricing.class, new Pricing.PricingDeserializer());
        gsonBuilder.registerTypeAdapter(Price.class, new Price.PriceDeserializer());
        gsonBuilder.registerTypeAdapter(TotalDepositDue.class, new TotalDepositDue.TotalDepositDueDeserializer());
        gsonBuilder.registerTypeAdapter(TicketEntitlementImpl.class, new TicketEntitlementImpl.TicketEntitlementDeserializer());
        gsonBuilder.registerTypeAdapter(TieredTicketCalendarMap.class, TieredTicketCalendarMap.getDeserializer());
        gsonBuilder.registerTypeAdapter(TieredTicketsCalendar.class, TieredTicketsCalendar.getDeserializer());
        gsonBuilder.registerTypeAdapter(TicketTierNameDescription.class, TicketTierNameDescription.getDeserializer());
        gsonBuilder.registerTypeAdapter(GuestInOrder.class, new GuestInOrder.GuestInOrderDeserializer());
        gsonBuilder.registerTypeAdapter(DisplayNameMap.class, new DisplayNameMap.DisplayNameMapDeserializer());
        gsonBuilder.registerTypeAdapter(MonthlyPaymentAmount.class, new MonthlyPaymentAmount.MonthlyPaymentAmountDeserializer());
        gsonBuilder.registerTypeAdapter(ConfirmationPolicy.class, new ConfirmationPolicy.ConfirmationPolicyDeserializer());
        gsonBuilder.registerTypeAdapter(Address.class, new TicketSalesAddressDeserializer());
        return new h.a(gsonBuilder);
    }

    public static String getLastSegment(String str) {
        try {
            String path = new URI(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (URISyntaxException unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void parseTicketEntitlements(JsonDeserializationContext jsonDeserializationContext, TicketOrderResponse ticketOrderResponse, JsonObject jsonObject) {
        ticketOrderResponse.ticketEntitlements = t2.m();
        Iterator it = jsonObject.getAsJsonArray("ticketAssignments").iterator();
        while (it.hasNext()) {
            try {
                TicketEntitlement ticketEntitlement = (TicketEntitlement) jsonDeserializationContext.deserialize((JsonElement) it.next(), TicketEntitlementImpl.class);
                if (ticketEntitlement != null) {
                    ticketOrderResponse.ticketEntitlements.add(ticketEntitlement);
                }
            } catch (Exception unused) {
            }
        }
    }

    public p<Calendar> getBookingDate() {
        return p.b(this.bookingDate);
    }

    public BookingStatus getBookingStatus() {
        return this.bookingStatus;
    }

    public String getBookingTermsAndConditionsId() {
        return this.bookingTermsAndConditions;
    }

    public p<String> getCalendarIds() {
        return this.calendarIds;
    }

    public p<Map<VisitDayName, Name>> getCalendarNames() {
        return p.b(this.calendarNames);
    }

    public p<TieredTicketCalendarMap> getCalendars() {
        return p.b(this.tieredTicketCalendarMap);
    }

    public String getConfirmationEmail() {
        return this.confirmationEmail;
    }

    public p<List<ConfirmationPolicy>> getConfirmationPolicies() {
        return p.b(this.confirmationPolicies);
    }

    public String getFlexPassTermsAndCondition() {
        return this.flexPassTermsAndCondition;
    }

    public Map<String, GuestInOrder> getGuestsInOrder() {
        return this.guestsInOrder;
    }

    public p<MonthlyPaymentAmount> getMonthlyPaymentAmount() {
        return p.b(this.monthlyPaymentAmount);
    }

    public String[] getNameTitles() {
        return (String[]) this.nameTitles.clone();
    }

    public String getOrderId() {
        return this.id;
    }

    public v0<OrderItem> getOrderItems() {
        return v0.r(this.orderItems);
    }

    public p<PaymentUsed> getPaymentUsed() {
        return p.b(this.paymentUsedMasked);
    }

    public Pricing getPricing() {
        return this.pricing;
    }

    public DeliveryOption getSelectedDeliveryOption() {
        return this.selectedDeliveryOption;
    }

    public p<Calendar> getSellableOnDate() {
        return p.b(this.sellableOnDate);
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSupportedDeliveryOptionsLink() {
        return this.supportedDeliveryOptionsLink;
    }

    public p<v0<TicketEntitlement>> getTicketEntitlements() {
        LinkedHashSet<TicketEntitlement> linkedHashSet = this.ticketEntitlements;
        return (linkedHashSet == null || linkedHashSet.isEmpty()) ? p.a() : p.e(v0.r(this.ticketEntitlements));
    }

    public int getTicketsQuantity() {
        Iterator<OrderItem> it = this.orderItems.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += it.next().getQuantity();
        }
        return quantity;
    }

    public String getTitleGender(String str) {
        return this.titleToGenderMap.get(str);
    }

    public Map<String, String> getTitleToGenderMap() {
        return q1.u(this.titleToGenderMap);
    }

    public p<TotalDepositDue> getTotalDepositDue() {
        return p.b(this.totalDepositDue);
    }

    public int getTotalNumberOfItems() {
        return this.totalNumberOfItems;
    }

    public boolean isGuestOnMonthlyPaymentPlan() {
        return (this.monthlyPaymentAmount == null || this.totalDepositDue == null) ? false : true;
    }

    private TicketOrderResponse() {
        this.titleToGenderMap = q1.t();
        this.calendarIds = p.a();
    }
}
