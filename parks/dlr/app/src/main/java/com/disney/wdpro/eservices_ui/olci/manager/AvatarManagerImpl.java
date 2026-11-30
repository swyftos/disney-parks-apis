package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ChargeAccountDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Guest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestIdReferences;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.TravelPlanSegmentDetails;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016JJ\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\u0016\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManagerImpl;", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager;", "avatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)V", "getGuestsAvatars", "Lcom/disney/wdpro/eservices_ui/olci/manager/AvatarManager$AvatarEvent;", "roomCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "matchAccountDetailGuestAndGuestReference", "Ljava/util/HashMap;", "", "avatarMap", "accountDetailGuest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "accommodations", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "externalReferenceMatchesGuestIdReference", "", "guestReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "getAvatarUrl", "avatarId", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarManagerImpl.kt\ncom/disney/wdpro/eservices_ui/olci/manager/AvatarManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1869#2,2:72\n1869#2,2:74\n*S KotlinDebug\n*F\n+ 1 AvatarManagerImpl.kt\ncom/disney/wdpro/eservices_ui/olci/manager/AvatarManagerImpl\n*L\n23#1:72,2\n44#1:74,2\n*E\n"})
public final class AvatarManagerImpl implements AvatarManager {

    @NotNull
    private static final String AVATAR_ENTITY_SUFFIX = ";entityType=Avatar";

    @NotNull
    private final AvatarApiClient avatarApiClient;
    public static final int $stable = 8;

    @Inject
    public AvatarManagerImpl(@NotNull AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        this.avatarApiClient = avatarApiClient;
    }

    private final boolean externalReferenceMatchesGuestIdReference(AccountDetailGuest accountDetailGuest, GuestReference guestReference) {
        GuestIdReferences guestIdReferences;
        GuestIdReferences guestIdReferences2;
        ExternalReference externalReference = accountDetailGuest.getExternalReference();
        String type = null;
        String referenceValue = externalReference != null ? externalReference.getReferenceValue() : null;
        Guest guest = guestReference.getGuest();
        if (!Intrinsics.areEqual(referenceValue, (guest == null || (guestIdReferences2 = guest.getGuestIdReferences()) == null) ? null : guestIdReferences2.getValue())) {
            return false;
        }
        ExternalReference externalReference2 = accountDetailGuest.getExternalReference();
        String referenceName = externalReference2 != null ? externalReference2.getReferenceName() : null;
        Guest guest2 = guestReference.getGuest();
        if (guest2 != null && (guestIdReferences = guest2.getGuestIdReferences()) != null) {
            type = guestIdReferences.getType();
        }
        return Intrinsics.areEqual(referenceName, type);
    }

    private final String getAvatarUrl(String avatarId) {
        Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClient.retrieveAvatarByIdSync(avatarId + AVATAR_ENTITY_SUFFIX);
        if (avatarRetrieveAvatarByIdSync != null) {
            return avatarRetrieveAvatarByIdSync.getImageAvatar();
        }
        return null;
    }

    private final HashMap<String, String> matchAccountDetailGuestAndGuestReference(HashMap<String, String> avatarMap, AccountDetailGuest accountDetailGuest, List<? extends Accommodation> accommodations) {
        List<GuestReference> guestReferences;
        Object next;
        Guest guest;
        if (accommodations != null) {
            Iterator<T> it = accommodations.iterator();
            if (it.hasNext() && (guestReferences = ((Accommodation) it.next()).getGuestReferences()) != null) {
                Iterator<T> it2 = guestReferences.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!externalReferenceMatchesGuestIdReference(accountDetailGuest, (GuestReference) next));
                GuestReference guestReference = (GuestReference) next;
                if (guestReference != null && (guest = guestReference.getGuest()) != null) {
                    GuestIdReferences guestIdReferences = guest.getGuestIdReferences();
                    avatarMap.put(guestIdReferences != null ? guestIdReferences.getValue() : null, getAvatarUrl(guest.getAvatarId()));
                    return avatarMap;
                }
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.AvatarManager
    @NotNull
    public AvatarManager.AvatarEvent getGuestsAvatars(@Nullable RoomCheckInDetails roomCheckInDetails) {
        List<AccountDetailGuest> guests;
        AvatarManager.AvatarEvent avatarEvent = new AvatarManager.AvatarEvent();
        HashMap<String, String> map = new HashMap<>();
        if (roomCheckInDetails != null) {
            ChargeAccountDetails chargeAccountDetails = roomCheckInDetails.getChargeAccountDetails();
            if (chargeAccountDetails != null && (guests = chargeAccountDetails.getGuests()) != null) {
                for (AccountDetailGuest accountDetailGuest : guests) {
                    TravelPlanSegmentDetails travelPlanSegmentDetails = roomCheckInDetails.getTravelPlanSegmentDetails();
                    HashMap<String, String> mapMatchAccountDetailGuestAndGuestReference = matchAccountDetailGuestAndGuestReference(map, accountDetailGuest, travelPlanSegmentDetails != null ? travelPlanSegmentDetails.getAccommodation() : null);
                    if (mapMatchAccountDetailGuestAndGuestReference != null && !mapMatchAccountDetailGuestAndGuestReference.isEmpty()) {
                        map.putAll(mapMatchAccountDetailGuestAndGuestReference);
                    }
                }
            }
            avatarEvent.setResult(map);
        }
        return avatarEvent;
    }
}
