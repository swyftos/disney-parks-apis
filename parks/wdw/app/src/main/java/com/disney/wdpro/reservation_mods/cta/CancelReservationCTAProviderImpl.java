package com.disney.wdpro.reservation_mods.cta;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservation_mods.utils.CancelReservationAnalyticsUtils;
import com.disney.wdpro.reservation_mods.utils.CancelReservationNewRelicUtils;
import com.disney.wdpro.reservation_mods.utils.DateTimeUtils;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import im0.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import oo.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ,2\u00020\u0001:\u0001,BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\u0017J\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProviderImpl;", "Lcom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/Vendomatic;", "vendomatic", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lim0/a;", "Loo/m;", "facilityRepository", "Lcom/disney/wdpro/reservation_mods/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;", "newRelicUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/Vendomatic;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lim0/a;Lcom/disney/wdpro/reservation_mods/utils/DateTimeUtils;Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "isDisneyOwned", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "isLoggedInUserAdult", "()Z", "", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "accommodations", "isCurrentGuestPartOfReservation", "(Ljava/util/List;)Z", "isAnyAccommodationNotBooked", "isAnyReservationRoomOnly", "isUserPrimaryGuest", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/Vendomatic;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lim0/a;", "Lcom/disney/wdpro/reservation_mods/utils/DateTimeUtils;", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancelReservationCTAProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelReservationCTAProviderImpl.kt\ncom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1563#2:145\n1634#2,3:146\n774#2:149\n865#2,2:150\n1761#2,3:152\n774#2:155\n865#2,2:156\n295#2,2:158\n*S KotlinDebug\n*F\n+ 1 CancelReservationCTAProviderImpl.kt\ncom/disney/wdpro/reservation_mods/cta/CancelReservationCTAProviderImpl\n*L\n101#1:145\n101#1:146,3\n101#1:149\n101#1:150,2\n114#1:152,3\n128#1:155\n128#1:156,2\n134#1:158,2\n*E\n"})
public final class CancelReservationCTAProviderImpl implements CancelReservationCTAProvider {

    @NotNull
    public static final String ACCOMMODATION_CHECKED_IN = "Checked In";

    @NotNull
    public static final String ACCOMMODATION_CHECKED_OUT = "Past Visit";

    @NotNull
    public static final String ACCOMMODATION_CHECKING_IN = "Checking In";

    @NotNull
    public static final String OWNER_ROLE = "OWNER";

    @NotNull
    private final CancelReservationAnalyticsUtils analyticsUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final a<m> facilityRepository;

    @NotNull
    private final CancelReservationNewRelicUtils newRelicUtils;

    @NotNull
    private final Vendomatic vendomatic;

