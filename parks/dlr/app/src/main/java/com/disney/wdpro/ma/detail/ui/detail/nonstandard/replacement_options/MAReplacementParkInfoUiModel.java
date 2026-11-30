package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JG\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "", "parkId", "", "parkName", "contentDescription", "includedExperienceIds", "", "excludedExperienceIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getParkId", "()Ljava/lang/String;", "getParkName", "getContentDescription", "getIncludedExperienceIds", "()Ljava/util/List;", "getExcludedExperienceIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MAReplacementParkInfoUiModel {

    @NotNull
    private final String contentDescription;

    @NotNull
    private final List<String> excludedExperienceIds;

    @NotNull
    private final List<String> includedExperienceIds;

    @NotNull
    private final String parkId;

    @NotNull
    private final String parkName;

    public MAReplacementParkInfoUiModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(str, "parkId");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "contentDescription");
        Intrinsics.checkNotNullParameter(list, "includedExperienceIds");
        Intrinsics.checkNotNullParameter(list2, "excludedExperienceIds");
        this.parkId = str;
        this.parkName = str2;
        this.contentDescription = str3;
        this.includedExperienceIds = list;
        this.excludedExperienceIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAReplacementParkInfoUiModel copy$default(MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel, String str, String str2, String str3, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAReplacementParkInfoUiModel.parkId;
        }
        if ((i & 2) != 0) {
            str2 = mAReplacementParkInfoUiModel.parkName;
        }
        if ((i & 4) != 0) {
            str3 = mAReplacementParkInfoUiModel.contentDescription;
        }
        if ((i & 8) != 0) {
            list = mAReplacementParkInfoUiModel.includedExperienceIds;
        }
        if ((i & 16) != 0) {
            list2 = mAReplacementParkInfoUiModel.excludedExperienceIds;
        }
        List list3 = list2;
        String str4 = str3;
        return mAReplacementParkInfoUiModel.copy(str, str2, str4, list, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final List<String> component4() {
        return this.includedExperienceIds;
    }

    @NotNull
    public final List<String> component5() {
        return this.excludedExperienceIds;
    }

    @NotNull
    public final MAReplacementParkInfoUiModel copy(@NotNull String parkId, @NotNull String parkName, @NotNull String contentDescription, @NotNull List<String> includedExperienceIds, @NotNull List<String> excludedExperienceIds) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(includedExperienceIds, "includedExperienceIds");
        Intrinsics.checkNotNullParameter(excludedExperienceIds, "excludedExperienceIds");
        return new MAReplacementParkInfoUiModel(parkId, parkName, contentDescription, includedExperienceIds, excludedExperienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAReplacementParkInfoUiModel)) {
            return false;
        }
        MAReplacementParkInfoUiModel mAReplacementParkInfoUiModel = (MAReplacementParkInfoUiModel) other;
        return Intrinsics.areEqual(this.parkId, mAReplacementParkInfoUiModel.parkId) && Intrinsics.areEqual(this.parkName, mAReplacementParkInfoUiModel.parkName) && Intrinsics.areEqual(this.contentDescription, mAReplacementParkInfoUiModel.contentDescription) && Intrinsics.areEqual(this.includedExperienceIds, mAReplacementParkInfoUiModel.includedExperienceIds) && Intrinsics.areEqual(this.excludedExperienceIds, mAReplacementParkInfoUiModel.excludedExperienceIds);
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final List<String> getExcludedExperienceIds() {
        return this.excludedExperienceIds;
    }

    @NotNull
    public final List<String> getIncludedExperienceIds() {
        return this.includedExperienceIds;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        return (((((((this.parkId.hashCode() * 31) + this.parkName.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.includedExperienceIds.hashCode()) * 31) + this.excludedExperienceIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAReplacementParkInfoUiModel(parkId=" + this.parkId + ", parkName=" + this.parkName + ", contentDescription=" + this.contentDescription + ", includedExperienceIds=" + this.includedExperienceIds + ", excludedExperienceIds=" + this.excludedExperienceIds + ")";
    }
}
