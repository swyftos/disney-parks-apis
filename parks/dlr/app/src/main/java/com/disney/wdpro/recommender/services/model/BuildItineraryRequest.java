package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JX\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/BuildItineraryRequest;", "", RecommenderServiceConstants.PARK_ID, "", RecommenderServiceConstants.GUEST_IDS, "", RecommenderServiceConstants.START_DATE_TIME, RecommenderServiceConstants.END_DATE_TIME, "priorityExperienceIds", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", RecommenderServiceConstants.PRIMARY_GUEST_ID, "<init>", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getStartDateTime", "getEndDateTime", "getPriorityExperienceIds", "()[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "getPrimaryGuestId", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/BuildItineraryRequest;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class BuildItineraryRequest {

    @NotNull
    private final String endDateTime;

    @NotNull
    private final String[] guestIds;

    @NotNull
    private final String parkId;

    @Nullable
    private final String primaryGuestId;

    @NotNull
    private final SelectedPreferenceOption[] priorityExperienceIds;

    @NotNull
    private final String startDateTime;

    public BuildItineraryRequest(@NotNull String str, @NotNull String[] strArr, @NotNull String str2, @NotNull String str3, @NotNull SelectedPreferenceOption[] selectedPreferenceOptionArr, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(str2, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(str3, RecommenderServiceConstants.END_DATE_TIME);
        Intrinsics.checkNotNullParameter(selectedPreferenceOptionArr, "priorityExperienceIds");
        this.parkId = str;
        this.guestIds = strArr;
        this.startDateTime = str2;
        this.endDateTime = str3;
        this.priorityExperienceIds = selectedPreferenceOptionArr;
        this.primaryGuestId = str4;
    }

    public static /* synthetic */ BuildItineraryRequest copy$default(BuildItineraryRequest buildItineraryRequest, String str, String[] strArr, String str2, String str3, SelectedPreferenceOption[] selectedPreferenceOptionArr, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buildItineraryRequest.parkId;
        }
        if ((i & 2) != 0) {
            strArr = buildItineraryRequest.guestIds;
        }
        if ((i & 4) != 0) {
            str2 = buildItineraryRequest.startDateTime;
        }
        if ((i & 8) != 0) {
            str3 = buildItineraryRequest.endDateTime;
        }
        if ((i & 16) != 0) {
            selectedPreferenceOptionArr = buildItineraryRequest.priorityExperienceIds;
        }
        if ((i & 32) != 0) {
            str4 = buildItineraryRequest.primaryGuestId;
        }
        SelectedPreferenceOption[] selectedPreferenceOptionArr2 = selectedPreferenceOptionArr;
        String str5 = str4;
        return buildItineraryRequest.copy(str, strArr, str2, str3, selectedPreferenceOptionArr2, str5);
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

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SelectedPreferenceOption[] getPriorityExperienceIds() {
        return this.priorityExperienceIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final BuildItineraryRequest copy(@NotNull String parkId, @NotNull String[] guestIds, @NotNull String startDateTime, @NotNull String endDateTime, @NotNull SelectedPreferenceOption[] priorityExperienceIds, @Nullable String primaryGuestId) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        Intrinsics.checkNotNullParameter(startDateTime, RecommenderServiceConstants.START_DATE_TIME);
        Intrinsics.checkNotNullParameter(endDateTime, RecommenderServiceConstants.END_DATE_TIME);
        Intrinsics.checkNotNullParameter(priorityExperienceIds, "priorityExperienceIds");
        return new BuildItineraryRequest(parkId, guestIds, startDateTime, endDateTime, priorityExperienceIds, primaryGuestId);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof BuildItineraryRequest))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.BuildItineraryRequest");
            BuildItineraryRequest buildItineraryRequest = (BuildItineraryRequest) other;
            if (Intrinsics.areEqual(this.parkId, buildItineraryRequest.parkId) && Arrays.equals(this.guestIds, buildItineraryRequest.guestIds) && Intrinsics.areEqual(this.startDateTime, buildItineraryRequest.startDateTime) && Intrinsics.areEqual(this.endDateTime, buildItineraryRequest.endDateTime) && Arrays.equals(this.priorityExperienceIds, buildItineraryRequest.priorityExperienceIds) && Intrinsics.areEqual(this.primaryGuestId, buildItineraryRequest.primaryGuestId)) {
                return true;
            }
        }
        return false;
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

    @NotNull
    public final SelectedPreferenceOption[] getPriorityExperienceIds() {
        return this.priorityExperienceIds;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    public int hashCode() {
        return o.b(new Object[]{this.parkId, this.guestIds, this.startDateTime, this.endDateTime, this.priorityExperienceIds, this.primaryGuestId});
    }

    @NotNull
    public String toString() {
        return "{parkId: " + this.parkId + ", guestIds: " + this.guestIds + ", startDateTime: " + this.startDateTime + ", endDateTime: " + this.endDateTime + ", priorityExperienceIds: " + this.priorityExperienceIds + ", primaryGuestId: " + this.primaryGuestId + "}";
    }

    public /* synthetic */ BuildItineraryRequest(String str, String[] strArr, String str2, String str3, SelectedPreferenceOption[] selectedPreferenceOptionArr, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, strArr, str2, str3, selectedPreferenceOptionArr, (i & 32) != 0 ? null : str4);
    }
}
