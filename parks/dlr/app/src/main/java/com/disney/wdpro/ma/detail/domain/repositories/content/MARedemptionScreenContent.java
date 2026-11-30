package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.repositories.redeem.RedemptionEntitlementType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J5\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionScreenContent;", "", "experienceTypes", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/RedemptionEntitlementType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "redemptionByType", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionScreenContent$RedemptionContentType;", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionData;", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getExperienceTypes", "()Ljava/util/Map;", "getRedemptionByType", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "RedemptionContentType", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MARedemptionScreenContent {

    @NotNull
    private final Map<RedemptionEntitlementType, TextWithAccessibility> experienceTypes;

    @NotNull
    private final Map<RedemptionContentType, MARedemptionData> redemptionByType;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionScreenContent$RedemptionContentType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EA", "RHB", "OTHER", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public enum RedemptionContentType {
        EA("EA"),
        RHB("RHB"),
        OTHER("OTHER");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        RedemptionContentType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<RedemptionContentType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public MARedemptionScreenContent(@NotNull Map<RedemptionEntitlementType, TextWithAccessibility> map, @NotNull Map<RedemptionContentType, MARedemptionData> map2) {
        Intrinsics.checkNotNullParameter(map, "experienceTypes");
        Intrinsics.checkNotNullParameter(map2, "redemptionByType");
        this.experienceTypes = map;
        this.redemptionByType = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MARedemptionScreenContent copy$default(MARedemptionScreenContent mARedemptionScreenContent, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = mARedemptionScreenContent.experienceTypes;
        }
        if ((i & 2) != 0) {
            map2 = mARedemptionScreenContent.redemptionByType;
        }
        return mARedemptionScreenContent.copy(map, map2);
    }

    @NotNull
    public final Map<RedemptionEntitlementType, TextWithAccessibility> component1() {
        return this.experienceTypes;
    }

    @NotNull
    public final Map<RedemptionContentType, MARedemptionData> component2() {
        return this.redemptionByType;
    }

    @NotNull
    public final MARedemptionScreenContent copy(@NotNull Map<RedemptionEntitlementType, TextWithAccessibility> experienceTypes, @NotNull Map<RedemptionContentType, MARedemptionData> redemptionByType) {
        Intrinsics.checkNotNullParameter(experienceTypes, "experienceTypes");
        Intrinsics.checkNotNullParameter(redemptionByType, "redemptionByType");
        return new MARedemptionScreenContent(experienceTypes, redemptionByType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MARedemptionScreenContent)) {
            return false;
        }
        MARedemptionScreenContent mARedemptionScreenContent = (MARedemptionScreenContent) other;
        return Intrinsics.areEqual(this.experienceTypes, mARedemptionScreenContent.experienceTypes) && Intrinsics.areEqual(this.redemptionByType, mARedemptionScreenContent.redemptionByType);
    }

    @NotNull
    public final Map<RedemptionEntitlementType, TextWithAccessibility> getExperienceTypes() {
        return this.experienceTypes;
    }

    @NotNull
    public final Map<RedemptionContentType, MARedemptionData> getRedemptionByType() {
        return this.redemptionByType;
    }

    public int hashCode() {
        return (this.experienceTypes.hashCode() * 31) + this.redemptionByType.hashCode();
    }

    @NotNull
    public String toString() {
        return "MARedemptionScreenContent(experienceTypes=" + this.experienceTypes + ", redemptionByType=" + this.redemptionByType + ")";
    }
}
