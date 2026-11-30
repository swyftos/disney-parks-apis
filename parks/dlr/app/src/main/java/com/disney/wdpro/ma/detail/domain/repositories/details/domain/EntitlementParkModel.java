package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J=\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "", "id", "", "includedExperienceIds", "", "excludedExperienceIds", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getIncludedExperienceIds", "()Ljava/util/List;", "getExcludedExperienceIds", "component1", "component2", "component3", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class EntitlementParkModel {

    @Nullable
    private final List<String> excludedExperienceIds;

    @Nullable
    private final String id;

    @Nullable
    private final List<String> includedExperienceIds;

    public EntitlementParkModel(@Nullable String str, @Nullable List<String> list, @Nullable List<String> list2) {
        this.id = str;
        this.includedExperienceIds = list;
        this.excludedExperienceIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EntitlementParkModel copy$default(EntitlementParkModel entitlementParkModel, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entitlementParkModel.id;
        }
        if ((i & 2) != 0) {
            list = entitlementParkModel.includedExperienceIds;
        }
        if ((i & 4) != 0) {
            list2 = entitlementParkModel.excludedExperienceIds;
        }
        return entitlementParkModel.copy(str, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<String> component2() {
        return this.includedExperienceIds;
    }

    @Nullable
    public final List<String> component3() {
        return this.excludedExperienceIds;
    }

    @NotNull
    public final EntitlementParkModel copy(@Nullable String id, @Nullable List<String> includedExperienceIds, @Nullable List<String> excludedExperienceIds) {
        return new EntitlementParkModel(id, includedExperienceIds, excludedExperienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntitlementParkModel)) {
            return false;
        }
        EntitlementParkModel entitlementParkModel = (EntitlementParkModel) other;
        return Intrinsics.areEqual(this.id, entitlementParkModel.id) && Intrinsics.areEqual(this.includedExperienceIds, entitlementParkModel.includedExperienceIds) && Intrinsics.areEqual(this.excludedExperienceIds, entitlementParkModel.excludedExperienceIds);
    }

    @Nullable
    public final List<String> getExcludedExperienceIds() {
        return this.excludedExperienceIds;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<String> getIncludedExperienceIds() {
        return this.includedExperienceIds;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.includedExperienceIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.excludedExperienceIds;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntitlementParkModel(id=" + this.id + ", includedExperienceIds=" + this.includedExperienceIds + ", excludedExperienceIds=" + this.excludedExperienceIds + ")";
    }
}
