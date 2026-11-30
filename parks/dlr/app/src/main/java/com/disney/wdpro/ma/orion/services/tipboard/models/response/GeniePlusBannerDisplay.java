package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplay;", "", "bannerAvailabilityDisplayState", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplay$BannerAvailabilityDisplayState;", "bannerBookingSelectionDisplayState", "", "bannerDisplayTime", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplay$BannerAvailabilityDisplayState;Ljava/lang/String;Ljava/lang/String;)V", "getBannerAvailabilityDisplayState", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplay$BannerAvailabilityDisplayState;", "getBannerBookingSelectionDisplayState", "()Ljava/lang/String;", "getBannerDisplayTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "BannerAvailabilityDisplayState", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GeniePlusBannerDisplay {

    @Nullable
    private final BannerAvailabilityDisplayState bannerAvailabilityDisplayState;

    @Nullable
    private final String bannerBookingSelectionDisplayState;

    @Nullable
    private final String bannerDisplayTime;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusBannerDisplay$BannerAvailabilityDisplayState;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "UNAVAILABLE", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BannerAvailabilityDisplayState {
        AVAILABLE,
        UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BannerAvailabilityDisplayState> getEntries() {
            return $ENTRIES;
        }
    }

    public GeniePlusBannerDisplay(@Nullable BannerAvailabilityDisplayState bannerAvailabilityDisplayState, @Nullable String str, @Nullable String str2) {
        this.bannerAvailabilityDisplayState = bannerAvailabilityDisplayState;
        this.bannerBookingSelectionDisplayState = str;
        this.bannerDisplayTime = str2;
    }

    public static /* synthetic */ GeniePlusBannerDisplay copy$default(GeniePlusBannerDisplay geniePlusBannerDisplay, BannerAvailabilityDisplayState bannerAvailabilityDisplayState, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bannerAvailabilityDisplayState = geniePlusBannerDisplay.bannerAvailabilityDisplayState;
        }
        if ((i & 2) != 0) {
            str = geniePlusBannerDisplay.bannerBookingSelectionDisplayState;
        }
        if ((i & 4) != 0) {
            str2 = geniePlusBannerDisplay.bannerDisplayTime;
        }
        return geniePlusBannerDisplay.copy(bannerAvailabilityDisplayState, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BannerAvailabilityDisplayState getBannerAvailabilityDisplayState() {
        return this.bannerAvailabilityDisplayState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerDisplayTime() {
        return this.bannerDisplayTime;
    }

    @NotNull
    public final GeniePlusBannerDisplay copy(@Nullable BannerAvailabilityDisplayState bannerAvailabilityDisplayState, @Nullable String bannerBookingSelectionDisplayState, @Nullable String bannerDisplayTime) {
        return new GeniePlusBannerDisplay(bannerAvailabilityDisplayState, bannerBookingSelectionDisplayState, bannerDisplayTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeniePlusBannerDisplay)) {
            return false;
        }
        GeniePlusBannerDisplay geniePlusBannerDisplay = (GeniePlusBannerDisplay) other;
        return this.bannerAvailabilityDisplayState == geniePlusBannerDisplay.bannerAvailabilityDisplayState && Intrinsics.areEqual(this.bannerBookingSelectionDisplayState, geniePlusBannerDisplay.bannerBookingSelectionDisplayState) && Intrinsics.areEqual(this.bannerDisplayTime, geniePlusBannerDisplay.bannerDisplayTime);
    }

    @Nullable
    public final BannerAvailabilityDisplayState getBannerAvailabilityDisplayState() {
        return this.bannerAvailabilityDisplayState;
    }

    @Nullable
    public final String getBannerBookingSelectionDisplayState() {
        return this.bannerBookingSelectionDisplayState;
    }

    @Nullable
    public final String getBannerDisplayTime() {
        return this.bannerDisplayTime;
    }

    public int hashCode() {
        BannerAvailabilityDisplayState bannerAvailabilityDisplayState = this.bannerAvailabilityDisplayState;
        int iHashCode = (bannerAvailabilityDisplayState == null ? 0 : bannerAvailabilityDisplayState.hashCode()) * 31;
        String str = this.bannerBookingSelectionDisplayState;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bannerDisplayTime;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeniePlusBannerDisplay(bannerAvailabilityDisplayState=" + this.bannerAvailabilityDisplayState + ", bannerBookingSelectionDisplayState=" + this.bannerBookingSelectionDisplayState + ", bannerDisplayTime=" + this.bannerDisplayTime + ")";
    }
}
