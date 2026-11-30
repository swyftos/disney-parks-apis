package com.disney.wdpro.ma.orion.ui.hub;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.hub.ShouldEnableLLTogglePreset;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020 HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubConfig;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.TAB_KEY, "", "parkId", "facilityDbId", OrionDeepLinkConstants.DISPLAY_DATE_KEY, "Ljava/time/LocalDate;", OrionDeepLinkConstants.REFRESH_PLANS_KEY, "", OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE, "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;)V", "getTab", "()Ljava/lang/String;", "getParkId", "getFacilityDbId", "getDisplayDate", "()Ljava/time/LocalDate;", "getRefreshPlans", "()Z", "getShouldEnableLLToggle", "()Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionHubConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionHubConfig> CREATOR = new Creator();

    @Nullable
    private final LocalDate displayDate;

    @Nullable
    private final String facilityDbId;

    @Nullable
    private final String parkId;
    private final boolean refreshPlans;

    @NotNull
    private final ShouldEnableLLTogglePreset shouldEnableLLToggle;

    @Nullable
    private final String tab;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionHubConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionHubConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionHubConfig(parcel.readString(), parcel.readString(), parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readInt() != 0, ShouldEnableLLTogglePreset.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionHubConfig[] newArray(int i) {
            return new OrionHubConfig[i];
        }
    }

    public OrionHubConfig() {
        this(null, null, null, null, false, null, 63, null);
    }

    public static /* synthetic */ OrionHubConfig copy$default(OrionHubConfig orionHubConfig, String str, String str2, String str3, LocalDate localDate, boolean z, ShouldEnableLLTogglePreset shouldEnableLLTogglePreset, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionHubConfig.tab;
        }
        if ((i & 2) != 0) {
            str2 = orionHubConfig.parkId;
        }
        if ((i & 4) != 0) {
            str3 = orionHubConfig.facilityDbId;
        }
        if ((i & 8) != 0) {
            localDate = orionHubConfig.displayDate;
        }
        if ((i & 16) != 0) {
            z = orionHubConfig.refreshPlans;
        }
        if ((i & 32) != 0) {
            shouldEnableLLTogglePreset = orionHubConfig.shouldEnableLLToggle;
        }
        boolean z2 = z;
        ShouldEnableLLTogglePreset shouldEnableLLTogglePreset2 = shouldEnableLLTogglePreset;
        return orionHubConfig.copy(str, str2, str3, localDate, z2, shouldEnableLLTogglePreset2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTab() {
        return this.tab;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityDbId() {
        return this.facilityDbId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getDisplayDate() {
        return this.displayDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRefreshPlans() {
        return this.refreshPlans;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ShouldEnableLLTogglePreset getShouldEnableLLToggle() {
        return this.shouldEnableLLToggle;
    }

    @NotNull
    public final OrionHubConfig copy(@Nullable String tab, @Nullable String parkId, @Nullable String facilityDbId, @Nullable LocalDate displayDate, boolean refreshPlans, @NotNull ShouldEnableLLTogglePreset shouldEnableLLToggle) {
        Intrinsics.checkNotNullParameter(shouldEnableLLToggle, OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE);
        return new OrionHubConfig(tab, parkId, facilityDbId, displayDate, refreshPlans, shouldEnableLLToggle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionHubConfig)) {
            return false;
        }
        OrionHubConfig orionHubConfig = (OrionHubConfig) other;
        return Intrinsics.areEqual(this.tab, orionHubConfig.tab) && Intrinsics.areEqual(this.parkId, orionHubConfig.parkId) && Intrinsics.areEqual(this.facilityDbId, orionHubConfig.facilityDbId) && Intrinsics.areEqual(this.displayDate, orionHubConfig.displayDate) && this.refreshPlans == orionHubConfig.refreshPlans && this.shouldEnableLLToggle == orionHubConfig.shouldEnableLLToggle;
    }

    @Nullable
    public final LocalDate getDisplayDate() {
        return this.displayDate;
    }

    @Nullable
    public final String getFacilityDbId() {
        return this.facilityDbId;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    public final boolean getRefreshPlans() {
        return this.refreshPlans;
    }

    @NotNull
    public final ShouldEnableLLTogglePreset getShouldEnableLLToggle() {
        return this.shouldEnableLLToggle;
    }

    @Nullable
    public final String getTab() {
        return this.tab;
    }

    public int hashCode() {
        String str = this.tab;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityDbId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalDate localDate = this.displayDate;
        return ((((iHashCode3 + (localDate != null ? localDate.hashCode() : 0)) * 31) + Boolean.hashCode(this.refreshPlans)) * 31) + this.shouldEnableLLToggle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionHubConfig(tab=" + this.tab + ", parkId=" + this.parkId + ", facilityDbId=" + this.facilityDbId + ", displayDate=" + this.displayDate + ", refreshPlans=" + this.refreshPlans + ", shouldEnableLLToggle=" + this.shouldEnableLLToggle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.tab);
        dest.writeString(this.parkId);
        dest.writeString(this.facilityDbId);
        dest.writeSerializable(this.displayDate);
        dest.writeInt(this.refreshPlans ? 1 : 0);
        dest.writeString(this.shouldEnableLLToggle.name());
    }

    public OrionHubConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable LocalDate localDate, boolean z, @NotNull ShouldEnableLLTogglePreset shouldEnableLLTogglePreset) {
        Intrinsics.checkNotNullParameter(shouldEnableLLTogglePreset, OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE);
        this.tab = str;
        this.parkId = str2;
        this.facilityDbId = str3;
        this.displayDate = localDate;
        this.refreshPlans = z;
        this.shouldEnableLLToggle = shouldEnableLLTogglePreset;
    }

    public /* synthetic */ OrionHubConfig(String str, String str2, String str3, LocalDate localDate, boolean z, ShouldEnableLLTogglePreset shouldEnableLLTogglePreset, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : localDate, (i & 16) != 0 ? false : z, (i & 32) != 0 ? ShouldEnableLLTogglePreset.NotSet : shouldEnableLLTogglePreset);
    }
}
