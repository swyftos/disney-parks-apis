package com.disney.wdpro.ma.detail.ui.detail.nonstandard.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.detail.ui.common.analytics.MADetailAnalyticsConstants;
import com.disney.wdpro.ma.detail.ui.detail.di.MANonStandardDetailsFragmentModule;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ1\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/analytics/MANonStandardDetailsAnalyticsHelper;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "", "getDefaultAnalyticsMap", "()Ljava/util/Map;", "", "trackGetDirections", "()V", "trackAccessibilityOtherInfoExpandOrCollapse", "", "partySize", "Ljava/time/LocalDateTime;", "startDateTime", "endDateTime", "", "isDisabilityAccessService", "trackSelectedNonStandardPassDetails", "(ILjava/time/LocalDateTime;Ljava/time/LocalDateTime;Z)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMANonStandardDetailsAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANonStandardDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/analytics/MANonStandardDetailsAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class MANonStandardDetailsAnalyticsHelper {

    @NotNull
    private static final String KEY_END_DATE = "fastpass.enddate";

    @NotNull
    private static final String KEY_FAST_PASS_TYPE_DAS = "fastpass.das";

    @NotNull
    private static final String KEY_FAST_PASS_TYPE_NON_STANDARD = "fastpass.nonstandard";

    @NotNull
    private static final String KEY_START_DATE = "fastpass.startdate";

    @NotNull
    private static final String PAGE_NAME = "tools/fastpassplus/selections/myplans/detailview";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private final x time;

    @Inject
    public MANonStandardDetailsAnalyticsHelper(@Named(MANonStandardDetailsFragmentModule.MA_DETAILS_NON_STANDARD_PASS_CALLING_CLASS) @NotNull String str, @NotNull k kVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.analyticsHelper = kVar;
        this.time = xVar;
    }

    private final Map<String, String> getDefaultAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MADetailAnalyticsConstants.KEY_LINK_CATEGORY, "FastPass+");
        return linkedHashMap;
    }

    public final void trackAccessibilityOtherInfoExpandOrCollapse() {
        this.analyticsHelper.b(MADetailAnalyticsConstants.ACTION_FP_DETAIL_MORE_INFO, getDefaultAnalyticsMap());
    }

    public final void trackGetDirections() {
        this.analyticsHelper.b(MADetailAnalyticsConstants.ACTION_GET_DIRECTIONS, getDefaultAnalyticsMap());
    }

    public final void trackSelectedNonStandardPassDetails(int partySize, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, boolean isDisabilityAccessService) {
        String str;
        String str2;
        String strValueOf;
        Map<String, String> defaultAnalyticsMap = getDefaultAnalyticsMap();
        if (startDateTime == null || (str = startDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))) == null) {
            str = "";
        }
        if (endDateTime == null || (str2 = endDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))) == null) {
            str2 = str;
        }
        if (startDateTime == null || (strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), startDateTime.toLocalDate()))) == null) {
            strValueOf = "0";
        }
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_WINDOW, strValueOf);
        defaultAnalyticsMap.put(KEY_START_DATE, str);
        defaultAnalyticsMap.put(KEY_END_DATE, str2);
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_PARTY_SIZE, String.valueOf(partySize));
        defaultAnalyticsMap.put(isDisabilityAccessService ? KEY_FAST_PASS_TYPE_DAS : KEY_FAST_PASS_TYPE_NON_STANDARD, "1");
        this.analyticsHelper.d(PAGE_NAME, this.callingClass, defaultAnalyticsMap);
    }
}
