package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "", "preferenceId", "", "optionIds", "", "facetIds", "<init>", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "getPreferenceId", "()Ljava/lang/String;", "getOptionIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFacetIds", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SelectedInterestOption {

    @Nullable
    private final String[] facetIds;

    @Nullable
    private final String[] optionIds;

    @NotNull
    private final String preferenceId;

    public SelectedInterestOption(@NotNull String str, @Nullable String[] strArr, @Nullable String[] strArr2) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        this.preferenceId = str;
        this.optionIds = strArr;
        this.facetIds = strArr2;
    }

    public static /* synthetic */ SelectedInterestOption copy$default(SelectedInterestOption selectedInterestOption, String str, String[] strArr, String[] strArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectedInterestOption.preferenceId;
        }
        if ((i & 2) != 0) {
            strArr = selectedInterestOption.optionIds;
        }
        if ((i & 4) != 0) {
            strArr2 = selectedInterestOption.facetIds;
        }
        return selectedInterestOption.copy(str, strArr, strArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getOptionIds() {
        return this.optionIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getFacetIds() {
        return this.facetIds;
    }

    @NotNull
    public final SelectedInterestOption copy(@NotNull String preferenceId, @Nullable String[] optionIds, @Nullable String[] facetIds) {
        Intrinsics.checkNotNullParameter(preferenceId, "preferenceId");
        return new SelectedInterestOption(preferenceId, optionIds, facetIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SelectedInterestOption.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.SelectedInterestOption");
        SelectedInterestOption selectedInterestOption = (SelectedInterestOption) other;
        return Intrinsics.areEqual(this.preferenceId, selectedInterestOption.preferenceId) && Arrays.equals(this.optionIds, selectedInterestOption.optionIds) && Arrays.equals(this.facetIds, selectedInterestOption.facetIds);
    }

    @Nullable
    public final String[] getFacetIds() {
        return this.facetIds;
    }

    @Nullable
    public final String[] getOptionIds() {
        return this.optionIds;
    }

    @NotNull
    public final String getPreferenceId() {
        return this.preferenceId;
    }

    public int hashCode() {
        int iHashCode = this.preferenceId.hashCode() * 31;
        String[] strArr = this.optionIds;
        int iHashCode2 = (iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.facetIds;
        return iHashCode2 + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedInterestOption(preferenceId=" + this.preferenceId + ", optionIds=" + Arrays.toString(this.optionIds) + ", facetIds=" + Arrays.toString(this.facetIds) + ")";
    }

    public /* synthetic */ SelectedInterestOption(String str, String[] strArr, String[] strArr2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : strArr, (i & 4) != 0 ? null : strArr2);
    }
}
