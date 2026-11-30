package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderBundleBannerPressedContextMap;", "", "linkType", "", "parkName", "oneSourceID", "facilityName", "sListString", "searchDate", "Ljava/time/LocalDate;", "status", "searchWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderBundleBannerPressedContextMap {
    public static final int $stable = 8;

    @Nullable
    private final String facilityName;

    @NotNull
    private final String linkType;

    @Nullable
    private final String oneSourceID;

    @Nullable
    private final String parkName;

    @NotNull
    private final String sListString;

    @NotNull
    private final LocalDate searchDate;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String status;

    public RecommenderBundleBannerPressedContextMap(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull LocalDate localDate, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "linkType");
        Intrinsics.checkNotNullParameter(str5, "sListString");
        Intrinsics.checkNotNullParameter(localDate, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "status");
        Intrinsics.checkNotNullParameter(str7, "searchWindow");
        this.linkType = str;
        this.parkName = str2;
        this.oneSourceID = str3;
        this.facilityName = str4;
        this.sListString = str5;
        this.searchDate = localDate;
        this.status = str6;
        this.searchWindow = str7;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(RecommenderBundleBannerAnalyticsConstants.KEY_CONTENT_ID, RecommenderBundleBannerAnalyticsConstants.CONTENT_ID), TuplesKt.to("link.category", "MyDay"), TuplesKt.to("link.type", this.linkType), TuplesKt.to("s.list1", this.sListString), TuplesKt.to("search.date", this.searchDate.format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern())), TuplesKt.to("search.windowdays", this.searchWindow), TuplesKt.to("status", this.status)});
        String str = this.parkName;
        if (str != null) {
            mapMutableMapOf.put("location", str);
        }
        String str2 = this.oneSourceID;
        if (str2 != null) {
            mapMutableMapOf.put("onesourceid", str2);
        }
        String str3 = this.facilityName;
        if (str3 != null) {
            mapMutableMapOf.put("page.detailname", str3);
        }
        return mapMutableMapOf;
    }
}
