package com.disney.wdpro.ma.das.services.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceDetails;", _UrlKt.FRAGMENT_ENCODE_SET, "experienceId", _UrlKt.FRAGMENT_ENCODE_SET, "parkId", "entertainmentDetails", "Lcom/disney/wdpro/ma/das/services/models/response/EntertainmentDetails;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/EntertainmentDetails;)V", "getExperienceId", "()Ljava/lang/String;", "getParkId", "getEntertainmentDetails", "()Lcom/disney/wdpro/ma/das/services/models/response/EntertainmentDetails;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SingleExperienceDetails {

    @Nullable
    private final EntertainmentDetails entertainmentDetails;

    @Nullable
    private final String experienceId;

    @Nullable
    private final String parkId;

    public SingleExperienceDetails(@Nullable String str, @Nullable String str2, @Nullable EntertainmentDetails entertainmentDetails) {
        this.experienceId = str;
        this.parkId = str2;
        this.entertainmentDetails = entertainmentDetails;
    }

    public static /* synthetic */ SingleExperienceDetails copy$default(SingleExperienceDetails singleExperienceDetails, String str, String str2, EntertainmentDetails entertainmentDetails, int i, Object obj) {
        if ((i & 1) != 0) {
            str = singleExperienceDetails.experienceId;
        }
        if ((i & 2) != 0) {
            str2 = singleExperienceDetails.parkId;
        }
        if ((i & 4) != 0) {
            entertainmentDetails = singleExperienceDetails.entertainmentDetails;
        }
        return singleExperienceDetails.copy(str, str2, entertainmentDetails);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EntertainmentDetails getEntertainmentDetails() {
        return this.entertainmentDetails;
    }

    @NotNull
    public final SingleExperienceDetails copy(@Nullable String experienceId, @Nullable String parkId, @Nullable EntertainmentDetails entertainmentDetails) {
        return new SingleExperienceDetails(experienceId, parkId, entertainmentDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleExperienceDetails)) {
            return false;
        }
        SingleExperienceDetails singleExperienceDetails = (SingleExperienceDetails) other;
        return Intrinsics.areEqual(this.experienceId, singleExperienceDetails.experienceId) && Intrinsics.areEqual(this.parkId, singleExperienceDetails.parkId) && Intrinsics.areEqual(this.entertainmentDetails, singleExperienceDetails.entertainmentDetails);
    }

    @Nullable
    public final EntertainmentDetails getEntertainmentDetails() {
        return this.entertainmentDetails;
    }

    @Nullable
    public final String getExperienceId() {
        return this.experienceId;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public int hashCode() {
        String str = this.experienceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        EntertainmentDetails entertainmentDetails = this.entertainmentDetails;
        return iHashCode2 + (entertainmentDetails != null ? entertainmentDetails.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SingleExperienceDetails(experienceId=" + this.experienceId + ", parkId=" + this.parkId + ", entertainmentDetails=" + this.entertainmentDetails + ")";
    }
}
