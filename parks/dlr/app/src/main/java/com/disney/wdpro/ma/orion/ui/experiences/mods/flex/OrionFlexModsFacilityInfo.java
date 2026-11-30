package com.disney.wdpro.ma.orion.ui.experiences.mods.flex;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "", "parkName", "", "experienceName", "height", "experienceUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "getExperienceName", "getHeight", "getExperienceUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsFacilityInfo {
    public static final int $stable = 0;

    @NotNull
    private final String experienceName;

    @Nullable
    private final String experienceUrl;

    @NotNull
    private final String height;

    @NotNull
    private final String parkName;

    public OrionFlexModsFacilityInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "experienceName");
        Intrinsics.checkNotNullParameter(str3, "height");
        this.parkName = str;
        this.experienceName = str2;
        this.height = str3;
        this.experienceUrl = str4;
    }

    public static /* synthetic */ OrionFlexModsFacilityInfo copy$default(OrionFlexModsFacilityInfo orionFlexModsFacilityInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexModsFacilityInfo.parkName;
        }
        if ((i & 2) != 0) {
            str2 = orionFlexModsFacilityInfo.experienceName;
        }
        if ((i & 4) != 0) {
            str3 = orionFlexModsFacilityInfo.height;
        }
        if ((i & 8) != 0) {
            str4 = orionFlexModsFacilityInfo.experienceUrl;
        }
        return orionFlexModsFacilityInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExperienceName() {
        return this.experienceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperienceUrl() {
        return this.experienceUrl;
    }

    @NotNull
    public final OrionFlexModsFacilityInfo copy(@NotNull String parkName, @NotNull String experienceName, @NotNull String height, @Nullable String experienceUrl) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(height, "height");
        return new OrionFlexModsFacilityInfo(parkName, experienceName, height, experienceUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsFacilityInfo)) {
            return false;
        }
        OrionFlexModsFacilityInfo orionFlexModsFacilityInfo = (OrionFlexModsFacilityInfo) other;
        return Intrinsics.areEqual(this.parkName, orionFlexModsFacilityInfo.parkName) && Intrinsics.areEqual(this.experienceName, orionFlexModsFacilityInfo.experienceName) && Intrinsics.areEqual(this.height, orionFlexModsFacilityInfo.height) && Intrinsics.areEqual(this.experienceUrl, orionFlexModsFacilityInfo.experienceUrl);
    }

    @NotNull
    public final String getExperienceName() {
        return this.experienceName;
    }

    @Nullable
    public final String getExperienceUrl() {
        return this.experienceUrl;
    }

    @NotNull
    public final String getHeight() {
        return this.height;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        int iHashCode = ((((this.parkName.hashCode() * 31) + this.experienceName.hashCode()) * 31) + this.height.hashCode()) * 31;
        String str = this.experienceUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsFacilityInfo(parkName=" + this.parkName + ", experienceName=" + this.experienceName + ", height=" + this.height + ", experienceUrl=" + this.experienceUrl + ")";
    }
}
