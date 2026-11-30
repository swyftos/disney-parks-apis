package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.itinerary.R;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.constant.MAItineraryConstants;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.service.model.itinerary.Guest;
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
import ov.a;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;", "", "Lov/a;", "avatarApiClient", "<init>", "(Lov/a;)V", "", "id", "getAvatarDbId", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "Lcom/disney/wdpro/facility/model/Avatar;", "getAvatars", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;", "entitlementInfo", "entitlementGuests", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "invoke", "(Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;Ljava/util/List;)Ljava/util/List;", "Lov/a;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWdwGuestToEntitlementGuestDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WdwGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1617#2,9:77\n1869#2:86\n295#2,2:87\n1870#2:91\n1626#2:92\n1563#2:93\n1634#2,3:94\n774#2:97\n865#2,2:98\n1#3:89\n1#3:90\n*S KotlinDebug\n*F\n+ 1 WdwGuestToEntitlementGuestDetailsMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper\n*L\n26#1:77,9\n26#1:86\n28#1:87,2\n26#1:91\n26#1:92\n68#1:93\n68#1:94,3\n70#1:97\n70#1:98,2\n26#1:90\n*E\n"})
public final class WdwGuestToEntitlementGuestDetailsMapper {
    private final a avatarApiClient;

    @Inject
    public WdwGuestToEntitlementGuestDetailsMapper(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "avatarApiClient");
        this.avatarApiClient = aVar;
    }

    private final String getAvatarDbId(String id) {
        if (id != null) {
            return StringExtensionsKt.appendIfNotPresent(id, ";entityType=Avatar");
        }
        return null;
    }

    private final List<Avatar> getAvatars(List<? extends Guest> guests) {
        List listEmptyList;
        List<? extends Guest> list = guests;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (guests != null) {
            List<? extends Guest> list2 = guests;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((Guest) it.next()).getAvatarId() + ";entityType=Avatar");
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List entries = this.avatarApiClient.a(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE).getEntries();
        Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (listEmptyList.contains(((Avatar) obj).getId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    public final List<MAEntitlementGuestDetails> invoke(MAAbbreviatedEntitlementInfo entitlementInfo, List<? extends Guest> entitlementGuests) {
        Object next;
        String imageAvatar;
        Object next2;
        Intrinsics.checkNotNullParameter(entitlementInfo, "entitlementInfo");
        List<Avatar> avatars = getAvatars(entitlementGuests);
        if (entitlementGuests != null) {
            List<? extends Guest> list = entitlementGuests;
            ArrayList arrayList = new ArrayList();
            for (Guest guest : list) {
                String xid = guest.getXid();
                Object mAEntitlementGuestDetails = null;
                if (xid != null) {
                    Iterator<T> it = list.iterator();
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
                        MAImageAssetType.MAImageUrl mAImageUrl = imageAvatar != null ? new MAImageAssetType.MAImageUrl(imageAvatar, Integer.valueOf(R.drawable.ma_avatar_placeholder), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null) : new MAImageAssetType.MAResourceImage(R.drawable.ma_avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null);
                        String loggedInGuestId = entitlementInfo.getLoggedInGuestId();
                        boolean z = loggedInGuestId != null && Intrinsics.areEqual(guest2.getXid(), StringsKt.removeSuffix(loggedInGuestId, MAItineraryConstants.GUEST_ID_TYPE_SUFFIX));
                        String xid2 = guest2.getXid();
                        String ownerId = entitlementInfo.getOwnerId();
                        mAEntitlementGuestDetails = new MAEntitlementGuestDetails(xid, guest2.getFirstName(), guest2.getLastName(), guest2.getMepSerialNumber(), Boolean.valueOf(z), mAImageUrl, guest.getEntitlementId(), guest.getBookingId(), guest.isModifiable(), entitlementInfo.getCancelable(), Integer.valueOf(guest.getRedemptionsRemaining()), Intrinsics.areEqual(xid2, ownerId != null ? StringsKt.removeSuffix(ownerId, MAItineraryConstants.GUEST_ID_TYPE_SUFFIX) : null), null, guest2.getOrderId(), guest2.getItemId());
                    }
                }
                if (mAEntitlementGuestDetails != null) {
                    arrayList.add(mAEntitlementGuestDetails);
                }
            }
            List<MAEntitlementGuestDetails> listSortedWith = CollectionsKt.sortedWith(arrayList, MAEntitlementGuestDetails.INSTANCE.getWdwComparator());
            if (listSortedWith != null) {
                return listSortedWith;
            }
        }
        return CollectionsKt.emptyList();
    }
}
