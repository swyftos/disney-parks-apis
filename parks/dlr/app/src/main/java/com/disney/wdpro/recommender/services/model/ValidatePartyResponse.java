package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003JX\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/ValidatePartyResponse;", "", "showParkHopToggle", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", RecommenderServiceConstants.PARK_ID, "", "parkPassParkId", "parkPriorityExperiences", "Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiences;", "operationalDate", "<init>", "(Z[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiences;Ljava/lang/String;)V", "getShowParkHopToggle", "()Z", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getParkId", "()Ljava/lang/String;", "getParkPassParkId", "getParkPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiences;", "getOperationalDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Z[Lcom/disney/wdpro/recommender/services/model/Conflict;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiences;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/ValidatePartyResponse;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ValidatePartyResponse {

    @Nullable
    private final Conflict[] conflicts;

    @Nullable
    private final String operationalDate;

    @Nullable
    private final String parkId;

    @Nullable
    private final String parkPassParkId;

    @NotNull
    private final V2PriorityExperiences parkPriorityExperiences;
    private final boolean showParkHopToggle;

    public ValidatePartyResponse() {
        this(false, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ValidatePartyResponse copy$default(ValidatePartyResponse validatePartyResponse, boolean z, Conflict[] conflictArr, String str, String str2, V2PriorityExperiences v2PriorityExperiences, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = validatePartyResponse.showParkHopToggle;
        }
        if ((i & 2) != 0) {
            conflictArr = validatePartyResponse.conflicts;
        }
        if ((i & 4) != 0) {
            str = validatePartyResponse.parkId;
        }
        if ((i & 8) != 0) {
            str2 = validatePartyResponse.parkPassParkId;
        }
        if ((i & 16) != 0) {
            v2PriorityExperiences = validatePartyResponse.parkPriorityExperiences;
        }
        if ((i & 32) != 0) {
            str3 = validatePartyResponse.operationalDate;
        }
        V2PriorityExperiences v2PriorityExperiences2 = v2PriorityExperiences;
        String str4 = str3;
        return validatePartyResponse.copy(z, conflictArr, str, str2, v2PriorityExperiences2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowParkHopToggle() {
        return this.showParkHopToggle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkPassParkId() {
        return this.parkPassParkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final V2PriorityExperiences getParkPriorityExperiences() {
        return this.parkPriorityExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOperationalDate() {
        return this.operationalDate;
    }

    @NotNull
    public final ValidatePartyResponse copy(boolean showParkHopToggle, @Nullable Conflict[] conflicts, @Nullable String parkId, @Nullable String parkPassParkId, @NotNull V2PriorityExperiences parkPriorityExperiences, @Nullable String operationalDate) {
        Intrinsics.checkNotNullParameter(parkPriorityExperiences, "parkPriorityExperiences");
        return new ValidatePartyResponse(showParkHopToggle, conflicts, parkId, parkPassParkId, parkPriorityExperiences, operationalDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidatePartyResponse)) {
            return false;
        }
        ValidatePartyResponse validatePartyResponse = (ValidatePartyResponse) other;
        return this.showParkHopToggle == validatePartyResponse.showParkHopToggle && Intrinsics.areEqual(this.conflicts, validatePartyResponse.conflicts) && Intrinsics.areEqual(this.parkId, validatePartyResponse.parkId) && Intrinsics.areEqual(this.parkPassParkId, validatePartyResponse.parkPassParkId) && Intrinsics.areEqual(this.parkPriorityExperiences, validatePartyResponse.parkPriorityExperiences) && Intrinsics.areEqual(this.operationalDate, validatePartyResponse.operationalDate);
    }

    @Nullable
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final String getOperationalDate() {
        return this.operationalDate;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getParkPassParkId() {
        return this.parkPassParkId;
    }

    @NotNull
    public final V2PriorityExperiences getParkPriorityExperiences() {
        return this.parkPriorityExperiences;
    }

    public final boolean getShowParkHopToggle() {
        return this.showParkHopToggle;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showParkHopToggle) * 31;
        Conflict[] conflictArr = this.conflicts;
        int iHashCode2 = (iHashCode + (conflictArr == null ? 0 : Arrays.hashCode(conflictArr))) * 31;
        String str = this.parkId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.parkPassParkId;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.parkPriorityExperiences.hashCode()) * 31;
        String str3 = this.operationalDate;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ValidatePartyResponse(showParkHopToggle=" + this.showParkHopToggle + ", conflicts=" + Arrays.toString(this.conflicts) + ", parkId=" + this.parkId + ", parkPassParkId=" + this.parkPassParkId + ", parkPriorityExperiences=" + this.parkPriorityExperiences + ", operationalDate=" + this.operationalDate + ")";
    }

    public ValidatePartyResponse(boolean z, @Nullable Conflict[] conflictArr, @Nullable String str, @Nullable String str2, @NotNull V2PriorityExperiences v2PriorityExperiences, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(v2PriorityExperiences, "parkPriorityExperiences");
        this.showParkHopToggle = z;
        this.conflicts = conflictArr;
        this.parkId = str;
        this.parkPassParkId = str2;
        this.parkPriorityExperiences = v2PriorityExperiences;
        this.operationalDate = str3;
    }

    public /* synthetic */ ValidatePartyResponse(boolean z, Conflict[] conflictArr, String str, String str2, V2PriorityExperiences v2PriorityExperiences, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : conflictArr, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? new V2PriorityExperiences(null, null, 0, 7, null) : v2PriorityExperiences, (i & 32) != 0 ? null : str3);
    }
}
