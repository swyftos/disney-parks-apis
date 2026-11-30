package com.disney.wdpro.recommender.core.themer;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"withAccessibilityHeader", "", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "withAccessibilityButton", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RecommenderThemerKt {
    @NotNull
    public static final String withAccessibilityButton(@NotNull String str, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        return recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, str)));
    }

    @NotNull
    public static final String withAccessibilityHeader(@NotNull String str, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        return recommenderThemer.getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, str)));
    }
}