    @Inject
    public CancelReservationCTAProviderImpl(@NotNull Context context, @NotNull Vendomatic vendomatic, @NotNull AuthenticationManager authenticationManager, @NotNull a<m> aVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils, @NotNull CancelReservationNewRelicUtils cancelReservationNewRelicUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(aVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(cancelReservationAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(cancelReservationNewRelicUtils, "newRelicUtils");
        this.context = context;
        this.vendomatic = vendomatic;
        this.authenticationManager = authenticationManager;
        this.facilityRepository = aVar;
        this.dateTimeUtils = dateTimeUtils;
        this.analyticsUtils = cancelReservationAnalyticsUtils;
        this.newRelicUtils = cancelReservationNewRelicUtils;
    }

    private final boolean isAnyAccommodationNotBooked(List<? extends Accommodation> accommodations) {
        if (accommodations.isEmpty()) {
            return false;
        }
        List<? extends Accommodation> list = accommodations;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (Accommodation accommodation : list) {
            if (StringsKt.equals(ACCOMMODATION_CHECKED_IN, accommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_CHECKED_OUT, accommodation.getStatus(), true) || StringsKt.equals(ACCOMMODATION_CHECKING_IN, accommodation.getStatus(), true)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isAnyReservationRoomOnly(List<? extends Accommodation> accommodations) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : accommodations) {
            Accommodation accommodation = (Accommodation) obj;
            if (accommodation.getPackageEntitlement() != null ? accommodation.getPackageEntitlement().isRoomOnly() : false) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    private final boolean isCurrentGuestPartOfReservation(List<? extends Accommodation> accommodations) {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null && !TextUtils.isEmpty(userMinimumProfile.getXid()) && !accommodations.isEmpty()) {
            List<? extends Accommodation> list = accommodations;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Accommodation) it.next()).getGuests());
            }
            List listFlatten = CollectionsKt.flatten(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listFlatten) {
                if (StringsKt.equals(userMinimumProfile.getXid(), ((Guest) obj).getXid(), true)) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final boolean isDisneyOwned(ResortItem resortItem) {
        Facility facilityFindWithId = ((m) this.facilityRepository.get()).findWithId(resortItem.getFacilityId());
        return facilityFindWithId != null && facilityFindWithId.hasDisneyOwned();
    }

    private final boolean isLoggedInUserAdult() {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        return this.authenticationManager.isUserAuthenticated() && userMinimumProfile != null && userMinimumProfile.isAdult();
    }

    private final boolean isUserPrimaryGuest(ResortItem resortItem) {
        Object next;
        List roles;
        List guests = resortItem.getGuests();
        Intrinsics.checkNotNullExpressionValue(guests, "getGuests(...)");
        Iterator it = guests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Guest) next).getSwid(), this.authenticationManager.getUserSwid()));
        Guest guest = (Guest) next;
        if (guest == null || (roles = guest.getRoles()) == null) {
            return false;
        }
        return roles.contains(OWNER_ROLE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    @Override // com.disney.wdpro.reservation_mods.cta.CancelReservationCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortItem resortItem) {
        boolean z;
        List<j> listEmptyList = CollectionsKt.emptyList();
        if (resortItem != null) {
            if (this.vendomatic.isCancelReservationEnabled() && isDisneyOwned(resortItem) && isLoggedInUserAdult()) {
                List<? extends Accommodation> accommodations = resortItem.getAccommodations();
                Intrinsics.checkNotNullExpressionValue(accommodations, "getAccommodations(...)");
                if (isCurrentGuestPartOfReservation(accommodations)) {
                    List<? extends Accommodation> accommodations2 = resortItem.getAccommodations();
                    Intrinsics.checkNotNullExpressionValue(accommodations2, "getAccommodations(...)");
                    if (isAnyAccommodationNotBooked(accommodations2)) {
                        z = false;
                    } else {
                        List<? extends Accommodation> accommodations3 = resortItem.getAccommodations();
                        Intrinsics.checkNotNullExpressionValue(accommodations3, "getAccommodations(...)");
                        if (isAnyReservationRoomOnly(accommodations3) && isUserPrimaryGuest(resortItem) && !this.dateTimeUtils.isExpiredReservation(resortItem)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                CancelReservationCTA cancelReservationCTA = new CancelReservationCTA(this.context, this.analyticsUtils, resortItem);
                this.analyticsUtils.trackCancelReservationCTAButtonVisibility(resortItem);
                listEmptyList = CollectionsKt.listOf(cancelReservationCTA);
            }
            CancelReservationNewRelicUtils cancelReservationNewRelicUtils = this.newRelicUtils;
            String userSwid = this.authenticationManager.getUserSwid();
            String reservationNumber = resortItem.getReservationNumber();
            boolean zIsDisneyOwned = isDisneyOwned(resortItem);
            boolean zIsUserPrimaryGuest = isUserPrimaryGuest(resortItem);
            boolean zIsLoggedInUserAdult = isLoggedInUserAdult();
            List<? extends Accommodation> accommodations4 = resortItem.getAccommodations();
            Intrinsics.checkNotNullExpressionValue(accommodations4, "getAccommodations(...)");
            boolean zIsCurrentGuestPartOfReservation = isCurrentGuestPartOfReservation(accommodations4);
            List<? extends Accommodation> accommodations5 = resortItem.getAccommodations();
            Intrinsics.checkNotNullExpressionValue(accommodations5, "getAccommodations(...)");
            boolean zIsAnyAccommodationNotBooked = isAnyAccommodationNotBooked(accommodations5);
            List<? extends Accommodation> accommodations6 = resortItem.getAccommodations();
            Intrinsics.checkNotNullExpressionValue(accommodations6, "getAccommodations(...)");
            cancelReservationNewRelicUtils.trackCancelReservationEvent(userSwid, reservationNumber, zIsDisneyOwned, zIsUserPrimaryGuest, zIsLoggedInUserAdult, zIsCurrentGuestPartOfReservation, z, zIsAnyAccommodationNotBooked, isAnyReservationRoomOnly(accommodations6), !this.dateTimeUtils.isExpiredReservation(resortItem));
        }
        return listEmptyList;
    }
}
