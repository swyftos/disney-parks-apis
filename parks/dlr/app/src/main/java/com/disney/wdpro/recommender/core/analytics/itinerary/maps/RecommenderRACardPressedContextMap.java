package com.disney.wdpro.recommender.core.analytics.itinerary.maps;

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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/maps/RecommenderRACardPressedContextMap;", "", "productString", "", "searchDate", "Ljava/time/LocalDate;", "linkType", "parkName", "sListString", "status", "searchWindow", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderRACardPressedContextMap {
    public static final int $stable = 8;

    @NotNull
    private final String linkType;

    @Nullable
    private final String parkName;

    @NotNull
    private final String productString;

    @NotNull
    private final String sListString;

    @Nullable
    private final LocalDate searchDate;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String status;

    public RecommenderRACardPressedContextMap(@NotNull String str, @Nullable LocalDate localDate, @NotNull String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "productString");
        Intrinsics.checkNotNullParameter(str2, "linkType");
        Intrinsics.checkNotNullParameter(str4, "sListString");
        Intrinsics.checkNotNullParameter(str5, "status");
        Intrinsics.checkNotNullParameter(str6, "searchWindow");
        this.productString = str;
        this.searchDate = localDate;
        this.linkType = str2;
        this.parkName = str3;
        this.sListString = str4;
        this.status = str5;
        this.searchWindow = str6;
    }

    @NotNull
    public final Map<String, String> build() {
        String str;
        Pair pair = TuplesKt.to("&&products", this.productString);
        Pair pair2 = TuplesKt.to("page.detailname", "Reminder");
        Pair pair3 = TuplesKt.to("contentid", "com.disney.itinerary.geniereminder");
        Pair pair4 = TuplesKt.to("flow.name", "Genie_Itinerary");
        Pair pair5 = TuplesKt.to("link.category", "MyDay");
        Pair pair6 = TuplesKt.to("link.type", this.linkType);
        String str2 = this.parkName;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Pair pair7 = TuplesKt.to("location", str2);
        Pair pair8 = TuplesKt.to("s.list1", this.sListString);
        LocalDate localDate = this.searchDate;
        if (localDate != null && (str = localDate.format(DateTimeFormatterPatterns.INSTANCE.getServiceYearDayMonthPattern())) != null) {
            str3 = str;
        }
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to("search.date", str3), TuplesKt.to("search.windowdays", this.searchWindow), TuplesKt.to("status", this.status)});
    }
}
