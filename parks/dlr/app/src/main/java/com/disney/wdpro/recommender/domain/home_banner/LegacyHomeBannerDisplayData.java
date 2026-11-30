package com.disney.wdpro.recommender.domain.home_banner;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData;", "", "productContentId", "", "state", "Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData$LegacyHomeBannerBookingState;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData$LegacyHomeBannerBookingState;)V", "getProductContentId", "()Ljava/lang/String;", "getState", "()Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData$LegacyHomeBannerBookingState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LegacyHomeBannerBookingState", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LegacyHomeBannerDisplayData {
    public static final int $stable = 0;

    @Nullable
    private final String productContentId;

    @Nullable
    private final LegacyHomeBannerBookingState state;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData$LegacyHomeBannerBookingState;", "", "<init>", "(Ljava/lang/String;I)V", "PURCHASED", "PURCHASED_IN_PARK", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum LegacyHomeBannerBookingState {
        PURCHASED,
        PURCHASED_IN_PARK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LegacyHomeBannerBookingState> getEntries() {
            return $ENTRIES;
        }
    }

    public LegacyHomeBannerDisplayData(@Nullable String str, @Nullable LegacyHomeBannerBookingState legacyHomeBannerBookingState) {
        this.productContentId = str;
        this.state = legacyHomeBannerBookingState;
    }

    public static /* synthetic */ LegacyHomeBannerDisplayData copy$default(LegacyHomeBannerDisplayData legacyHomeBannerDisplayData, String str, LegacyHomeBannerBookingState legacyHomeBannerBookingState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = legacyHomeBannerDisplayData.productContentId;
        }
        if ((i & 2) != 0) {
            legacyHomeBannerBookingState = legacyHomeBannerDisplayData.state;
        }
        return legacyHomeBannerDisplayData.copy(str, legacyHomeBannerBookingState);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LegacyHomeBannerBookingState getState() {
        return this.state;
    }

    @NotNull
    public final LegacyHomeBannerDisplayData copy(@Nullable String productContentId, @Nullable LegacyHomeBannerBookingState state) {
        return new LegacyHomeBannerDisplayData(productContentId, state);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyHomeBannerDisplayData)) {
            return false;
        }
        LegacyHomeBannerDisplayData legacyHomeBannerDisplayData = (LegacyHomeBannerDisplayData) other;
        return Intrinsics.areEqual(this.productContentId, legacyHomeBannerDisplayData.productContentId) && this.state == legacyHomeBannerDisplayData.state;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final LegacyHomeBannerBookingState getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.productContentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LegacyHomeBannerBookingState legacyHomeBannerBookingState = this.state;
        return iHashCode + (legacyHomeBannerBookingState != null ? legacyHomeBannerBookingState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegacyHomeBannerDisplayData(productContentId=" + this.productContentId + ", state=" + this.state + ")";
    }
}
