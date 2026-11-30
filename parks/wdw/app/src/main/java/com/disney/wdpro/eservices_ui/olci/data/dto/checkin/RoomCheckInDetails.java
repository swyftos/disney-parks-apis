package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.google.gson.annotations.SerializedName;
import com.looksery.sdk.touch.Gestures;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0097\b\u0018\u0000 l2\u00020\u0001:\u0001lBg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0012J\b\u0010*\u001a\u00020'H\u0012J\b\u0010+\u001a\u00020'H\u0012J\n\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010/H\u0016J\b\u00100\u001a\u00020'H\u0016J\b\u00101\u001a\u00020'H\u0016J\u0012\u00102\u001a\u00020'2\b\u00103\u001a\u0004\u0018\u000104H\u0012J\u0012\u00105\u001a\u0004\u0018\u00010\r2\u0006\u00106\u001a\u000207H\u0016J\u0012\u00108\u001a\u00020'2\b\u00109\u001a\u0004\u0018\u00010\rH\u0012J\b\u0010:\u001a\u00020'H\u0016J\n\u0010;\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010<\u001a\u0004\u0018\u00010-2\u0006\u0010=\u001a\u00020>H\u0016J\u0014\u0010?\u001a\u0004\u0018\u00010-2\b\u0010@\u001a\u0004\u0018\u00010-H\u0016J\u0014\u0010A\u001a\u0004\u0018\u00010-2\b\u0010B\u001a\u0004\u0018\u00010-H\u0012J\u0010\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0/H\u0016J\b\u0010D\u001a\u00020'H\u0016J\n\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0014\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0012J\n\u0010H\u001a\u0004\u0018\u00010FH\u0016J\b\u0010I\u001a\u00020'H\u0016J\b\u0010J\u001a\u00020'H\u0016J\n\u0010K\u001a\u0004\u0018\u00010LH\u0016J\n\u0010M\u001a\u0004\u0018\u00010LH\u0016J\u0012\u0010N\u001a\u00020'2\b\u0010O\u001a\u0004\u0018\u00010LH\u0012J\u0012\u0010P\u001a\u00020'2\b\u0010O\u001a\u0004\u0018\u00010LH\u0012J\u0012\u0010Q\u001a\u00020'2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u000f\u0010T\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0002\u0010VJ\u000f\u0010W\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0002\u0010VJ\u0012\u0010X\u001a\u00020'2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u001c\u0010X\u001a\u00020'2\b\u00106\u001a\u0004\u0018\u0001072\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0012J\u0012\u0010[\u001a\u00020'2\b\u00106\u001a\u0004\u0018\u000107H\u0012J\u0012\u0010\\\u001a\u00020'2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0012J\n\u0010]\u001a\u0004\u0018\u00010^H\u0016J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0011HÆ\u0003Ji\u0010g\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010h\u001a\u00020'2\b\u0010i\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010j\u001a\u00020UHÖ\u0001J\t\u0010k\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006m"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "", "generalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "travelPlanSegmentDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentDetails;", "preArrivalInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalInfo;", "settlementMethods", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethods;", "chargeAccountDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ChargeAccountDetails;", "referenceValue", "", "mdxAccountInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/MdxAccountInfo;", "preferences", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentDetails;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethods;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ChargeAccountDetails;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/MdxAccountInfo;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;)V", "getGeneralInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "getTravelPlanSegmentDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/TravelPlanSegmentDetails;", "getPreArrivalInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalInfo;", "getSettlementMethods", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethods;", "getChargeAccountDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ChargeAccountDetails;", "getReferenceValue", "()Ljava/lang/String;", "getMdxAccountInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/MdxAccountInfo;", "getPreferences", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;", "setPreferences", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyInfo;)V", "isReservationCancelled", "", "isRoomCheckInDetailsValid", "hasValidGeneralInfo", "hasValidTravelPlanSegmentDetails", "hasValidChargeAccountDetails", "getRoomReadyOverLocation", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "getAccommodationProfiles", "", "hasAccommodation", "hasProfiles", "isValidGuest", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "getGuestIdentifier", "externalReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/ExternalReference;", "isNumeric", "age", "isDmeAccommodation", "getFirstRequest", "getSecondRequest", "checkInData", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "getSecondRequestByFirst", "firstRequest", "getProfile", "selectedProfile", "getAccommodationProfileInfos", "hasProfileInfos", "getGuestAddress", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestAddress;", "getValidGuestAddress", "getMdxAccountAddress", "hasSettlementCard", "hasChargeAccountCard", "getChargeAccountCard", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Card;", "getSettlementCard", "isValidChargeAccountCard", "card", "isValidCard", "isValidAddress", "address", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/SettlementMethodsCardAddress;", "getPinsToSetCount", "", "()Ljava/lang/Integer;", "getPinsCount", "isTwoOrOlder", "guestReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "hasExternalReference", "hasGuestIdReference", "getPetInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomCheckInDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomCheckInDetails.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,318:1\n1761#2,2:319\n1761#2,3:321\n1763#2:324\n1761#2,3:325\n230#2,2:328\n1761#2,3:330\n295#2,2:333\n295#2,2:335\n295#2,2:337\n295#2,2:339\n1563#2:341\n1634#2,2:342\n295#2,2:344\n1636#2:346\n295#2,2:347\n1803#2,3:349\n1803#2,3:352\n1563#2:355\n1634#2,2:356\n295#2,2:358\n1636#2:360\n295#2,2:361\n*S KotlinDebug\n*F\n+ 1 RoomCheckInDetails.kt\ncom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails\n*L\n47#1:319,2\n51#1:321,3\n47#1:324\n58#1:325,3\n65#1:328,2\n114#1:330,3\n119#1:333,2\n131#1:335,2\n145#1:337,2\n160#1:339,2\n186#1:341\n186#1:342,2\n187#1:344,2\n186#1:346\n192#1:347,2\n254#1:349,3\n264#1:352,3\n276#1:355\n276#1:356,2\n277#1:358,2\n276#1:360\n280#1:361,2\n*E\n"})
public /* data */ class RoomCheckInDetails {

    @NotNull
    public static final String GUID_REFERENCE_NAME = "GUID";

    @NotNull
    public static final String STATUS_CANCELLED = "CANCELLED";

    @NotNull
    public static final String SWID_REFERENCE_NAME = "SWID";

    @NotNull
    public static final String TOPPR_REQUEST_CODE = "TOPRR";

    @Nullable
    private final ChargeAccountDetails chargeAccountDetails;

    @Nullable
    private final GeneralInfo generalInfo;

    @Nullable
    private final MdxAccountInfo mdxAccountInfo;

    @SerializedName("prearrivalInfo")
    @Nullable
    private final PreArrivalInfo preArrivalInfo;

    @Nullable
    private PetPolicyInfo preferences;

    @Nullable
    private final String referenceValue;

    @Nullable
    private final SettlementMethods settlementMethods;

    @Nullable
    private final TravelPlanSegmentDetails travelPlanSegmentDetails;
    public static final int $stable = 8;

    public RoomCheckInDetails() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ RoomCheckInDetails copy$default(RoomCheckInDetails roomCheckInDetails, GeneralInfo generalInfo, TravelPlanSegmentDetails travelPlanSegmentDetails, PreArrivalInfo preArrivalInfo, SettlementMethods settlementMethods, ChargeAccountDetails chargeAccountDetails, String str, MdxAccountInfo mdxAccountInfo, PetPolicyInfo petPolicyInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            generalInfo = roomCheckInDetails.getGeneralInfo();
        }
        if ((i & 2) != 0) {
            travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails();
        }
        if ((i & 4) != 0) {
            preArrivalInfo = roomCheckInDetails.getPreArrivalInfo();
        }
        if ((i & 8) != 0) {
            settlementMethods = roomCheckInDetails.getSettlementMethods();
        }
        if ((i & 16) != 0) {
            chargeAccountDetails = roomCheckInDetails.getChargeAccountDetails();
        }
        if ((i & 32) != 0) {
            str = roomCheckInDetails.getReferenceValue();
        }
        if ((i & 64) != 0) {
            mdxAccountInfo = roomCheckInDetails.getMdxAccountInfo();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            petPolicyInfo = roomCheckInDetails.getPreferences();
        }
        MdxAccountInfo mdxAccountInfo2 = mdxAccountInfo;
        PetPolicyInfo petPolicyInfo2 = petPolicyInfo;
        ChargeAccountDetails chargeAccountDetails2 = chargeAccountDetails;
        String str2 = str;
        return roomCheckInDetails.copy(generalInfo, travelPlanSegmentDetails, preArrivalInfo, settlementMethods, chargeAccountDetails2, str2, mdxAccountInfo2, petPolicyInfo2);
    }

    private AccommodationProfile getProfile(AccommodationProfile selectedProfile) {
        Object next;
        Iterator<T> it = getAccommodationProfileInfos().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AccommodationProfile accommodationProfile = (AccommodationProfile) next;
            if (Intrinsics.areEqual(accommodationProfile != null ? accommodationProfile.getCode() : null, selectedProfile != null ? selectedProfile.getCode() : null)) {
                if (Intrinsics.areEqual(accommodationProfile != null ? Long.valueOf(accommodationProfile.getId()) : null, selectedProfile != null ? Long.valueOf(selectedProfile.getId()) : null)) {
                    break;
                }
            }
        }
        AccommodationProfile accommodationProfile2 = (AccommodationProfile) next;
        if (accommodationProfile2 != null) {
            boolean z = false;
            if (selectedProfile != null && selectedProfile.getIsSelected()) {
                z = true;
            }
            accommodationProfile2.setSelected(z);
        }
        if (selectedProfile != null) {
            selectedProfile.setExternalReferenceValue(accommodationProfile2 != null ? accommodationProfile2.getExternalReferenceValue() : null);
        }
        return selectedProfile;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    private GuestAddress getValidGuestAddress(TravelPlanSegmentDetails travelPlanSegmentDetails) {
        List<Accommodation> accommodation;
        Object next;
        boolean z;
        Guest guest;
        Object next2;
        List<Accommodation> accommodation2 = travelPlanSegmentDetails != null ? travelPlanSegmentDetails.getAccommodation() : null;
        if (accommodation2 == null || accommodation2.isEmpty() || travelPlanSegmentDetails == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null) {
            return null;
        }
        List<Accommodation> list = accommodation;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<GuestReference> guestReferences = ((Accommodation) it.next()).getGuestReferences();
            if (guestReferences != null) {
                Iterator<T> it2 = guestReferences.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    Guest guest2 = ((GuestReference) next2).getGuest();
                    if (guest2 != null && Intrinsics.areEqual(guest2.getIsPrimaryGuest(), Boolean.TRUE) && guest2.getPrimaryAddress() != null) {
                        GuestAddress primaryAddress = guest2.getPrimaryAddress();
                        Intrinsics.checkNotNull(primaryAddress);
                        if (primaryAddress.isValid()) {
                            break;
                        }
                    }
                }
                GuestReference guestReference = (GuestReference) next2;
                if (guestReference != null) {
                    guest = guestReference.getGuest();
                } else {
                    guest = null;
                }
            } else {
                guest = null;
            }
            arrayList.add(guest);
        }
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            Guest guest3 = (Guest) next;
            z = false;
            if ((guest3 != null ? Intrinsics.areEqual(guest3.getIsPrimaryGuest(), Boolean.TRUE) : false) && guest3.getPrimaryAddress() != null) {
                GuestAddress primaryAddress2 = guest3.getPrimaryAddress();
                Intrinsics.checkNotNull(primaryAddress2);
                if (primaryAddress2.isValid()) {
                    z = true;
                }
            }
        } while (!z);
        Guest guest4 = (Guest) next;
        if (guest4 != null) {
            return guest4.getPrimaryAddress();
        }
        return null;
    }

    private boolean hasExternalReference(ExternalReference externalReference) {
        String referenceName = externalReference != null ? externalReference.getReferenceName() : null;
        if (referenceName == null || referenceName.length() == 0) {
            return false;
        }
        String referenceValue = externalReference != null ? externalReference.getReferenceValue() : null;
        return (referenceValue == null || referenceValue.length() == 0) ? false : true;
    }

    private boolean hasGuestIdReference(GuestReference guestReference) {
        Guest guest;
        GuestIdReferences guestIdReferences;
        Guest guest2;
        GuestIdReferences guestIdReferences2;
        String value = null;
        String type = (guestReference == null || (guest2 = guestReference.getGuest()) == null || (guestIdReferences2 = guest2.getGuestIdReferences()) == null) ? null : guestIdReferences2.getType();
        if (type == null || type.length() == 0) {
            return false;
        }
        if (guestReference != null && (guest = guestReference.getGuest()) != null && (guestIdReferences = guest.getGuestIdReferences()) != null) {
            value = guestIdReferences.getValue();
        }
        return (value == null || value.length() == 0) ? false : true;
    }

    private boolean hasValidChargeAccountDetails() {
        List<AccountDetailGuest> guests;
        ChargeAccountDetails chargeAccountDetails = getChargeAccountDetails();
        if (chargeAccountDetails == null || (guests = chargeAccountDetails.getGuests()) == null) {
            return false;
        }
        List<AccountDetailGuest> list = guests;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!isValidGuest((AccountDetailGuest) it.next())) {
                return false;
            }
        }
        return true;
    }

    private boolean hasValidGeneralInfo() {
        if (getGeneralInfo() == null) {
            return false;
        }
        GeneralInfo generalInfo = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo);
        String resortReservationId = generalInfo.getResortReservationId();
        if (resortReservationId == null || resortReservationId.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo2 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo2);
        String termsConditions = generalInfo2.getTermsConditions();
        if (termsConditions == null || termsConditions.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo3 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo3);
        String termsConditionsType = generalInfo3.getTermsConditionsType();
        if (termsConditionsType == null || termsConditionsType.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo4 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo4);
        String termsConditionsVersion = generalInfo4.getTermsConditionsVersion();
        if (termsConditionsVersion == null || termsConditionsVersion.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo5 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo5);
        String notificationsTermsConditions = generalInfo5.getNotificationsTermsConditions();
        if (notificationsTermsConditions == null || notificationsTermsConditions.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo6 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo6);
        String notificationsTermsConditionsTitle = generalInfo6.getNotificationsTermsConditionsTitle();
        if (notificationsTermsConditionsTitle == null || notificationsTermsConditionsTitle.length() == 0) {
            return false;
        }
        GeneralInfo generalInfo7 = getGeneralInfo();
        Intrinsics.checkNotNull(generalInfo7);
        String notificationsTermsConditionsDescription = generalInfo7.getNotificationsTermsConditionsDescription();
        return (notificationsTermsConditionsDescription == null || notificationsTermsConditionsDescription.length() == 0) ? false : true;
    }

    private boolean hasValidTravelPlanSegmentDetails() {
        List<Accommodation> accommodation;
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        if (travelPlanSegmentDetails == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null) {
            return false;
        }
        List<Accommodation> list = accommodation;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (Accommodation accommodation2 : list) {
            if (accommodation2.getPeriod() != null) {
                AccommodationPeriod period = accommodation2.getPeriod();
                if ((period != null ? period.getStartDate() : null) != null && accommodation2.getGuestReferences() != null) {
                    List<GuestReference> guestReferences = accommodation2.getGuestReferences();
                    if (guestReferences != null) {
                        List<GuestReference> list2 = guestReferences;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            for (GuestReference guestReference : list2) {
                                if (guestReference.getGuest() != null && isNumeric(guestReference.getAge())) {
                                    Guest guest = guestReference.getGuest();
                                    if ((guest != null ? guest.getGuestIdReferences() : null) == null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    private boolean isNumeric(String age) {
        if (age == null) {
            return true;
        }
        try {
            Integer.parseInt(age);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean isValidCard(Card card) {
        String number;
        String brandName;
        String name;
        String nameType;
        String type;
        String retrievalReferenceNumber;
        String retrievalReferenceNumberKey;
        Integer month;
        Integer year;
        if (card != null && (number = card.getNumber()) != null && number.length() != 0 && (brandName = card.getBrandName()) != null && brandName.length() != 0 && (name = card.getName()) != null && name.length() != 0 && (nameType = card.getNameType()) != null && nameType.length() != 0 && (type = card.getType()) != null && type.length() != 0 && (retrievalReferenceNumber = card.getRetrievalReferenceNumber()) != null && retrievalReferenceNumber.length() != 0 && (retrievalReferenceNumberKey = card.getRetrievalReferenceNumberKey()) != null && retrievalReferenceNumberKey.length() != 0) {
            SettlementMethodsCardExpiration expiration = card.getExpiration();
            if (((expiration == null || (year = expiration.getYear()) == null) ? 0 : year.intValue()) > 0) {
                SettlementMethodsCardExpiration expiration2 = card.getExpiration();
                if (((expiration2 == null || (month = expiration2.getMonth()) == null) ? 0 : month.intValue()) > 0 && isValidAddress(card.getAddress())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isValidChargeAccountCard(Card card) {
        String number = card != null ? card.getNumber() : null;
        return !(number == null || number.length() == 0);
    }

    private boolean isValidGuest(AccountDetailGuest guest) {
        String firstName;
        String lastName;
        if (guest == null || guest.getExternalReference() == null) {
            return false;
        }
        ExternalReference externalReference = guest.getExternalReference();
        Intrinsics.checkNotNull(externalReference);
        String guestIdentifier = getGuestIdentifier(externalReference);
        if (guestIdentifier == null || guestIdentifier.length() == 0) {
            return false;
        }
        ExternalReference externalReference2 = guest.getExternalReference();
        Intrinsics.checkNotNull(externalReference2);
        String referenceValue = externalReference2.getReferenceValue();
        return (referenceValue == null || referenceValue.length() == 0 || (firstName = guest.getFirstName()) == null || firstName.length() == 0 || (lastName = guest.getLastName()) == null || lastName.length() == 0) ? false : true;
    }

    @Nullable
    public final GeneralInfo component1() {
        return getGeneralInfo();
    }

    @Nullable
    public final TravelPlanSegmentDetails component2() {
        return getTravelPlanSegmentDetails();
    }

    @Nullable
    public final PreArrivalInfo component3() {
        return getPreArrivalInfo();
    }

    @Nullable
    public final SettlementMethods component4() {
        return getSettlementMethods();
    }

    @Nullable
    public final ChargeAccountDetails component5() {
        return getChargeAccountDetails();
    }

    @Nullable
    public final String component6() {
        return getReferenceValue();
    }

    @Nullable
    public final MdxAccountInfo component7() {
        return getMdxAccountInfo();
    }

    @Nullable
    public final PetPolicyInfo component8() {
        return getPreferences();
    }

    @NotNull
    public final RoomCheckInDetails copy(@Nullable GeneralInfo generalInfo, @Nullable TravelPlanSegmentDetails travelPlanSegmentDetails, @Nullable PreArrivalInfo preArrivalInfo, @Nullable SettlementMethods settlementMethods, @Nullable ChargeAccountDetails chargeAccountDetails, @Nullable String referenceValue, @Nullable MdxAccountInfo mdxAccountInfo, @Nullable PetPolicyInfo preferences) {
        return new RoomCheckInDetails(generalInfo, travelPlanSegmentDetails, preArrivalInfo, settlementMethods, chargeAccountDetails, referenceValue, mdxAccountInfo, preferences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomCheckInDetails)) {
            return false;
        }
        RoomCheckInDetails roomCheckInDetails = (RoomCheckInDetails) other;
        return Intrinsics.areEqual(getGeneralInfo(), roomCheckInDetails.getGeneralInfo()) && Intrinsics.areEqual(getTravelPlanSegmentDetails(), roomCheckInDetails.getTravelPlanSegmentDetails()) && Intrinsics.areEqual(getPreArrivalInfo(), roomCheckInDetails.getPreArrivalInfo()) && Intrinsics.areEqual(getSettlementMethods(), roomCheckInDetails.getSettlementMethods()) && Intrinsics.areEqual(getChargeAccountDetails(), roomCheckInDetails.getChargeAccountDetails()) && Intrinsics.areEqual(getReferenceValue(), roomCheckInDetails.getReferenceValue()) && Intrinsics.areEqual(getMdxAccountInfo(), roomCheckInDetails.getMdxAccountInfo()) && Intrinsics.areEqual(getPreferences(), roomCheckInDetails.getPreferences());
    }

    @NotNull
    public List<AccommodationProfile> getAccommodationProfileInfos() {
        List<Accommodation> accommodation;
        Accommodation accommodation2;
        List<AccommodationProfile> profilesInfos;
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        return (travelPlanSegmentDetails == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null || (accommodation2 = accommodation.get(0)) == null || (profilesInfos = accommodation2.getProfilesInfos()) == null) ? CollectionsKt.emptyList() : profilesInfos;
    }

    @Nullable
    public List<AccommodationProfile> getAccommodationProfiles() {
        if (!hasProfiles()) {
            return CollectionsKt.emptyList();
        }
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        Intrinsics.checkNotNull(travelPlanSegmentDetails);
        List<Accommodation> accommodation = travelPlanSegmentDetails.getAccommodation();
        Intrinsics.checkNotNull(accommodation);
        return accommodation.get(0).getProfiles();
    }

    @Nullable
    public Card getChargeAccountCard() {
        AccountDetailLoggedInGuest loggedInGuest;
        Card card;
        ChargeAccountDetails chargeAccountDetails = getChargeAccountDetails();
        if (chargeAccountDetails == null || (loggedInGuest = chargeAccountDetails.getLoggedInGuest()) == null || (card = loggedInGuest.getCard()) == null) {
            return null;
        }
        card.setProcessed(true);
        return card;
    }

    @Nullable
    public ChargeAccountDetails getChargeAccountDetails() {
        return this.chargeAccountDetails;
    }

    @Nullable
    public AccommodationProfile getFirstRequest() {
        AccommodationProfile accommodationProfile = null;
        Object obj = null;
        if (!hasProfiles() || !hasProfileInfos()) {
            return null;
        }
        List<AccommodationProfile> accommodationProfiles = getAccommodationProfiles();
        if (accommodationProfiles != null) {
            for (Object obj2 : accommodationProfiles) {
                AccommodationProfile accommodationProfile2 = (AccommodationProfile) obj2;
                if (accommodationProfile2.getIsSelected() && !Intrinsics.areEqual("TOPRR", accommodationProfile2.getCode())) {
                    obj = obj2;
                    break;
                }
            }
            accommodationProfile = (AccommodationProfile) obj;
        }
        return getProfile(accommodationProfile);
    }

    @Nullable
    public GeneralInfo getGeneralInfo() {
        return this.generalInfo;
    }

    @Nullable
    public GuestAddress getGuestAddress() {
        return getValidGuestAddress(getTravelPlanSegmentDetails());
    }

    @Nullable
    public String getGuestIdentifier(@NotNull ExternalReference externalReference) {
        Intrinsics.checkNotNullParameter(externalReference, "externalReference");
        if (Intrinsics.areEqual(SWID_REFERENCE_NAME, externalReference.getReferenceName()) || Intrinsics.areEqual(GUID_REFERENCE_NAME, externalReference.getReferenceName())) {
            return externalReference.getReferenceValue();
        }
        return null;
    }

    @Nullable
    public GuestAddress getMdxAccountAddress() {
        GuestAddress address;
        MdxAccountInfo mdxAccountInfo;
        MdxAccountInfo mdxAccountInfo2 = getMdxAccountInfo();
        if (mdxAccountInfo2 == null || (address = mdxAccountInfo2.getAddress()) == null || !address.isValid() || (mdxAccountInfo = getMdxAccountInfo()) == null) {
            return null;
        }
        return mdxAccountInfo.getAddress();
    }

    @Nullable
    public MdxAccountInfo getMdxAccountInfo() {
        return this.mdxAccountInfo;
    }

    @Nullable
    public PetInfo getPetInfo() {
        PetPolicyInfo preferences = getPreferences();
        if (preferences != null) {
            return preferences.getPetInfo();
        }
        return null;
    }

    @Nullable
    public Integer getPinsCount() {
        List<AccountDetailGuest> guests;
        ChargeAccountDetails chargeAccountDetails = getChargeAccountDetails();
        if (chargeAccountDetails == null || (guests = chargeAccountDetails.getGuests()) == null) {
            return null;
        }
        Integer numValueOf = 0;
        for (AccountDetailGuest accountDetailGuest : guests) {
            int iIntValue = numValueOf.intValue();
            if (isTwoOrOlder(accountDetailGuest.getExternalReference())) {
                iIntValue++;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        return numValueOf;
    }

    @Nullable
    public Integer getPinsToSetCount() {
        List<AccountDetailGuest> guests;
        ChargeAccountDetails chargeAccountDetails = getChargeAccountDetails();
        if (chargeAccountDetails == null || (guests = chargeAccountDetails.getGuests()) == null) {
            return null;
        }
        Integer numValueOf = 0;
        for (AccountDetailGuest accountDetailGuest : guests) {
            int iIntValue = numValueOf.intValue();
            if (Intrinsics.areEqual(accountDetailGuest.getIsPinAvailable(), Boolean.FALSE) && isTwoOrOlder(accountDetailGuest.getExternalReference())) {
                iIntValue++;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        return numValueOf;
    }

    @Nullable
    public PreArrivalInfo getPreArrivalInfo() {
        return this.preArrivalInfo;
    }

    @Nullable
    public PetPolicyInfo getPreferences() {
        return this.preferences;
    }

    @Nullable
    public String getReferenceValue() {
        return this.referenceValue;
    }

    @Nullable
    public AccommodationProfile getRoomReadyOverLocation() {
        AccommodationProfile accommodationProfile = null;
        if (hasProfiles()) {
            List<AccommodationProfile> accommodationProfiles = getAccommodationProfiles();
            if (accommodationProfiles != null) {
                Iterator<T> it = accommodationProfiles.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    accommodationProfile = (AccommodationProfile) it.next();
                } while (!Intrinsics.areEqual("TOPRR", accommodationProfile.getCode()));
            }
            if (accommodationProfile != null) {
                accommodationProfile.setSelected(accommodationProfile.getIsSelected());
            }
        }
        return accommodationProfile;
    }

    @Nullable
    public AccommodationProfile getSecondRequest(@NotNull CheckInData checkInData) {
        Intrinsics.checkNotNullParameter(checkInData, "checkInData");
        AccommodationProfile accommodationProfile = null;
        Object obj = null;
        if (!hasProfiles() || !hasProfileInfos()) {
            return null;
        }
        List<AccommodationProfile> accommodationProfiles = getAccommodationProfiles();
        if (accommodationProfiles != null) {
            for (Object obj2 : accommodationProfiles) {
                AccommodationProfile accommodationProfile2 = (AccommodationProfile) obj2;
                if (accommodationProfile2.getIsSelected() && checkInData.getFirstRequest() != null) {
                    AccommodationProfile firstRequest = checkInData.getFirstRequest();
                    if (!Intrinsics.areEqual(firstRequest != null ? firstRequest.getCode() : null, accommodationProfile2.getCode()) && !Intrinsics.areEqual("TOPRR", accommodationProfile2.getCode())) {
                        obj = obj2;
                        break;
                    }
                }
            }
            accommodationProfile = (AccommodationProfile) obj;
        }
        return getProfile(accommodationProfile);
    }

    @Nullable
    public AccommodationProfile getSecondRequestByFirst(@Nullable AccommodationProfile firstRequest) {
        AccommodationProfile accommodationProfile = null;
        Object obj = null;
        if (firstRequest == null || !hasProfiles() || !hasProfileInfos()) {
            return null;
        }
        List<AccommodationProfile> accommodationProfiles = getAccommodationProfiles();
        if (accommodationProfiles != null) {
            for (Object obj2 : accommodationProfiles) {
                AccommodationProfile accommodationProfile2 = (AccommodationProfile) obj2;
                if (accommodationProfile2.getIsSelected() && !Intrinsics.areEqual(firstRequest.getCode(), accommodationProfile2.getCode()) && !Intrinsics.areEqual("TOPRR", accommodationProfile2.getCode())) {
                    obj = obj2;
                    break;
                }
            }
            accommodationProfile = (AccommodationProfile) obj;
        }
        return getProfile(accommodationProfile);
    }

    @Nullable
    public Card getSettlementCard() {
        Card card;
        SettlementMethods settlementMethods = getSettlementMethods();
        if (settlementMethods == null || (card = settlementMethods.getCard()) == null) {
            return null;
        }
        card.setProcessed(true);
        return card;
    }

    @Nullable
    public SettlementMethods getSettlementMethods() {
        return this.settlementMethods;
    }

    @Nullable
    public TravelPlanSegmentDetails getTravelPlanSegmentDetails() {
        return this.travelPlanSegmentDetails;
    }

    public boolean hasAccommodation() {
        if (getTravelPlanSegmentDetails() == null) {
            return false;
        }
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        Intrinsics.checkNotNull(travelPlanSegmentDetails);
        List<Accommodation> accommodation = travelPlanSegmentDetails.getAccommodation();
        return (accommodation == null || accommodation.isEmpty()) ? false : true;
    }

    public boolean hasChargeAccountCard() {
        AccountDetailLoggedInGuest loggedInGuest;
        ChargeAccountDetails chargeAccountDetails = getChargeAccountDetails();
        return isValidCard((chargeAccountDetails == null || (loggedInGuest = chargeAccountDetails.getLoggedInGuest()) == null) ? null : loggedInGuest.getCard());
    }

    public boolean hasProfileInfos() {
        List<Accommodation> accommodation;
        Accommodation accommodation2;
        if (hasAccommodation()) {
            TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
            List<AccommodationProfile> profilesInfos = (travelPlanSegmentDetails == null || (accommodation = travelPlanSegmentDetails.getAccommodation()) == null || (accommodation2 = accommodation.get(0)) == null) ? null : accommodation2.getProfilesInfos();
            if (profilesInfos != null && !profilesInfos.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasProfiles() {
        if (hasAccommodation()) {
            TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
            Intrinsics.checkNotNull(travelPlanSegmentDetails);
            List<Accommodation> accommodation = travelPlanSegmentDetails.getAccommodation();
            Intrinsics.checkNotNull(accommodation);
            List<AccommodationProfile> profiles = accommodation.get(0).getProfiles();
            if (profiles != null && !profiles.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasSettlementCard() {
        SettlementMethods settlementMethods = getSettlementMethods();
        return isValidChargeAccountCard(settlementMethods != null ? settlementMethods.getCard() : null);
    }

    public int hashCode() {
        return ((((((((((((((getGeneralInfo() == null ? 0 : getGeneralInfo().hashCode()) * 31) + (getTravelPlanSegmentDetails() == null ? 0 : getTravelPlanSegmentDetails().hashCode())) * 31) + (getPreArrivalInfo() == null ? 0 : getPreArrivalInfo().hashCode())) * 31) + (getSettlementMethods() == null ? 0 : getSettlementMethods().hashCode())) * 31) + (getChargeAccountDetails() == null ? 0 : getChargeAccountDetails().hashCode())) * 31) + (getReferenceValue() == null ? 0 : getReferenceValue().hashCode())) * 31) + (getMdxAccountInfo() == null ? 0 : getMdxAccountInfo().hashCode())) * 31) + (getPreferences() != null ? getPreferences().hashCode() : 0);
    }

    public boolean isDmeAccommodation() {
        List<Accommodation> accommodation;
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        if (travelPlanSegmentDetails != null && (accommodation = travelPlanSegmentDetails.getAccommodation()) != null) {
            List<Accommodation> list = accommodation;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Accommodation) it.next()).getIsDmeAccommodation(), Boolean.TRUE)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isReservationCancelled() {
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        return StringsKt.equals(STATUS_CANCELLED, travelPlanSegmentDetails != null ? travelPlanSegmentDetails.getStatus() : null, true);
    }

    public boolean isRoomCheckInDetailsValid() {
        return hasValidGeneralInfo() && hasValidTravelPlanSegmentDetails() && hasValidChargeAccountDetails() && getRoomReadyOverLocation() != null;
    }

    public boolean isTwoOrOlder(@Nullable ExternalReference externalReference) {
        List<Accommodation> accommodation;
        GuestReference guestReference;
        Object next;
        TravelPlanSegmentDetails travelPlanSegmentDetails = getTravelPlanSegmentDetails();
        Object obj = null;
        if (travelPlanSegmentDetails != null && (accommodation = travelPlanSegmentDetails.getAccommodation()) != null) {
            List<Accommodation> list = accommodation;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<GuestReference> guestReferences = ((Accommodation) it.next()).getGuestReferences();
                if (guestReferences != null) {
                    Iterator<T> it2 = guestReferences.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!isTwoOrOlder(externalReference, (GuestReference) next));
                    guestReference = (GuestReference) next;
                } else {
                    guestReference = null;
                }
                arrayList.add(guestReference);
            }
            for (Object obj2 : arrayList) {
                if (isTwoOrOlder(externalReference, (GuestReference) obj2)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (GuestReference) obj;
        }
        return obj != null;
    }

    public boolean isValidAddress(@Nullable SettlementMethodsCardAddress address) {
        String country;
        String city;
        String addressLineOne;
        String postalCode;
        return (address == null || (country = address.getCountry()) == null || country.length() == 0 || (city = address.getCity()) == null || city.length() == 0 || (addressLineOne = address.getAddressLineOne()) == null || addressLineOne.length() == 0 || (postalCode = address.getPostalCode()) == null || postalCode.length() == 0) ? false : true;
    }

    public void setPreferences(@Nullable PetPolicyInfo petPolicyInfo) {
        this.preferences = petPolicyInfo;
    }

    @NotNull
    public String toString() {
        return "RoomCheckInDetails(generalInfo=" + getGeneralInfo() + ", travelPlanSegmentDetails=" + getTravelPlanSegmentDetails() + ", preArrivalInfo=" + getPreArrivalInfo() + ", settlementMethods=" + getSettlementMethods() + ", chargeAccountDetails=" + getChargeAccountDetails() + ", referenceValue=" + getReferenceValue() + ", mdxAccountInfo=" + getMdxAccountInfo() + ", preferences=" + getPreferences() + ")";
    }

    public RoomCheckInDetails(@Nullable GeneralInfo generalInfo, @Nullable TravelPlanSegmentDetails travelPlanSegmentDetails, @Nullable PreArrivalInfo preArrivalInfo, @Nullable SettlementMethods settlementMethods, @Nullable ChargeAccountDetails chargeAccountDetails, @Nullable String str, @Nullable MdxAccountInfo mdxAccountInfo, @Nullable PetPolicyInfo petPolicyInfo) {
        this.generalInfo = generalInfo;
        this.travelPlanSegmentDetails = travelPlanSegmentDetails;
        this.preArrivalInfo = preArrivalInfo;
        this.settlementMethods = settlementMethods;
        this.chargeAccountDetails = chargeAccountDetails;
        this.referenceValue = str;
        this.mdxAccountInfo = mdxAccountInfo;
        this.preferences = petPolicyInfo;
    }

    public /* synthetic */ RoomCheckInDetails(GeneralInfo generalInfo, TravelPlanSegmentDetails travelPlanSegmentDetails, PreArrivalInfo preArrivalInfo, SettlementMethods settlementMethods, ChargeAccountDetails chargeAccountDetails, String str, MdxAccountInfo mdxAccountInfo, PetPolicyInfo petPolicyInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : generalInfo, (i & 2) != 0 ? null : travelPlanSegmentDetails, (i & 4) != 0 ? null : preArrivalInfo, (i & 8) != 0 ? null : settlementMethods, (i & 16) != 0 ? null : chargeAccountDetails, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : mdxAccountInfo, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : petPolicyInfo);
    }

    private boolean isTwoOrOlder(ExternalReference externalReference, GuestReference guestReference) {
        String age;
        Guest guest;
        GuestIdReferences guestIdReferences;
        Guest guest2;
        GuestIdReferences guestIdReferences2;
        if (hasExternalReference(externalReference) && hasGuestIdReference(guestReference)) {
            String value = null;
            if (Intrinsics.areEqual(externalReference != null ? externalReference.getReferenceName() : null, (guestReference == null || (guest2 = guestReference.getGuest()) == null || (guestIdReferences2 = guest2.getGuestIdReferences()) == null) ? null : guestIdReferences2.getType())) {
                String referenceValue = externalReference != null ? externalReference.getReferenceValue() : null;
                if (guestReference != null && (guest = guestReference.getGuest()) != null && (guestIdReferences = guest.getGuestIdReferences()) != null) {
                    value = guestIdReferences.getValue();
                }
                if (Intrinsics.areEqual(referenceValue, value)) {
                    if (((guestReference == null || (age = guestReference.getAge()) == null) ? 0 : Integer.parseInt(age)) >= 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
