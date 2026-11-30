package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperiencePremierBannerContextMap;", "", "parkName", "", "sList", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperiencePremierBannerContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String parkName;

    @NotNull
    private final String sList;

    public OrionExperiencePremierBannerContextMap(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "sList");
        this.parkName = str;
        this.sList = str2;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, OrionCommonAnalyticsConstants.VALUE_PREMIER_BANNER), TuplesKt.to("location", this.parkName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.sList)});
    }
}
