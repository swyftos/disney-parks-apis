package com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin;

import android.content.Context;
import android.icu.text.PluralRules;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtilsKt;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestAddress;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.MdxAccountInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicySection;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Section;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInAddress;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInCreditCard;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPets;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPinData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInReservation;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInRoomRequests;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.IsAddressCompleteUseCase;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort.Room;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.g;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010!\u001a\u00020\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\rH\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\rH\u0016J\u0012\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010(\u001a\u00020\rH\u0016J\b\u0010)\u001a\u00020\u001eH\u0016J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010+\u001a\u00020\u0017H\u0016J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u000201H\u0016J\u001c\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u00107\u001a\u0002052\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00108\u001a\u000209H\u0016J\u0012\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u001c\u0010>\u001a\u00020?2\b\u00106\u001a\u0004\u0018\u00010\r2\b\u0010@\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010A\u001a\u00020\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010B\u001a\u00020\u001eH\u0016J\b\u0010C\u001a\u00020\u001eH\u0016J\u001e\u0010D\u001a\u00020\u001e2\u0014\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010G0FH\u0016J0\u0010H\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KJ0\u0010M\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KJ0\u0010N\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KJ0\u0010O\u001a\u00020\u00172\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002J2\u0010P\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002J2\u0010Q\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002J2\u0010R\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002J2\u0010S\u001a\u0004\u0018\u00010\r2\b\u0010I\u001a\u0004\u0018\u0001052\b\u00104\u001a\u0004\u0018\u0001052\b\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002J\u0012\u0010T\u001a\u00020\u001e2\b\u0010I\u001a\u0004\u0018\u000105H\u0016J\u0010\u0010U\u001a\u00020\u001e2\u0006\u0010V\u001a\u00020WH\u0016J\u0016\u0010X\u001a\u00020\u001e2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0ZH\u0016J\n\u0010\\\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010]\u001a\u00020\rH\u0016J\b\u0010^\u001a\u00020\u0017H\u0016J\b\u0010_\u001a\u00020\u0017H\u0016J\u0010\u0010`\u001a\u00020\u001e2\u0006\u0010a\u001a\u00020\u0017H\u0016J\u0012\u0010b\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010/H\u0002J,\u0010c\u001a\u00020\r2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2\b\u0010h\u001a\u0004\u0018\u00010\r2\b\u0010i\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010j\u001a\u00020\u001eH\u0016J\u0018\u0010k\u001a\u00020\u001e2\u0006\u0010l\u001a\u00020\r2\u0006\u0010m\u001a\u00020\rH\u0016J\n\u0010n\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010o\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "context", "Landroid/content/Context;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "isAddressCompleteUseCase", "Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsAddressCompleteUseCase;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsAddressCompleteUseCase;)V", "pageKey", "", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "checkInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "analyticsData", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "lobbyCheckIn", "", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "isNotificationSavedByUser", "selectedArrivalTimeKey", "selectedArrivalTimeValue", "setRoomCheckInDetails", "", "fetchRoomCheckInDetails", "fetchCheckInData", "setResortItem", "fetchResortItem", "fetchAnalyticsData", "setNotificationEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "setNotificationMobile", OlciAnalyticsUtils.MOBILE_KEY, "fetchEmailPreselection", "setRoomLocationRequestsOnCheckInData", "setLobbyCheckIn", "fetchLobbyCheckIn", "fetchCheckInReservation", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "reservation", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "fetchCheckInCard", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;", "fetchCheckInAddress", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "profileAddress", "Lcom/disney/wdpro/service/model/Address;", "cardTitle", "fetchAddressForm", "fetchCheckInPin", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;", "fetchCheckInPets", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "staticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "fetchCheckInRoomRequest", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInRoomRequests;", "roomReadyOverLocationText", "saveCard", "removeCard", "disableCardStep", "saveRoomRequest", "roomRequestSelections", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getAddressFirstLine", "address", "guestAddress", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "mdxAccountAddress", "getAddressSecondLine", "getAddressThirdLine", "isAddressComplete", "getPostalCode", "getCity", "getCountry", "getState", "saveAddress", "setPetsInfo", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "savePinGuestInfo", "pins", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "getCard", "getMdxEmail", "isOlciEdition", "isNotificationValueSavedByUser", "setNotificationValueByUser", "isSaved", "getPartyTravel", "partyQuantityLabel", "pluralRules", "Landroid/icu/text/PluralRules;", "quantity", "", "singular", "plural", "clearDataSource", "saveArrivalTime", BuildConfig.FLAVOR, "value", "getSelectedArrivalTimeKey", "getSelectedArrivalTimeValue", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInLocalDataSourceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInLocalDataSourceImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSourceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,522:1\n774#2:523\n865#2,2:524\n1803#2,2:526\n774#2:528\n865#2,2:529\n774#2:531\n865#2,2:532\n1805#2:534\n*S KotlinDebug\n*F\n+ 1 CheckInLocalDataSourceImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSourceImpl\n*L\n229#1:523\n229#1:524,2\n459#1:526,2\n460#1:528\n460#1:529,2\n461#1:531\n461#1:532,2\n459#1:534\n*E\n"})
public final class CheckInLocalDataSourceImpl implements CheckInLocalDataSource {
    public static final int $stable = 8;

    @Nullable
    private AnalyticsData analyticsData;

    @Nullable
    private Card card;

    @NotNull
    private CheckInData checkInData;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final IsAddressCompleteUseCase isAddressCompleteUseCase;
    private boolean isNotificationSavedByUser;
    private boolean lobbyCheckIn;

    @Nullable
    private String pageKey;

    @NotNull
    private final ProfileLocalDataSource profileLocalDataSource;

    @Nullable
    private ResortItem resortItem;

    @Nullable
    private RoomCheckInDetails roomCheckInDetails;

    @Nullable
    private String selectedArrivalTimeKey;

    @Nullable
    private String selectedArrivalTimeValue;

    @Inject
    public CheckInLocalDataSourceImpl(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull IsAddressCompleteUseCase isAddressCompleteUseCase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(isAddressCompleteUseCase, "isAddressCompleteUseCase");
        this.context = context;
        this.dateTimeUtils = dateTimeUtils;
        this.profileLocalDataSource = profileLocalDataSource;
        this.isAddressCompleteUseCase = isAddressCompleteUseCase;
        this.checkInData = new CheckInData(null, null, null, null, null, null, null, null, 255, null);
    }

    private final String getCity(Address address, Address profileAddress, GuestAddress guestAddress, GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getCity();
        }
        if (guestAddress != null) {
            return guestAddress.getCity();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getCity();
        }
        if (profileAddress != null) {
            return profileAddress.getCity();
        }
        return null;
    }

    private final String getCountry(Address address, Address profileAddress, GuestAddress guestAddress, GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getCountry();
        }
        if (guestAddress != null) {
            return guestAddress.getCountry();
        }
        if (profileAddress != null) {
            return profileAddress.getCountry();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getCountry();
        }
        return null;
    }

    private final String getPartyTravel(ReservationInfo reservation) {
        Pair pair;
        List<Accommodation> accommodations;
        int size;
        int size2;
        ResortItem resortItem = this.resortItem;
        if (resortItem == null || (accommodations = resortItem.getAccommodations()) == null) {
            pair = null;
        } else {
            pair = new Pair(0, 0);
            for (Accommodation accommodation : accommodations) {
                List list = accommodation.guests;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((Guest) obj).getAge() >= 18) {
                            arrayList.add(obj);
                        }
                    }
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                List list2 = accommodation.guests;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (((Guest) obj2).getAge() < 18) {
                            arrayList2.add(obj2);
                        }
                    }
                    size2 = arrayList2.size();
                } else {
                    size2 = 0;
                }
                pair = new Pair(Integer.valueOf(((Number) pair.getFirst()).intValue() + size), Integer.valueOf(((Number) pair.getSecond()).intValue() + size2));
            }
        }
        int iIntValue = pair != null ? ((Number) pair.getFirst()).intValue() : 0;
        int iIntValue2 = pair != null ? ((Number) pair.getSecond()).intValue() : 0;
        Locale localeC = g.a(this.context.getResources().getConfiguration()).c(0);
        if (localeC == null) {
            localeC = Locale.getDefault();
        }
        PluralRules pluralRulesForLocale = PluralRules.forLocale(localeC);
        Intrinsics.checkNotNull(pluralRulesForLocale);
        String strPartyQuantityLabel = partyQuantityLabel(pluralRulesForLocale, iIntValue, reservation != null ? reservation.getAdultLabel() : null, reservation != null ? reservation.getAdultsLabel() : null);
        String strPartyQuantityLabel2 = partyQuantityLabel(pluralRulesForLocale, iIntValue2, reservation != null ? reservation.getChildLabel() : null, reservation != null ? reservation.getChildrenLabel() : null);
        StringBuilder sb = new StringBuilder();
        sb.append(iIntValue + " " + strPartyQuantityLabel + KeyAnalyticsUtilsKt.AFFILIATIONS_SEPARATOR);
        sb.append(" " + iIntValue2 + " " + strPartyQuantityLabel2);
        return sb.toString();
    }

    private final String getPostalCode(Address address, Address profileAddress, GuestAddress guestAddress, GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getPostalCode();
        }
        if (guestAddress != null) {
            return guestAddress.getPostalCode();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getPostalCode();
        }
        if (profileAddress != null) {
            return profileAddress.getPostalCode();
        }
        return null;
    }

    private final String getState(Address address, Address profileAddress, GuestAddress guestAddress, GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getStateOrProvince();
        }
        if (guestAddress != null) {
            return guestAddress.getState() != null ? guestAddress.getState() : guestAddress.getRegionName();
        }
        if (profileAddress != null) {
            return profileAddress.getStateOrProvince();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getState() != null ? mdxAccountAddress.getState() : mdxAccountAddress.getRegionName();
        }
        return null;
    }

    private final boolean isAddressComplete(Address address, Address profileAddress, GuestAddress guestAddress, GuestAddress mdxAccountAddress) {
        String addressFirstLine = getAddressFirstLine(address, profileAddress, guestAddress, mdxAccountAddress);
        String str = addressFirstLine == null ? "" : addressFirstLine;
        String country = getCountry(address, profileAddress, guestAddress, mdxAccountAddress);
        String str2 = country == null ? "" : country;
        String postalCode = getPostalCode(address, profileAddress, guestAddress, mdxAccountAddress);
        String str3 = postalCode == null ? "" : postalCode;
        String city = getCity(address, profileAddress, guestAddress, mdxAccountAddress);
        String str4 = city == null ? "" : city;
        String state = getState(address, profileAddress, guestAddress, mdxAccountAddress);
        return this.isAddressCompleteUseCase.invoke(str2, str, str3, str4, state == null ? "" : state);
    }

    private final String partyQuantityLabel(PluralRules pluralRules, int quantity, String singular, String plural) {
        if (!Intrinsics.areEqual(pluralRules.select(quantity), "one")) {
            singular = plural;
        }
        return singular == null ? "" : singular;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void clearDataSource() {
        this.pageKey = null;
        this.roomCheckInDetails = null;
        this.checkInData = new CheckInData(null, null, null, null, null, null, null, null, 255, null);
        this.resortItem = null;
        this.analyticsData = null;
        this.lobbyCheckIn = false;
        this.isNotificationSavedByUser = false;
        this.card = null;
        this.selectedArrivalTimeKey = null;
        this.selectedArrivalTimeValue = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void disableCardStep() {
        Card card = this.card;
        this.card = card != null ? Card.copy$default(card, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, false, 131071, null) : null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public Address fetchAddressForm(@Nullable Address profileAddress) {
        Address address = this.checkInData.getAddress();
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        GuestAddress guestAddress = roomCheckInDetails != null ? roomCheckInDetails.getGuestAddress() : null;
        RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
        GuestAddress mdxAccountAddress = roomCheckInDetails2 != null ? roomCheckInDetails2.getMdxAccountAddress() : null;
        return new Address.AddressBuilder().setCountry(getCountry(address, profileAddress, guestAddress, mdxAccountAddress)).setLine1(getAddressFirstLine(address, profileAddress, guestAddress, mdxAccountAddress)).setLine2(getAddressSecondLine(address, profileAddress, guestAddress, mdxAccountAddress)).setPostalCode(getPostalCode(address, profileAddress, guestAddress, mdxAccountAddress)).setCity(getCity(address, profileAddress, guestAddress, mdxAccountAddress)).setStateOrProvince(getState(address, profileAddress, guestAddress, mdxAccountAddress)).build();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchAnalyticsData, reason: from getter */
    public AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInAddress fetchCheckInAddress(@Nullable Address profileAddress, @Nullable String cardTitle) {
        Address address = this.checkInData.getAddress();
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        GuestAddress guestAddress = roomCheckInDetails != null ? roomCheckInDetails.getGuestAddress() : null;
        RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
        GuestAddress mdxAccountAddress = roomCheckInDetails2 != null ? roomCheckInDetails2.getMdxAccountAddress() : null;
        return new CheckInAddress(cardTitle, getAddressFirstLine(address, profileAddress, guestAddress, mdxAccountAddress), getAddressSecondLine(address, profileAddress, guestAddress, mdxAccountAddress), getAddressThirdLine(address, profileAddress, guestAddress, mdxAccountAddress), isAddressComplete(address, profileAddress, guestAddress, mdxAccountAddress));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInCreditCard fetchCheckInCard() {
        Card card = getCard();
        String str = "****" + (card != null ? card.getCardNumberLastFourDigits() : null);
        String nameType = card != null ? card.getNameType() : null;
        boolean z = false;
        if (card != null && card.getProcessed()) {
            z = true;
        }
        return new CheckInCreditCard(str, nameType, z);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchCheckInData, reason: from getter */
    public CheckInData getCheckInData() {
        return this.checkInData;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInPets fetchCheckInPets(@Nullable CheckInStaticContent staticContent) {
        PetInfo petInfo;
        PetPolicySection petPolicySection;
        Section sections;
        String title = (staticContent == null || (petPolicySection = staticContent.getPetPolicySection()) == null || (sections = petPolicySection.getSections()) == null) ? null : sections.getTitle();
        PetPolicySection petPolicySection2 = staticContent != null ? staticContent.getPetPolicySection() : null;
        int petCount = 0;
        boolean z = petPolicySection2 != null;
        PetInfo petInfo2 = this.checkInData.getPetInfo();
        if (petInfo2 != null) {
            petCount = petInfo2.getPetCount();
        } else {
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails != null && (petInfo = roomCheckInDetails.getPetInfo()) != null) {
                petCount = petInfo.getPetCount();
            }
        }
        return new CheckInPets(title, z, Integer.valueOf(petCount));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInPinData fetchCheckInPin() {
        Integer pinsToSetCount;
        Integer pinsCount;
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        int iIntValue = (roomCheckInDetails == null || (pinsCount = roomCheckInDetails.getPinsCount()) == null) ? 0 : pinsCount.intValue();
        RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
        int iIntValue2 = (roomCheckInDetails2 == null || (pinsToSetCount = roomCheckInDetails2.getPinsToSetCount()) == null) ? 0 : pinsToSetCount.intValue();
        List<Pin> pins = this.checkInData.getPins();
        return new CheckInPinData(iIntValue, iIntValue2, pins != null ? pins.size() : 0);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInReservation fetchCheckInReservation(@Nullable ReservationInfo reservation) {
        ResortItem resortItem = this.resortItem;
        String name = resortItem != null ? resortItem.getName() : null;
        if (name == null) {
            name = "";
        }
        String formattedDates = this.dateTimeUtils.getFormattedDates(this.resortItem);
        return new CheckInReservation(name, formattedDates != null ? formattedDates : "", getPartyTravel(reservation));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public CheckInRoomRequests fetchCheckInRoomRequest(@Nullable String cardTitle, @Nullable String roomReadyOverLocationText) {
        TravelPlanSegmentDetails travelPlanSegmentDetails;
        List<com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation> accommodation;
        com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation accommodation2;
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        List<AccommodationProfile> profilesInfos = (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null || (accommodation2 = (com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation) CollectionsKt.firstOrNull(accommodation)) == null) ? null : accommodation2.getProfilesInfos();
        boolean z = !(profilesInfos == null || profilesInfos.isEmpty());
        AccommodationProfile roomReadyOverLocation = this.checkInData.getRoomReadyOverLocation();
        if (roomReadyOverLocation == null || !roomReadyOverLocation.getIsSelected()) {
            roomReadyOverLocationText = null;
        }
        if (roomReadyOverLocationText == null) {
            roomReadyOverLocationText = "";
        }
        AccommodationProfile firstRequest = this.checkInData.getFirstRequest();
        String description = firstRequest != null ? firstRequest.getDescription() : null;
        if (description == null) {
            description = "";
        }
        AccommodationProfile secondRequest = this.checkInData.getSecondRequest();
        String description2 = secondRequest != null ? secondRequest.getDescription() : null;
        List listListOf = CollectionsKt.listOf(new String[]{roomReadyOverLocationText, description, description2 != null ? description2 : ""});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new CheckInRoomRequests(cardTitle, arrayList, z);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public String fetchEmailPreselection() {
        PreArrivalInfo preArrivalInfo;
        Profile profile = this.profileLocalDataSource.getProfile();
        String emailAddress = null;
        String email = profile != null ? profile.getEmail() : null;
        if (isOlciEdition()) {
            email = null;
        }
        if (email != null) {
            return email;
        }
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        if (roomCheckInDetails != null && (preArrivalInfo = roomCheckInDetails.getPreArrivalInfo()) != null) {
            emailAddress = preArrivalInfo.getEmailAddress();
        }
        return emailAddress == null ? "" : emailAddress;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    /* JADX INFO: renamed from: fetchLobbyCheckIn, reason: from getter */
    public boolean getLobbyCheckIn() {
        return this.lobbyCheckIn;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchResortItem, reason: from getter */
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchRoomCheckInDetails, reason: from getter */
    public RoomCheckInDetails getRoomCheckInDetails() {
        return this.roomCheckInDetails;
    }

    @Nullable
    public final String getAddressFirstLine(@Nullable Address address, @Nullable Address profileAddress, @Nullable GuestAddress guestAddress, @Nullable GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getLine1();
        }
        if (guestAddress != null) {
            return guestAddress.getAddressLineOne();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getAddressLineOne();
        }
        if (profileAddress != null) {
            return profileAddress.getStateOrProvince();
        }
        return null;
    }

    @Nullable
    public final String getAddressSecondLine(@Nullable Address address, @Nullable Address profileAddress, @Nullable GuestAddress guestAddress, @Nullable GuestAddress mdxAccountAddress) {
        if (address != null) {
            return address.getLine2();
        }
        if (guestAddress != null) {
            return guestAddress.getAddressLineTwo();
        }
        if (mdxAccountAddress != null) {
            return mdxAccountAddress.getAddressLineTwo();
        }
        if (profileAddress != null) {
            return profileAddress.getLine2();
        }
        return null;
    }

    @Nullable
    public final String getAddressThirdLine(@Nullable Address address, @Nullable Address profileAddress, @Nullable GuestAddress guestAddress, @Nullable GuestAddress mdxAccountAddress) {
        String postalCode = getPostalCode(address, profileAddress, guestAddress, mdxAccountAddress);
        if (postalCode == null) {
            postalCode = "";
        }
        String city = getCity(address, profileAddress, guestAddress, mdxAccountAddress);
        if (city == null) {
            city = "";
        }
        String state = getState(address, profileAddress, guestAddress, mdxAccountAddress);
        return city + ",  " + (state != null ? state : "") + " " + postalCode;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    public Card getCard() {
        RoomCheckInDetails roomCheckInDetails;
        Card card = this.card;
        if (card != null) {
            return card;
        }
        RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
        if (roomCheckInDetails2 != null && roomCheckInDetails2.hasSettlementCard()) {
            RoomCheckInDetails roomCheckInDetails3 = this.roomCheckInDetails;
            if (roomCheckInDetails3 != null) {
                return roomCheckInDetails3.getSettlementCard();
            }
            return null;
        }
        RoomCheckInDetails roomCheckInDetails4 = this.roomCheckInDetails;
        if (roomCheckInDetails4 == null || !roomCheckInDetails4.hasChargeAccountCard() || (roomCheckInDetails = this.roomCheckInDetails) == null) {
            return null;
        }
        return roomCheckInDetails.getChargeAccountCard();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @NotNull
    public String getMdxEmail() {
        MdxAccountInfo mdxAccountInfo;
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        String email = (roomCheckInDetails == null || (mdxAccountInfo = roomCheckInDetails.getMdxAccountInfo()) == null) ? null : mdxAccountInfo.getEmail();
        return email == null ? "" : email;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    public String getSelectedArrivalTimeKey() {
        return this.selectedArrivalTimeKey;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    @Nullable
    public String getSelectedArrivalTimeValue() {
        return this.selectedArrivalTimeValue;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    /* JADX INFO: renamed from: isNotificationValueSavedByUser, reason: from getter */
    public boolean getIsNotificationSavedByUser() {
        return this.isNotificationSavedByUser;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public boolean isOlciEdition() {
        ResortItem resortItem = this.resortItem;
        if (resortItem != null) {
            return Intrinsics.areEqual(resortItem.getOlciEligibility().getStatus(), "COMPLETED");
        }
        return false;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void removeCard() {
        this.card = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void saveAddress(@Nullable Address address) {
        this.checkInData = CheckInData.copy$default(this.checkInData, null, null, null, null, null, null, address, null, 191, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void saveArrivalTime(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, BuildConfig.FLAVOR);
        Intrinsics.checkNotNullParameter(value, "value");
        this.selectedArrivalTimeKey = key;
        this.selectedArrivalTimeValue = value;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void saveCard(@Nullable Card card) {
        this.card = card;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void savePinGuestInfo(@NotNull List<? extends Pin> pins) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.checkInData = CheckInData.copy$default(this.checkInData, null, null, null, null, null, pins, null, null, 223, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void saveRoomRequest(@NotNull Map<String, ? extends AccommodationProfile> roomRequestSelections) {
        Intrinsics.checkNotNullParameter(roomRequestSelections, "roomRequestSelections");
        this.checkInData = CheckInData.copy$default(this.checkInData, roomRequestSelections.get(CheckInLocalDataSourceImplKt.FIRST_SELECTION), roomRequestSelections.get(CheckInLocalDataSourceImplKt.SECOND_SELECTION), roomRequestSelections.get("TOPRR"), null, null, null, null, null, 248, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setLobbyCheckIn(boolean lobbyCheckIn) {
        this.lobbyCheckIn = lobbyCheckIn;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setNotificationEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE);
        this.checkInData = CheckInData.copy$default(this.checkInData, null, null, null, email, null, null, null, null, 247, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setNotificationMobile(@Nullable String mobile) {
        this.checkInData = CheckInData.copy$default(this.checkInData, null, null, null, null, mobile, null, null, null, 239, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setNotificationValueByUser(boolean isSaved) {
        this.isNotificationSavedByUser = isSaved;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setPetsInfo(@NotNull PetInfo petInfo) {
        Intrinsics.checkNotNullParameter(petInfo, "petInfo");
        this.checkInData = CheckInData.copy$default(this.checkInData, null, null, null, null, null, null, null, petInfo, 127, null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setResortItem(@Nullable ResortItem resortItem, @NotNull String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.resortItem = resortItem;
        this.pageKey = pageKey;
        if (resortItem == null || resortItem.getStartDateTime() == null || resortItem.getEndDateTime() == null) {
            return;
        }
        Room room = ((Accommodation) resortItem.getAccommodations().get(0)).getRoom();
        String roomTypeCode = room != null ? room.getRoomTypeCode() : "";
        OlciEligibility olciEligibility = resortItem.getOlciEligibility();
        String status = olciEligibility != null ? olciEligibility.getStatus() : null;
        String str = status == null ? "" : status;
        String name = resortItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String facilityId = resortItem.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        String confirmationNumber = resortItem.getConfirmationNumber();
        Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
        String facilityId2 = resortItem.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
        this.analyticsData = new AnalyticsData.Builder(name, str, facilityId, confirmationNumber, facilityId2, roomTypeCode, pageKey).withBookingWindow((int) this.dateTimeUtils.getDifferenceInDays(new Date(), resortItem.getStartDateTime())).withLengthOfStay((int) this.dateTimeUtils.getDifferenceInDays(resortItem.getStartDateTime(), resortItem.getEndDateTime())).withBookingDate(this.dateTimeUtils.getAnalyticsFormattedDate(resortItem.getStartDateTime())).build();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setRoomCheckInDetails(@Nullable RoomCheckInDetails roomCheckInDetails) {
        this.roomCheckInDetails = roomCheckInDetails;
        setRoomLocationRequestsOnCheckInData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource
    public void setRoomLocationRequestsOnCheckInData() {
        CheckInData checkInData = this.checkInData;
        RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
        AccommodationProfile firstRequest = roomCheckInDetails != null ? roomCheckInDetails.getFirstRequest() : null;
        RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
        AccommodationProfile secondRequest = roomCheckInDetails2 != null ? roomCheckInDetails2.getSecondRequest(this.checkInData) : null;
        RoomCheckInDetails roomCheckInDetails3 = this.roomCheckInDetails;
        this.checkInData = CheckInData.copy$default(checkInData, firstRequest, secondRequest, roomCheckInDetails3 != null ? roomCheckInDetails3.getRoomReadyOverLocation() : null, null, null, null, null, null, 248, null);
    }
}
