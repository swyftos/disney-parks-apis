package com.disney.wdpro.ma.orion.ui.tipboard;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardConfig;", "Landroid/os/Parcelable;", "parkId", "", "facilityDbId", OrionDeepLinkConstants.DISPLAY_DATE_KEY, "Ljava/time/LocalDate;", OrionDeepLinkConstants.REFRESH_PLANS_KEY, "", OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE, "Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;ZLcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;)V", "getParkId", "()Ljava/lang/String;", "getFacilityDbId", "getDisplayDate", "()Ljava/time/LocalDate;", "getRefreshPlans", "()Z", "getShouldEnableLLToggle", "()Lcom/disney/wdpro/ma/orion/hub/ShouldEnableLLTogglePreset;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionTipboardConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionTipboardConfig> CREATOR = new Creator();

    @Nullable
    private final LocalDate displayDate;

    @Nullable
    private final String facilityDbId;

    @Nullable
    private final String parkId;
    private final boolean refreshPlans;

    @NotNull
    private final ShouldEnableLLTogglePreset shouldEnableLLToggle;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionTipboardConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTipboardConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionTipboardConfig(parcel.readString(), parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readInt() != 0, ShouldEnableLLTogglePreset.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionTipboardConfig[] newArray(int i) {
            return new OrionTipboardConfig[i];
        }
    }

    public OrionTipboardConfig() {
        this(null, null, null, false, null, 31, null);
    }

    public static /* synthetic */ OrionTipboardConfig copy$default(OrionTipboardConfig orionTipboardConfig, String str, String str2, LocalDate localDate, boolean z, ShouldEnableLLTogglePreset shouldEnableLLTogglePreset, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionTipboardConfig.parkId;
        }
        if ((i & 2) != 0) {
            str2 = orionTipboardConfig.facilityDbId;
        }
        if ((i & 4) != 0) {
            localDate = orionTipboardConfig.displayDate;
        }
        if ((i & 8) != 0) {
            z = orionTipboardConfig.refreshPlans;
        }
        if ((i & 16) != 0) {
            shouldEnableLLTogglePreset = orionTipboardConfig.shouldEnableLLToggle;
        }
        ShouldEnableLLTogglePreset shouldEnableLLTogglePreset2 = shouldEnableLLTogglePreset;
        LocalDate localDate2 = localDate;
        return orionTipboardConfig.copy(str, str2, localDate2, z, shouldEnableLLTogglePreset2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityDbId() {
        return this.facilityDbId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getDisplayDate() {
        return this.displayDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRefreshPlans() {
        return this.refreshPlans;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShouldEnableLLTogglePreset getShouldEnableLLToggle() {
        return this.shouldEnableLLToggle;
    }

    @NotNull
    public final OrionTipboardConfig copy(@Nullable String parkId, @Nullable String facilityDbId, @Nullable LocalDate displayDate, boolean refreshPlans, @NotNull ShouldEnableLLTogglePreset shouldEnableLLToggle) {
        Intrinsics.checkNotNullParameter(shouldEnableLLToggle, OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE);
        return new OrionTipboardConfig(parkId, facilityDbId, displayDate, refreshPlans, shouldEnableLLToggle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionTipboardConfig)) {
            return false;
        }
        OrionTipboardConfig orionTipboardConfig = (OrionTipboardConfig) other;
        return Intrinsics.areEqual(this.parkId, orionTipboardConfig.parkId) && Intrinsics.areEqual(this.facilityDbId, orionTipboardConfig.facilityDbId) && Intrinsics.areEqual(this.displayDate, orionTipboardConfig.displayDate) && this.refreshPlans == orionTipboardConfig.refreshPlans && this.shouldEnableLLToggle == orionTipboardConfig.shouldEnableLLToggle;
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

    public int hashCode() {
        String str = this.parkId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.facilityDbId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LocalDate localDate = this.displayDate;
        return ((((iHashCode2 + (localDate != null ? localDate.hashCode() : 0)) * 31) + Boolean.hashCode(this.refreshPlans)) * 31) + this.shouldEnableLLToggle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionTipboardConfig(parkId=" + this.parkId + ", facilityDbId=" + this.facilityDbId + ", displayDate=" + this.displayDate + ", refreshPlans=" + this.refreshPlans + ", shouldEnableLLToggle=" + this.shouldEnableLLToggle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.parkId);
        dest.writeString(this.facilityDbId);
        dest.writeSerializable(this.displayDate);
        dest.writeInt(this.refreshPlans ? 1 : 0);
        dest.writeString(this.shouldEnableLLToggle.name());
    }

    public OrionTipboardConfig(@Nullable String str, @Nullable String str2, @Nullable LocalDate localDate, boolean z, @NotNull ShouldEnableLLTogglePreset shouldEnableLLTogglePreset) {
        Intrinsics.checkNotNullParameter(shouldEnableLLTogglePreset, OrionDeepLinkConstants.TipboardParams.SHOULD_ENABLE_LL_TOGGLE);
        this.parkId = str;
        this.facilityDbId = str2;
        this.displayDate = localDate;
        this.refreshPlans = z;
        this.shouldEnableLLToggle = shouldEnableLLTogglePreset;
    }

    public /* synthetic */ OrionTipboardConfig(String str, String str2, LocalDate localDate, boolean z, ShouldEnableLLTogglePreset shouldEnableLLTogglePreset, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : localDate, (i & 8) != 0 ? false : z, (i & 16) != 0 ? ShouldEnableLLTogglePreset.NotSet : shouldEnableLLTogglePreset);
    }
}
