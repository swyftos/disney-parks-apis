package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Card;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Guest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestIdReferences;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalDepartureInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentBands;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.Pin;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0097\b\u0018\u0000 92\u00020\u0001:\u000289Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jo\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006:"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "", "generalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "preArrivalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "profileInfos", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ProfileInfo;", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;", "chargeAccountDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetails;", "settlementMethods", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;", "travelPlanSegmentBands", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentBands;", "preferences", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetails;Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentBands;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;)V", "builder", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;)V", "getGeneralInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "getPreArrivalInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "getProfileInfos", "()Ljava/util/List;", "getAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;", "getChargeAccountDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetails;", "getSettlementMethods", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;", "getTravelPlanSegmentBands", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentBands;", "getPreferences", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GuestCheckInDetails {

    @NotNull
    private static final String DREAMS_TC = "DREAMS_TC";

    @NotNull
    private static final String DREAMS_TP = "DREAMS_TP";

    @NotNull
    private static final String PROFILE = "profile";

    @NotNull
    private static final String SWID = "SWID";

    @Nullable
    private final UserAddress address;

    @Nullable
    private final ChargeAccountDetails chargeAccountDetails;

    @Nullable
    private final GeneralInfo generalInfo;

    @SerializedName("prearrivalInfo")
    @Nullable
    private final PreArrivalInformation preArrivalInfo;

    @Nullable
    private final PetPolicyInfo preferences;

    @Nullable
    private final List<ProfileInfo> profileInfos;

    @Nullable
    private final SettlementMethods settlementMethods;

    @Nullable
    private final TravelPlanSegmentBands travelPlanSegmentBands;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u00103\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u00104\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u00105\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u00106\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u00107\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u00108\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u00109\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0017\u0010:\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020=H\u0016J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u001eH\u0012J\u0010\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020BH\u0012J\n\u0010C\u001a\u0004\u0018\u00010DH\u0012J\n\u0010E\u001a\u0004\u0018\u00010DH\u0012J\u0018\u0010F\u001a\u0004\u0018\u00010D2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u001eH\u0012J\u0018\u0010I\u001a\u0004\u0018\u00010D2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\u001eH\u0012J\u0016\u0010J\u001a\u00020'2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LH\u0012J\u001c\u0010N\u001a\u00020M2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0012J\u0019\u0010S\u001a\u0004\u0018\u00010T2\b\u0010U\u001a\u0004\u0018\u00010RH\u0012¢\u0006\u0002\u0010VJ\u0012\u0010W\u001a\u00020\u00122\b\u0010U\u001a\u0004\u0018\u00010RH\u0012J\u0014\u0010X\u001a\u0004\u0018\u00010R2\b\u0010Y\u001a\u0004\u0018\u00010\u000fH\u0012R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0092\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0016\u0010&\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u0004\u0018\u00010+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u0004\u0018\u00010/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "", "<init>", "()V", "userAddress", "Lcom/disney/wdpro/service/model/Address;", "card", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "checkInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "environment", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "swid", "", "arrivalTime", "magicBandsOptedOut", "", "serviceYourWayOptIn", "Ljava/lang/Boolean;", "generalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "getGeneralInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "preArrivalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "getPreArrivalInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "profileInfos", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ProfileInfo;", "getProfileInfos", "()Ljava/util/List;", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;", "getAddress", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/UserAddress;", "chargeAccountDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetails;", "getChargeAccountDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetails;", "settlementMethods", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;", "getSettlementMethods", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SettlementMethods;", "preferences", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "getPreferences", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "withAddress", "withCard", "withCheckInData", "withEnvironment", "withRoomCheckInDetails", "withArrivalTime", "withSWID", "withMagicBandsOptedOut", "withServiceYourWayOptIn", "(Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder;", "build", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "getListOfSelectedListValues", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SelectedListValue;", "getSelectedListValue", "roomLocationRequest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getLoggedGuest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;", "getPrimaryGuest", "checkForLoggedGuest", "guestReferences", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "checkForPrimaryGuest", "getChargeAccountDetailsWithGuests", ParkReservationModuleDTO.GUESTS_KEY, "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ChargeAccountDetailGuest;", "getAccountDetailGuest", "pin", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "accountDetailGuest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "getChargeAccountId", "", ParkReservationModuleDTO.GUEST_KEY, "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;)Ljava/lang/Long;", "isChargeAccountValid", "getGuest", c.GUEST_ID, "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGuestCheckInDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestCheckInDetails.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,325:1\n1563#2:326\n1634#2,3:327\n1869#2,2:330\n1869#2,2:332\n295#2,2:334\n295#2,2:336\n1869#2,2:338\n295#2,2:341\n1#3:340\n*S KotlinDebug\n*F\n+ 1 GuestCheckInDetails.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails$Builder\n*L\n89#1:326\n89#1:327,3\n234#1:330,2\n248#1:332,2\n261#1:334,2\n268#1:336,2\n277#1:338,2\n312#1:341,2\n*E\n"})
    public static class Builder {
        public static final int $stable = 8;

        @Nullable
        private String arrivalTime;

        @Nullable
        private Card card;

        @Nullable
        private CheckInData checkInData;

        @Nullable
        private ProfileEnvironment environment;
        private boolean magicBandsOptedOut;

        @Nullable
        private RoomCheckInDetails roomCheckInDetails;

        @Nullable
        private Boolean serviceYourWayOptIn = Boolean.FALSE;

        @Nullable
        private String swid;

        @Nullable
        private Address userAddress;

        private Guest checkForLoggedGuest(List<? extends GuestReference> guestReferences) {
            Object next;
            Iterator<T> it = guestReferences.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Guest guest = ((GuestReference) next).getGuest();
                GuestIdReferences guestIdReferences = guest != null ? guest.getGuestIdReferences() : null;
                if (Intrinsics.areEqual("SWID", guestIdReferences != null ? guestIdReferences.getType() : null) && Intrinsics.areEqual(guestIdReferences.getValue(), this.swid)) {
                    break;
                }
            }
            GuestReference guestReference = (GuestReference) next;
            if (guestReference != null) {
                return guestReference.getGuest();
            }
            return null;
        }

        private Guest checkForPrimaryGuest(List<? extends GuestReference> guestReferences) {
            Object next;
            boolean z;
            Boolean isPrimaryGuest;
            Iterator<T> it = guestReferences.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                GuestReference guestReference = (GuestReference) next;
                Guest guest = guestReference.getGuest();
                z = false;
                if ((guest == null || (isPrimaryGuest = guest.getIsPrimaryGuest()) == null) ? false : isPrimaryGuest.booleanValue()) {
                    Guest guest2 = guestReference.getGuest();
                    if ((guest2 != null ? guest2.getGuestIdReferences() : null) != null) {
                        z = true;
                    }
                }
            } while (!z);
            GuestReference guestReference2 = (GuestReference) next;
            if (guestReference2 != null) {
                return guestReference2.getGuest();
            }
            return null;
        }

        private ChargeAccountDetailGuest getAccountDetailGuest(Pin pin, AccountDetailGuest accountDetailGuest) {
            ChargeAccountDetailGuest chargeAccountDetailGuest = new ChargeAccountDetailGuest(null, null, null, null, pin != null ? pin.getPin() : null, 15, null);
            Long chargeAccountId = getChargeAccountId(accountDetailGuest);
            if (chargeAccountId != null) {
                chargeAccountDetailGuest.setChargeAccountId(chargeAccountId);
                return chargeAccountDetailGuest;
            }
            chargeAccountDetailGuest.setExternalReference(accountDetailGuest != null ? accountDetailGuest.getExternalReference() : null);
            chargeAccountDetailGuest.setFirstName(accountDetailGuest != null ? accountDetailGuest.getFirstName() : null);
            chargeAccountDetailGuest.setLastName(accountDetailGuest != null ? accountDetailGuest.getLastName() : null);
            return chargeAccountDetailGuest;
        }

        private ChargeAccountDetails getChargeAccountDetailsWithGuests(List<ChargeAccountDetailGuest> guests) {
            List<Pin> pins;
            CheckInData checkInData = this.checkInData;
            if (checkInData != null && (pins = checkInData.getPins()) != null) {
                for (Pin pin : pins) {
                    guests.add(getAccountDetailGuest(pin, getGuest(pin != null ? pin.getGuestId() : null)));
                }
            }
            return new ChargeAccountDetails(guests);
        }

        private Long getChargeAccountId(AccountDetailGuest guest) {
            if (!isChargeAccountValid(guest) || guest == null) {
                return null;
            }
            return guest.getChargeAccountId();
        }

        private AccountDetailGuest getGuest(String guestId) {
            com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ChargeAccountDetails chargeAccountDetails;
            List<AccountDetailGuest> guests;
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            Object obj = null;
            if (roomCheckInDetails == null || (chargeAccountDetails = roomCheckInDetails.getChargeAccountDetails()) == null || (guests = chargeAccountDetails.getGuests()) == null) {
                return null;
            }
            for (Object obj2 : guests) {
                ExternalReference externalReference = ((AccountDetailGuest) obj2).getExternalReference();
                if (Intrinsics.areEqual(externalReference != null ? externalReference.getReferenceValue() : null, guestId)) {
                    obj = obj2;
                    break;
                }
            }
            return (AccountDetailGuest) obj;
        }

        private List<SelectedListValue> getListOfSelectedListValues() {
            AccommodationProfile roomReadyOverLocation;
            AccommodationProfile secondRequest;
            AccommodationProfile firstRequest;
            ArrayList arrayList = new ArrayList();
            CheckInData checkInData = this.checkInData;
            if (checkInData != null && (firstRequest = checkInData.getFirstRequest()) != null) {
                arrayList.add(getSelectedListValue(firstRequest));
            }
            CheckInData checkInData2 = this.checkInData;
            if (checkInData2 != null && (secondRequest = checkInData2.getSecondRequest()) != null) {
                arrayList.add(getSelectedListValue(secondRequest));
            }
            CheckInData checkInData3 = this.checkInData;
            if (checkInData3 != null && (roomReadyOverLocation = checkInData3.getRoomReadyOverLocation()) != null && roomReadyOverLocation.getIsSelected()) {
                arrayList.add(getSelectedListValue(roomReadyOverLocation));
            }
            return arrayList;
        }

        private Guest getLoggedGuest() {
            TravelPlanSegmentDetails travelPlanSegmentDetails;
            List<Accommodation> accommodation;
            Guest guestCheckForLoggedGuest;
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null) {
                return null;
            }
            Iterator<T> it = accommodation.iterator();
            while (it.hasNext()) {
                List<GuestReference> guestReferences = ((Accommodation) it.next()).getGuestReferences();
                if (guestReferences != null && (guestCheckForLoggedGuest = checkForLoggedGuest(guestReferences)) != null) {
                    return guestCheckForLoggedGuest;
                }
            }
            return null;
        }

        private Guest getPrimaryGuest() {
            TravelPlanSegmentDetails travelPlanSegmentDetails;
            List<Accommodation> accommodation;
            Guest guestCheckForPrimaryGuest;
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null) {
                return null;
            }
            Iterator<T> it = accommodation.iterator();
            while (it.hasNext()) {
                List<GuestReference> guestReferences = ((Accommodation) it.next()).getGuestReferences();
                if (guestReferences != null && (guestCheckForPrimaryGuest = checkForPrimaryGuest(guestReferences)) != null) {
                    return guestCheckForPrimaryGuest;
                }
            }
            return null;
        }

        private SelectedListValue getSelectedListValue(AccommodationProfile roomLocationRequest) {
            long id = roomLocationRequest.getId();
            String code = roomLocationRequest.getCode();
            Intrinsics.checkNotNull(code);
            String description = roomLocationRequest.getDescription();
            Intrinsics.checkNotNull(description);
            return new SelectedListValue(GuestCheckInDetails.PROFILE, id, code, description, roomLocationRequest.getExternalReferenceValue());
        }

        private boolean isChargeAccountValid(AccountDetailGuest guest) {
            Long chargeAccountId;
            return (guest == null || (chargeAccountId = guest.getChargeAccountId()) == null || chargeAccountId.longValue() <= 0) ? false : true;
        }

        @NotNull
        public GuestCheckInDetails build() {
            return new GuestCheckInDetails(this, null);
        }

        @Nullable
        public UserAddress getAddress() {
            Long partyId;
            Long guestId;
            if (this.environment == null || this.userAddress == null) {
                return new UserAddress(null, null, 0L, 0L, null, null, null, null, null, null, 1023, null);
            }
            Guest primaryGuest = getPrimaryGuest();
            String str = this.swid;
            ProfileEnvironment profileEnvironment = this.environment;
            String authzClientId = profileEnvironment != null ? profileEnvironment.getAuthzClientId() : null;
            long jLongValue = 0;
            long jLongValue2 = (primaryGuest == null || (guestId = primaryGuest.getGuestId()) == null) ? 0L : guestId.longValue();
            if (primaryGuest != null && (partyId = primaryGuest.getPartyId()) != null) {
                jLongValue = partyId.longValue();
            }
            Address address = this.userAddress;
            String line1 = address != null ? address.getLine1() : null;
            Address address2 = this.userAddress;
            String line2 = address2 != null ? address2.getLine2() : null;
            Address address3 = this.userAddress;
            String city = address3 != null ? address3.getCity() : null;
            Address address4 = this.userAddress;
            String stateOrProvince = address4 != null ? address4.getStateOrProvince() : null;
            Address address5 = this.userAddress;
            String country = address5 != null ? address5.getCountry() : null;
            Address address6 = this.userAddress;
            return new UserAddress(str, authzClientId, jLongValue2, jLongValue, line1, line2, city, stateOrProvince, country, address6 != null ? address6.getPostalCode() : null);
        }

        @Nullable
        public ChargeAccountDetails getChargeAccountDetails() {
            ChargeAccountDetails chargeAccountDetails = new ChargeAccountDetails(null, 1, null);
            ArrayList arrayList = new ArrayList();
            chargeAccountDetails.setGuests(arrayList);
            CheckInData checkInData = this.checkInData;
            List<Pin> pins = checkInData != null ? checkInData.getPins() : null;
            return (pins == null || pins.isEmpty()) ? chargeAccountDetails : getChargeAccountDetailsWithGuests(arrayList);
        }

        @Nullable
        public GeneralInfo getGeneralInfo() {
            GeneralInfo generalInfo;
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails == null || (generalInfo = roomCheckInDetails.getGeneralInfo()) == null) {
                return null;
            }
            return new GeneralInfo(generalInfo.getResortReservationId(), generalInfo.getTermsConditionsType(), generalInfo.getTermsConditionsVersion(), null, generalInfo.getNotificationsTermsConditions(), generalInfo.getNotificationsTermsConditionsTitle(), generalInfo.getNotificationsTermsConditionsDescription(), null, null, generalInfo.getPetTermsConditions());
        }

        @Nullable
        public PreArrivalInformation getPreArrivalInfo() {
            PreArrivalInfo preArrivalInfo;
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails == null || (preArrivalInfo = roomCheckInDetails.getPreArrivalInfo()) == null) {
                return null;
            }
            PreArrivalDepartureInfo preArrivalDepartureInfo = preArrivalInfo.getPreArrivalDepartureInfo();
            if (preArrivalDepartureInfo != null) {
                preArrivalDepartureInfo.setArrivalTime(this.arrivalTime);
            }
            PreArrivalDepartureInfo preArrivalDepartureInfo2 = preArrivalInfo.getPreArrivalDepartureInfo();
            CheckInData checkInData = this.checkInData;
            String mobileNotification = checkInData != null ? checkInData.getMobileNotification() : null;
            CheckInData checkInData2 = this.checkInData;
            return new PreArrivalInformation(preArrivalDepartureInfo2, mobileNotification, checkInData2 != null ? checkInData2.getEmailNotification() : null, this.swid, null, 16, null);
        }

        @Nullable
        public PetPolicyInfo getPreferences() {
            CheckInData checkInData = this.checkInData;
            PetPolicyInfo petPolicyInfo = new PetPolicyInfo(checkInData != null ? checkInData.getPetInfo() : null);
            CheckInData checkInData2 = this.checkInData;
            if ((checkInData2 != null ? checkInData2.getPetInfo() : null) == null) {
                petPolicyInfo = null;
            }
            if (petPolicyInfo != null) {
                return petPolicyInfo;
            }
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails != null) {
                return roomCheckInDetails.getPreferences();
            }
            return null;
        }

        @Nullable
        public List<ProfileInfo> getProfileInfos() {
            TravelPlanSegmentDetails travelPlanSegmentDetails;
            List<Accommodation> accommodation;
            List<SelectedListValue> listOfSelectedListValues = getListOfSelectedListValues();
            RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
            if (roomCheckInDetails == null || (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null) {
                return null;
            }
            List<Accommodation> list = accommodation;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ProfileInfo(GuestCheckInDetails.DREAMS_TC, String.valueOf(((Accommodation) it.next()).getAccommodationId()), listOfSelectedListValues));
            }
            return arrayList;
        }

        @Nullable
        public SettlementMethods getSettlementMethods() {
            com.disney.wdpro.eservices_ui.olci.data.dto.checkin.SettlementMethods settlementMethods;
            TravelPlanSegmentDetails travelPlanSegmentDetails;
            SettlementMethods settlementMethods2 = new SettlementMethods(null, false, null, null, null, null, null, 127, null);
            Card card = this.card;
            if (card != null) {
                settlementMethods2.setCard(card);
                settlementMethods2.setExternalReferenceSource(GuestCheckInDetails.DREAMS_TP);
                settlementMethods2.setUsedForIncidentals(true);
                RoomCheckInDetails roomCheckInDetails = this.roomCheckInDetails;
                if (roomCheckInDetails != null && (travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails()) != null) {
                    settlementMethods2.setExternalReferenceValue(String.valueOf(travelPlanSegmentDetails.getTravelPlanId()));
                }
                RoomCheckInDetails roomCheckInDetails2 = this.roomCheckInDetails;
                if (roomCheckInDetails2 != null && (settlementMethods = roomCheckInDetails2.getSettlementMethods()) != null) {
                    settlementMethods2.setFolioId(String.valueOf(settlementMethods.getFolioId()));
                }
                Guest loggedGuest = getLoggedGuest();
                if (loggedGuest != null) {
                    settlementMethods2.setLastName(loggedGuest.getLastName());
                }
            }
            return settlementMethods2;
        }

        @NotNull
        public Builder withAddress(@Nullable Address userAddress) {
            this.userAddress = userAddress;
            return this;
        }

        @NotNull
        public Builder withArrivalTime(@Nullable String arrivalTime) {
            this.arrivalTime = arrivalTime;
            return this;
        }

        @NotNull
        public Builder withCard(@Nullable Card card) {
            this.card = card;
            return this;
        }

        @NotNull
        public Builder withCheckInData(@Nullable CheckInData checkInData) {
            this.checkInData = checkInData;
            return this;
        }

        @NotNull
        public Builder withEnvironment(@Nullable ProfileEnvironment environment) {
            this.environment = environment;
            return this;
        }

        @NotNull
        public Builder withMagicBandsOptedOut(boolean magicBandsOptedOut) {
            this.magicBandsOptedOut = magicBandsOptedOut;
            return this;
        }

        @NotNull
        public Builder withRoomCheckInDetails(@Nullable RoomCheckInDetails roomCheckInDetails) {
            this.roomCheckInDetails = roomCheckInDetails;
            return this;
        }

        @NotNull
        public Builder withSWID(@Nullable String swid) {
            this.swid = swid;
            return this;
        }

        @NotNull
        public Builder withServiceYourWayOptIn(@Nullable Boolean serviceYourWayOptIn) {
            this.serviceYourWayOptIn = serviceYourWayOptIn;
            return this;
        }
    }

    public GuestCheckInDetails() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestCheckInDetails copy$default(GuestCheckInDetails guestCheckInDetails, GeneralInfo generalInfo, PreArrivalInformation preArrivalInformation, List list, UserAddress userAddress, ChargeAccountDetails chargeAccountDetails, SettlementMethods settlementMethods, TravelPlanSegmentBands travelPlanSegmentBands, PetPolicyInfo petPolicyInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            generalInfo = guestCheckInDetails.getGeneralInfo();
        }
        if ((i & 2) != 0) {
            preArrivalInformation = guestCheckInDetails.getPreArrivalInfo();
        }
        if ((i & 4) != 0) {
            list = guestCheckInDetails.getProfileInfos();
        }
        if ((i & 8) != 0) {
            userAddress = guestCheckInDetails.getAddress();
        }
        if ((i & 16) != 0) {
            chargeAccountDetails = guestCheckInDetails.getChargeAccountDetails();
        }
        if ((i & 32) != 0) {
            settlementMethods = guestCheckInDetails.getSettlementMethods();
        }
        if ((i & 64) != 0) {
            travelPlanSegmentBands = guestCheckInDetails.getTravelPlanSegmentBands();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            petPolicyInfo = guestCheckInDetails.getPreferences();
        }
        TravelPlanSegmentBands travelPlanSegmentBands2 = travelPlanSegmentBands;
        PetPolicyInfo petPolicyInfo2 = petPolicyInfo;
        ChargeAccountDetails chargeAccountDetails2 = chargeAccountDetails;
        SettlementMethods settlementMethods2 = settlementMethods;
        return guestCheckInDetails.copy(generalInfo, preArrivalInformation, list, userAddress, chargeAccountDetails2, settlementMethods2, travelPlanSegmentBands2, petPolicyInfo2);
    }

    @Nullable
    public final GeneralInfo component1() {
        return getGeneralInfo();
    }

    @Nullable
    public final PreArrivalInformation component2() {
        return getPreArrivalInfo();
    }

    @Nullable
    public final List<ProfileInfo> component3() {
        return getProfileInfos();
    }

    @Nullable
    public final UserAddress component4() {
        return getAddress();
    }

    @Nullable
    public final ChargeAccountDetails component5() {
        return getChargeAccountDetails();
    }

    @Nullable
    public final SettlementMethods component6() {
        return getSettlementMethods();
    }

    @Nullable
    public final TravelPlanSegmentBands component7() {
        return getTravelPlanSegmentBands();
    }

    @Nullable
    public final PetPolicyInfo component8() {
        return getPreferences();
    }

    @NotNull
    public final GuestCheckInDetails copy(@Nullable GeneralInfo generalInfo, @Nullable PreArrivalInformation preArrivalInfo, @Nullable List<ProfileInfo> profileInfos, @Nullable UserAddress address, @Nullable ChargeAccountDetails chargeAccountDetails, @Nullable SettlementMethods settlementMethods, @Nullable TravelPlanSegmentBands travelPlanSegmentBands, @Nullable PetPolicyInfo preferences) {
        return new GuestCheckInDetails(generalInfo, preArrivalInfo, profileInfos, address, chargeAccountDetails, settlementMethods, travelPlanSegmentBands, preferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestCheckInDetails)) {
            return false;
        }
        GuestCheckInDetails guestCheckInDetails = (GuestCheckInDetails) other;
        return Intrinsics.areEqual(getGeneralInfo(), guestCheckInDetails.getGeneralInfo()) && Intrinsics.areEqual(getPreArrivalInfo(), guestCheckInDetails.getPreArrivalInfo()) && Intrinsics.areEqual(getProfileInfos(), guestCheckInDetails.getProfileInfos()) && Intrinsics.areEqual(getAddress(), guestCheckInDetails.getAddress()) && Intrinsics.areEqual(getChargeAccountDetails(), guestCheckInDetails.getChargeAccountDetails()) && Intrinsics.areEqual(getSettlementMethods(), guestCheckInDetails.getSettlementMethods()) && Intrinsics.areEqual(getTravelPlanSegmentBands(), guestCheckInDetails.getTravelPlanSegmentBands()) && Intrinsics.areEqual(getPreferences(), guestCheckInDetails.getPreferences());
    }

    @Nullable
    public UserAddress getAddress() {
        return this.address;
    }

    @Nullable
    public ChargeAccountDetails getChargeAccountDetails() {
        return this.chargeAccountDetails;
    }

    @Nullable
    public GeneralInfo getGeneralInfo() {
        return this.generalInfo;
    }

    @Nullable
    public PreArrivalInformation getPreArrivalInfo() {
        return this.preArrivalInfo;
    }

    @Nullable
    public PetPolicyInfo getPreferences() {
        return this.preferences;
    }

    @Nullable
    public List<ProfileInfo> getProfileInfos() {
        return this.profileInfos;
    }

    @Nullable
    public SettlementMethods getSettlementMethods() {
        return this.settlementMethods;
    }

    @Nullable
    public TravelPlanSegmentBands getTravelPlanSegmentBands() {
        return this.travelPlanSegmentBands;
    }

    public int hashCode() {
        return ((((((((((((((getGeneralInfo() == null ? 0 : getGeneralInfo().hashCode()) * 31) + (getPreArrivalInfo() == null ? 0 : getPreArrivalInfo().hashCode())) * 31) + (getProfileInfos() == null ? 0 : getProfileInfos().hashCode())) * 31) + (getAddress() == null ? 0 : getAddress().hashCode())) * 31) + (getChargeAccountDetails() == null ? 0 : getChargeAccountDetails().hashCode())) * 31) + (getSettlementMethods() == null ? 0 : getSettlementMethods().hashCode())) * 31) + (getTravelPlanSegmentBands() == null ? 0 : getTravelPlanSegmentBands().hashCode())) * 31) + (getPreferences() != null ? getPreferences().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestCheckInDetails(generalInfo=" + getGeneralInfo() + ", preArrivalInfo=" + getPreArrivalInfo() + ", profileInfos=" + getProfileInfos() + ", address=" + getAddress() + ", chargeAccountDetails=" + getChargeAccountDetails() + ", settlementMethods=" + getSettlementMethods() + ", travelPlanSegmentBands=" + getTravelPlanSegmentBands() + ", preferences=" + getPreferences() + ")";
    }

    public /* synthetic */ GuestCheckInDetails(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public GuestCheckInDetails(@Nullable GeneralInfo generalInfo, @Nullable PreArrivalInformation preArrivalInformation, @Nullable List<ProfileInfo> list, @Nullable UserAddress userAddress, @Nullable ChargeAccountDetails chargeAccountDetails, @Nullable SettlementMethods settlementMethods, @Nullable TravelPlanSegmentBands travelPlanSegmentBands, @Nullable PetPolicyInfo petPolicyInfo) {
        this.generalInfo = generalInfo;
        this.preArrivalInfo = preArrivalInformation;
        this.profileInfos = list;
        this.address = userAddress;
        this.chargeAccountDetails = chargeAccountDetails;
        this.settlementMethods = settlementMethods;
        this.travelPlanSegmentBands = travelPlanSegmentBands;
        this.preferences = petPolicyInfo;
    }

    public /* synthetic */ GuestCheckInDetails(GeneralInfo generalInfo, PreArrivalInformation preArrivalInformation, List list, UserAddress userAddress, ChargeAccountDetails chargeAccountDetails, SettlementMethods settlementMethods, TravelPlanSegmentBands travelPlanSegmentBands, PetPolicyInfo petPolicyInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : generalInfo, (i & 2) != 0 ? null : preArrivalInformation, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : userAddress, (i & 16) != 0 ? null : chargeAccountDetails, (i & 32) != 0 ? null : settlementMethods, (i & 64) != 0 ? null : travelPlanSegmentBands, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : petPolicyInfo);
    }

    private GuestCheckInDetails(Builder builder) {
        this(builder.getGeneralInfo(), builder.getPreArrivalInfo(), builder.getProfileInfos(), builder.getAddress(), builder.getChargeAccountDetails(), builder.getSettlementMethods(), null, builder.getPreferences(), 64, null);
    }
}
