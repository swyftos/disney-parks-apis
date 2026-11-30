package com.disney.wdpro.recommender.core.analytics.itinerary;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderPremierBannerPressedContextMap;", "", "linkType", "", "parkName", "sListString", "searchDate", "searchWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPremierBannerPressedContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String linkType;

    @Nullable
    private final String parkName;

    @NotNull
    private final String sListString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchWindow;

    public RecommenderPremierBannerPressedContextMap(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "linkType");
        Intrinsics.checkNotNullParameter(str3, "sListString");
        Intrinsics.checkNotNullParameter(str4, "searchDate");
        Intrinsics.checkNotNullParameter(str5, "searchWindow");
        this.linkType = str;
        this.parkName = str2;
        this.sListString = str3;
        this.searchDate = str4;
        this.searchWindow = str5;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(RecommenderBundleBannerAnalyticsConstants.KEY_CONTENT_ID, RecommenderBundleBannerAnalyticsConstants.PREMIER_CONTENT_ID), TuplesKt.to("link.category", "MyDay"), TuplesKt.to("link.type", this.linkType), TuplesKt.to("s.list1", this.sListString), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", this.searchWindow)});
        String str = this.parkName;
        if (str != null) {
            mapMutableMapOf.put("location", str);
        }
        return mapMutableMapOf;
    }
}
