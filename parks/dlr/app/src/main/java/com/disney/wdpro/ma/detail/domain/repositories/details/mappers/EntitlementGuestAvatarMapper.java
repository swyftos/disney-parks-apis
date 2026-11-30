package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.detail.domain.R;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.services.models.Entitlement;
import com.disney.wdpro.ma.detail.services.models.EntitlementGuest;
import com.disney.wdpro.ma.detail.services.models.Guest;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementGuestAvatarMapper;", "", "<init>", "()V", "getEntitlementGuestDetails", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "entitlement", "Lcom/disney/wdpro/ma/detail/services/models/Entitlement;", "guests", "Lcom/disney/wdpro/ma/detail/services/models/Guest;", "avatars", "Lcom/disney/wdpro/facility/model/Avatar;", "getAvatarDbId", "", "id", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementGuestAvatarMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementGuestAvatarMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementGuestAvatarMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1617#2,9:51\n1869#2:60\n295#2,2:61\n1870#2:65\n1626#2:66\n1#3:63\n1#3:64\n*S KotlinDebug\n*F\n+ 1 EntitlementGuestAvatarMapper.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/mappers/EntitlementGuestAvatarMapper\n*L\n18#1:51,9\n18#1:60\n20#1:61,2\n18#1:65\n18#1:66\n18#1:64\n*E\n"})
public final class EntitlementGuestAvatarMapper {
    @Inject
    public EntitlementGuestAvatarMapper() {
    }

    private final String getAvatarDbId(String id) {
        if (id != null) {
            return StringExtensionsKt.appendIfNotPresent(id, ";entityType=Avatar");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    @NotNull
    public final List<EntitlementGuestDetails> getEntitlementGuestDetails(@NotNull Entitlement entitlement, @Nullable List<Guest> guests, @NotNull List<? extends Avatar> avatars) {
        Object next;
        String imageAvatar;
        Object next2;
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        List<EntitlementGuest> guests2 = entitlement.getGuests();
        if (guests2 == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (EntitlementGuest entitlementGuest : guests2) {
            String xid = entitlementGuest.getXid();
            EntitlementGuestDetails entitlementGuestDetails = null;
            if (xid != null) {
                if (guests != null) {
                    Iterator<T> it = guests.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((Guest) next).getXid(), xid));
                    Guest guest = (Guest) next;
                    if (guest == null) {
                        entitlementGuestDetails = null;
                    } else {
                        String avatarDbId = getAvatarDbId(guest.getAvatarId());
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
                        String firstName = guest.getFirstName();
                        String lastName = guest.getLastName();
                        Integer mepSerialNumber = guest.getMepSerialNumber();
                        String strValueOf = mepSerialNumber != null ? String.valueOf(mepSerialNumber.intValue()) : null;
                        Boolean active = guest.getActive();
                        String entitlementId = entitlementGuest.getEntitlementId();
                        Boolean canModify = entitlementGuest.getCanModify();
                        boolean zBooleanValue = canModify != null ? canModify.booleanValue() : false;
                        Boolean canCancel = entitlementGuest.getCanCancel();
                        entitlementGuestDetails = new EntitlementGuestDetails(xid, firstName, lastName, strValueOf, active, mAImageUrl, entitlementId, zBooleanValue, canCancel != null ? canCancel.booleanValue() : false, entitlementGuest.getUsesRemaining(), false, false, 3072, null);
                    }
                } else {
                    entitlementGuestDetails = null;
                }
            }
            if (entitlementGuestDetails != null) {
                arrayList.add(entitlementGuestDetails);
            }
        }
        return arrayList;
    }
}
