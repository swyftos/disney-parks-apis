package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0005J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "", "clickType", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickType;", "value", "", "<init>", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickType;Ljava/lang/String;)V", "toAnalyticsLinkTypeString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderAnalyticsCardClickTypeInfo {
    public static final int $stable = 0;

    @NotNull
    private final RecommenderAnalyticsCardClickType clickType;

    @NotNull
    private final String value;

    public RecommenderAnalyticsCardClickTypeInfo(@NotNull RecommenderAnalyticsCardClickType recommenderAnalyticsCardClickType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(recommenderAnalyticsCardClickType, "clickType");
        Intrinsics.checkNotNullParameter(str, "value");
        this.clickType = recommenderAnalyticsCardClickType;
        this.value = str;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final RecommenderAnalyticsCardClickType getClickType() {
        return this.clickType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getValue() {
        return this.value;
    }

    public static /* synthetic */ RecommenderAnalyticsCardClickTypeInfo copy$default(RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo, RecommenderAnalyticsCardClickType recommenderAnalyticsCardClickType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            recommenderAnalyticsCardClickType = recommenderAnalyticsCardClickTypeInfo.clickType;
        }
        if ((i & 2) != 0) {
            str = recommenderAnalyticsCardClickTypeInfo.value;
        }
        return recommenderAnalyticsCardClickTypeInfo.copy(recommenderAnalyticsCardClickType, str);
    }

    @NotNull
    public final RecommenderAnalyticsCardClickTypeInfo copy(@NotNull RecommenderAnalyticsCardClickType clickType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(value, "value");
        return new RecommenderAnalyticsCardClickTypeInfo(clickType, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderAnalyticsCardClickTypeInfo)) {
            return false;
        }
        RecommenderAnalyticsCardClickTypeInfo recommenderAnalyticsCardClickTypeInfo = (RecommenderAnalyticsCardClickTypeInfo) other;
        return this.clickType == recommenderAnalyticsCardClickTypeInfo.clickType && Intrinsics.areEqual(this.value, recommenderAnalyticsCardClickTypeInfo.value);
    }

    public int hashCode() {
        return (this.clickType.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public final String toAnalyticsLinkTypeString() {
        return this.clickType.getType() + RecommenderConstants.COLON + this.value;
    }

    @NotNull
    public String toString() {
        return "RecommenderAnalyticsCardClickTypeInfo(clickType=" + this.clickType + ", value=" + this.value + ")";
    }
}
