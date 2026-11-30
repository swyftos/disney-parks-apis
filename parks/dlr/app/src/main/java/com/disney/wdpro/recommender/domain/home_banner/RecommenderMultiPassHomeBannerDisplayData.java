package com.disney.wdpro.recommender.domain.home_banner;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "", "multiPassHomeBannerDisplayData", "Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData;", "legacyHomeBannerDisplayData", "Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData;", "<init>", "(Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData;Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData;)V", "getMultiPassHomeBannerDisplayData", "()Lcom/disney/wdpro/recommender/domain/home_banner/MultiPassHomeBannerData;", "getLegacyHomeBannerDisplayData", "()Lcom/disney/wdpro/recommender/domain/home_banner/LegacyHomeBannerDisplayData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderMultiPassHomeBannerDisplayData {
    public static final int $stable = 8;

    @Nullable
    private final LegacyHomeBannerDisplayData legacyHomeBannerDisplayData;

    @Nullable
    private final MultiPassHomeBannerData multiPassHomeBannerDisplayData;

    public RecommenderMultiPassHomeBannerDisplayData(@Nullable MultiPassHomeBannerData multiPassHomeBannerData, @Nullable LegacyHomeBannerDisplayData legacyHomeBannerDisplayData) {
        this.multiPassHomeBannerDisplayData = multiPassHomeBannerData;
        this.legacyHomeBannerDisplayData = legacyHomeBannerDisplayData;
    }

    public static /* synthetic */ RecommenderMultiPassHomeBannerDisplayData copy$default(RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData, MultiPassHomeBannerData multiPassHomeBannerData, LegacyHomeBannerDisplayData legacyHomeBannerDisplayData, int i, Object obj) {
        if ((i & 1) != 0) {
            multiPassHomeBannerData = recommenderMultiPassHomeBannerDisplayData.multiPassHomeBannerDisplayData;
        }
        if ((i & 2) != 0) {
            legacyHomeBannerDisplayData = recommenderMultiPassHomeBannerDisplayData.legacyHomeBannerDisplayData;
        }
        return recommenderMultiPassHomeBannerDisplayData.copy(multiPassHomeBannerData, legacyHomeBannerDisplayData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MultiPassHomeBannerData getMultiPassHomeBannerDisplayData() {
        return this.multiPassHomeBannerDisplayData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LegacyHomeBannerDisplayData getLegacyHomeBannerDisplayData() {
        return this.legacyHomeBannerDisplayData;
    }

    @NotNull
    public final RecommenderMultiPassHomeBannerDisplayData copy(@Nullable MultiPassHomeBannerData multiPassHomeBannerDisplayData, @Nullable LegacyHomeBannerDisplayData legacyHomeBannerDisplayData) {
        return new RecommenderMultiPassHomeBannerDisplayData(multiPassHomeBannerDisplayData, legacyHomeBannerDisplayData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderMultiPassHomeBannerDisplayData)) {
            return false;
        }
        RecommenderMultiPassHomeBannerDisplayData recommenderMultiPassHomeBannerDisplayData = (RecommenderMultiPassHomeBannerDisplayData) other;
        return Intrinsics.areEqual(this.multiPassHomeBannerDisplayData, recommenderMultiPassHomeBannerDisplayData.multiPassHomeBannerDisplayData) && Intrinsics.areEqual(this.legacyHomeBannerDisplayData, recommenderMultiPassHomeBannerDisplayData.legacyHomeBannerDisplayData);
    }

    @Nullable
    public final LegacyHomeBannerDisplayData getLegacyHomeBannerDisplayData() {
        return this.legacyHomeBannerDisplayData;
    }

    @Nullable
    public final MultiPassHomeBannerData getMultiPassHomeBannerDisplayData() {
        return this.multiPassHomeBannerDisplayData;
    }

    public int hashCode() {
        MultiPassHomeBannerData multiPassHomeBannerData = this.multiPassHomeBannerDisplayData;
        int iHashCode = (multiPassHomeBannerData == null ? 0 : multiPassHomeBannerData.hashCode()) * 31;
        LegacyHomeBannerDisplayData legacyHomeBannerDisplayData = this.legacyHomeBannerDisplayData;
        return iHashCode + (legacyHomeBannerDisplayData != null ? legacyHomeBannerDisplayData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderMultiPassHomeBannerDisplayData(multiPassHomeBannerDisplayData=" + this.multiPassHomeBannerDisplayData + ", legacyHomeBannerDisplayData=" + this.legacyHomeBannerDisplayData + ")";
    }
}
