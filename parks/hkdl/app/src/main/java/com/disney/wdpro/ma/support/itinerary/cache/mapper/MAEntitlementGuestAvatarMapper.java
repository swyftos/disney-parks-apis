package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.itinerary.R;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAEntitlementGuest;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAGuest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MAEntitlementGuestAvatarMapper;", "", "<init>", "()V", "getEntitlementGuestDetails", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "entitlementGuests", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAEntitlementGuest;", "guests", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAGuest;", "avatars", "Lcom/disney/wdpro/facility/model/Avatar;", "getAvatarDbId", "", "id", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAEntitlementGuestAvatarMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAEntitlementGuestAvatarMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/MAEntitlementGuestAvatarMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1617#2,9:57\n1869#2:66\n295#2,2:67\n1870#2:71\n1626#2:72\n1#3:69\n1#3:70\n*S KotlinDebug\n*F\n+ 1 MAEntitlementGuestAvatarMapper.kt\ncom/disney/wdpro/ma/support/itinerary/cache/mapper/MAEntitlementGuestAvatarMapper\n*L\n18#1:57,9\n18#1:66\n20#1:67,2\n18#1:71\n18#1:72\n18#1:70\n*E\n"})
public final class MAEntitlementGuestAvatarMapper {
    @Inject
    public MAEntitlementGuestAvatarMapper() {
    }

    private final String getAvatarDbId(String id) {
        if (id != null) {
            return StringExtensionsKt.appendIfNotPresent(id, ";entityType=Avatar");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    public final List<MAEntitlementGuestDetails> getEntitlementGuestDetails(List<MAEntitlementGuest> entitlementGuests, List<MAGuest> guests, List<? extends Avatar> avatars) {
        Object next;
        String imageAvatar;
        Object next2;
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        if (entitlementGuests == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (MAEntitlementGuest mAEntitlementGuest : entitlementGuests) {
            String guestId = mAEntitlementGuest.getGuestId();
            MAEntitlementGuestDetails mAEntitlementGuestDetails = null;
            if (guestId != null) {
                if (guests != null) {
                    Iterator<T> it = guests.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((MAGuest) next).getGuestId(), guestId));
                    MAGuest mAGuest = (MAGuest) next;
                    if (mAGuest == null) {
                        mAEntitlementGuestDetails = null;
                    } else {
                        String avatarDbId = getAvatarDbId(mAGuest.getAvatarId());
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
                        String firstName = mAGuest.getFirstName();
                        String lastName = mAGuest.getLastName();
                        Integer mepSerialNumber = mAGuest.getMepSerialNumber();
                        String strValueOf = mepSerialNumber != null ? String.valueOf(mepSerialNumber.intValue()) : null;
                        Boolean active = mAGuest.getActive();
                        String planId = mAEntitlementGuest.getPlanId();
                        String bookingId = mAEntitlementGuest.getBookingId();
                        Boolean canModify = mAEntitlementGuest.getCanModify();
                        boolean zBooleanValue = canModify != null ? canModify.booleanValue() : false;
                        Boolean canCancel = mAEntitlementGuest.getCanCancel();
                        boolean zBooleanValue2 = canCancel != null ? canCancel.booleanValue() : false;
                        Integer usesRemaining = mAEntitlementGuest.getUsesRemaining();
                        Boolean boolIsOwner = mAEntitlementGuest.isOwner();
                        mAEntitlementGuestDetails = new MAEntitlementGuestDetails(guestId, firstName, lastName, strValueOf, active, mAImageUrl, planId, bookingId, zBooleanValue, zBooleanValue2, usesRemaining, boolIsOwner != null ? boolIsOwner.booleanValue() : false, null, null, null);
                    }
                } else {
                    mAEntitlementGuestDetails = null;
                }
            }
            if (mAEntitlementGuestDetails != null) {
                arrayList.add(mAEntitlementGuestDetails);
            }
        }
        return arrayList;
    }
}
