package com.disney.wdpro.secommerce.couchbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b@\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/disney/wdpro/secommerce/couchbase/CBSpecialEventsConstants;", "", "<init>", "()V", "TITLE", "", "LOADING_IMPORTANT_DETAILS", "LOADING_LEARN_MORE", "LOADING_SPECIAL_EVENTS", "AP_MEMBER_LABEL", "AP_OR_DVC_MEMBER_LABEL", "RESORT_GUEST_LABEL", "SIGN_IN_LABEL", "ADULT_AGE_LABEL", "CHILD_AGE_LABEL", "CHILD_AGE_LABEL_ACCESSIBILITY", "ALL_AGES_LABEL", "COMING_SOON_LABEL", "SELECT_DATES", "SELECT_DATES_RANGE", "FOOTER_LABEL", "NOT_AVAILABLE_LABEL", "NOT_CURRENTLY_AVAILABLE_LABEL", "PRICES_PLUS_TAX_FROM_LABEL", "SOLD_OUT_LABEL", "CALENDAR_DESCRIPTION", "COMING_SOON_DESCRIPTION", "CONTINUE_LABEL", "CURRENT_SELECTIONS_LABEL", "DATE_CELL_UNSELECTED_ACCESSIBILITY", "DATE_SELECTION_DESCRIPTION", "DATE_SELECTION_TITLE", "SINGLE_DATE_SELECTION_TITLE", "IMPORTANT_DETAILS_LABEL", "LEARN_MORE_ACCESSIBILITY_LABEL", "LEARN_MORE_LABEL", "NOT_AVAILABLE_DESCRIPTION", "PARTY_MIX_HEADER_DESCRIPTION", "PARTY_MIX_HEADER_TITLE", "PRICE_PER_TICKET_ACCESSIBILITY", "PRICE_PER_TICKET_LABEL", "SEE_IMPORTANT_DETAILS_LABEL", "SELECTED_TICKET_AGE_GROUP_ACCESSIBILITY", "SELECTED_TICKET_AGE_GROUP_LABEL", "SOLD_OUT_DESCRIPTION", "TAX_LABEL", "TOTAL_DUE_DISCLAIMER", "TOTAL_DUE_LABEL", "AVAILABLE_LABEL", "SELECTED_LABEL", "UNSELECTED_LABEL", "UNAVAILABLE_LABEL", "COMMON_ERROR_NO_RETRY_MESSAGE", "COMMON_ERROR_RETRY_MESSAGE", "COMMON_ERROR_TITLE", "NO_INTERNET_ERROR", "IMPORTANT_DETAILS_ERROR", "LEARN_MORE_ERROR", "SPECIAL_EVENTS_ERROR", "RADIO_BUTTON_ACCESSIBILITY", "CALENDAR", "DOUBLE_TAP_TO_ACTIVATE_ACCESSIBILITY", "ADDITIONAL_INFORMATION", "AGE_GROUP_ITEM_PRICE", "CHAT_BUTTON_LABEL", "BUTTON_TEXT", "ICON", "MESSAGE", "URL", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBSpecialEventsConstants {

    @NotNull
    public static final String ADDITIONAL_INFORMATION = "additionalInformation";

    @NotNull
    public static final String ADULT_AGE_LABEL = "adultAgeLabel";

    @NotNull
    public static final String AGE_GROUP_ITEM_PRICE = "ageGroupItemPrice";

    @NotNull
    public static final String ALL_AGES_LABEL = "allAgesLabel";

    @NotNull
    public static final String AP_MEMBER_LABEL = "apMemberLabel";

    @NotNull
    public static final String AP_OR_DVC_MEMBER_LABEL = "apOrDvcMemberLabel";

    @NotNull
    public static final String AVAILABLE_LABEL = "availableLabel";

    @NotNull
    public static final String BUTTON_TEXT = "buttonText";

    @NotNull
    public static final String CALENDAR = "calendar";

    @NotNull
    public static final String CALENDAR_DESCRIPTION = "calendarDescription";

    @NotNull
    public static final String CHAT_BUTTON_LABEL = "chatButtonLabel";

    @NotNull
    public static final String CHILD_AGE_LABEL = "childAgeLabel";

    @NotNull
    public static final String CHILD_AGE_LABEL_ACCESSIBILITY = "childAgeLabelAccessibility";

    @NotNull
    public static final String COMING_SOON_DESCRIPTION = "comingSoonDescription";

    @NotNull
    public static final String COMING_SOON_LABEL = "comingSoonLabel";

    @NotNull
    public static final String COMMON_ERROR_NO_RETRY_MESSAGE = "commonErrorNoRetryMessage";

    @NotNull
    public static final String COMMON_ERROR_RETRY_MESSAGE = "commonErrorRetryMessage";

    @NotNull
    public static final String COMMON_ERROR_TITLE = "commonErrorTitle";

    @NotNull
    public static final String CONTINUE_LABEL = "continueLabel";

    @NotNull
    public static final String CURRENT_SELECTIONS_LABEL = "currentSelectionsLabel";

    @NotNull
    public static final String DATE_CELL_UNSELECTED_ACCESSIBILITY = "dateCellUnselectedAccessibility";

    @NotNull
    public static final String DATE_SELECTION_DESCRIPTION = "dateSelectionDescription";

    @NotNull
    public static final String DATE_SELECTION_TITLE = "dateSelectionTitle";

    @NotNull
    public static final String DOUBLE_TAP_TO_ACTIVATE_ACCESSIBILITY = "doubleTapToActivateAccessibility";

    @NotNull
    public static final String FOOTER_LABEL = "footerLabel";

    @NotNull
    public static final String ICON = "icon";

    @NotNull
    public static final String IMPORTANT_DETAILS_ERROR = "importantDetailsError";

    @NotNull
    public static final String IMPORTANT_DETAILS_LABEL = "importantDetailsLabel";

    @NotNull
    public static final CBSpecialEventsConstants INSTANCE = new CBSpecialEventsConstants();

    @NotNull
    public static final String LEARN_MORE_ACCESSIBILITY_LABEL = "learnMoreAccessibilityLabel";

    @NotNull
    public static final String LEARN_MORE_ERROR = "learnMoreError";

    @NotNull
    public static final String LEARN_MORE_LABEL = "learnMoreLabel";

    @NotNull
    public static final String LOADING_IMPORTANT_DETAILS = "loadingImportantDetails";

    @NotNull
    public static final String LOADING_LEARN_MORE = "loadingLearnMore";

    @NotNull
    public static final String LOADING_SPECIAL_EVENTS = "loadingSpecialEvents";

    @NotNull
    public static final String MESSAGE = "message";

    @NotNull
    public static final String NOT_AVAILABLE_DESCRIPTION = "notAvailableDescription";

    @NotNull
    public static final String NOT_AVAILABLE_LABEL = "notAvailableLabel";

    @NotNull
    public static final String NOT_CURRENTLY_AVAILABLE_LABEL = "notCurrentlyAvailableLabel";

    @NotNull
    public static final String NO_INTERNET_ERROR = "noInternetError";

    @NotNull
    public static final String PARTY_MIX_HEADER_DESCRIPTION = "partyMixHeaderDescription";

    @NotNull
    public static final String PARTY_MIX_HEADER_TITLE = "partyMixHeaderTitle";

    @NotNull
    public static final String PRICES_PLUS_TAX_FROM_LABEL = "pricesPlusTaxFromLabel";

    @NotNull
    public static final String PRICE_PER_TICKET_ACCESSIBILITY = "pricePerTicketAccessibility";

    @NotNull
    public static final String PRICE_PER_TICKET_LABEL = "pricePerTicketLabel";

    @NotNull
    public static final String RADIO_BUTTON_ACCESSIBILITY = "radioButtonAccessibility";

    @NotNull
    public static final String RESORT_GUEST_LABEL = "resortGuestLabel";

    @NotNull
    public static final String SEE_IMPORTANT_DETAILS_LABEL = "seeImportantDetailsLabel";

    @NotNull
    public static final String SELECTED_LABEL = "selectedLabel";

    @NotNull
    public static final String SELECTED_TICKET_AGE_GROUP_ACCESSIBILITY = "selectedTicketAgeGroupAccessibility";

    @NotNull
    public static final String SELECTED_TICKET_AGE_GROUP_LABEL = "selectedTicketAgeGroupLabel";

    @NotNull
    public static final String SELECT_DATES = "selectDates";

    @NotNull
    public static final String SELECT_DATES_RANGE = "selectDatesRange";

    @NotNull
    public static final String SIGN_IN_LABEL = "signInLabel";

    @NotNull
    public static final String SINGLE_DATE_SELECTION_TITLE = "singleDateSelectionTitle";

    @NotNull
    public static final String SOLD_OUT_DESCRIPTION = "soldOutDescription";

    @NotNull
    public static final String SOLD_OUT_LABEL = "soldOutLabel";

    @NotNull
    public static final String SPECIAL_EVENTS_ERROR = "specialEventsError";

    @NotNull
    public static final String TAX_LABEL = "taxLabel";

    @NotNull
    public static final String TITLE = "title";

    @NotNull
    public static final String TOTAL_DUE_DISCLAIMER = "totalDueDisclaimer";

    @NotNull
    public static final String TOTAL_DUE_LABEL = "totalDueLabel";

    @NotNull
    public static final String UNAVAILABLE_LABEL = "unavailableLabel";

    @NotNull
    public static final String UNSELECTED_LABEL = "unselectedLabel";

    @NotNull
    public static final String URL = "url";

    private CBSpecialEventsConstants() {
    }
}
