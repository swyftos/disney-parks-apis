package com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin;

import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationInfo;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInAddress;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInCreditCard;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPets;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInPinData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInReservation;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInRoomRequests;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0017H&J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\b\u0010!\u001a\u00020\"H&J\u001c\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001b2\b\u0010&\u001a\u0004\u0018\u00010\rH&J\b\u0010'\u001a\u00020(H&J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H&J\u001c\u0010-\u001a\u00020.2\b\u0010&\u001a\u0004\u0018\u00010\r2\b\u0010/\u001a\u0004\u0018\u00010\rH&J\u0012\u00100\u001a\u00020\u00032\b\u00101\u001a\u0004\u0018\u000102H&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u000205H&J\u0016\u00106\u001a\u00020\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\u001e\u0010<\u001a\u00020\u00032\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010?0>H&J\b\u0010@\u001a\u00020\rH&J\n\u0010A\u001a\u0004\u0018\u000102H&J\b\u0010B\u001a\u00020\u0017H&J\b\u0010C\u001a\u00020\u0017H&J\u0010\u0010D\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u0017H&J\b\u0010F\u001a\u00020\rH&J\b\u0010G\u001a\u00020\u0003H&J\u0012\u0010H\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH&J\u0018\u0010I\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH&J\n\u0010L\u001a\u0004\u0018\u00010\rH&J\n\u0010M\u001a\u0004\u0018\u00010\rH&¨\u0006NÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "", "setRoomCheckInDetails", "", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "fetchRoomCheckInDetails", "fetchCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "setResortItem", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "pageKey", "", "fetchResortItem", "fetchAnalyticsData", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "setNotificationEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "setNotificationMobile", OlciAnalyticsUtils.MOBILE_KEY, "setLobbyCheckIn", "lobbyCheckIn", "", "fetchLobbyCheckIn", "saveAddress", "address", "Lcom/disney/wdpro/service/model/Address;", "setRoomLocationRequestsOnCheckInData", "fetchCheckInReservation", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "reservation", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationInfo;", "fetchCheckInCard", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInCreditCard;", "fetchCheckInAddress", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInAddress;", "profileAddress", "cardTitle", "fetchCheckInPin", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPinData;", "fetchCheckInPets", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "staticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticContent;", "fetchCheckInRoomRequest", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInRoomRequests;", "roomReadyOverLocationText", "saveCard", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "setPetsInfo", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "savePinGuestInfo", "pins", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "removeCard", "disableCardStep", "saveRoomRequest", "roomRequestSelections", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getMdxEmail", "getCard", "isOlciEdition", "isNotificationValueSavedByUser", "setNotificationValueByUser", "isSaved", "fetchEmailPreselection", "clearDataSource", "fetchAddressForm", "saveArrivalTime", BuildConfig.FLAVOR, "value", "getSelectedArrivalTimeKey", "getSelectedArrivalTimeValue", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInLocalDataSource {
    void clearDataSource();

    void disableCardStep();

    @NotNull
    Address fetchAddressForm(@Nullable Address profileAddress);

    @Nullable
    AnalyticsData fetchAnalyticsData();

    @NotNull
    CheckInAddress fetchCheckInAddress(@Nullable Address profileAddress, @Nullable String cardTitle);

    @NotNull
    CheckInCreditCard fetchCheckInCard();

    @Nullable
    CheckInData fetchCheckInData();

    @NotNull
    CheckInPets fetchCheckInPets(@Nullable CheckInStaticContent staticContent);

    @NotNull
    CheckInPinData fetchCheckInPin();

    @NotNull
    CheckInReservation fetchCheckInReservation(@Nullable ReservationInfo reservation);

    @NotNull
    CheckInRoomRequests fetchCheckInRoomRequest(@Nullable String cardTitle, @Nullable String roomReadyOverLocationText);

    @NotNull
    String fetchEmailPreselection();

    boolean fetchLobbyCheckIn();

    @Nullable
    ResortItem fetchResortItem();

    @Nullable
    RoomCheckInDetails fetchRoomCheckInDetails();

    @Nullable
    Card getCard();

    @NotNull
    String getMdxEmail();

    @Nullable
    String getSelectedArrivalTimeKey();

    @Nullable
    String getSelectedArrivalTimeValue();

    boolean isNotificationValueSavedByUser();

    boolean isOlciEdition();

    void removeCard();

    void saveAddress(@Nullable Address address);

    void saveArrivalTime(@NotNull String key, @NotNull String value);

    void saveCard(@Nullable Card card);

    void savePinGuestInfo(@NotNull List<? extends Pin> pins);

    void saveRoomRequest(@NotNull Map<String, ? extends AccommodationProfile> roomRequestSelections);

    void setLobbyCheckIn(boolean lobbyCheckIn);

    void setNotificationEmail(@NotNull String email);

    void setNotificationMobile(@Nullable String mobile);

    void setNotificationValueByUser(boolean isSaved);

    void setPetsInfo(@NotNull PetInfo petInfo);

    void setResortItem(@Nullable ResortItem resortItem, @NotNull String pageKey);

    void setRoomCheckInDetails(@Nullable RoomCheckInDetails roomCheckInDetails);

    void setRoomLocationRequestsOnCheckInData();
}
