package com.disney.wdpro.dine.couchbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bK\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/disney/wdpro/dine/couchbase/CBDineDetailConstants;", "", "<init>", "()V", "CANCEL", "", "CANCEL_CONFIRMATION", "CONFIRMATION_NUMBER", "DIETARY", "DINING_RESERVATION_DETAILS", "FIND_ON_MAP", "MOBILE_ACCESSIBILITY", "MODIFY", "NAVIGATION_TITLE", "NO_ALLERGY", "NO_CANCEL", "NONE", "OTHER_ALLERGIES", "PARTY", "RESERVATION_AT", "SPECIAL_REQUESTS_DESCRIPTION", "SPECIAL_REQUESTS_FOOTER", "SPECIAL_REQUESTS_TITLE", "UPDATE_PARTY", "VIEW_MENU", "YES_CANCEL", "RESERVATION_FOR", "GUEST_INDEX", "GUEST_ONE_TOTAL", "GUEST_MULTIPLE_TOTAL", "NO_INFO_FOUND", "PRICE_RANGE", "TYPE_OF_CUISINE", "EXPERIENCE_TYPE", "OWNER_CAN_CANCEL", "ADD_ON_DETAILS", "RESERVATION_ADVANCE_PAYMENT", "MENU_HEADER", "GFF_WEB_TITLE", "GFF_WEB_MESSAGE", "UNSUPPORTED_RESERVATION", "CONFIRMATION_NUMBER_ACCESSIBILITY", "SUBTOTAL", "TAX", "GRATUITY", "TOTAL_PAYMENT_DUE", "PRICES_IN_USD", "PRICES_IN_USD_ACCESSIBILITY", "ADULT_AGE_10_PLUS", "CHILD_AGE_3_TO_9", "INFANT_AGE_2_TO_0", "TODAY", "TOMORROW", "CONFIRMED_ADD_ONS", "PLACE_OR_MODIFY_ORDER", "TRYING_TO_MAKE_CHANGES", "ADD_ONS_QUANTITY", "ADD_ONS_QUANTITY_ACCESSIBILITY", "ADD_ONS_PRICE_EACH_ACCESSIBILITY", "ADD_ONS_FOOTER", "DINING_PARTY", "SELECT_UP_TO_ONE_GUEST", "SELECT_UP_TO_MULTIPLE_GUESTS", "LOADING", "FNF_TITLE", "PARTY_FULL", "ADD_A_GUEST", "SAVE_PARTY", "DESCRIPTION", "PLEASE_CALL", "TITLE", "DISCLAIMER", "NUMBER", "LEARN_MORE_ACCESSIBILITY", "LEARN_MORE_URL", "LEARN_MORE_LABEL", "IMAGE_ACCESSIBILITY", "SUBTITLE", "CALL_TO_ORDER_LABEL", "CALL_TO_ORDER_NUMBER", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBDineDetailConstants {

    @NotNull
    public static final String ADD_A_GUEST = "addAGuest";

    @NotNull
    public static final String ADD_ONS_FOOTER = "addOnsFooter";

    @NotNull
    public static final String ADD_ONS_PRICE_EACH_ACCESSIBILITY = "addOnsPriceEachAccessibility";

    @NotNull
    public static final String ADD_ONS_QUANTITY = "addOnsQuantity";

    @NotNull
    public static final String ADD_ONS_QUANTITY_ACCESSIBILITY = "addOnsQuantityAccessibility";

    @NotNull
    public static final String ADD_ON_DETAILS = "addOnDetails";

    @NotNull
    public static final String ADULT_AGE_10_PLUS = "adultAge10Plus";

    @NotNull
    public static final String CALL_TO_ORDER_LABEL = "callToOrderLabel";

    @NotNull
    public static final String CALL_TO_ORDER_NUMBER = "callToOrderNumber";

    @NotNull
    public static final String CANCEL = "cancel";

    @NotNull
    public static final String CANCEL_CONFIRMATION = "cancelConfrimation";

    @NotNull
    public static final String CHILD_AGE_3_TO_9 = "childAge3To9";

    @NotNull
    public static final String CONFIRMATION_NUMBER = "confirmationNumber";

    @NotNull
    public static final String CONFIRMATION_NUMBER_ACCESSIBILITY = "confirmationNumberAccessibility";

    @NotNull
    public static final String CONFIRMED_ADD_ONS = "confirmedAddOns";

    @NotNull
    public static final String DESCRIPTION = "description";

    @NotNull
    public static final String DIETARY = "dietary";

    @NotNull
    public static final String DINING_PARTY = "diningParty";

    @NotNull
    public static final String DINING_RESERVATION_DETAILS = "diningReservationDetails";

    @NotNull
    public static final String DISCLAIMER = "disclaimer";

    @NotNull
    public static final String EXPERIENCE_TYPE = "experienceType";

    @NotNull
    public static final String FIND_ON_MAP = "findOnMap";

    @NotNull
    public static final String FNF_TITLE = "fnfTitle";

    @NotNull
    public static final String GFF_WEB_MESSAGE = "gffWebMessage";

    @NotNull
    public static final String GFF_WEB_TITLE = "gffWebTitle";

    @NotNull
    public static final String GRATUITY = "gratuity";

    @NotNull
    public static final String GUEST_INDEX = "guestIndex";

    @NotNull
    public static final String GUEST_MULTIPLE_TOTAL = "guestMultipleTotal";

    @NotNull
    public static final String GUEST_ONE_TOTAL = "guestOneTotal";

    @NotNull
    public static final String IMAGE_ACCESSIBILITY = "imageAccessibility";

    @NotNull
    public static final String INFANT_AGE_2_TO_0 = "infantAge2To0";

    @NotNull
    public static final CBDineDetailConstants INSTANCE = new CBDineDetailConstants();

    @NotNull
    public static final String LEARN_MORE_ACCESSIBILITY = "learnMoreAccessibility";

    @NotNull
    public static final String LEARN_MORE_LABEL = "learnMoreLabel";

    @NotNull
    public static final String LEARN_MORE_URL = "learnMoreUrl";

    @NotNull
    public static final String LOADING = "loading";

    @NotNull
    public static final String MENU_HEADER = "menuHeader";

    @NotNull
    public static final String MOBILE_ACCESSIBILITY = "mobileAccessibility";

    @NotNull
    public static final String MODIFY = "modify";

    @NotNull
    public static final String NAVIGATION_TITLE = "navigationTitle";

    @NotNull
    public static final String NONE = "none";

    @NotNull
    public static final String NO_ALLERGY = "noAllergy";

    @NotNull
    public static final String NO_CANCEL = "noCancel";

    @NotNull
    public static final String NO_INFO_FOUND = "noInfoFound";

    @NotNull
    public static final String NUMBER = "number";

    @NotNull
    public static final String OTHER_ALLERGIES = "otherAllergies";

    @NotNull
    public static final String OWNER_CAN_CANCEL = "ownerCanCancel";

    @NotNull
    public static final String PARTY = "party";

    @NotNull
    public static final String PARTY_FULL = "partyFull";

    @NotNull
    public static final String PLACE_OR_MODIFY_ORDER = "placeOrModifyOrder";

    @NotNull
    public static final String PLEASE_CALL = "pleaseCall";

    @NotNull
    public static final String PRICES_IN_USD = "pricesInUSD";

    @NotNull
    public static final String PRICES_IN_USD_ACCESSIBILITY = "pricesInUSDAccessibility";

    @NotNull
    public static final String PRICE_RANGE = "priceRange";

    @NotNull
    public static final String RESERVATION_ADVANCE_PAYMENT = "reservationAdvancePayment";

    @NotNull
    public static final String RESERVATION_AT = "reservationAt";

    @NotNull
    public static final String RESERVATION_FOR = "reservationFor";

    @NotNull
    public static final String SAVE_PARTY = "saveParty";

    @NotNull
    public static final String SELECT_UP_TO_MULTIPLE_GUESTS = "selectUpToMultipleGuests";

    @NotNull
    public static final String SELECT_UP_TO_ONE_GUEST = "selectUpToOneGuest";

    @NotNull
    public static final String SPECIAL_REQUESTS_DESCRIPTION = "specialRequestsDescription";

    @NotNull
    public static final String SPECIAL_REQUESTS_FOOTER = "specialRequestsFooter";

    @NotNull
    public static final String SPECIAL_REQUESTS_TITLE = "specialRequestsTitle";

    @NotNull
    public static final String SUBTITLE = "subtitle";

    @NotNull
    public static final String SUBTOTAL = "subtotal";

    @NotNull
    public static final String TAX = "tax";

    @NotNull
    public static final String TITLE = "title";

    @NotNull
    public static final String TODAY = "today";

    @NotNull
    public static final String TOMORROW = "tomorrow";

    @NotNull
    public static final String TOTAL_PAYMENT_DUE = "totalPaymentDue";

    @NotNull
    public static final String TRYING_TO_MAKE_CHANGES = "tryingToMakeChanges";

    @NotNull
    public static final String TYPE_OF_CUISINE = "typeOfCuisine";

    @NotNull
    public static final String UNSUPPORTED_RESERVATION = "unsupportedReservation";

    @NotNull
    public static final String UPDATE_PARTY = "updateParty";

    @NotNull
    public static final String VIEW_MENU = "viewMenu";

    @NotNull
    public static final String YES_CANCEL = "yesCancel";

    private CBDineDetailConstants() {
    }
}
