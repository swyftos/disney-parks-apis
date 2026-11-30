package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V2PriorityExperiences;", "", RecommenderServiceConstants.PARK_ID, "", "priorityExperiences", "Lcom/disney/wdpro/recommender/services/model/V2Preference;", "maxSelectionCount", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V2Preference;I)V", "getParkId", "()Ljava/lang/String;", "getPriorityExperiences", "()Lcom/disney/wdpro/recommender/services/model/V2Preference;", "getMaxSelectionCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V2PriorityExperiences {
    private final int maxSelectionCount;

    @NotNull
    private final String parkId;

    @NotNull
    private final V2Preference priorityExperiences;

    public V2PriorityExperiences() {
        this(null, null, 0, 7, null);
    }

    public static /* synthetic */ V2PriorityExperiences copy$default(V2PriorityExperiences v2PriorityExperiences, String str, V2Preference v2Preference, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = v2PriorityExperiences.parkId;
        }
        if ((i2 & 2) != 0) {
            v2Preference = v2PriorityExperiences.priorityExperiences;
        }
        if ((i2 & 4) != 0) {
            i = v2PriorityExperiences.maxSelectionCount;
        }
        return v2PriorityExperiences.copy(str, v2Preference, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V2Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final V2PriorityExperiences copy(@NotNull String parkId, @NotNull V2Preference priorityExperiences, int maxSelectionCount) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        return new V2PriorityExperiences(parkId, priorityExperiences, maxSelectionCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V2PriorityExperiences)) {
            return false;
        }
        V2PriorityExperiences v2PriorityExperiences = (V2PriorityExperiences) other;
        return Intrinsics.areEqual(this.parkId, v2PriorityExperiences.parkId) && Intrinsics.areEqual(this.priorityExperiences, v2PriorityExperiences.priorityExperiences) && this.maxSelectionCount == v2PriorityExperiences.maxSelectionCount;
    }

    public final int getMaxSelectionCount() {
        return this.maxSelectionCount;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final V2Preference getPriorityExperiences() {
        return this.priorityExperiences;
    }

    public int hashCode() {
        return (((this.parkId.hashCode() * 31) + this.priorityExperiences.hashCode()) * 31) + Integer.hashCode(this.maxSelectionCount);
    }

    @NotNull
    public String toString() {
        return "V2PriorityExperiences(parkId=" + this.parkId + ", priorityExperiences=" + this.priorityExperiences + ", maxSelectionCount=" + this.maxSelectionCount + ")";
    }

    public V2PriorityExperiences(@NotNull String str, @NotNull V2Preference v2Preference, int i) {
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.PARK_ID);
        Intrinsics.checkNotNullParameter(v2Preference, "priorityExperiences");
        this.parkId = str;
        this.priorityExperiences = v2Preference;
        this.maxSelectionCount = i;
    }

    public /* synthetic */ V2PriorityExperiences(String str, V2Preference v2Preference, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? new V2Preference(null, null, null, 7, null) : v2Preference, (i2 & 4) != 0 ? 0 : i);
    }
}
