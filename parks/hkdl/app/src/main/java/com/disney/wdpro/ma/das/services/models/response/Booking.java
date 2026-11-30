package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jc\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/Booking;", "", "id", "", "entitlements", "", "Lcom/disney/wdpro/ma/das/services/models/response/AbbreviatedEntitlement;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "assignmentDetails", "Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails;", "singleExperienceDetails", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceDetails;", "multiExperienceDetails", "Lcom/disney/wdpro/ma/das/services/models/response/MultiExperienceDetails;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceDetails;Lcom/disney/wdpro/ma/das/services/models/response/MultiExperienceDetails;)V", "getId", "()Ljava/lang/String;", "getEntitlements", "()Ljava/util/List;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getAssignmentDetails", "()Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails;", "getSingleExperienceDetails", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceDetails;", "getMultiExperienceDetails", "()Lcom/disney/wdpro/ma/das/services/models/response/MultiExperienceDetails;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Booking {
    private final AssignmentDetails assignmentDetails;
    private final LocalDateTime endDateTime;
    private final List<AbbreviatedEntitlement> entitlements;
    private final String id;
    private final MultiExperienceDetails multiExperienceDetails;
    private final SingleExperienceDetails singleExperienceDetails;
    private final LocalDateTime startDateTime;

    public Booking(String str, List<AbbreviatedEntitlement> list, LocalDateTime localDateTime, LocalDateTime localDateTime2, AssignmentDetails assignmentDetails, SingleExperienceDetails singleExperienceDetails, MultiExperienceDetails multiExperienceDetails) {
        this.id = str;
        this.entitlements = list;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.assignmentDetails = assignmentDetails;
        this.singleExperienceDetails = singleExperienceDetails;
        this.multiExperienceDetails = multiExperienceDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Booking copy$default(Booking booking, String str, List list, LocalDateTime localDateTime, LocalDateTime localDateTime2, AssignmentDetails assignmentDetails, SingleExperienceDetails singleExperienceDetails, MultiExperienceDetails multiExperienceDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = booking.id;
        }
        if ((i & 2) != 0) {
            list = booking.entitlements;
        }
        if ((i & 4) != 0) {
            localDateTime = booking.startDateTime;
        }
        if ((i & 8) != 0) {
            localDateTime2 = booking.endDateTime;
        }
        if ((i & 16) != 0) {
            assignmentDetails = booking.assignmentDetails;
        }
        if ((i & 32) != 0) {
            singleExperienceDetails = booking.singleExperienceDetails;
        }
        if ((i & 64) != 0) {
            multiExperienceDetails = booking.multiExperienceDetails;
        }
        SingleExperienceDetails singleExperienceDetails2 = singleExperienceDetails;
        MultiExperienceDetails multiExperienceDetails2 = multiExperienceDetails;
        AssignmentDetails assignmentDetails2 = assignmentDetails;
        LocalDateTime localDateTime3 = localDateTime;
        return booking.copy(str, list, localDateTime3, localDateTime2, assignmentDetails2, singleExperienceDetails2, multiExperienceDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<AbbreviatedEntitlement> component2() {
        return this.entitlements;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AssignmentDetails getAssignmentDetails() {
        return this.assignmentDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SingleExperienceDetails getSingleExperienceDetails() {
        return this.singleExperienceDetails;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MultiExperienceDetails getMultiExperienceDetails() {
        return this.multiExperienceDetails;
    }

    public final Booking copy(String id, List<AbbreviatedEntitlement> entitlements, LocalDateTime startDateTime, LocalDateTime endDateTime, AssignmentDetails assignmentDetails, SingleExperienceDetails singleExperienceDetails, MultiExperienceDetails multiExperienceDetails) {
        return new Booking(id, entitlements, startDateTime, endDateTime, assignmentDetails, singleExperienceDetails, multiExperienceDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Booking)) {
            return false;
        }
        Booking booking = (Booking) other;
        return Intrinsics.areEqual(this.id, booking.id) && Intrinsics.areEqual(this.entitlements, booking.entitlements) && Intrinsics.areEqual(this.startDateTime, booking.startDateTime) && Intrinsics.areEqual(this.endDateTime, booking.endDateTime) && Intrinsics.areEqual(this.assignmentDetails, booking.assignmentDetails) && Intrinsics.areEqual(this.singleExperienceDetails, booking.singleExperienceDetails) && Intrinsics.areEqual(this.multiExperienceDetails, booking.multiExperienceDetails);
    }

    public final AssignmentDetails getAssignmentDetails() {
        return this.assignmentDetails;
    }

    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public final List<AbbreviatedEntitlement> getEntitlements() {
        return this.entitlements;
    }

    public final String getId() {
        return this.id;
    }

    public final MultiExperienceDetails getMultiExperienceDetails() {
        return this.multiExperienceDetails;
    }

    public final SingleExperienceDetails getSingleExperienceDetails() {
        return this.singleExperienceDetails;
    }

    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AbbreviatedEntitlement> list = this.entitlements;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        AssignmentDetails assignmentDetails = this.assignmentDetails;
        int iHashCode5 = (iHashCode4 + (assignmentDetails == null ? 0 : assignmentDetails.hashCode())) * 31;
        SingleExperienceDetails singleExperienceDetails = this.singleExperienceDetails;
        int iHashCode6 = (iHashCode5 + (singleExperienceDetails == null ? 0 : singleExperienceDetails.hashCode())) * 31;
        MultiExperienceDetails multiExperienceDetails = this.multiExperienceDetails;
        return iHashCode6 + (multiExperienceDetails != null ? multiExperienceDetails.hashCode() : 0);
    }

    public String toString() {
        return "Booking(id=" + this.id + ", entitlements=" + this.entitlements + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", assignmentDetails=" + this.assignmentDetails + ", singleExperienceDetails=" + this.singleExperienceDetails + ", multiExperienceDetails=" + this.multiExperienceDetails + ")";
    }
}
