package com.disney.wdpro.digital_key_core.domain.models;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResortReservation.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b&\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/models/ResortReservation;", "Ljava/io/Serializable;", "userEmail", "", "userSwid", "reservationNumber", "startDateTime", "Ljava/util/Date;", "endDateTime", "facilityId", "guestServicesPhone", "isEligibleForDK", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Z)V", "getEndDateTime", "()Ljava/util/Date;", "getFacilityId", "()Ljava/lang/String;", "getGuestServicesPhone", "()Z", "getReservationNumber", "getStartDateTime", "getUserEmail", "getUserSwid", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class ResortReservation implements Serializable {
    private final Date endDateTime;
    private final String facilityId;
    private final String guestServicesPhone;
    private final boolean isEligibleForDK;
    private final String reservationNumber;
    private final Date startDateTime;
    private final String userEmail;
    private final String userSwid;

    public ResortReservation(String str, String str2, String str3, Date date, Date date2, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "userEmail");
        Intrinsics.checkNotNullParameter(str2, "userSwid");
        Intrinsics.checkNotNullParameter(date, "startDateTime");
        Intrinsics.checkNotNullParameter(date2, "endDateTime");
        Intrinsics.checkNotNullParameter(str5, "guestServicesPhone");
        this.userEmail = str;
        this.userSwid = str2;
        this.reservationNumber = str3;
        this.startDateTime = date;
        this.endDateTime = date2;
        this.facilityId = str4;
        this.guestServicesPhone = str5;
        this.isEligibleForDK = z;
    }

    public /* synthetic */ ResortReservation(String str, String str2, String str3, Date date, Date date2, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, date, date2, (i & 32) != 0 ? null : str4, str5, z);
    }

    public final String getUserEmail() {
        return this.userEmail;
    }

    public final String getUserSwid() {
        return this.userSwid;
    }

    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getGuestServicesPhone() {
        return this.guestServicesPhone;
    }

    /* JADX INFO: renamed from: isEligibleForDK, reason: from getter */
    public final boolean getIsEligibleForDK() {
        return this.isEligibleForDK;
    }
}
