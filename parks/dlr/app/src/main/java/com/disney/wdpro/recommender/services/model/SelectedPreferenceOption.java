package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "", "optionId", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOptionId", "()Ljava/lang/String;", "getFacilityId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SelectedPreferenceOption {

    @Nullable
    private final String facilityId;

    @NotNull
    private final String optionId;

    public SelectedPreferenceOption(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "optionId");
        this.optionId = str;
        this.facilityId = str2;
    }

    public static /* synthetic */ SelectedPreferenceOption copy$default(SelectedPreferenceOption selectedPreferenceOption, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectedPreferenceOption.optionId;
        }
        if ((i & 2) != 0) {
            str2 = selectedPreferenceOption.facilityId;
        }
        return selectedPreferenceOption.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOptionId() {
        return this.optionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final SelectedPreferenceOption copy(@NotNull String optionId, @Nullable String facilityId) {
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        return new SelectedPreferenceOption(optionId, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedPreferenceOption)) {
            return false;
        }
        SelectedPreferenceOption selectedPreferenceOption = (SelectedPreferenceOption) other;
        return Intrinsics.areEqual(this.optionId, selectedPreferenceOption.optionId) && Intrinsics.areEqual(this.facilityId, selectedPreferenceOption.facilityId);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getOptionId() {
        return this.optionId;
    }

    public int hashCode() {
        int iHashCode = this.optionId.hashCode() * 31;
        String str = this.facilityId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SelectedPreferenceOption(optionId=" + this.optionId + ", facilityId=" + this.facilityId + ")";
    }

    public /* synthetic */ SelectedPreferenceOption(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
