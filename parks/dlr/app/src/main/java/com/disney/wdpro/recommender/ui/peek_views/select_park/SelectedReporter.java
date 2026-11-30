package com.disney.wdpro.recommender.ui.peek_views.select_park;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/select_park/SelectedReporter;", "", "parkName", "", "facilityId", "parkHours", "hopperHours", "locationIconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "getFacilityId", "getParkHours", "getHopperHours", "getLocationIconUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SelectedReporter {
    public static final int $stable = 0;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String hopperHours;

    @NotNull
    private final String locationIconUrl;

    @NotNull
    private final String parkHours;

    @NotNull
    private final String parkName;

    public SelectedReporter(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(str3, "parkHours");
        Intrinsics.checkNotNullParameter(str4, "hopperHours");
        Intrinsics.checkNotNullParameter(str5, "locationIconUrl");
        this.parkName = str;
        this.facilityId = str2;
        this.parkHours = str3;
        this.hopperHours = str4;
        this.locationIconUrl = str5;
    }

    public static /* synthetic */ SelectedReporter copy$default(SelectedReporter selectedReporter, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectedReporter.parkName;
        }
        if ((i & 2) != 0) {
            str2 = selectedReporter.facilityId;
        }
        if ((i & 4) != 0) {
            str3 = selectedReporter.parkHours;
        }
        if ((i & 8) != 0) {
            str4 = selectedReporter.hopperHours;
        }
        if ((i & 16) != 0) {
            str5 = selectedReporter.locationIconUrl;
        }
        String str6 = str5;
        String str7 = str3;
        return selectedReporter.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkHours() {
        return this.parkHours;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHopperHours() {
        return this.hopperHours;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocationIconUrl() {
        return this.locationIconUrl;
    }

    @NotNull
    public final SelectedReporter copy(@NotNull String parkName, @NotNull String facilityId, @NotNull String parkHours, @NotNull String hopperHours, @NotNull String locationIconUrl) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(parkHours, "parkHours");
        Intrinsics.checkNotNullParameter(hopperHours, "hopperHours");
        Intrinsics.checkNotNullParameter(locationIconUrl, "locationIconUrl");
        return new SelectedReporter(parkName, facilityId, parkHours, hopperHours, locationIconUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedReporter)) {
            return false;
        }
        SelectedReporter selectedReporter = (SelectedReporter) other;
        return Intrinsics.areEqual(this.parkName, selectedReporter.parkName) && Intrinsics.areEqual(this.facilityId, selectedReporter.facilityId) && Intrinsics.areEqual(this.parkHours, selectedReporter.parkHours) && Intrinsics.areEqual(this.hopperHours, selectedReporter.hopperHours) && Intrinsics.areEqual(this.locationIconUrl, selectedReporter.locationIconUrl);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getHopperHours() {
        return this.hopperHours;
    }

    @NotNull
    public final String getLocationIconUrl() {
        return this.locationIconUrl;
    }

    @NotNull
    public final String getParkHours() {
        return this.parkHours;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    public int hashCode() {
        return (((((((this.parkName.hashCode() * 31) + this.facilityId.hashCode()) * 31) + this.parkHours.hashCode()) * 31) + this.hopperHours.hashCode()) * 31) + this.locationIconUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedReporter(parkName=" + this.parkName + ", facilityId=" + this.facilityId + ", parkHours=" + this.parkHours + ", hopperHours=" + this.hopperHours + ", locationIconUrl=" + this.locationIconUrl + ")";
    }
}
