package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.domain.PushReservationInfo;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.ListUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ChargeAccountDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Guest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.MdxAccountInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentGuestDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentReservationDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfileAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentUserProfileName;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInTravelPlanError;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ServiceYourWayDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SettlementMethodsCardAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.RequiredFragment;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ValidationUtils;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.CardInformation;
import com.disney.wdpro.profile_ui.model.PaymentMethod;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort.Room;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.google.common.base.y;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public class OlciModel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int CODE_UNCLAIMED_GUESTS = 200;
    private static final String DEFAULT_SYW_GIFT_CARD_VALUE = "10";
    static final String DME = "DME";
    static final String EMPTY_STRING = "";
    private static final String GUID_REFERENCE_NAME = "GUID";
    static final long INVALID_QR_TIME = -1;
    public static final String LOBBY_CHECK_IN = "LobbyCheckIn";
    static final String MB_OPT_IN = "MBOptIn";
    static final String MB_OPT_OUT = "MBOptOut";
    private static final String MESSAGE_UNCLAIMED_GUESTS = "unable to locate swid/guid for TransactionalGuest";
    private static final int MINIMUM_DAYS_TO_DELIVER_MAGIC_BANDS = 11;
    public static final int MIN_AGE_FOR_PINS = 2;
    private static final String SERVICE_YOUR_WAY_URL = "https://disneyprivacycenter.com";
    static final String STATUS_CANCELLED = "CANCELLED";
    static final int STATUS_CODE_NOT_FOUND = 404;
    private static final String SWID_REFERENCE_NAME = "SWID";
    private static final String SYSTEM_UNCLAIMED_GUESTS = "SF";
    public static final String TOPPR_REQUEST_CODE = "TOPRR";
    public static final String UNDEFINED = "Undefined";
    protected OlciAnalyticsUtils analyticsUtils;
    private CheckInManager checkInManager;
    private CommonsManager commonsManager;
    protected DateTimeUtils dateTimeUtils;
    private boolean fetchingData;
    private OlciNewRelicUtils olciNewRelicUtils;
    private OlciStaticContentManager olciStaticManager;
    private CommonPreferencesUtils preferencesUtils;
    private ProfileManager profileManager;
    protected ProfileUserInfoManager profileUserInfoManager;
    private v reachabilityMonitor;
    private ResortConfigurationChecker resortConfigurationChecker;
    private ResortConfigurationHelper resortConfigurationHelper;
    private ResortManager resortManager;
    private ValidationUtils validationUtils;

    OlciModel() {
    }

    public static /* synthetic */ PaymentGuestDetails a(GuestReference guestReference) {
        return new PaymentGuestDetails(guestReference.getGuest().getFirstName(), guestReference.getGuest().getLastName(), guestReference.getAge());
    }

    private List<Date> getAllAccommodationsStartDates(RoomCheckInDetails roomCheckInDetails) {
        ArrayList arrayList = new ArrayList();
        if (hasAccommodation(roomCheckInDetails)) {
            for (Accommodation accommodation : roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation()) {
                if (accommodation != null && accommodation.getPeriod() != null && accommodation.getPeriod().getStartDate() != null) {
                    arrayList.add(accommodation.getPeriod().getStartDate());
                }
            }
        }
        return arrayList;
    }

    private Card getChargeAccountCard(RoomCheckInDetails roomCheckInDetails) {
        return roomCheckInDetails.getChargeAccountDetails().getLoggedInGuest().getCard();
    }

    private String getCity(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getCity());
        }
        if (guestAddress != null) {
            return y.e(guestAddress.getCity());
        }
        if (guestAddress2 != null) {
            return y.e(guestAddress2.getCity());
        }
        return address2 != null ? y.e(address2.getCity()) : "";
    }

    private CreditCardUtils.CreditCardType getCreditCardType(Activity activity) {
        Card card = getCard(activity);
        return CreditCardUtils.CreditCardType.getTypeFromCard(card.getCCNameType(), card.getCCBrandName());
    }

    private String getDateInAmPm(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return this.dateTimeUtils.convertToAMPMFormat(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    private String getPageKey(Intent intent) {
        if (intent.hasExtra(ResortCheckInActivity.EXTRA_PAGE_KEY)) {
            return intent.getStringExtra(ResortCheckInActivity.EXTRA_PAGE_KEY);
        }
        return null;
    }

    private String getPostalCode(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getPostalCode());
        }
        if (guestAddress != null) {
            return y.e(guestAddress.getPostalCode());
        }
        if (guestAddress2 != null) {
            return y.e(guestAddress2.getPostalCode());
        }
        return address2 != null ? y.e(address2.getPostalCode()) : "";
    }

    private AccommodationProfile getProfile(RoomCheckInDetails roomCheckInDetails, AccommodationProfile accommodationProfile) {
        AccommodationProfile accommodationProfile2 = null;
        for (AccommodationProfile accommodationProfile3 : getAccommodationProfileInfos(roomCheckInDetails)) {
            if (accommodationProfile3 != null && accommodationProfile != null && accommodationProfile3.getCode().equals(accommodationProfile.getCode()) && accommodationProfile3.getId() == accommodationProfile.getId()) {
                accommodationProfile3.setSelected(accommodationProfile.getIsSelected());
                accommodationProfile.setExternalReferenceValue(accommodationProfile3.getExternalReferenceValue());
                accommodationProfile2 = accommodationProfile3;
            }
        }
        return accommodationProfile2;
    }

    private Card getSettlementCard(RoomCheckInDetails roomCheckInDetails) {
        return roomCheckInDetails.getSettlementMethods().getCard();
    }

    private String getState(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getStateOrProvince());
        }
        if (guestAddress != null) {
            return guestAddress.getState() != null ? y.e(guestAddress.getState()) : y.e(guestAddress.getRegionName());
        }
        if (guestAddress2 != null) {
            return guestAddress2.getState() != null ? y.e(guestAddress2.getState()) : y.e(guestAddress2.getRegionName());
        }
        return address2 != null ? y.e(address2.getStateOrProvince()) : "";
    }

    private GuestAddress getValidGuestAddress(TravelPlanSegmentDetails travelPlanSegmentDetails) {
        if (travelPlanSegmentDetails == null || travelPlanSegmentDetails.getAccommodation() == null || !travelPlanSegmentDetails.getAccommodation().iterator().hasNext()) {
            return null;
        }
        Iterator<GuestReference> it = travelPlanSegmentDetails.getAccommodation().iterator().next().getGuestReferences().iterator();
        while (it.hasNext()) {
            Guest guest = it.next().getGuest();
            if (guest != null && guest.getIsPrimaryGuest().booleanValue() && guest.getPrimaryAddress() != null && guest.getPrimaryAddress().isValid()) {
                return guest.getPrimaryAddress();
            }
        }
        return null;
    }

    private String getYearInThreeDigitsFormat() {
        return String.valueOf(Calendar.getInstance().get(1)).substring(0, 3);
    }

    private String getYearInTwoDigitsFormat() {
        return String.valueOf(Calendar.getInstance().get(1)).substring(0, 2);
    }

    private boolean hasCardExpiration(Card card) {
        return (card == null || card.getExpiration() == null) ? false : true;
    }

    private boolean hasCardNumber(Card card) {
        return (card == null || card.getNumber() == null) ? false : true;
    }

    private boolean hasChargeAccountCard(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails == null || roomCheckInDetails.getChargeAccountDetails() == null || roomCheckInDetails.getChargeAccountDetails().getLoggedInGuest() == null || !isValidCard(roomCheckInDetails.getChargeAccountDetails().getLoggedInGuest().getCard())) ? false : true;
    }

    private boolean hasCheckInData(Activity activity) {
        return (activity == null || activity.getIntent() == null || !activity.getIntent().hasExtra(ResortCheckInActivity.EXTRA_CHECK_IN_DATA)) ? false : true;
    }

    private boolean hasCreditCard(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        return hasCardExtra(activity) || hasSettlementCard(roomCheckInDetails) || hasChargeAccountCard(roomCheckInDetails);
    }

    private boolean hasDefaultArrivalTime(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails == null || roomCheckInDetails.getGeneralInfo() == null || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getStandardCheckInTime())) ? false : true;
    }

    private boolean hasEditionModeExtra(Activity activity) {
        return activity.getIntent() != null && activity.getIntent().hasExtra(ResortCheckInActivity.EXTRA_EDITION_MODE);
    }

    private boolean hasEmailNotificationOnly(String str, String str2) {
        return !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2);
    }

    private boolean hasExternalReference(ExternalReference externalReference) {
        return (externalReference == null || TextUtils.isEmpty(externalReference.getReferenceName()) || TextUtils.isEmpty(externalReference.getReferenceValue())) ? false : true;
    }

    private boolean hasGuestIdReference(GuestReference guestReference) {
        return (guestReference == null || guestReference.getGuest() == null || guestReference.getGuest().getGuestIdReferences() == null || TextUtils.isEmpty(guestReference.getGuest().getGuestIdReferences().getType()) || TextUtils.isEmpty(guestReference.getGuest().getGuestIdReferences().getValue())) ? false : true;
    }

    private boolean hasMobileNotificationOnly(String str, String str2) {
        return TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2);
    }

    private boolean hasSettlementCard(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails == null || roomCheckInDetails.getSettlementMethods() == null || !isValidChargeAccountCard(roomCheckInDetails.getSettlementMethods().getCard())) ? false : true;
    }

    private boolean hasValidChargeAccountDetails(RoomCheckInDetails roomCheckInDetails) {
        if (roomCheckInDetails.getChargeAccountDetails() == null || ListUtils.isEmpty(roomCheckInDetails.getChargeAccountDetails().getGuests())) {
            return false;
        }
        Iterator<AccountDetailGuest> it = roomCheckInDetails.getChargeAccountDetails().getGuests().iterator();
        while (it.hasNext()) {
            if (!isValidGuest(it.next())) {
                return false;
            }
        }
        return true;
    }

    private boolean hasValidGeneralInfo(RoomCheckInDetails roomCheckInDetails) {
        if (roomCheckInDetails == null || roomCheckInDetails.getGeneralInfo() == null || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getResortReservationId()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getTermsConditions()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getTermsConditionsType()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getTermsConditionsVersion()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getNotificationsTermsConditions()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getNotificationsTermsConditionsTitle()) || TextUtils.isEmpty(roomCheckInDetails.getGeneralInfo().getNotificationsTermsConditionsDescription())) {
            return false;
        }
        return isDmeAccommodation(roomCheckInDetails) || !TextUtils.isEmpty(getDateInAmPm(roomCheckInDetails.getGeneralInfo().getStandardCheckInTime()));
    }

    private boolean hasValidTravelPlanSegmentDetails(RoomCheckInDetails roomCheckInDetails) {
        TravelPlanSegmentDetails travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails();
        if (travelPlanSegmentDetails == null || ListUtils.isEmpty(travelPlanSegmentDetails.getAccommodation()) || travelPlanSegmentDetails.getAccommodation() == null) {
            return false;
        }
        for (Accommodation accommodation : travelPlanSegmentDetails.getAccommodation()) {
            if (accommodation.getPeriod() != null && accommodation.getPeriod().getStartDate() != null && accommodation.getGuestReferences() != null) {
                for (GuestReference guestReference : accommodation.getGuestReferences()) {
                    if (guestReference.getGuest() == null || !isNumeric(guestReference.getAge()) || guestReference.getGuest().getGuestIdReferences() == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    private boolean isChargeAccountIdValid(Long l) {
        return l != null && l.longValue() > 0;
    }

    private boolean isGuestSwidSameAsLoggedUser(AccountDetailGuest accountDetailGuest) {
        return hasExternalReference(accountDetailGuest.getExternalReference()) && accountDetailGuest.getExternalReference().getReferenceValue().equals(this.profileUserInfoManager.getSwid());
    }

    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean isPaymentMethodIdValid(long j) {
        return j != 0;
    }

    private boolean isProfileValidAddress(Address address) {
        return (TextUtils.isEmpty(address.getLine1()) || TextUtils.isEmpty(address.getCity()) || TextUtils.isEmpty(address.getCountry()) || TextUtils.isEmpty(address.getPostalCode()) || !((address.getCountry() == null || (!address.getCountry().equalsIgnoreCase(Constants.ISO_CODE_CA) && !address.getCountry().equalsIgnoreCase(Constants.ISO_CODE_US))) ? true : TextUtils.isEmpty(address.getStateOrProvince()) ^ true)) ? false : true;
    }

    private boolean isStateOrProvinceMandatory(String str) {
        return Constants.ISO_CODE_US.equalsIgnoreCase(str) || Constants.ISO_CODE_CA.equalsIgnoreCase(str);
    }

    private boolean isValidCard(Card card) {
        return (card == null || TextUtils.isEmpty(card.getNumber()) || TextUtils.isEmpty(card.getBrandName()) || TextUtils.isEmpty(card.getName()) || TextUtils.isEmpty(card.getNameType()) || TextUtils.isEmpty(card.getType()) || TextUtils.isEmpty(card.getRetrievalReferenceNumber()) || TextUtils.isEmpty(card.getRetrievalReferenceNumberKey()) || card.getExpiration() == null || card.getExpiration().getYear().intValue() <= 0 || card.getExpiration().getMonth().intValue() <= 0 || !isValidAddress(card.getAddress())) ? false : true;
    }

    private boolean isValidChargeAccountCard(Card card) {
        return (card == null || TextUtils.isEmpty(card.getNumber())) ? false : true;
    }

    private boolean isValidGuest(AccountDetailGuest accountDetailGuest) {
        return (accountDetailGuest == null || accountDetailGuest.getExternalReference() == null || TextUtils.isEmpty(getGuestIdentifier(accountDetailGuest.getExternalReference())) || TextUtils.isEmpty(accountDetailGuest.getExternalReference().getReferenceValue()) || TextUtils.isEmpty(accountDetailGuest.getFirstName()) || TextUtils.isEmpty(accountDetailGuest.getLastName())) ? false : true;
    }

    public void establishPaymentSession(Activity activity) {
        setFetchingData(true);
        this.checkInManager.establishPaymentSession(getPaymentSessionRequest(activity));
    }

    public void fetchOlciStaticContent(Intent intent) {
        this.olciStaticManager.fetchOlciStaticContent(FacilityUtilsKt.getFacilityId(getResortItem(intent).getFacilityId()));
        setFetchingData(true);
    }

    Accommodation getAccommodation(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || roomCheckInDetails.getTravelPlanSegmentDetails() == null || roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation() == null || roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().isEmpty()) {
            return null;
        }
        return roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().get(0);
    }

    List<AccommodationProfile> getAccommodationProfileInfos(RoomCheckInDetails roomCheckInDetails) {
        return roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().get(0).getProfilesInfos();
    }

    List<AccommodationProfile> getAccommodationProfiles(RoomCheckInDetails roomCheckInDetails) {
        return hasProfiles(roomCheckInDetails) ? roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().get(0).getProfiles() : new ArrayList();
    }

    String getAddressFirstLine(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getLine1());
        }
        if (guestAddress != null) {
            return y.e(guestAddress.getAddressLineOne());
        }
        if (guestAddress2 != null) {
            return y.e(guestAddress2.getAddressLineOne());
        }
        return address2 != null ? y.e(address2.getLine1()) : "";
    }

    Address getAddressOlciData(Activity activity) {
        return activity.getIntent().getSerializableExtra(ResortCheckInActivity.EXTRA_ADDRESS_DATA);
    }

    Address getAddressProfileData(Activity activity) {
        return activity.getIntent().getSerializableExtra(ResortCheckInActivity.EXTRA_PROFILE_ADDRESS);
    }

    String getAddressSecondLine(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getLine2());
        }
        if (guestAddress != null) {
            return y.e(guestAddress.getAddressLineTwo());
        }
        if (guestAddress2 != null) {
            return y.e(guestAddress2.getAddressLineTwo());
        }
        return address2 != null ? y.e(address2.getLine2()) : "";
    }

    String getAddressThirdLine(Context context, Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        String postalCode = getPostalCode(address, address2, guestAddress, guestAddress2);
        String city = getCity(address, address2, guestAddress, guestAddress2);
        String state = getState(address, address2, guestAddress, guestAddress2);
        String country = getCountry(address, address2, guestAddress, guestAddress2);
        boolean zIsStateOrProvinceMandatory = isStateOrProvinceMandatory(country);
        return (TextUtils.isEmpty(postalCode) || TextUtils.isEmpty(city) || TextUtils.isEmpty(country) || ((!zIsStateOrProvinceMandatory || TextUtils.isEmpty(state)) && zIsStateOrProvinceMandatory)) ? "" : String.format("context.getString(R.string.review_address_city_state_zipcode_format)", city, state, postalCode);
    }

    AnalyticsData getAnalyticsData(Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return null;
        }
        return (AnalyticsData) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_ANALYTICS_DATA);
    }

    String getArrivalDate(RoomCheckInDetails roomCheckInDetails) {
        return this.dateTimeUtils.getOlciFormattedEarliestDate(getAllAccommodationsStartDates(roomCheckInDetails));
    }

    String getArrivalTime(RoomCheckInDetails roomCheckInDetails) {
        if (hasPreselectedArrivalTime(roomCheckInDetails)) {
            return roomCheckInDetails.getPreArrivalInfo().getPreArrivalDepartureInfo().getArrivalTime();
        }
        if (hasDefaultArrivalTime(roomCheckInDetails)) {
            return roomCheckInDetails.getGeneralInfo().getStandardCheckInTime();
        }
        return null;
    }

    String getArrivalTimeFromCheckInData(CheckInData checkInData) {
        return null;
    }

    public Address getBillingAddress(Activity activity) {
        if (getAddressOlciData(activity) != null) {
            return getAddressOlciData(activity);
        }
        if (getGuestAddress(activity) != null) {
            return getGuestAddress(activity).toAddress();
        }
        return getMdxAccountAddress(activity) != null ? getMdxAccountAddress(activity).toAddress() : getAddressProfileData(activity);
    }

    public Card getCard(Activity activity) {
        if (hasCardExtra(activity)) {
            return (Card) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_CARD);
        }
        if (hasDpayCard(activity)) {
            return (Card) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_DPAY_CARD);
        }
        if (hasSettlementCard(getRoomCheckInDetails(activity))) {
            return getSettlementCard(getRoomCheckInDetails(activity));
        }
        if (hasChargeAccountCard(getRoomCheckInDetails(activity))) {
            return getChargeAccountCard(getRoomCheckInDetails(activity));
        }
        return null;
    }

    public String getCardExpirationMonth(Activity activity) {
        Card card = getCard(activity);
        if (!hasCardExpiration(card)) {
            return null;
        }
        if (card.getExpiration().getMonth().intValue() >= 10) {
            return String.valueOf(card.getExpiration().getMonth());
        }
        return Constants.EMAIL_COMMUNICATION_PREFERENCE + card.getExpiration().getMonth();
    }

    public String getCardExpirationMonthAccessibility(Activity activity) {
        Card card = getCard(activity);
        if (!hasCardExpiration(card)) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, card.getExpiration().getMonth().intValue() - 1, 1);
        calendar.set(1, card.getExpiration().getYear().intValue());
        return calendar.getDisplayName(2, 2, Locale.getDefault());
    }

    public String getCardExpirationYear(Activity activity) {
        Card card = getCard(activity);
        if (hasCardExpiration(card)) {
            return String.valueOf(card.getExpiration().getYear());
        }
        return null;
    }

    public String getCardExpirationYearAccessibility(Activity activity) {
        Card card = getCard(activity);
        if (!hasCardExpiration(card)) {
            return null;
        }
        String strValueOf = String.valueOf(card.getExpiration().getYear());
        if (strValueOf.length() == 1) {
            return getYearInThreeDigitsFormat().concat(strValueOf);
        }
        return strValueOf.length() == 2 ? getYearInTwoDigitsFormat().concat(strValueOf) : strValueOf;
    }

    public int getCardLogoDrawableId(Activity activity) {
        int i = R.drawable.credit_card_scan_btn_selector;
        if (hasCardNumber(getCard(activity))) {
            try {
                return CreditCardLogos.getFromCreditCardType(getCreditCardType(activity)).getIconResId();
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public String getCardNumberLastFourDigits(Activity activity) {
        Card card = getCard(activity);
        if (hasCardNumber(card)) {
            return card.getCardNumberLastFourDigits();
        }
        return null;
    }

    public String getCardType(Activity activity) {
        CreditCardUtils.CreditCardType creditCardType;
        if (!hasCardNumber(getCard(activity)) || (creditCardType = getCreditCardType(activity)) == null) {
            return null;
        }
        return creditCardType.getName();
    }

    public String getChargeAccountId(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (hasGuests(roomCheckInDetails)) {
            for (AccountDetailGuest accountDetailGuest : roomCheckInDetails.getChargeAccountDetails().getGuests()) {
                if (isGuestSwidSameAsLoggedUser(accountDetailGuest) && isChargeAccountIdValid(accountDetailGuest.getChargeAccountId())) {
                    if (accountDetailGuest.getChargeAccountId() == null) {
                        return null;
                    }
                    return String.valueOf(accountDetailGuest.getChargeAccountId());
                }
            }
        }
        return null;
    }

    public String getChargeAccountPaymentMethodId(Activity activity) {
        Long paymentMethodId;
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (!hasChargeAccountCard(roomCheckInDetails) || (paymentMethodId = getChargeAccountCard(roomCheckInDetails).getPaymentMethodId()) == null) {
            return null;
        }
        return String.valueOf(paymentMethodId);
    }

    public CheckInData getCheckInData(Activity activity) {
        if (!hasCheckInData(activity)) {
            initCheckInData(activity);
        }
        return activity != null ? (CheckInData) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_CHECK_IN_DATA) : new CheckInData();
    }

    public String getCheckInSourceProcess(Intent intent) {
        if (hasLobbyCheckInExtra(intent)) {
            return intent.getExtras().getBoolean(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN) ? "LobbyCheckIn" : "Undefined";
        }
        return null;
    }

    public String getContinueButtonText(Activity activity) {
        return getOlciStaticContent(activity) != null ? getOlciStaticContent(activity).getCommonContent().getContinueLabel() : "";
    }

    String getCountry(Address address, Address address2, GuestAddress guestAddress, GuestAddress guestAddress2) {
        if (address != null) {
            return y.e(address.getCountry());
        }
        if (guestAddress != null) {
            return y.e(guestAddress.getCountry());
        }
        if (guestAddress2 != null) {
            return y.e(guestAddress2.getCountry());
        }
        return address2 != null ? y.e(address2.getCountry()) : "";
    }

    String getDefaultArrivalTime(RoomCheckInDetails roomCheckInDetails) {
        if (hasDefaultArrivalTime(roomCheckInDetails)) {
            return roomCheckInDetails.getGeneralInfo().getStandardCheckInTime();
        }
        return null;
    }

    String getDefaultArrivalTimeLabel(RoomCheckInDetails roomCheckInDetails) {
        if (hasDefaultArrivalTime(roomCheckInDetails)) {
            try {
                return this.dateTimeUtils.convertFromServerTimeToAmPmFormat(roomCheckInDetails.getGeneralInfo().getStandardCheckInTime());
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    public String getEmailNotification(Activity activity) {
        return getCheckInData(activity).getEmailNotification();
    }

    public PaymentSessionResponse getEstablishPaymentSessionDetails(Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return null;
        }
        return (PaymentSessionResponse) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_ESTABLISH_SESSION_DETAILS);
    }

    String getFirstRequest(CheckInData checkInData) {
        if (checkInData.getFirstRequest() == null) {
            return null;
        }
        return checkInData.getFirstRequest().getDescription();
    }

    public GuestAddress getGuestAddress(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails != null) {
            return getValidGuestAddress(roomCheckInDetails.getTravelPlanSegmentDetails());
        }
        return null;
    }

    List<PaymentGuestDetails> getGuestDetails(Activity activity) {
        Accommodation accommodation = getAccommodation(activity);
        return (accommodation == null || accommodation.getGuestReferences() == null) ? new ArrayList() : (List) accommodation.getGuestReferences().stream().map(new Function() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.model.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OlciModel.a((GuestReference) obj);
            }
        }).collect(Collectors.toList());
    }

    String getGuestIdentifier(ExternalReference externalReference) {
        if ("SWID".equals(externalReference.getReferenceName()) || "GUID".equals(externalReference.getReferenceName())) {
            return externalReference.getReferenceValue();
        }
        return null;
    }

    public GuestAddress getMdxAccountAddress(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || roomCheckInDetails.getMdxAccountInfo() == null) {
            return null;
        }
        MdxAccountInfo mdxAccountInfo = roomCheckInDetails.getMdxAccountInfo();
        if (mdxAccountInfo.getAddress() == null || !mdxAccountInfo.getAddress().isValid()) {
            return null;
        }
        return mdxAccountInfo.getAddress();
    }

    public String getMobileNotification(Activity activity) {
        return getCheckInData(activity).getMobileNotification();
    }

    public CheckInStaticContent getOlciStaticContent(Activity activity) {
        return (CheckInStaticContent) activity.getIntent().getParcelableExtra(ResortCheckInActivity.EXTRA_OLCI_STATIC_CONTENT);
    }

    PaymentMethod getPaymentMethod(Activity activity, Card card) {
        String strValueOf = null;
        if (card == null) {
            return null;
        }
        PaymentMethod.Builder builder = new PaymentMethod.Builder(card.getType(), card.getNameType());
        if (isPaymentMethodIdValid(card)) {
            strValueOf = String.valueOf(card.getPaymentMethodId());
        } else if (getPaymentMethodId(activity) != 0) {
            strValueOf = String.valueOf(getPaymentMethodId(activity));
        }
        builder.setPaymentMethodId(strValueOf);
        return builder.build();
    }

    public long getPaymentMethodId(Activity activity) {
        return activity.getIntent().getLongExtra(ResortCheckInActivity.EXTRA_PAYMENT_METHOD_ID, 0L);
    }

    PaymentSessionRequest getPaymentSessionRequest(Activity activity) {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Profile profileExtra = getProfileExtra(activity);
        PaymentReservationDetails paymentSessionReservationDetails = getPaymentSessionReservationDetails(activity);
        PaymentUserProfileName paymentUserProfileName = new PaymentUserProfileName((String) profileExtra.getName().getFirstName().c(), (String) profileExtra.getName().getLastName().c());
        Address billingAddress = profileExtra.getBillingAddress();
        ArrayList arrayList = new ArrayList();
        if (billingAddress != null) {
            arrayList.add(new PaymentUserProfileAddress(billingAddress.getLine1(), billingAddress.getLine2(), billingAddress.getCity(), billingAddress.getStateOrProvince(), billingAddress.getCountry(), billingAddress.getStateOrProvince(), billingAddress.getPostalCode()));
        }
        return new PaymentSessionRequest(paymentSessionReservationDetails, new PaymentUserProfile(paymentUserProfileName, arrayList, profileExtra.getEmail()), getGuestDetails(activity), "https://disneyworld.disney.go.com", DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss").format(localDateTimeNow) + "-0400");
    }

    PaymentReservationDetails getPaymentSessionReservationDetails(Activity activity) {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        ResortItem resortItem = getResortItem(activity.getIntent());
        if (resortItem == null) {
            return null;
        }
        String analyticsFormattedDate = this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getStartDateTime());
        String analyticsFormattedDate2 = this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getEndDateTime());
        String str = analyticsFormattedDate == null ? "MM/dd/yyyy" : analyticsFormattedDate;
        String str2 = analyticsFormattedDate2 == null ? "MM/dd/yyyy" : analyticsFormattedDate2;
        Accommodation accommodation = getAccommodation(activity);
        return new PaymentReservationDetails(resortItem.getReservationNumber(), str, str2, (accommodation == null || accommodation.getResortCode() == null) ? "" : accommodation.getResortCode(), "WDW", DateTimeFormatter.ofPattern("yyyy-MM-dd").format(localDateTimeNow), DateTimeFormatter.ofPattern("HH:mm").format(localDateTimeNow), "EDT");
    }

    public int getPinsCount(RoomCheckInDetails roomCheckInDetails) {
        ChargeAccountDetails chargeAccountDetails = roomCheckInDetails != null ? roomCheckInDetails.getChargeAccountDetails() : null;
        int i = 0;
        if (chargeAccountDetails != null) {
            Iterator<AccountDetailGuest> it = chargeAccountDetails.getGuests().iterator();
            while (it.hasNext()) {
                if (isTwoOrOlder(roomCheckInDetails, it.next().getExternalReference())) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getPinsToSetCount(RoomCheckInDetails roomCheckInDetails) {
        ChargeAccountDetails chargeAccountDetails = roomCheckInDetails != null ? roomCheckInDetails.getChargeAccountDetails() : null;
        int i = 0;
        if (chargeAccountDetails != null) {
            List<AccountDetailGuest> guests = chargeAccountDetails.getGuests();
            if (!ListUtils.isEmpty(guests)) {
                for (AccountDetailGuest accountDetailGuest : guests) {
                    if (!accountDetailGuest.getIsPinAvailable().booleanValue() && isTwoOrOlder(roomCheckInDetails, accountDetailGuest.getExternalReference())) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    public Uri getPrivacyUrl(Activity activity) {
        String privacyPolicyLink = "";
        if (getOlciStaticContent(activity) != null) {
            CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
            Objects.requireNonNull(olciStaticContent);
            ResortCommunicationSection resortCommunicationSection = olciStaticContent.getResortCommunicationSection();
            if (resortCommunicationSection != null) {
                privacyPolicyLink = resortCommunicationSection.getPrivacyPolicyLink();
            }
        }
        return Uri.parse(privacyPolicyLink);
    }

    public String getProfileEmail(Activity activity) {
        if (hasProfileExtra(activity)) {
            return getProfileExtra(activity).getEmail();
        }
        return null;
    }

    public Profile getProfileExtra(Activity activity) {
        if (activity == null) {
            LogInstrumentation.e("GetProfileExtraError", "getProfileExtra called with null Activity.");
            return null;
        }
        Profile serializableExtra = activity.getIntent().getSerializableExtra(ResortCheckInActivity.EXTRA_PROFILE);
        if (serializableExtra instanceof Profile) {
            return serializableExtra;
        }
        LogInstrumentation.e("GetProfileExtraError", "Expected a Profile in the Intent extra but got something else or null.");
        return null;
    }

    public String getReservationNumber(Intent intent) {
        ResortItem resortItem;
        PushReservationInfo pushReservationInfo = (PushReservationInfo) f60.a.b(intent, PushReservationInfo.class);
        if (pushReservationInfo != null && (!TextUtils.isEmpty(pushReservationInfo.getTravelPlanSegmentId()) || !TextUtils.isEmpty(pushReservationInfo.getTpsId()))) {
            String travelPlanSegmentId = pushReservationInfo.getTravelPlanSegmentId() != null ? pushReservationInfo.getTravelPlanSegmentId() : pushReservationInfo.getTpsId();
            intent.putExtra("extra_reservation_number", travelPlanSegmentId);
            intent.putExtra(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION, pushReservationInfo.getEdit());
            return travelPlanSegmentId;
        }
        if (hasReservationNumber(intent)) {
            return intent.getStringExtra("extra_reservation_number");
        }
        if (!hasResortItemExtra(intent) || (resortItem = getResortItem(intent)) == null) {
            return null;
        }
        return resortItem.getReservationNumber();
    }

    public ResortItem getResortItem(Intent intent) {
        if (hasResortItemExtra(intent)) {
            return intent.getSerializableExtra("extra_resort_item");
        }
        return null;
    }

    int getResortMBOptOutMinDays(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 11;
        }
    }

    RoomCheckInDetails getRoomCheckInDetails(Activity activity) {
        if (activity == null) {
            return null;
        }
        Intent intent = activity.getIntent();
        if (intent.hasExtra(ResortCheckInActivity.EXTRA_ROOM_CHECK_IN_DETAILS)) {
            return (RoomCheckInDetails) intent.getParcelableExtra(ResortCheckInActivity.EXTRA_ROOM_CHECK_IN_DETAILS);
        }
        return null;
    }

    AccommodationProfile getRoomReadyOverLocation(RoomCheckInDetails roomCheckInDetails) {
        if (!hasProfiles(roomCheckInDetails)) {
            return null;
        }
        for (AccommodationProfile accommodationProfile : getAccommodationProfiles(roomCheckInDetails)) {
            if ("TOPRR".equals(accommodationProfile.getCode())) {
                accommodationProfile.setSelected(accommodationProfile.getIsSelected());
                return accommodationProfile;
            }
        }
        return null;
    }

    String getSecondRequest(CheckInData checkInData) {
        if (checkInData.getSecondRequest() == null) {
            return null;
        }
        return checkInData.getSecondRequest().getDescription();
    }

    public AdditionalInfo getServiceYourWayAdditionalInfo(Activity activity) {
        ServiceYourWayDetails serviceYourWayDetails = getServiceYourWayDetails(activity);
        if (serviceYourWayDetails == null || serviceYourWayDetails.getAdditionalInfo() == null) {
            return null;
        }
        return serviceYourWayDetails.getAdditionalInfo();
    }

    public ServiceYourWayDetails getServiceYourWayDetails(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null) {
            return null;
        }
        roomCheckInDetails.getTravelPlanSegmentDetails();
        return null;
    }

    String getServiceYourWayGiftCardAmount(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent.hasExtra(ResortCheckInActivity.EXTRA_SERVICE_YOUR_WAY_GIFT_CARD_VALUE)) {
            return intent.getStringExtra(ResortCheckInActivity.EXTRA_SERVICE_YOUR_WAY_GIFT_CARD_VALUE);
        }
        ResortItem resortItem = getResortItem(activity.getIntent());
        ServiceYourWayDetails serviceYourWayDetails = getServiceYourWayDetails(activity);
        if (serviceYourWayDetails == null || resortItem == null) {
            return DEFAULT_SYW_GIFT_CARD_VALUE;
        }
        String amountValue = serviceYourWayDetails.getAmount().getAmountValue();
        intent.putExtra(ResortCheckInActivity.EXTRA_SERVICE_YOUR_WAY_GIFT_CARD_VALUE, amountValue);
        return amountValue;
    }

    public Uri getServiceYourWayUrl() {
        return Uri.parse(SERVICE_YOUR_WAY_URL);
    }

    public String getSessionId(Activity activity) {
        if (hasEstablishSessionParameters(activity)) {
            return getEstablishPaymentSessionDetails(activity).getSessionToken();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public Boolean getShouldShowDpayView(Activity activity) {
        boolean z;
        if (hasSettlementCard(getRoomCheckInDetails(activity))) {
            z = false;
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra(ResortCheckInActivity.EXTRA_SHOULD_SHOW_DPAY_VIEW, false)) {
                z = true;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public long getTimeQRScanned() {
        return this.preferencesUtils.getQrTime();
    }

    boolean hasAccommodation(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails == null || roomCheckInDetails.getTravelPlanSegmentDetails() == null || ListUtils.isEmpty(roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation())) ? false : true;
    }

    public boolean hasAddressEstablished(Activity activity) {
        Address address = (Address) activity.getIntent().getSerializableExtra(ResortCheckInActivity.EXTRA_ADDRESS_DATA);
        return address != null && isProfileValidAddress(address);
    }

    public boolean hasCardExtra(Activity activity) {
        return activity.getIntent().hasExtra(ResortCheckInActivity.EXTRA_CARD);
    }

    public boolean hasCreditCardInResponse(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        return hasSettlementCard(roomCheckInDetails) || hasChargeAccountCard(roomCheckInDetails);
    }

    public boolean hasDpayCard(Activity activity) {
        return (activity == null || activity.getIntent() == null || !activity.getIntent().hasExtra(ResortCheckInActivity.EXTRA_DPAY_CARD)) ? false : true;
    }

    public boolean hasEmptyEmailNotification(String str) {
        return TextUtils.isEmpty(str);
    }

    public boolean hasEmptyMobileNotification(String str) {
        return TextUtils.isEmpty(str);
    }

    public boolean hasEmptyNotificationFields(String str, String str2) {
        return TextUtils.isEmpty(str) && TextUtils.isEmpty(str2);
    }

    public boolean hasEstablishSessionParameters(Activity activity) {
        return (activity == null || activity.getIntent() == null || !activity.getIntent().hasExtra(ResortCheckInActivity.EXTRA_ESTABLISH_SESSION_DETAILS)) ? false : true;
    }

    boolean hasGuests(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails == null || roomCheckInDetails.getChargeAccountDetails() == null || ListUtils.isEmpty(roomCheckInDetails.getChargeAccountDetails().getGuests())) ? false : true;
    }

    public boolean hasLobbyCheckInExtra(Intent intent) {
        return intent.hasExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN);
    }

    public boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    boolean hasNotification(Activity activity) {
        CheckInData checkInData = getCheckInData(activity);
        return (TextUtils.isEmpty(checkInData.getEmailNotification()) && TextUtils.isEmpty(checkInData.getMobileNotification())) ? false : true;
    }

    public boolean hasPinsEstablished(Activity activity) {
        return !ListUtils.isEmpty(getCheckInData(activity).getPins());
    }

    public boolean hasPinsToSetForTwoYearsAndOlder(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (!hasGuests(roomCheckInDetails)) {
            return false;
        }
        for (AccountDetailGuest accountDetailGuest : roomCheckInDetails.getChargeAccountDetails().getGuests()) {
            if (!accountDetailGuest.getIsPinAvailable().booleanValue() && isTwoOrOlder(roomCheckInDetails, accountDetailGuest.getExternalReference())) {
                return true;
            }
        }
        return false;
    }

    boolean hasPreselectedArrivalTime(RoomCheckInDetails roomCheckInDetails) {
        return (roomCheckInDetails.getPreArrivalInfo() == null || roomCheckInDetails.getPreArrivalInfo().getPreArrivalDepartureInfo() == null || TextUtils.isEmpty(roomCheckInDetails.getPreArrivalInfo().getPreArrivalDepartureInfo().getArrivalTime())) ? false : true;
    }

    public boolean hasProfileAddress(Activity activity) {
        Profile profileExtra = getProfileExtra(activity);
        return (profileExtra == null || profileExtra.getBillingAddress() == null || !isProfileValidAddress(profileExtra.getBillingAddress())) ? false : true;
    }

    public boolean hasProfileExtra(Activity activity) {
        return getProfileExtra(activity) != null;
    }

    boolean hasProfileInfos(RoomCheckInDetails roomCheckInDetails) {
        return hasAccommodation(roomCheckInDetails) && !ListUtils.isEmpty(roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().get(0).getProfilesInfos());
    }

    boolean hasProfiles(RoomCheckInDetails roomCheckInDetails) {
        return hasAccommodation(roomCheckInDetails) && !ListUtils.isEmpty(roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().get(0).getProfiles());
    }

    public boolean hasReservationNumber(Intent intent) {
        return (intent == null || !intent.hasExtra("extra_reservation_number") || TextUtils.isEmpty(intent.getStringExtra("extra_reservation_number"))) ? false : true;
    }

    public boolean hasResortItemExtra(Intent intent) {
        if (intent != null) {
            return intent.hasExtra("extra_resort_item");
        }
        return false;
    }

    public boolean hasShowOlciEtaEnabled(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails == null || roomCheckInDetails.getPreArrivalInfo() == null) {
            return false;
        }
        return roomCheckInDetails.getPreArrivalInfo().getShowOlciEta().booleanValue();
    }

    public boolean hasValidNotification(Activity activity, String str, String str2) {
        if (hasEmptyNotificationFields(str, str2)) {
            return false;
        }
        if (hasMobileNotificationOnly(str, str2)) {
            return isValidMobile(str2, activity);
        }
        if (hasEmailNotificationOnly(str, str2)) {
            return isValidEmail(str, activity);
        }
        return isValidEmail(str, activity) && isValidMobile(str2, activity);
    }

    void initCheckInData(Activity activity) {
        new CheckInData();
        if (activity != null) {
            activity.getIntent();
        }
    }

    public boolean isAddressDataValid(Activity activity) {
        return hasProfileAddress(activity) || hasAddressEstablished(activity) || getGuestAddress(activity) != null || getMdxAccountAddress(activity) != null;
    }

    public boolean isCardScrolled(Activity activity) {
        return activity.getIntent().getBooleanExtra(ResortCheckInActivity.EXTRA_CARD_SCROLLED, false);
    }

    public boolean isCreditCardInfoValid(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        return hasSettlementCard(roomCheckInDetails) || hasChargeAccountCard(roomCheckInDetails) || hasCreditCard(activity) || hasDpayCard(activity);
    }

    boolean isDmeAccommodation(RoomCheckInDetails roomCheckInDetails) {
        if (!hasAccommodation(roomCheckInDetails)) {
            return false;
        }
        Iterator<Accommodation> it = roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().iterator();
        while (it.hasNext()) {
            if (it.next().getIsDmeAccommodation().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    boolean isEditionEnabled(Activity activity) {
        return isPaymentMethodIdValid(getPaymentMethodId(activity));
    }

    public boolean isEligibleForServiceYourWay(Activity activity) {
        ServiceYourWayDetails serviceYourWayDetails = getServiceYourWayDetails(activity);
        if (serviceYourWayDetails != null) {
            return serviceYourWayDetails.getIsEligible();
        }
        return false;
    }

    public boolean isFetchingData() {
        return this.fetchingData;
    }

    public Boolean isLobbyCheckInValid() {
        long timeQRScanned = getTimeQRScanned();
        return timeQRScanned != INVALID_QR_TIME ? Boolean.valueOf(this.dateTimeUtils.isLobbyCheckInValid(Long.valueOf(timeQRScanned))) : Boolean.FALSE;
    }

    boolean isMagicBandsNoLongerShippable(String str) {
        Date olciFormattedDate;
        try {
            olciFormattedDate = this.dateTimeUtils.getOlciFormattedDate(str);
        } catch (Exception unused) {
            olciFormattedDate = null;
        }
        return olciFormattedDate == null || this.resortConfigurationHelper.getMagicBandToggles() == null || this.dateTimeUtils.daysUntil(olciFormattedDate) < ((long) getResortMBOptOutMinDays(this.resortConfigurationHelper.getMagicBandToggles().getResortMBOptOutMinDays()));
    }

    public boolean isMagicBandsOptOutEnabled() {
        return this.resortConfigurationChecker.isMagicBandOptOutEnabled();
    }

    public boolean isMagicBandsOptedOut(Activity activity) {
        getCheckInData(activity);
        return false;
    }

    public boolean isOlciEditionMode(Activity activity) {
        return hasEditionModeExtra(activity) && activity.getIntent().getExtras().getBoolean(ResortCheckInActivity.EXTRA_EDITION_MODE);
    }

    public boolean isPinScrolled(Activity activity) {
        return activity.getIntent().getBooleanExtra(ResortCheckInActivity.EXTRA_PIN_SCROLLED, false);
    }

    public boolean isReservationCancelled(RoomCheckInDetails roomCheckInDetails) {
        if (roomCheckInDetails == null || roomCheckInDetails.getTravelPlanSegmentDetails() == null) {
            return false;
        }
        return "CANCELLED".equalsIgnoreCase(roomCheckInDetails.getTravelPlanSegmentDetails().getStatus());
    }

    public boolean isReservationCheckedIn(Throwable th) {
        if (th == null || !(th instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) th;
        RoomCheckInTravelPlanError roomCheckInTravelPlanError = (RoomCheckInTravelPlanError) j0Var.getServiceError();
        return j0Var.getStatusCode() == 400 && roomCheckInTravelPlanError != null && roomCheckInTravelPlanError.getErrorCode() != null && roomCheckInTravelPlanError.getErrorCode().intValue() == 400100;
    }

    public boolean isRoomCheckInDetailsLoaded(Intent intent) {
        if (intent != null) {
            return intent.hasExtra(ResortCheckInActivity.EXTRA_ROOM_CHECK_IN_DETAILS);
        }
        return false;
    }

    public boolean isRoomCheckInDetailsValid(RoomCheckInDetails roomCheckInDetails) {
        return hasValidGeneralInfo(roomCheckInDetails) && hasValidTravelPlanSegmentDetails(roomCheckInDetails) && hasValidChargeAccountDetails(roomCheckInDetails) && getRoomReadyOverLocation(roomCheckInDetails) != null;
    }

    public boolean isRoomCheckInGDSError(Throwable th) {
        if (th == null || !(th instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) th;
        RoomCheckInTravelPlanError roomCheckInTravelPlanError = (RoomCheckInTravelPlanError) j0Var.getServiceError();
        return j0Var.getStatusCode() == 403 && roomCheckInTravelPlanError != null && roomCheckInTravelPlanError.getSystemError() != null && "GDSService".equalsIgnoreCase(roomCheckInTravelPlanError.getSystemError().getSystem());
    }

    public boolean isRoomCheckTravelPlanError(Throwable th) {
        if (th == null || !(th instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) th;
        RoomCheckInTravelPlanError roomCheckInTravelPlanError = (RoomCheckInTravelPlanError) j0Var.getServiceError();
        return j0Var.getStatusCode() == 404 && roomCheckInTravelPlanError != null && roomCheckInTravelPlanError.getRoomCheckInError() != null && roomCheckInTravelPlanError.getRoomCheckInError().getSystemError() != null && "unable to locate swid/guid for TransactionalGuest".equalsIgnoreCase(roomCheckInTravelPlanError.getRoomCheckInError().getSystemError().getMessage()) && "SF".equalsIgnoreCase(roomCheckInTravelPlanError.getRoomCheckInError().getSystemError().getSystem()) && roomCheckInTravelPlanError.getRoomCheckInError().getSystemError().getCode().intValue() == 200;
    }

    boolean isRoomReadyOverLocation(CheckInData checkInData) {
        return checkInData.getRoomReadyOverLocation() != null && checkInData.getRoomReadyOverLocation().getIsSelected();
    }

    public boolean isServiceYourWayEnabled(Activity activity) {
        return this.resortConfigurationChecker.isServiceYourWayEnabled() && isEligibleForServiceYourWay(activity);
    }

    public Boolean isServiceYourWayOptIn(Activity activity) {
        if (!isEligibleForServiceYourWay(activity)) {
            return null;
        }
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails != null) {
            roomCheckInDetails.getPreArrivalInfo();
        }
        return Boolean.FALSE;
    }

    boolean isTwoOrOlder(RoomCheckInDetails roomCheckInDetails, ExternalReference externalReference) {
        Iterator<Accommodation> it = roomCheckInDetails.getTravelPlanSegmentDetails().getAccommodation().iterator();
        while (it.hasNext()) {
            Iterator<GuestReference> it2 = it.next().getGuestReferences().iterator();
            while (it2.hasNext()) {
                if (isTwoOrOlder(externalReference, it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isUserAuthenticated() {
        return this.profileUserInfoManager.isUserAuthenticated();
    }

    boolean isValidAddress(SettlementMethodsCardAddress settlementMethodsCardAddress) {
        return (settlementMethodsCardAddress == null || TextUtils.isEmpty(settlementMethodsCardAddress.getCountry()) || TextUtils.isEmpty(settlementMethodsCardAddress.getCity()) || TextUtils.isEmpty(settlementMethodsCardAddress.getAddressLineOne()) || TextUtils.isEmpty(settlementMethodsCardAddress.getPostalCode())) ? false : true;
    }

    public boolean isValidEmail(String str, Activity activity) {
        return !TextUtils.isEmpty(str) && this.validationUtils.getEmailValidator(activity, getOlciStaticContent(activity) != null ? getOlciStaticContent(activity).getResortCommunicationSection().getInvalidEmail() : "").validate(str);
    }

    public boolean isValidMobile(String str, Activity activity) {
        return !TextUtils.isEmpty(str) && this.validationUtils.getMobileValidator(activity, getOlciStaticContent(activity) != null ? getOlciStaticContent(activity).getResortCommunicationSection().getInvalidPhone() : "").validate(str);
    }

    public void loadCheckInData(Intent intent) {
        this.fetchingData = true;
        this.checkInManager.getCheckInData(getReservationNumber(intent), getCheckInSourceProcess(intent));
    }

    public void loadProfileData() {
        this.profileManager.fetchProfile(this.profileUserInfoManager.getSwid());
        this.fetchingData = true;
    }

    public void loadReservation(Intent intent) {
        if (getReservationNumber(intent) != null) {
            this.resortManager.getResortReservation(1, getReservationNumber(intent));
        } else {
            this.resortManager.getResortReservationList();
        }
        this.fetchingData = true;
    }

    public void removeCard(Activity activity) {
        activity.getIntent().removeExtra(ResortCheckInActivity.EXTRA_CARD);
    }

    public void resetLobbyCheckInExtra(Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        activity.getIntent().putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, false);
        this.preferencesUtils.removeQrTime();
    }

    public boolean resortAllowPets(Activity activity) {
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        return (olciStaticContent == null || olciStaticContent.getPetPolicySection() == null) ? false : true;
    }

    public void saveCheckInDetails(Activity activity, RoomCheckInDetails roomCheckInDetails) {
    }

    public void saveDailyHousekeeping(boolean z, Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (roomCheckInDetails != null) {
            roomCheckInDetails.getPreArrivalInfo();
        }
        saveCheckInDetails(activity, roomCheckInDetails);
    }

    public void saveEstablishSessionDetails(Activity activity, PaymentSessionResponse paymentSessionResponse) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        activity.getIntent();
    }

    public void saveProfileEmail(Activity activity) {
    }

    public void saveSessionDetails(Activity activity, PaymentSessionDetailsResponse paymentSessionDetailsResponse) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        activity.getIntent();
    }

    public void saveSessionDetailsCard(Activity activity) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
    }

    public void saveTimeQRScanned(Date date) {
        this.preferencesUtils.saveTimeQRScanned(date.getTime());
    }

    public void setArrivalTimeOnCheckInData(String str, Activity activity) {
        getCheckInData(activity);
        getOlciStaticContent(activity);
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        if (isDmeAccommodation(roomCheckInDetails)) {
            return;
        }
        if (str == null) {
            try {
                str = getArrivalTime(roomCheckInDetails);
            } catch (IllegalArgumentException | ParseException unused) {
                return;
            }
        }
        String strConvertFromServerToAmPmFormat = this.dateTimeUtils.convertFromServerToAmPmFormat(this.dateTimeUtils.convertFromExpectedFormatToServerFormat(getArrivalDate(roomCheckInDetails), str));
        if (this.dateTimeUtils.isLatestAvailableArrivalTime(strConvertFromServerToAmPmFormat)) {
            return;
        }
        this.dateTimeUtils.isEarliestAvailableArrivalTime(strConvertFromServerToAmPmFormat);
    }

    public void setCardScrolled(Activity activity) {
        activity.getIntent().putExtra(ResortCheckInActivity.EXTRA_CARD_SCROLLED, true);
    }

    public void setFetchingData(boolean z) {
        this.fetchingData = z;
    }

    public void setLobbyCheckInExtra(Activity activity) {
        activity.getIntent().putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, true);
    }

    public void setMagicBandsOptedOut(boolean z, Activity activity) {
        getCheckInData(activity);
    }

    public void setNotificationEmail(String str, Activity activity) {
        getCheckInData(activity).setEmailNotification(str);
    }

    public void setNotificationMobile(String str, Activity activity) {
        if (activity != null) {
            getCheckInData(activity).setMobileNotification(str);
        }
    }

    public void setOlciStaticContent(Activity activity, CheckInStaticContent checkInStaticContent) {
        activity.getIntent();
    }

    public void setPinScrolled(Activity activity) {
        activity.getIntent().putExtra(ResortCheckInActivity.EXTRA_PIN_SCROLLED, true);
    }

    public void setResortItem(Activity activity, ResortItem resortItem) {
        Intent intent = activity.getIntent();
        intent.putExtra("extra_resort_item", (Serializable) resortItem);
        if (resortItem == null || resortItem.getStartDateTime() == null || resortItem.getEndDateTime() == null) {
            return;
        }
        Room room = ((com.disney.wdpro.service.model.resort.Accommodation) resortItem.getAccommodations().get(0)).getRoom();
        String roomTypeCode = room != null ? room.getRoomTypeCode() : "";
        String status = resortItem.getOlciEligibility().getStatus();
        new AnalyticsData.Builder(resortItem.getName(), status != null ? status : "", resortItem.getFacilityId(), resortItem.getConfirmationNumber(), resortItem.getFacilityId(), roomTypeCode, getPageKey(intent)).build();
    }

    public void setRoomLocationRequestsOnCheckInData(Activity activity) {
        RoomCheckInDetails roomCheckInDetails = getRoomCheckInDetails(activity);
        CheckInData checkInData = getCheckInData(activity);
        checkInData.setFirstRequest(getFirstRequest(roomCheckInDetails));
        checkInData.setSecondRequest(getSecondRequest(roomCheckInDetails, checkInData));
        checkInData.setRoomReadyOverLocation(getRoomReadyOverLocation(roomCheckInDetails));
    }

    public void setShouldShowDpayView(Activity activity, boolean z) {
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        activity.getIntent().putExtra(ResortCheckInActivity.EXTRA_SHOULD_SHOW_DPAY_VIEW, z);
    }

    public void startNetworkMonitoring() {
        this.reachabilityMonitor.z();
    }

    public void stopNetworkMonitoring() {
        this.reachabilityMonitor.A();
    }

    public void trackCheckInSourceProcess(Boolean bool, String str, String str2) {
        if (str == null) {
            bool = Boolean.FALSE;
        }
        this.olciNewRelicUtils.trackCheckInSourceProcess(bool.booleanValue(), str, str2);
    }

    public void trackDPayError(String str, String str2, String str3, String str4) {
        this.olciNewRelicUtils.trackDPayError(str, this.profileUserInfoManager.getSwid(), str2, str3, str4);
    }

    public void trackOLCIError(String str, String str2) {
        this.olciNewRelicUtils.trackOLCIError(str, this.profileUserInfoManager.getSwid(), str2, null, null);
    }

    public void trackOLCIStaticContentError(Activity activity, Throwable th) {
        String facilityId;
        int statusCode = (th == null || !(th instanceof j0)) ? 0 : ((j0) th).getStatusCode();
        ResortItem resortItem = getResortItem(activity.getIntent());
        String reservationNumber = getReservationNumber(activity.getIntent());
        if (resortItem != null) {
            reservationNumber = resortItem.getReservationNumber();
            facilityId = resortItem.getFacilityId();
        } else {
            facilityId = "";
        }
        this.olciNewRelicUtils.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E5, this.profileUserInfoManager.getSwid(), reservationNumber, Integer.valueOf(statusCode), facilityId);
    }

    public void trackServiceYourWayEvent(Activity activity, OlciAnalyticsUtils.SYWEvent sYWEvent, OlciAnalyticsUtils.SYWCategory sYWCategory) {
        this.analyticsUtils.trackServiceYourWayEvent(getAnalyticsData(activity), sYWEvent, sYWCategory);
    }

    public void trackSetPinsButton(Activity activity) {
        this.analyticsUtils.trackSetPinsButton(getAnalyticsData(activity));
    }

    public void trackState(Activity activity) {
        this.analyticsUtils.trackStateRequiredFragment(RequiredFragment.class.getSimpleName(), getCheckInData(activity), getAnalyticsData(activity));
    }

    public OlciModel(v vVar, OlciAnalyticsUtils olciAnalyticsUtils, OlciNewRelicUtils olciNewRelicUtils, ProfileUserInfoManager profileUserInfoManager) {
        this.reachabilityMonitor = vVar;
        this.analyticsUtils = olciAnalyticsUtils;
        this.olciNewRelicUtils = olciNewRelicUtils;
        this.profileUserInfoManager = profileUserInfoManager;
    }

    private AccommodationProfile getFirstRequest(RoomCheckInDetails roomCheckInDetails) {
        if (!hasProfiles(roomCheckInDetails) || !hasProfileInfos(roomCheckInDetails)) {
            return null;
        }
        for (AccommodationProfile accommodationProfile : getAccommodationProfiles(roomCheckInDetails)) {
            if (accommodationProfile.getIsSelected() && !"TOPRR".equals(accommodationProfile.getCode())) {
                return getProfile(roomCheckInDetails, accommodationProfile);
            }
        }
        return null;
    }

    private AccommodationProfile getSecondRequest(RoomCheckInDetails roomCheckInDetails, CheckInData checkInData) {
        if (!hasProfiles(roomCheckInDetails) || !hasProfileInfos(roomCheckInDetails)) {
            return null;
        }
        for (AccommodationProfile accommodationProfile : getAccommodationProfiles(roomCheckInDetails)) {
            if (accommodationProfile.getIsSelected() && checkInData.getFirstRequest() != null && !checkInData.getFirstRequest().getCode().equals(accommodationProfile.getCode()) && !"TOPRR".equals(accommodationProfile.getCode())) {
                return getProfile(roomCheckInDetails, accommodationProfile);
            }
        }
        return null;
    }

    private boolean isPaymentMethodIdValid(Card card) {
        return (card == null || card.getPaymentMethodId() == null || card.getPaymentMethodId().longValue() == 0) ? false : true;
    }

    public boolean hasPreselectedArrivalTime(Activity activity) {
        return getCheckInData(activity) != null;
    }

    private boolean isTwoOrOlder(ExternalReference externalReference, GuestReference guestReference) {
        return hasExternalReference(externalReference) && hasGuestIdReference(guestReference) && externalReference.getReferenceName().equals(guestReference.getGuest().getGuestIdReferences().getType()) && externalReference.getReferenceValue().equals(guestReference.getGuest().getGuestIdReferences().getValue()) && Integer.valueOf(guestReference.getAge()).intValue() >= 2;
    }

    @Inject
    public OlciModel(ProfileUserInfoManager profileUserInfoManager, ResortManager resortManager, v vVar, OlciAnalyticsUtils olciAnalyticsUtils, OlciNewRelicUtils olciNewRelicUtils, CommonPreferencesUtils commonPreferencesUtils) {
        this.profileUserInfoManager = profileUserInfoManager;
        this.resortManager = resortManager;
        this.reachabilityMonitor = vVar;
        this.analyticsUtils = olciAnalyticsUtils;
        this.olciNewRelicUtils = olciNewRelicUtils;
        this.preferencesUtils = commonPreferencesUtils;
    }

    public com.disney.wdpro.service.model.Card getCard(CardInformation cardInformation) {
        com.disney.wdpro.service.model.Card.CardBuilder cardBuilder = new com.disney.wdpro.service.model.Card.CardBuilder();
        cardBuilder.setCardholderName(cardInformation.getCardHolderName());
        cardBuilder.setBillingAddress(cardInformation.getAddress());
        cardBuilder.setCvv2(cardInformation.getCvv2());
        cardBuilder.setCardNumber(cardInformation.getCardNumber());
        cardBuilder.setExpirationMonth(cardInformation.getExpirationMonth());
        cardBuilder.setExpirationYear(cardInformation.getExpirationYear());
        cardBuilder.setCardType(cardInformation.getPaymentMethod().getPaymentMethod());
        cardBuilder.setPaymentMethodType(cardInformation.getPaymentMethod().getPaymentMethodType());
        cardBuilder.setBrandName(cardInformation.getBrandName());
        return new com.disney.wdpro.service.model.Card(cardBuilder);
    }

    public OlciModel(OlciAnalyticsUtils olciAnalyticsUtils, DateTimeUtils dateTimeUtils, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, CommonsManager commonsManager) {
        this.analyticsUtils = olciAnalyticsUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.resortConfigurationChecker = resortConfigurationChecker;
        this.commonsManager = commonsManager;
    }

    public OlciModel(OlciAnalyticsUtils olciAnalyticsUtils) {
        this.analyticsUtils = olciAnalyticsUtils;
    }

    OlciModel(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils) {
        this.validationUtils = validationUtils;
        this.dateTimeUtils = dateTimeUtils;
    }

    OlciModel(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils) {
        this(validationUtils, dateTimeUtils);
        this.analyticsUtils = olciAnalyticsUtils;
    }

    public OlciModel(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils, v vVar) {
        this(validationUtils, dateTimeUtils, olciAnalyticsUtils);
        this.reachabilityMonitor = vVar;
    }

    public OlciModel(ProfileUserInfoManager profileUserInfoManager, OlciAnalyticsUtils olciAnalyticsUtils) {
        this(olciAnalyticsUtils);
        this.profileUserInfoManager = profileUserInfoManager;
    }

    public OlciModel(ValidationUtils validationUtils, DateTimeUtils dateTimeUtils, OlciAnalyticsUtils olciAnalyticsUtils, v vVar, ProfileUserInfoManager profileUserInfoManager, ResortManager resortManager, ProfileManager profileManager, CheckInManager checkInManager, ResortConfigurationHelper resortConfigurationHelper, ResortConfigurationChecker resortConfigurationChecker, CommonsManager commonsManager, OlciStaticContentManager olciStaticContentManager, OlciNewRelicUtils olciNewRelicUtils, CommonPreferencesUtils commonPreferencesUtils) {
        this(validationUtils, dateTimeUtils, olciAnalyticsUtils, vVar);
        this.profileUserInfoManager = profileUserInfoManager;
        this.resortManager = resortManager;
        this.profileManager = profileManager;
        this.checkInManager = checkInManager;
        this.resortConfigurationHelper = resortConfigurationHelper;
        this.resortConfigurationChecker = resortConfigurationChecker;
        this.commonsManager = commonsManager;
        this.olciStaticManager = olciStaticContentManager;
        this.olciNewRelicUtils = olciNewRelicUtils;
        this.preferencesUtils = commonPreferencesUtils;
    }
}
