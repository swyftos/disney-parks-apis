package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.itinerary_cache.model.contract.LineEntitlementDetailContract;
import com.disney.wdpro.ma.detail.domain.R;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper;", "", "avatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)V", "invoke", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "entitlement", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "getAvatarDbId", "", "id", "getAvatars", "Lcom/disney/wdpro/facility/model/Avatar;", "Companion", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nWdwGuestToEntitlementGuestDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WdwGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1617#2,9:77\n1869#2:86\n295#2,2:87\n1870#2:91\n1626#2:92\n1563#2:93\n1634#2,3:94\n774#2:97\n865#2,2:98\n1#3:89\n1#3:90\n*S KotlinDebug\n*F\n+ 1 WdwGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/WdwGuestToEntitlementGuestDetailsMapper\n*L\n26#1:77,9\n26#1:86\n28#1:87,2\n26#1:91\n26#1:92\n65#1:93\n65#1:94,3\n67#1:97\n67#1:98,2\n26#1:90\n*E\n"})
public final class WdwGuestToEntitlementGuestDetailsMapper {

    @NotNull
    private static final String GUEST_ID_TYPE_SUFFIX = ";type=xid";

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @Inject
    public WdwGuestToEntitlementGuestDetailsMapper(@NotNull AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        this.avatarApiClient = avatarApiClient;
    }

    private final String getAvatarDbId(String id) {
        if (id != null) {
            return StringExtensionsKt.appendIfNotPresent(id, ";entityType=Avatar");
        }
        return null;
    }

    private final List<Avatar> getAvatars(LineEntitlementDetailContract entitlement) {
        List listEmptyList;
        List guests = entitlement.getGuests();
        List list = guests;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (guests != null) {
            List list2 = guests;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((Guest) it.next()).getAvatarId() + ";entityType=Avatar");
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List entries = this.avatarApiClient.retrieveAvatarsByMediaSync(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE).getEntries();
        Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (listEmptyList.contains(((Avatar) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    @NotNull
    public final List<EntitlementGuestDetails> invoke(@NotNull LineEntitlementDetailContract entitlement) {
        Object next;
        String imageAvatar;
        Object next2;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        List guests = entitlement.getGuests();
        List<Avatar> avatars = getAvatars(entitlement);
        if (guests != null) {
            List<Guest> list = guests;
            ArrayList arrayList = new ArrayList();
            for (Guest guest : list) {
                String xid = guest.getXid();
                EntitlementGuestDetails entitlementGuestDetails = null;
                if (xid != null) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((Guest) next).getXid(), xid));
                    Guest guest2 = (Guest) next;
                    if (guest2 != null) {
                        String avatarDbId = getAvatarDbId(guest2.getAvatarId());
                        if (avatarDbId != null) {
                            Iterator<T> it2 = avatars.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                            } while (!Intrinsics.areEqual(((Avatar) next2).getId(), avatarDbId));
                            Avatar avatar = (Avatar) next2;
                            if (avatar != null) {
                                imageAvatar = avatar.getImageAvatar();
                            } else {
                                imageAvatar = null;
                            }
                        } else {
                            imageAvatar = null;
                        }
                        MAImageAssetType.MAImageUrl mAImageUrl = imageAvatar != null ? new MAImageAssetType.MAImageUrl(imageAvatar, Integer.valueOf(R.drawable.avatar_placeholder), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null) : new MAImageAssetType.MAResourceImage(R.drawable.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null);
                        String loggedInGuestId = entitlement.getLoggedInGuestId();
                        boolean z = loggedInGuestId != null && Intrinsics.areEqual(guest2.getXid(), StringsKt.removeSuffix(loggedInGuestId, GUEST_ID_TYPE_SUFFIX));
                        String firstName = guest2.getFirstName();
                        String lastName = guest2.getLastName();
                        String mepSerialNumber = guest2.getMepSerialNumber();
                        Boolean boolValueOf = Boolean.valueOf(z);
                        String entitlementId = guest.getEntitlementId();
                        Boolean modifiable = entitlement.getModifiable();
                        boolean zBooleanValue = modifiable != null ? modifiable.booleanValue() : false;
                        Boolean cancellable = entitlement.getCancellable();
                        boolean zBooleanValue2 = cancellable != null ? cancellable.booleanValue() : false;
                        Integer numValueOf = Integer.valueOf(guest.getRedemptionsRemaining());
                        String xid2 = guest.getXid();
                        String ownerId = entitlement.getOwnerId();
                        entitlementGuestDetails = new EntitlementGuestDetails(xid, firstName, lastName, mepSerialNumber, boolValueOf, mAImageUrl, entitlementId, zBooleanValue, zBooleanValue2, numValueOf, Intrinsics.areEqual(xid2, ownerId != null ? StringsKt.removeSuffix(ownerId, GUEST_ID_TYPE_SUFFIX) : null) && (entitlement.getKind() == LineEntitlementKind.DAS || entitlement.getKind() == LineEntitlementKind.FDS), guest.isRegistered());
                    }
                }
                if (entitlementGuestDetails != null) {
                    arrayList.add(entitlementGuestDetails);
                }
            }
            List<EntitlementGuestDetails> listSortedWith = CollectionsKt.sortedWith(arrayList, EntitlementGuestDetails.INSTANCE.getWdwComparator());
            if (listSortedWith != null) {
                return listSortedWith;
            }
        }
        return CollectionsKt.emptyList();
    }
}
