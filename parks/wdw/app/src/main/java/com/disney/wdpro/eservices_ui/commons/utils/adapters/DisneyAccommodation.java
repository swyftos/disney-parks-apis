package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.PartyMix;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J{\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00062"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyAccommodation;", "Ljava/io/Serializable;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "facilityId", "arrivalDateTime", "Ljava/util/Date;", "departureDateTime", EventConstantsKt.CHECK_IN_STATUS, "room", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyRoom;", "partyMix", "Lcom/disney/wdpro/service/model/itinerary/PartyMix;", CheckInServiceConstantsKt.PATH_GUESTS, "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", CheckInServiceConstantsKt.PROPERTY_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyRoom;Lcom/disney/wdpro/service/model/itinerary/PartyMix;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getFacilityId", "getArrivalDateTime", "()Ljava/util/Date;", "getDepartureDateTime", "getStatus", "getRoom", "()Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyRoom;", "getPartyMix", "()Lcom/disney/wdpro/service/model/itinerary/PartyMix;", "getGuests", "()Ljava/util/List;", "getCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DisneyAccommodation implements Serializable {

    @Nullable
    private final Date arrivalDateTime;

    @Nullable
    private final String code;

    @Nullable
    private final Date departureDateTime;

    @Nullable
    private final String facilityId;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String id;

    @Nullable
    private final PartyMix partyMix;

    @Nullable
    private final DisneyRoom room;

    @Nullable
    private final String status;

    public DisneyAccommodation(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @Nullable String str3, @Nullable DisneyRoom disneyRoom, @Nullable PartyMix partyMix, @Nullable List<? extends Guest> list, @Nullable String str4) {
        this.id = str;
        this.facilityId = str2;
        this.arrivalDateTime = date;
        this.departureDateTime = date2;
        this.status = str3;
        this.room = disneyRoom;
        this.partyMix = partyMix;
        this.guests = list;
        this.code = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisneyAccommodation copy$default(DisneyAccommodation disneyAccommodation, String str, String str2, Date date, Date date2, String str3, DisneyRoom disneyRoom, PartyMix partyMix, List list, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = disneyAccommodation.getId();
        }
        if ((i & 2) != 0) {
            str2 = disneyAccommodation.getFacilityId();
        }
        if ((i & 4) != 0) {
            date = disneyAccommodation.getArrivalDateTime();
        }
        if ((i & 8) != 0) {
            date2 = disneyAccommodation.getDepartureDateTime();
        }
        if ((i & 16) != 0) {
            str3 = disneyAccommodation.getStatus();
        }
        if ((i & 32) != 0) {
            disneyRoom = disneyAccommodation.getRoom();
        }
        if ((i & 64) != 0) {
            partyMix = disneyAccommodation.getPartyMix();
        }
        if ((i & 128) != 0) {
            list = disneyAccommodation.getGuests();
        }
        if ((i & 256) != 0) {
            str4 = disneyAccommodation.getCode();
        }
        List list2 = list;
        String str5 = str4;
        DisneyRoom disneyRoom2 = disneyRoom;
        PartyMix partyMix2 = partyMix;
        String str6 = str3;
        Date date3 = date;
        return disneyAccommodation.copy(str, str2, date3, date2, str6, disneyRoom2, partyMix2, list2, str5);
    }

    @Nullable
    public final String component1() {
        return getId();
    }

    @Nullable
    public final String component2() {
        return getFacilityId();
    }

    @Nullable
    public final Date component3() {
        return getArrivalDateTime();
    }

    @Nullable
    public final Date component4() {
        return getDepartureDateTime();
    }

    @Nullable
    public final String component5() {
        return getStatus();
    }

    @Nullable
    public final DisneyRoom component6() {
        return getRoom();
    }

    @Nullable
    public final PartyMix component7() {
        return getPartyMix();
    }

    @Nullable
    public final List<Guest> component8() {
        return getGuests();
    }

    @Nullable
    public final String component9() {
        return getCode();
    }

    @NotNull
    public final DisneyAccommodation copy(@Nullable String id, @Nullable String facilityId, @Nullable Date arrivalDateTime, @Nullable Date departureDateTime, @Nullable String status, @Nullable DisneyRoom room, @Nullable PartyMix partyMix, @Nullable List<? extends Guest> guests, @Nullable String code) {
        return new DisneyAccommodation(id, facilityId, arrivalDateTime, departureDateTime, status, room, partyMix, guests, code);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyAccommodation)) {
            return false;
        }
        DisneyAccommodation disneyAccommodation = (DisneyAccommodation) other;
        return Intrinsics.areEqual(getId(), disneyAccommodation.getId()) && Intrinsics.areEqual(getFacilityId(), disneyAccommodation.getFacilityId()) && Intrinsics.areEqual(getArrivalDateTime(), disneyAccommodation.getArrivalDateTime()) && Intrinsics.areEqual(getDepartureDateTime(), disneyAccommodation.getDepartureDateTime()) && Intrinsics.areEqual(getStatus(), disneyAccommodation.getStatus()) && Intrinsics.areEqual(getRoom(), disneyAccommodation.getRoom()) && Intrinsics.areEqual(getPartyMix(), disneyAccommodation.getPartyMix()) && Intrinsics.areEqual(getGuests(), disneyAccommodation.getGuests()) && Intrinsics.areEqual(getCode(), disneyAccommodation.getCode());
    }

    @Nullable
    public Date getArrivalDateTime() {
        return this.arrivalDateTime;
    }

    @Nullable
    public String getCode() {
        return this.code;
    }

    @Nullable
    public Date getDepartureDateTime() {
        return this.departureDateTime;
    }

    @Nullable
    public String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public PartyMix getPartyMix() {
        return this.partyMix;
    }

    @Nullable
    public DisneyRoom getRoom() {
        return this.room;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return ((((((((((((((((getId() == null ? 0 : getId().hashCode()) * 31) + (getFacilityId() == null ? 0 : getFacilityId().hashCode())) * 31) + (getArrivalDateTime() == null ? 0 : getArrivalDateTime().hashCode())) * 31) + (getDepartureDateTime() == null ? 0 : getDepartureDateTime().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31) + (getRoom() == null ? 0 : getRoom().hashCode())) * 31) + (getPartyMix() == null ? 0 : getPartyMix().hashCode())) * 31) + (getGuests() == null ? 0 : getGuests().hashCode())) * 31) + (getCode() != null ? getCode().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DisneyAccommodation(id=" + getId() + ", facilityId=" + getFacilityId() + ", arrivalDateTime=" + getArrivalDateTime() + ", departureDateTime=" + getDepartureDateTime() + ", status=" + getStatus() + ", room=" + getRoom() + ", partyMix=" + getPartyMix() + ", guests=" + getGuests() + ", code=" + getCode() + ")";
    }

    public /* synthetic */ DisneyAccommodation(String str, String str2, Date date, Date date2, String str3, DisneyRoom disneyRoom, PartyMix partyMix, List list, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, date, date2, str3, (i & 32) != 0 ? null : disneyRoom, (i & 64) != 0 ? null : partyMix, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : str4);
    }
}
