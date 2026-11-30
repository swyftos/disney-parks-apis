package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionModificationExperienceAnalyticsScreenLoadContextMap;", "", "parkName", "", "onBoardingStatus", "productString", "eventsString", "searchDate", "availableExperiences", "", "slist", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionModificationExperienceAnalyticsScreenLoadContextMap {
    public static final int $stable = 0;
    private final int availableExperiences;

    @NotNull
    private final String eventsString;

    @NotNull
    private final String onBoardingStatus;

    @NotNull
    private final String parkName;

    @NotNull
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String slist;

    public OrionModificationExperienceAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "parkName");
        Intrinsics.checkNotNullParameter(str2, "onBoardingStatus");
        Intrinsics.checkNotNullParameter(str3, "productString");
        Intrinsics.checkNotNullParameter(str4, "eventsString");
        Intrinsics.checkNotNullParameter(str5, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "slist");
        this.parkName = str;
        this.onBoardingStatus = str2;
        this.productString = str3;
        this.eventsString = str4;
        this.searchDate = str5;
        this.availableExperiences = i;
        this.slist = str6;
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onBoardingStatus), TuplesKt.to("location", this.parkName), TuplesKt.to("search.results", String.valueOf(this.availableExperiences)), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.eventsString), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist)});
    }
}
