package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Accommodation;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccountDetailGuest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ExternalReference;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.Guest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestIdReferences;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GuestReference;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u000eJ2\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSource;", "avatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)V", "getGuestsAvatars", "", "", "accountDetailGuestList", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "accommodations", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Accommodation;", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarUrlByGuest", "Lkotlin/Pair;", "accountDetailGuest", "externalReferenceMatchesGuestIdReference", "", "guestReference", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "getAvatarUrl", "avatarId", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarRemoteDataSourceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarRemoteDataSourceImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSourceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1193#2,2:54\n1267#2,4:56\n1869#2,2:60\n*S KotlinDebug\n*F\n+ 1 AvatarRemoteDataSourceImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/datasource/remote/guest/AvatarRemoteDataSourceImpl\n*L\n17#1:54,2\n17#1:56,4\n27#1:60,2\n*E\n"})
public final class AvatarRemoteDataSourceImpl implements AvatarRemoteDataSource {

    @NotNull
    private static final String AVATAR_ENTITY_SUFFIX = ";entityType=Avatar";

    @NotNull
    private final AvatarApiClient avatarApiClient;
    public static final int $stable = 8;

    @Inject
    public AvatarRemoteDataSourceImpl(@NotNull AvatarApiClient avatarApiClient) {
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

    private final Pair<String, String> getAvatarUrlByGuest(AccountDetailGuest accountDetailGuest, List<? extends Accommodation> accommodations) {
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
                    return TuplesKt.to(guestIdReferences != null ? guestIdReferences.getValue() : null, getAvatarUrl(guest.getAvatarId()));
                }
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.remote.guest.AvatarRemoteDataSource
    @Nullable
    public Object getGuestsAvatars(@Nullable List<? extends AccountDetailGuest> list, @Nullable List<? extends Accommodation> list2, @NotNull Continuation<? super Map<String, String>> continuation) {
        if (list == null) {
            return null;
        }
        List<? extends AccountDetailGuest> list3 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair<String, String> avatarUrlByGuest = getAvatarUrlByGuest((AccountDetailGuest) it.next(), list2);
            Pair pair = TuplesKt.to(avatarUrlByGuest != null ? (String) avatarUrlByGuest.getFirst() : null, avatarUrlByGuest != null ? (String) avatarUrlByGuest.getSecond() : null);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
