package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\n\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0093\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u00020'2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "Ljava/io/Serializable;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "facilityId", "name", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "endDateTime", "Ljava/util/Date;", "startDateTime", "accommodations", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "olciEligibility", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", EventConstantsKt.CHECK_IN_STATUS, "ownerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "getReservationNumber", "()Ljava/lang/String;", "getFacilityId", "getName", "getConfirmationNumber", "getEndDateTime", "()Ljava/util/Date;", "getStartDateTime", "getAccommodations", "()Ljava/util/List;", "getOlciEligibility", "()Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "getStatus", "getOwnerId", "getHotelCode", "isGuestInParty", "", "guestXid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyResortItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyResortItem.kt\ncom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1761#2,2:75\n1761#2,3:77\n1763#2:80\n*S KotlinDebug\n*F\n+ 1 DisneyResortItem.kt\ncom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem\n*L\n27#1:75,2\n28#1:77,3\n27#1:80\n*E\n"})
public /* data */ class DisneyResortItem implements Serializable {

    @Nullable
    private final List<DisneyAccommodation> accommodations;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final Date endDateTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String name;

    @Nullable
    private final DisneyOlciEligibility olciEligibility;

    @Nullable
    private final String ownerId;

    @Nullable
    private final String reservationNumber;

    @Nullable
    private final ResortItem resortItem;

    @Nullable
    private final Date startDateTime;

    @Nullable
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public DisneyResortItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Date date, @Nullable Date date2, @Nullable List<? extends DisneyAccommodation> list, @Nullable DisneyOlciEligibility disneyOlciEligibility, @Nullable ResortItem resortItem, @Nullable String str5, @Nullable String str6) {
        this.reservationNumber = str;
        this.facilityId = str2;
        this.name = str3;
        this.confirmationNumber = str4;
        this.endDateTime = date;
        this.startDateTime = date2;
        this.accommodations = list;
        this.olciEligibility = disneyOlciEligibility;
        this.resortItem = resortItem;
        this.status = str5;
        this.ownerId = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisneyResortItem copy$default(DisneyResortItem disneyResortItem, String str, String str2, String str3, String str4, Date date, Date date2, List list, DisneyOlciEligibility disneyOlciEligibility, ResortItem resortItem, String str5, String str6, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = disneyResortItem.getReservationNumber();
        }
        if ((i & 2) != 0) {
            str2 = disneyResortItem.getFacilityId();
        }
        if ((i & 4) != 0) {
            str3 = disneyResortItem.getName();
        }
        if ((i & 8) != 0) {
            str4 = disneyResortItem.getConfirmationNumber();
        }
        if ((i & 16) != 0) {
            date = disneyResortItem.getEndDateTime();
        }
        if ((i & 32) != 0) {
            date2 = disneyResortItem.getStartDateTime();
        }
        if ((i & 64) != 0) {
            list = disneyResortItem.getAccommodations();
        }
        if ((i & 128) != 0) {
            disneyOlciEligibility = disneyResortItem.getOlciEligibility();
        }
        if ((i & 256) != 0) {
            resortItem = disneyResortItem.getResortItem();
        }
        if ((i & 512) != 0) {
            str5 = disneyResortItem.getStatus();
        }
        if ((i & 1024) != 0) {
            str6 = disneyResortItem.getOwnerId();
        }
        String str7 = str5;
        String str8 = str6;
        DisneyOlciEligibility disneyOlciEligibility2 = disneyOlciEligibility;
        ResortItem resortItem2 = resortItem;
        Date date3 = date2;
        List list2 = list;
        Date date4 = date;
        String str9 = str3;
        return disneyResortItem.copy(str, str2, str9, str4, date4, date3, list2, disneyOlciEligibility2, resortItem2, str7, str8);
    }

    @Nullable
    public final String component1() {
        return getReservationNumber();
    }

    @Nullable
    public final String component10() {
        return getStatus();
    }

    @Nullable
    public final String component11() {
        return getOwnerId();
    }

    @Nullable
    public final String component2() {
        return getFacilityId();
    }

    @Nullable
    public final String component3() {
        return getName();
    }

    @Nullable
    public final String component4() {
        return getConfirmationNumber();
    }

    @Nullable
    public final Date component5() {
        return getEndDateTime();
    }

    @Nullable
    public final Date component6() {
        return getStartDateTime();
    }

    @Nullable
    public final List<DisneyAccommodation> component7() {
        return getAccommodations();
    }

    @Nullable
    public final DisneyOlciEligibility component8() {
        return getOlciEligibility();
    }

    @Nullable
    public final ResortItem component9() {
        return getResortItem();
    }

    @NotNull
    public final DisneyResortItem copy(@Nullable String reservationNumber, @Nullable String facilityId, @Nullable String name, @Nullable String confirmationNumber, @Nullable Date endDateTime, @Nullable Date startDateTime, @Nullable List<? extends DisneyAccommodation> accommodations, @Nullable DisneyOlciEligibility olciEligibility, @Nullable ResortItem resortItem, @Nullable String status, @Nullable String ownerId) {
        return new DisneyResortItem(reservationNumber, facilityId, name, confirmationNumber, endDateTime, startDateTime, accommodations, olciEligibility, resortItem, status, ownerId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyResortItem)) {
            return false;
        }
        DisneyResortItem disneyResortItem = (DisneyResortItem) other;
        return Intrinsics.areEqual(getReservationNumber(), disneyResortItem.getReservationNumber()) && Intrinsics.areEqual(getFacilityId(), disneyResortItem.getFacilityId()) && Intrinsics.areEqual(getName(), disneyResortItem.getName()) && Intrinsics.areEqual(getConfirmationNumber(), disneyResortItem.getConfirmationNumber()) && Intrinsics.areEqual(getEndDateTime(), disneyResortItem.getEndDateTime()) && Intrinsics.areEqual(getStartDateTime(), disneyResortItem.getStartDateTime()) && Intrinsics.areEqual(getAccommodations(), disneyResortItem.getAccommodations()) && Intrinsics.areEqual(getOlciEligibility(), disneyResortItem.getOlciEligibility()) && Intrinsics.areEqual(getResortItem(), disneyResortItem.getResortItem()) && Intrinsics.areEqual(getStatus(), disneyResortItem.getStatus()) && Intrinsics.areEqual(getOwnerId(), disneyResortItem.getOwnerId());
    }

    @Nullable
    public List<DisneyAccommodation> getAccommodations() {
        return this.accommodations;
    }

    @Nullable
    public String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public Date getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public String getHotelCode() {
        DisneyAccommodation disneyAccommodation;
        List<DisneyAccommodation> accommodations = getAccommodations();
        if (accommodations == null || (disneyAccommodation = (DisneyAccommodation) CollectionsKt.firstOrNull(accommodations)) == null) {
            return null;
        }
        return disneyAccommodation.getCode();
    }

    @Nullable
    public String getName() {
        return this.name;
    }

    @Nullable
    public DisneyOlciEligibility getOlciEligibility() {
        return this.olciEligibility;
    }

    @Nullable
    public String getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    @Nullable
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    @Nullable
    public Date getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return ((((((((((((((((((((getReservationNumber() == null ? 0 : getReservationNumber().hashCode()) * 31) + (getFacilityId() == null ? 0 : getFacilityId().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (getConfirmationNumber() == null ? 0 : getConfirmationNumber().hashCode())) * 31) + (getEndDateTime() == null ? 0 : getEndDateTime().hashCode())) * 31) + (getStartDateTime() == null ? 0 : getStartDateTime().hashCode())) * 31) + (getAccommodations() == null ? 0 : getAccommodations().hashCode())) * 31) + (getOlciEligibility() == null ? 0 : getOlciEligibility().hashCode())) * 31) + (getResortItem() == null ? 0 : getResortItem().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getOwnerId() != null ? getOwnerId().hashCode() : 0);
    }

    public boolean isGuestInParty(@Nullable String guestXid) {
        List<DisneyAccommodation> accommodations = getAccommodations();
        if (accommodations != null) {
            List<DisneyAccommodation> list = accommodations;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Guest> guests = ((DisneyAccommodation) it.next()).getGuests();
                if (guests != null) {
                    List<Guest> list2 = guests;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(((Guest) it2.next()).getXid(), guestXid)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "DisneyResortItem(reservationNumber=" + getReservationNumber() + ", facilityId=" + getFacilityId() + ", name=" + getName() + ", confirmationNumber=" + getConfirmationNumber() + ", endDateTime=" + getEndDateTime() + ", startDateTime=" + getStartDateTime() + ", accommodations=" + getAccommodations() + ", olciEligibility=" + getOlciEligibility() + ", resortItem=" + getResortItem() + ", status=" + getStatus() + ", ownerId=" + getOwnerId() + ")";
    }

    public /* synthetic */ DisneyResortItem(String str, String str2, String str3, String str4, Date date, Date date2, List list, DisneyOlciEligibility disneyOlciEligibility, ResortItem resortItem, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, date, date2, list, disneyOlciEligibility, (i & 256) != 0 ? null : resortItem, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6);
    }
}
