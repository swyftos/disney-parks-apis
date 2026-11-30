package com.disney.wdpro.service.business.dining;

import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.business.itinerary.ItineraryApiRequest;
import com.disney.wdpro.service.dto.DineOfferConflictsDTO;
import com.disney.wdpro.service.dto.DiningReservationDetailsDTO;
import com.disney.wdpro.service.dto.GuestDTO;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.deserializer.DateDeserializer;
import com.disney.wdpro.service.model.deserializer.WarningDeserializer;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.disney.wdpro.service.model.dining.DineOffer;
import com.disney.wdpro.service.model.dining.DineOrder;
import com.disney.wdpro.service.model.dining.DiningAvailabilities;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.DiningPaymentReference;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import com.disney.wdpro.service.model.dining.OrderConfirmation;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.dining.SpecialRequest;
import com.disney.wdpro.service.model.dining.SubmitOrderModel;
import com.disney.wdpro.service.model.dining.dinnershows.DinnerShow;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailabilities;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailability;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailabilityDeserializer;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailabilityFacets;
import com.disney.wdpro.service.model.dining.explorer.ExplorerFacetDeserializer;
import com.disney.wdpro.service.model.fnf.AccessClassificationType;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.model.serializer.AddOnProductSerializer;
import com.disney.wdpro.service.util.URLUtils;
import com.google.common.base.e;
import com.google.common.base.m;
import com.google.common.base.p;
import com.google.common.base.v;
import com.google.common.collect.u0;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public class DiningApiClientImpl implements DiningApiClient {
    public static final int DEFAULT_SERVER_AGE = 18;
    private static final String EXCLUDE = "exclude";
    private static final String EXISTING_ROOM_RESERVATIONS = "existingRoomReservations";
    public static final int FIRST_GROUP = 1;
    private static final String GROUP_OFFERS_BY_PRODUCT = "groupOffersByProduct";
    public static final String GUEST_INFO = "guestInfo";
    private static final String INCLUDE_PRE_PAID = "includePrePaid";
    public static final String LEGACY_MODS_RESERVATION_SERVICE_PATH = "reservation-service/guest/%s/reservation/dining";
    public static final String LEGACY_RESERVATION_SERVICE_PATH = "reservation-service/reservation/dining";
    private static final String MEAL_PERIOD = "mealPeriod";
    public static final int NO_VALID_AGE = 0;
    private static final String PARTY_SIZE = "partySize";
    private static final String RESERVATION_CONFLICTING_ITEMS_SERVICE_PATH = "reservation-service/conflicting-items";
    private static final String SEARCH_DATE = "searchDate";
    private static final String SEARCH_TIME = "searchTime";
    private static final String SPECIAL_NEEDS = "specialNeeds";
    public static final int STATUS_CODE_OK = 200;
    private static final String X_APP_INTEGRATION = "x-app-integration";
    private y client;
    private BookingEnvironment environment;
    private FeatureToggleWrapper featureToggleWrapper;
    private ItineraryApiClient itineraryApiClient;
    private x time;

    private static class OrderConfirmationDeserializer implements JsonDeserializer<OrderConfirmation> {
        private OrderConfirmationDeserializer() {
        }

        /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
        public OrderConfirmation m85deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (!asJsonObject.has(APIConstants.JsonKeys.ORDER_ITEMS)) {
                return null;
            }
            JsonObject asJsonObject2 = asJsonObject.get(APIConstants.JsonKeys.ORDER_ITEMS).getAsJsonObject();
            if (!asJsonObject2.has(APIConstants.JsonKeys.ENTRIES)) {
                return null;
            }
            JsonArray asJsonArray = asJsonObject2.get(APIConstants.JsonKeys.ENTRIES).getAsJsonArray();
            if (asJsonArray.size() <= 0) {
                return null;
            }
            JsonObject asJsonObject3 = asJsonArray.get(0).getAsJsonObject();
            if (asJsonObject3.has(APIConstants.JsonKeys.CONFIRMATION_NUMBER)) {
                return new OrderConfirmation(asJsonObject3.get(APIConstants.JsonKeys.CONFIRMATION_NUMBER).getAsString());
            }
            return null;
        }
    }

    public enum TimeType {
        MEAL_PERIOD(DiningApiClientImpl.MEAL_PERIOD),
        TIME_INTERVAL("time");

        private final String parameterId;

        TimeType(String str) {
            this.parameterId = str;
        }
    }

    @Inject
    public DiningApiClientImpl(y yVar, BookingEnvironment bookingEnvironment, ItineraryApiClient itineraryApiClient, x xVar, FeatureToggleWrapper featureToggleWrapper) {
        p.s(yVar);
        p.s(bookingEnvironment);
        this.client = yVar;
        this.environment = bookingEnvironment;
        this.itineraryApiClient = itineraryApiClient;
        this.time = xVar;
        this.featureToggleWrapper = featureToggleWrapper;
    }

    private String buildResortReservationParam(ResortReservation resortReservation) {
        if (resortReservation == null) {
            return null;
        }
        Date startDate = resortReservation.getStartDate();
        Date endDate = resortReservation.getEndDate();
        String resortId = resortReservation.getResortId();
        if (startDate == null || endDate == null || resortId == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormatQ = this.time.q();
        String str = simpleDateFormatQ.format(startDate);
        String str2 = simpleDateFormatQ.format(endDate);
        String[] strArrSplit = resortId.split(Constants.SEMICOLON_STRING);
        return String.format("%s,%s,%s", str, str2, String.format("%s/facility-service/resorts/%s", this.environment.getServiceBaseUrl(), strArrSplit.length > 0 ? strArrSplit[0] : ""));
    }

    private DiningReservationDetails convertDTOtoReservationDetails(DiningReservationDetailsDTO diningReservationDetailsDTO) {
        DiningReservationDetails.Builder builder = new DiningReservationDetails.Builder();
        builder.type(diningReservationDetailsDTO.getType());
        builder.status(diningReservationDetailsDTO.getStatus());
        builder.cancellationAvailable(diningReservationDetailsDTO.isCancellationAvailable());
        builder.modificationAvailable(diningReservationDetailsDTO.isModificationAvailable());
        builder.reservationNumber(diningReservationDetailsDTO.getReservationId());
        builder.contactName(diningReservationDetailsDTO.getContactName());
        builder.cardTypeAndCardNumber(diningReservationDetailsDTO.getTransactionDetail());
        builder.partyMix(diningReservationDetailsDTO.getPartyMix());
        if (diningReservationDetailsDTO.getPartyMix().getGuests().d()) {
            ArrayList arrayListH = u0.h();
            PartyMix.Builder builder2 = new PartyMix.Builder();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            for (GuestDTO guestDTO : (List) diningReservationDetailsDTO.getPartyMix().getGuests().c()) {
                if (guestDTO.getAgeGroup().d()) {
                    String str = (String) guestDTO.getAgeGroup().c();
                    if (PartyMix.ADULT.equals(str)) {
                        i++;
                    } else if (PartyMix.CHILD.equals(str)) {
                        i2++;
                    } else if (PartyMix.INFANT.equals(str)) {
                        i3++;
                    } else if (PartyMix.JUNIOR.equals(str)) {
                        i4++;
                    } else if (PartyMix.SENIOR.equals(str)) {
                        i5++;
                    }
                }
                arrayListH.add(new Guest.Builder(guestDTO).build());
            }
            builder2.adult(i);
            builder2.child(i2);
            builder2.infant(i3);
            builder2.junior(i4);
            builder2.senior(i5);
            builder.partyMix(builder2.build());
            builder.guests(arrayListH);
        }
        if (diningReservationDetailsDTO.getPartyMix().getPrimaryGuest().d()) {
            builder.primaryGuest(new Guest.Builder((GuestDTO) diningReservationDetailsDTO.getPartyMix().getPrimaryGuest().c()).build());
        }
        if (diningReservationDetailsDTO.getPreOrder() != null) {
            builder.preOrderStartDateTime(diningReservationDetailsDTO.getPreOrder().getStartDateTime());
            builder.preOrderEligible(diningReservationDetailsDTO.getPreOrder().isEligible());
        } else {
            builder.preOrderEligible(false);
        }
        return builder.build();
    }

    private String getDineBookingEndpoint() {
        FeatureToggleWrapper featureToggleWrapper = this.featureToggleWrapper;
        return (featureToggleWrapper == null || !featureToggleWrapper.isNewDineBookingEndpointEnabled()) ? this.environment.getServiceBaseUrl() : this.environment.getDineBookingBaseUrl();
    }

    private String getFormattedLink(String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        return iIndexOf < 0 ? str : str.substring(iIndexOf);
    }

    private boolean getSpecialRequestResponse(y yVar, DiningOrder diningOrder) throws IOException {
        UpdateDiningOrder updateDiningOrder = new UpdateDiningOrder(yVar, diningOrder, null);
        SpecialRequest.SpecialRequestForm form = diningOrder.getItem().getSpecialRequestForm().getForm();
        String selectedOptions = updateDiningOrder.getSelectedOptions(APIConstants.UrlParams.ALLERGIES, (form.getAllergies() == null || form.getAllergies().getOptions() == null) ? u0.h() : form.getAllergies().getOptions());
        String selectedOptions2 = updateDiningOrder.getSelectedOptions(APIConstants.UrlParams.ACCESSIBILITY_REQUESTS, (form.getAccessibilityRequests() == null || form.getAccessibilityRequests().getOptions() == null) ? u0.h() : form.getAccessibilityRequests().getOptions());
        if (selectedOptions.length() > 0 || selectedOptions2.length() > 0) {
            return updateDiningOrder.execute();
        }
        return true;
    }

    private String getUpdateDiningOrderBody(List<Guest> list) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Guest guest : list) {
            String str = GUEST_INFO + i;
            int age = guest.getAge() == 0 ? 18 : guest.getAge();
            sb.append(str);
            sb.append("[age]=");
            sb.append(age);
            sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            sb.append(str);
            sb.append("[firstName]=");
            sb.append(guest.getFirstName());
            sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            sb.append(str);
            sb.append("[lastName]=");
            sb.append(guest.getLastName());
            sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            if (guest.getEmails() != null && !guest.getEmails().isEmpty()) {
                try {
                    sb.append(str);
                    sb.append("[emailAddress]=");
                    sb.append(URLEncoder.encode(guest.getEmails().get(0).getEmailAddress(), e.c.name()));
                    sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
                } catch (UnsupportedEncodingException e) {
                    e.getMessage();
                }
            }
            if (guest.getPhones() != null && !guest.getPhones().isEmpty()) {
                sb.append(str);
                sb.append("[phoneNumber]=");
                sb.append(guest.getPhones().get(0).getPhoneNumber());
                sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            }
            if (!v.b(guest.getSwid())) {
                sb.append(str);
                sb.append("[swid]=");
                sb.append(guest.getSwid());
                sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            }
            sb.append(str);
            sb.append("[participantId]=");
            sb.append(i);
            sb.append(com.disney.wdpro.service.utils.Constants.AMPERSAND);
            i++;
        }
        sb.deleteCharAt(sb.lastIndexOf(com.disney.wdpro.service.utils.Constants.AMPERSAND));
        return sb.toString();
    }

    private JSONObject getUpdatePartyGuestsBody(Collection<Guest> collection) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            for (Guest guest : collection) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                int age = 18;
                if (guest != null) {
                    if (guest.getAge() != 0) {
                        age = guest.getAge();
                    }
                    jSONObject2.put(com.disney.wdpro.service.utils.Constants.AGE, age);
                    if (!v.b(guest.getGuid())) {
                        jSONObject3.put(com.disney.wdpro.service.utils.Constants.VALUE, guest.getGuid());
                        jSONObject3.put("type", com.disney.wdpro.service.utils.Constants.GUID);
                    } else if (!v.b(guest.getSwid())) {
                        jSONObject3.put(com.disney.wdpro.service.utils.Constants.VALUE, guest.getSwid());
                        jSONObject3.put("type", "swid");
                    } else if (v.b(guest.getXid())) {
                        jSONObject2.put(com.disney.wdpro.service.utils.Constants.PARTICIPANT_ID, "");
                    } else {
                        jSONObject3.put(com.disney.wdpro.service.utils.Constants.VALUE, guest.getXid());
                        jSONObject3.put("type", "xid");
                    }
                    if (jSONObject3.length() > 0) {
                        jSONArray2.put(jSONObject3);
                        jSONObject2.put(com.disney.wdpro.service.utils.Constants.IDENTIFIERS, jSONArray2);
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(com.disney.wdpro.service.utils.Constants.FIRST_NAME, guest.getFirstName());
                    jSONObject4.put(com.disney.wdpro.service.utils.Constants.LAST_NAME, guest.getLastName());
                    jSONObject2.put(APIConstants.JsonKeys.NAME, jSONObject4);
                    jSONArray.put(jSONObject2);
                } else {
                    jSONObject2.put(com.disney.wdpro.service.utils.Constants.AGE, 18);
                    jSONObject2.put(APIConstants.JsonKeys.NAME, new JSONObject());
                    jSONObject2.put(com.disney.wdpro.service.utils.Constants.PARTICIPANT_ID, "");
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(com.disney.wdpro.service.utils.Constants.PARTICIPANTS, jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException("Failed to create body", e);
        }
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    @Deprecated
    public DineOrderConfirmation bookDiningOrder(DineOrder dineOrder, Guest guest) throws IOException {
        String bookingTermsAndConditions = dineOrder.getBookingTermsAndConditions();
        String href = dineOrder.getLinks().get(com.disney.wdpro.service.utils.Constants.SUBMIT).getHref();
        String emailAddress = (guest.getEmails() == null || guest.getEmails().isEmpty()) ? "" : guest.getEmails().get(0).getEmailAddress();
        return (DineOrderConfirmation) this.client.d(getDineBookingEndpoint(), DineOrderConfirmation.class).b().f(getFormattedLink(href, com.disney.wdpro.service.utils.Constants.BOOKING_SERVICE)).n().p(new j0.c().c(APIConstants.UrlParams.ACCEPTED_TERMS_AND_CONDITIONS_ID, bookingTermsAndConditions).c("email", emailAddress).c(APIConstants.UrlParams.CONFIRM_EMAIL, emailAddress).f().h()).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation bookDiningOrderAPP(DiningOrder diningOrder, Guest guest) throws IOException {
        String bookingTermsAndConditions = diningOrder.getBookingTermsAndConditions();
        String urlFromMap = URLUtils.getUrlFromMap(diningOrder.getLinks(), com.disney.wdpro.service.utils.Constants.SUBMIT);
        String strReplaceAll = "";
        String emailAddress = (guest.getEmails() == null || guest.getEmails().isEmpty()) ? "" : guest.getEmails().get(0).getEmailAddress();
        if (guest.getPhones() != null && !guest.getPhones().isEmpty() && guest.getPhones().get(0).getPhoneNumber() != null) {
            strReplaceAll = guest.getPhones().get(0).getPhoneNumber().replaceAll("[\\D]", "");
        }
        j0.c cVarC = new j0.c().c(APIConstants.UrlParams.ACCEPTED_TERMS_AND_CONDITIONS_ID, bookingTermsAndConditions).c("email", emailAddress).c(APIConstants.UrlParams.CONFIRM_EMAIL, emailAddress).c("phone", strReplaceAll);
        if (diningOrder.getPaymentSession() != null && diningOrder.getPaymentSession().getSessionToken() != null && diningOrder.getPaymentSession().getSessionToken().getTokenValue() != null) {
            cVarC.c("paymentSessionToken", diningOrder.getPaymentSession().getSessionToken().getTokenValue());
        }
        return (DineOrderConfirmation) this.client.d(getDineBookingEndpoint(), DineOrderConfirmation.class).b().f(getFormattedLink(urlFromMap, com.disney.wdpro.service.utils.Constants.BOOKING_SERVICE)).n().t(X_APP_INTEGRATION, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).p(cVarC.f().h()).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public boolean cancelDiningReservation(DiningItem diningItem, boolean z) throws IOException {
        p.s(diningItem);
        String href = diningItem.getLinkModels().get(com.disney.wdpro.service.utils.Constants.CANCEL).getHref();
        if (href == null) {
            throw new IllegalStateException("cancelUrl must not be null or empty");
        }
        (z ? this.client.d(href, Void.class).b().m() : this.client.d(this.environment.getServiceBaseUrl(), Void.class).b().f(getFormattedLink(href, com.disney.wdpro.service.utils.Constants.RESERVATION_SERVICE)).m()).i();
        return true;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningOrder createDineOrder(String str, String str2, String str3, String str4, DestinationCode destinationCode, String str5) throws IOException {
        j0.c cVarC = new j0.c().c(APIConstants.UrlParams.OFFER, str.replace("api.wdpro.disney.go.com", "api-internal.wdpro.starwave.com")).c(APIConstants.UrlParams.DESTINATION_ID, str2).c("storeId", destinationCode.getDestinationCode().toLowerCase() + "_mobile").c("includeDiningPlanDetails", UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).c("swid", str5);
        if (str4 != null) {
            cVarC.c(APIConstants.UrlParams.RESERVATION_ID, str4);
        }
        if (str3 != null) {
            cVarC.c("conflictingReservationId", str3 + ";origin=" + destinationCode.getDestinationCode());
        }
        return (DiningOrder) this.client.d(getDineBookingEndpoint(), DiningOrder.class).b().f("booking-service/dining-orders").n().t(X_APP_INTEGRATION, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).o().p(cVarC.f().m()).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    @Deprecated
    public DineOrder createDiningOrder(String str, String str2, String str3, String str4, DestinationCode destinationCode) throws IOException {
        j0.c cVarC = new j0.c().c(APIConstants.UrlParams.OFFER, str.replace("api.wdpro.disney.go.com", "api-internal.wdpro.starwave.com")).c(APIConstants.UrlParams.DESTINATION_ID, str2);
        if (str4 != null) {
            cVarC.c(APIConstants.UrlParams.RESERVATION_ID, str4);
        }
        if (str3 != null) {
            cVarC.c("conflictingReservationId", str3 + ";origin=" + destinationCode.getDestinationCode());
        }
        return (DineOrder) this.client.d(getDineBookingEndpoint(), DineOrder.class).b().f("booking-service/dining-orders").n().o().p(cVarC.f().m()).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOffer fetchDineOffer(String str) throws IOException {
        p.t(str, "Offer link must not be null or empty");
        return (DineOffer) this.client.c(str, DineOffer.class).b().i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningAvailabilities fetchDiningAvailabilities(String str, Date date, TimeType timeType, String str2, String str3, String str4, String str5) throws IOException {
        return fetchDiningAvailabilities(str, date, timeType, str2, str3, str4, str5, null);
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningItemsOrder fetchDiningItemsOrder(DiningOrder diningOrder) throws IOException {
        return (DiningItemsOrder) this.client.c(getDineBookingEndpoint(), DiningItemsOrder.class).b().f(getFormattedLink(URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), APIConstants.JsonKeys.LINK_SELF), com.disney.wdpro.service.utils.Constants.BOOKING_SERVICE)).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public List<DiningItem> fetchDiningReservationItems(String str, Date date, Date date2, List<ItineraryType> list, GuestRole guestRole, DestinationCode destinationCode) throws IOException {
        p.e(!v.b(str), "User swid must not be null or empty");
        p.s(list);
        ArrayList arrayListH = u0.h();
        Iterator it = this.itineraryApiClient.retrieveItineraryItems(new ItineraryApiRequest.Builder(str, destinationCode).withStartAndEndDate(date, date2).withItineraryTypes(list).withGuestRoles(guestRole).build()).iterator();
        while (it.hasNext()) {
            arrayListH.add((DiningItem) ((ItineraryItem) it.next()));
        }
        return arrayListH;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DinnerShow fetchDinnerShow(String str) throws IOException {
        p.t(str, "dinnerShowLink must not be null or empty");
        return (DinnerShow) this.client.c(str, DinnerShow.class).b().i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public ExplorerDiningAvailabilities fetchExplorerDiningAvailabilities(String str, Date date, String str2, TimeType timeType, String str3, String str4, String str5, boolean z, boolean z2, List<ResortReservation> list) throws IOException {
        p.t(str, "locationId cannot be null.");
        p.t(date, "searchDate cannot be null.");
        p.t(str2, "searchTime cannot be null.");
        p.t(timeType, "timeType cannot be null.");
        p.t(str3, "partySize cannot be null.");
        h.a aVar = new h.a(new i());
        GsonBuilder gsonBuilderA = aVar.a();
        gsonBuilderA.registerTypeAdapter(Date.class, new DateDeserializer());
        gsonBuilderA.registerTypeAdapter(ExplorerDiningAvailability.class, new ExplorerDiningAvailabilityDeserializer());
        gsonBuilderA.registerTypeAdapter(ExplorerDiningAvailabilityFacets.class, new ExplorerFacetDeserializer());
        String str6 = this.time.q().format(date);
        l.d dVarU = this.client.c(this.environment.getServiceBaseUrl(), ExplorerDiningAvailabilities.class).e().d().f(String.format("explorer-service/public/v2/finder/dining-availability/%s", str)).x(aVar).t(com.disney.wdpro.service.utils.Constants.X_CACHE_CONTROL_TYPE, com.disney.wdpro.service.utils.Constants.X_CACHE_CONTROL_TYPE_NO_CACHE).o().u(SEARCH_DATE, str6).u(timeType == TimeType.TIME_INTERVAL ? SEARCH_TIME : MEAL_PERIOD, str2).u("partySize", str3);
        if (!v.b(str4)) {
            dVarU.u(SPECIAL_NEEDS, str4);
        }
        if (!v.b(str5)) {
            dVarU.u(EXCLUDE, str5);
        }
        if (!z) {
            dVarU.u(INCLUDE_PRE_PAID, String.valueOf(false));
        }
        if (z2) {
            dVarU.u(GROUP_OFFERS_BY_PRODUCT, String.valueOf(true));
        }
        if (list != null && !list.isEmpty()) {
            Iterator<ResortReservation> it = list.iterator();
            while (it.hasNext()) {
                String strBuildResortReservationParam = buildResortReservationParam(it.next());
                if (!TextUtils.isEmpty(strBuildResortReservationParam)) {
                    dVarU.u(EXISTING_ROOM_RESERVATIONS, strBuildResortReservationParam);
                }
            }
        }
        return (ExplorerDiningAvailabilities) dVarU.i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    @Deprecated
    public DineOfferConflicts getConflictReservations(String str, String str2, String str3, String str4) throws IOException {
        return getConflictReservations(str, str2, str3, str4, DestinationCode.WDW);
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineAvailabilityOffer getDineAvailabilityOffer(String str, String str2, String str3, Date date, int i, DestinationCode destinationCode, List<ResortReservation> list, String str4) throws IOException {
        l.d dVarX;
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Warning.class, new WarningDeserializer());
        j0.c cVarC = new j0.c().c(SEARCH_DATE, this.time.q().format(date)).c("partySize", String.valueOf(i)).c(SEARCH_TIME, this.time.r().format(date)).c("skipPricing", UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).c("productType", "table-service").c("restaurantId", str3);
        if (list != null && !list.isEmpty()) {
            Iterator<ResortReservation> it = list.iterator();
            while (it.hasNext()) {
                String strBuildResortReservationParam = buildResortReservationParam(it.next());
                if (!TextUtils.isEmpty(strBuildResortReservationParam)) {
                    cVarC.c(EXISTING_ROOM_RESERVATIONS, strBuildResortReservationParam);
                }
            }
        }
        String strM = cVarC.f().m();
        if (v.b(str4)) {
            dVarX = this.client.d(this.environment.getServiceBaseUrl(), DineAvailabilityOffer.class).b().f(String.format(LEGACY_MODS_RESERVATION_SERVICE_PATH, str) + "/" + str2 + ";origin=" + destinationCode.getDestinationCode()).f("availability").p(strM).t(com.disney.wdpro.service.utils.Constants.CONTENT_TYPE, com.disney.wdpro.service.utils.Constants.CONTENT_TYPE_APPLICATION_URLENCODED).x(aVar);
        } else {
            dVarX = this.client.d(str4, DineAvailabilityOffer.class).b().f(str2 + ";origin=" + destinationCode.getDestinationCode()).p(strM).t(com.disney.wdpro.service.utils.Constants.CONTENT_TYPE, com.disney.wdpro.service.utils.Constants.CONTENT_TYPE_APPLICATION_URLENCODED).x(aVar);
        }
        return (DineAvailabilityOffer) dVarX.i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningReservationDetails getDiningReservationDetails(String str, DestinationCode destinationCode, String str2) throws IOException {
        l.d dVarX;
        h.a aVar = new h.a();
        if (v.b(str2)) {
            dVarX = this.client.c(this.environment.getServiceBaseUrl(), DiningReservationDetailsDTO.class).b().f(LEGACY_RESERVATION_SERVICE_PATH).f(str + ";origin=" + destinationCode.getDestinationCode()).u(com.disney.wdpro.service.utils.Constants.RESERVATION_PRE_ORDER, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).x(aVar);
        } else {
            dVarX = this.client.c(str2, DiningReservationDetailsDTO.class).b().f(str + ";origin=" + destinationCode.getDestinationCode()).u(com.disney.wdpro.service.utils.Constants.RESERVATION_PRE_ORDER, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).t(com.disney.wdpro.service.utils.Constants.X_DISNEY_INTERNAL_DINE_VAS_365, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).t(com.disney.wdpro.service.utils.Constants.X_DISNEY_INTERNAL_DINE_VAS_EKS, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).x(aVar);
        }
        return convertDTOtoReservationDetails((DiningReservationDetailsDTO) dVarX.i().c());
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public f0<DiningOrderAddOns> setAddOns(DiningOrder diningOrder, List<AddOnProduct> list) throws IOException {
        p.s(list);
        p.d(!list.isEmpty());
        p.s(diningOrder);
        p.s(diningOrder.getItem());
        j.b bVar = new j.b();
        bVar.b().disableHtmlEscaping().registerTypeAdapter(list.getClass(), new AddOnProductSerializer());
        return this.client.d(URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), com.disney.wdpro.service.utils.Constants.UPDATE_DINING_ADD_ONS), DiningOrderAddOns.class).b().p(list).d().m().v(bVar).i();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public OrderConfirmation submitDiningOrder(DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) throws IOException {
        boolean zExecute = new UpdateDiningOrder(this.client, diningOrder, diningPaymentReference, str, str4, str5, str6, str7).execute();
        if (!zExecute) {
            return null;
        }
        String str11 = (String) ((Map) diningOrder.getLinks().get(com.disney.wdpro.service.utils.Constants.SUBMIT)).get(APIConstants.JsonKeys.HREF);
        j0.c cVarC = new j0.c().c(APIConstants.UrlParams.ACCEPTED_TERMS_AND_CONDITIONS_ID, diningOrder.getTermsAndConditions().getId()).c("email", str2).c(APIConstants.UrlParams.CONFIRM_EMAIL, str2).c(APIConstants.UrlParams.AGENT_EMAIL, str3).c(APIConstants.UrlParams.AGENT_CONFIRM_EMAIL, str3).c(APIConstants.UrlParams.CONTACT_ME, str8).c(APIConstants.UrlParams.DO_ASYNC, str9).c(APIConstants.UrlParams.EFFORT_CODE, str10);
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(OrderConfirmation.class, new OrderConfirmationDeserializer());
        return (OrderConfirmation) this.client.d(str11, OrderConfirmation.class).b().p(cVarC.f().m()).n().x(aVar).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation submitDiningOrderAPP(y yVar, DiningOrder diningOrder, Guest guest, List<Guest> list, boolean z) throws IOException {
        if (z) {
            if (getSpecialRequestResponse(yVar, diningOrder)) {
                return bookDiningOrderAPP(diningOrder, guest);
            }
            return null;
        }
        boolean zUpdateDiningOrder = updateDiningOrder(guest, list, URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), com.disney.wdpro.service.utils.Constants.PARTICIPANTS));
        boolean specialRequestResponse = getSpecialRequestResponse(yVar, diningOrder);
        if (zUpdateDiningOrder && specialRequestResponse) {
            return bookDiningOrderAPP(diningOrder, guest);
        }
        return null;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningItemsOrder submitParticipants(SubmitOrderModel submitOrderModel) throws IOException {
        DiningOrder order = submitOrderModel.getOrder();
        if (updateDiningOrder(submitOrderModel.getPrimaryGuest(), submitOrderModel.getParticipants(), URLUtils.getUrlFromMap(order.getItem().getLinks(), com.disney.wdpro.service.utils.Constants.PARTICIPANTS))) {
            return fetchDiningItemsOrder(order);
        }
        return null;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public void thawTableServiceOffer(String str) throws IOException {
        this.client.b(str, Void.class).e().f("freeze").i();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public boolean updateDiningOrder(Guest guest, List<Guest> list, String str) throws IOException {
        ArrayList arrayListH = u0.h();
        arrayListH.add(guest);
        arrayListH.addAll(list);
        f0 f0VarI = this.client.d(getDineBookingEndpoint(), Void.class).b().f(getFormattedLink(str, com.disney.wdpro.service.utils.Constants.BOOKING_SERVICE)).t(X_APP_INTEGRATION, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE).p(getUpdateDiningOrderBody(arrayListH)).i();
        return f0VarI.d() == 200 && f0VarI.c() != null;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public boolean updatePartyGuests(String str, List<Guest> list, DestinationCode destinationCode, String str2) throws IOException {
        String str3;
        p.e(!v.b(str), "Reservation Number must not be null or empty.");
        p.e(!list.isEmpty(), "The list of guests should contain at least the owner");
        JSONObject updatePartyGuestsBody = getUpdatePartyGuestsBody(list);
        String string = updatePartyGuestsBody == null ? updatePartyGuestsBody.toString() : JSONObjectInstrumentation.toString(updatePartyGuestsBody);
        if (v.b(str2)) {
            str3 = this.environment.getServiceBaseUrl() + "/" + LEGACY_RESERVATION_SERVICE_PATH + "/" + str + ";origin=" + destinationCode.getDestinationCode().toLowerCase() + "/participants/bulk-update";
        } else {
            str3 = str2 + str + ";origin=" + destinationCode.getDestinationCode().toLowerCase() + "/participants/bulk-update";
        }
        return this.client.d(str3, Void.class).b().p(string).d().m().i().d() == 200;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DiningAvailabilities fetchDiningAvailabilities(String str, Date date, TimeType timeType, String str2, String str3, String str4, String str5, List<ResortReservation> list) throws IOException {
        p.t(str, "The locationId cannot be null.");
        p.t(date, "The date cannot be null.");
        p.t(timeType, "The timeType cannot be null.");
        p.t(str2, "The timeValue cannot be null.");
        p.t(str3, "The partySize cannot be null.");
        j0.c cVarC = new j0.c().c("ancestor", str).c("partySize", str3).c(APIConstants.UrlParams.DATE, this.time.q().format(date)).c(timeType.parameterId, str2);
        if (str4 != null && str5 != null) {
            cVarC.c(APIConstants.UrlParams.FILTERS, String.format("restaurant(%s:%s)", str4, str5));
        }
        if (list != null && !list.isEmpty()) {
            Iterator<ResortReservation> it = list.iterator();
            while (it.hasNext()) {
                String strBuildResortReservationParam = buildResortReservationParam(it.next());
                if (!TextUtils.isEmpty(strBuildResortReservationParam)) {
                    cVarC.c("resortReservation", strBuildResortReservationParam);
                }
            }
        }
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Date.class, new DateDeserializer());
        return (DiningAvailabilities) this.client.d(this.environment.getServiceBaseUrl(), DiningAvailabilities.class).e().f("mobile-service/public/dining-availability").n().p(cVarC.f().m()).x(aVar).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOfferConflicts getConflictReservations(String str, String str2, String str3, String str4, DestinationCode destinationCode) throws IOException {
        ItineraryDTO.AddOnsDTO.TotalDTO totals;
        p.t(str, "User swid must not be null or empty");
        p.t(str2, "User xid must not be null or empty");
        p.t(str3, "Reservation Start Date must not be null or empty");
        p.t(str4, "Reservation Start Time must not be null or empty");
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(Date.class, new DateDeserializer()).registerTypeAdapter(GroupClassificationType.class, new GroupClassificationType.GroupClassificationTypeDeserializer()).registerTypeAdapter(AccessClassificationType.class, new AccessClassificationType.AccessClassificationTypeDeserializer());
        DineOfferConflictsDTO dineOfferConflictsDTO = (DineOfferConflictsDTO) this.client.c(this.environment.getServiceBaseUrl(), DineOfferConflictsDTO.class).b().f(RESERVATION_CONFLICTING_ITEMS_SERVICE_PATH).g(str).u(com.disney.wdpro.service.utils.Constants.GUEST_LOCATORS, str2).u("start-date", str3).u(com.disney.wdpro.service.utils.Constants.START_TIME, str4).u(com.disney.wdpro.service.utils.Constants.PRODUCT_TYPE, "DINING_TABLE_SERVICE").u("destination", destinationCode.getDestinationCode()).u(com.disney.wdpro.service.utils.Constants.ACTIVE_GUEST_XID, str2.contains(";type=xid") ? str2.substring(0, str2.indexOf(";type=xid")) : str2).x(aVar).i().c();
        DineOfferConflicts.DineConflictItems.Builder builder = new DineOfferConflicts.DineConflictItems.Builder();
        ArrayList arrayList = new ArrayList();
        for (DineOfferConflictsDTO.DineConflictItemsDTO dineConflictItemsDTO : dineOfferConflictsDTO.getConflictItems()) {
            DiningItem.Builder builder2 = new DiningItem.Builder(dineConflictItemsDTO.getConflictItem(), dineOfferConflictsDTO.getAssets(), null, null);
            m<ItineraryDTO.AddOnsDTO> addOnsDTO = dineConflictItemsDTO.getConflictItem().getAddOnsDTO();
            if (addOnsDTO.d() && (totals = ((ItineraryDTO.AddOnsDTO) addOnsDTO.c()).getTotals()) != null && totals.getQuantity() != null) {
                builder2.setConflictingAddOnsQuantity(totals.getQuantity().intValue());
            }
            builder.conflictItem(builder2.build());
            builder.isOwner(dineConflictItemsDTO.isOwner());
            builder.ownerSwid(dineConflictItemsDTO.getOwnerSwid());
            builder.cancelEligible(dineConflictItemsDTO.isCancelEligible());
            builder.modifyEligible(dineConflictItemsDTO.isModifyEligible());
            arrayList.add(builder.build());
        }
        DineOfferConflicts.Builder builder3 = new DineOfferConflicts.Builder();
        builder3.conflictItems(arrayList);
        builder3.conflict(dineOfferConflictsDTO.isConflict());
        return builder3.build();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation submitDiningOrderAPP(SubmitOrderModel submitOrderModel) throws IOException {
        List<AddOnProduct> addOns = submitOrderModel.getAddOns();
        DiningOrder order = submitOrderModel.getOrder();
        Guest primaryGuest = submitOrderModel.getPrimaryGuest();
        List<Guest> participants = submitOrderModel.getParticipants();
        boolean zIsPrepaymentRequired = submitOrderModel.isPrepaymentRequired();
        if (addOns != null && !addOns.isEmpty()) {
            f0<DiningOrderAddOns> addOns2 = setAddOns(order, addOns);
            if (addOns2.d() != 200) {
                return null;
            }
            DineOrderConfirmation dineOrderConfirmationSubmitDiningOrderAPP = submitDiningOrderAPP(this.client, order, primaryGuest, participants, zIsPrepaymentRequired);
            dineOrderConfirmationSubmitDiningOrderAPP.setDiningOrderAddOns((DiningOrderAddOns) addOns2.c());
            return dineOrderConfirmationSubmitDiningOrderAPP;
        }
        return submitDiningOrderAPP(this.client, order, primaryGuest, participants, zIsPrepaymentRequired);
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public boolean cancelDiningReservation(String str, DestinationCode destinationCode, String str2) throws IOException {
        l.d dVarM;
        p.s(destinationCode);
        if (!v.b(str)) {
            if (!v.b(str2)) {
                dVarM = this.client.d(str2, Void.class).b().f(str + ";origin=" + destinationCode.getDestinationCode()).f("cancellation").m();
            } else {
                dVarM = this.client.d(this.environment.getServiceBaseUrl(), Void.class).b().f(LEGACY_RESERVATION_SERVICE_PATH).f(str + ";origin=" + destinationCode.getDestinationCode()).f("cancellation").m();
            }
            dVarM.i();
            return true;
        }
        throw new IllegalStateException("confirmationNumber must not be null or empty");
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation bookDiningOrder(DiningOrder diningOrder, Guest guest) throws IOException {
        String emailAddress;
        String bookingTermsAndConditions = diningOrder.getBookingTermsAndConditions();
        String urlFromMap = URLUtils.getUrlFromMap(diningOrder.getLinks(), com.disney.wdpro.service.utils.Constants.SUBMIT);
        if (guest.getEmails() != null && !guest.getEmails().isEmpty()) {
            emailAddress = guest.getEmails().get(0).getEmailAddress();
        } else {
            emailAddress = "";
        }
        return (DineOrderConfirmation) this.client.d(getDineBookingEndpoint(), DineOrderConfirmation.class).b().f(getFormattedLink(urlFromMap, com.disney.wdpro.service.utils.Constants.BOOKING_SERVICE)).n().p(new j0.c().c(APIConstants.UrlParams.ACCEPTED_TERMS_AND_CONDITIONS_ID, bookingTermsAndConditions).c("email", emailAddress).c(APIConstants.UrlParams.CONFIRM_EMAIL, emailAddress).f().h()).i().c();
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation submitDiningOrder(y yVar, DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, Guest guest, List<Guest> list) throws IOException {
        boolean zUpdateDiningOrder = updateDiningOrder(guest, list, URLUtils.getUrlFromMap(diningOrder.getItem().getLinks(), com.disney.wdpro.service.utils.Constants.PARTICIPANTS));
        boolean zExecute = new UpdateDiningOrder(yVar, diningOrder, diningPaymentReference).execute();
        if (zUpdateDiningOrder && zExecute) {
            return bookDiningOrder(diningOrder, guest);
        }
        return null;
    }

    @Override // com.disney.wdpro.service.business.dining.DiningApiClient
    public DineOrderConfirmation submitDiningOrder(SubmitOrderModel submitOrderModel) throws IOException {
        List<AddOnProduct> addOns = submitOrderModel.getAddOns();
        DiningOrder order = submitOrderModel.getOrder();
        DiningPaymentReference reference = submitOrderModel.getReference();
        Guest primaryGuest = submitOrderModel.getPrimaryGuest();
        List<Guest> participants = submitOrderModel.getParticipants();
        if (addOns != null && !addOns.isEmpty()) {
            f0<DiningOrderAddOns> addOns2 = setAddOns(order, addOns);
            if (addOns2.d() != 200) {
                return null;
            }
            DineOrderConfirmation dineOrderConfirmationSubmitDiningOrder = submitDiningOrder(this.client, order, reference, primaryGuest, participants);
            dineOrderConfirmationSubmitDiningOrder.setDiningOrderAddOns((DiningOrderAddOns) addOns2.c());
            return dineOrderConfirmationSubmitDiningOrder;
        }
        return submitDiningOrder(this.client, order, reference, primaryGuest, participants);
    }
}
