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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016JZ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3BuildItineraryRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, RecommenderServiceConstants.PRIMARY_GUEST_ID, "priorityExperienceIds", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "<init>", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;)V", "getParkId", "()Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getPrimaryGuestId", "getPriorityExperienceIds", "()[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;)Lcom/disney/wdpro/recommender/services/model/V3BuildItineraryRequest;", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3BuildItineraryRequest {

    @NotNull
    private final String endDateTime;

    @NotNull
    private final String[] guestIds;

    @NotNull
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    @Nullable
    private final SelectedPreferenceOption[] priorityExperienceIds;

    @NotNull
    private final String startDateTime;

    public V3BuildItineraryRequest(@NotNull String str, @NotNull String[] strArr, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable SelectedPreferenceOption[] selectedPreferenceOptionArr) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(str3, RecommenderServiceConstants.END_DATE_TIME);
        this.parkId = str;
        this.guestIds = strArr;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.primaryGuestId = str4;
        this.priorityExperienceIds = selectedPreferenceOptionArr;
    }

    public static /* synthetic */ V3BuildItineraryRequest copy$default(V3BuildItineraryRequest v3BuildItineraryRequest, String str, String[] strArr, String str2, String str3, String str4, SelectedPreferenceOption[] selectedPreferenceOptionArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v3BuildItineraryRequest.parkId;
        }
        if ((i & 2) != 0) {
            strArr = v3BuildItineraryRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str2 = v3BuildItineraryRequest.startDateTime;
        }
        if ((i & 8) != 0) {
            str3 = v3BuildItineraryRequest.endDateTime;
        }
        if ((i & 16) != 0) {
            str4 = v3BuildItineraryRequest.primaryGuestId;
        }
        if ((i & 32) != 0) {
            selectedPreferenceOptionArr = v3BuildItineraryRequest.priorityExperienceIds;
        }
        String str5 = str4;
        SelectedPreferenceOption[] selectedPreferenceOptionArr2 = selectedPreferenceOptionArr;
        return v3BuildItineraryRequest.copy(str, strArr, str2, str3, str5, selectedPreferenceOptionArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SelectedPreferenceOption[] getPriorityExperienceIds() {
        return this.priorityExperienceIds;
    }

    @NotNull
    public final V3BuildItineraryRequest copy(@NotNull String parkId, @NotNull String[] guestIds, @NotNull String startDateTime, @NotNull String endDateTime, @Nullable String primaryGuestId, @Nullable SelectedPreferenceOption[] priorityExperienceIds) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(startDateTime, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(endDateTime, RecommenderServiceConstants.END_DATE_TIME);
        return new V3BuildItineraryRequest(parkId, guestIds, startDateTime, endDateTime, primaryGuestId, priorityExperienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3BuildItineraryRequest)) {
            return false;
        }
        V3BuildItineraryRequest v3BuildItineraryRequest = (V3BuildItineraryRequest) other;
        return Intrinsics.areEqual(this.parkId, v3BuildItineraryRequest.parkId) && Intrinsics.areEqual(this.guestIds, v3BuildItineraryRequest.guestIds) && Intrinsics.areEqual(this.startDateTime, v3BuildItineraryRequest.startDateTime) && Intrinsics.areEqual(this.endDateTime, v3BuildItineraryRequest.endDateTime) && Intrinsics.areEqual(this.primaryGuestId, v3BuildItineraryRequest.primaryGuestId) && Intrinsics.areEqual(this.priorityExperienceIds, v3BuildItineraryRequest.priorityExperienceIds);
    }

    @NotNull
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final SelectedPreferenceOption[] getPriorityExperienceIds() {
        return this.priorityExperienceIds;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((this.parkId.hashCode() * 31) + Arrays.hashCode(this.guestIds)) * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode()) * 31;
        String str = this.primaryGuestId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SelectedPreferenceOption[] selectedPreferenceOptionArr = this.priorityExperienceIds;
        return iHashCode2 + (selectedPreferenceOptionArr != null ? Arrays.hashCode(selectedPreferenceOptionArr) : 0);
    }

    @NotNull
    public String toString() {
        return "V3BuildItineraryRequest(parkId=" + this.parkId + ", guestIds=" + Arrays.toString(this.guestIds) + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", primaryGuestId=" + this.primaryGuestId + ", priorityExperienceIds=" + Arrays.toString(this.priorityExperienceIds) + ")";
    }

    public /* synthetic */ V3BuildItineraryRequest(String str, String[] strArr, String str2, String str3, String str4, SelectedPreferenceOption[] selectedPreferenceOptionArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, strArr, str2, str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : selectedPreferenceOptionArr);
    }
}
