package com.disney.wdpro.ma.detail.ui.detail.standard.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.detail.ui.common.analytics.MADetailAnalyticsConstants;
import com.disney.wdpro.ma.detail.ui.common.analytics.product.MADetailAnalyticsProductString;
import com.disney.wdpro.ma.detail.ui.detail.di.MAParkPassDetailsFragmentModule;
import com.disney.wdpro.ma.detail.ui.detail.standard.analytics.MAParkPassDetailsAnalyticsHelper;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0001!B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/analytics/MAParkPassDetailsAnalyticsHelper;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "", "getDefaultAnalyticsMap", "()Ljava/util/Map;", "facilityId", "getFacilityIdWithoutEntity", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/time/LocalDateTime;", "startDateTime", "endDateTime", "getMADetailsAnalyticsTimeFormat", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Ljava/lang/String;", "", "trackCancelParkPassAction", "()V", "", "partySize", "experienceName", "parkName", "trackSelectedParkPassDetails", "(ILjava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAParkPassDetailsAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAParkPassDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/detail/ui/detail/standard/analytics/MAParkPassDetailsAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class MAParkPassDetailsAnalyticsHelper {

    @NotNull
    private static final String ENTITY_TYPE = ";entityType";

    @NotNull
    private static final String PAGE_NAME = "tools/fastpassplus/selections/myplans/detailview";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @NotNull
    private final x time;

    @Inject
    public MAParkPassDetailsAnalyticsHelper(@Named(MAParkPassDetailsFragmentModule.MA_DETAILS_PARK_PASS_CALLING_CLASS) @NotNull String str, @NotNull k kVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.callingClass = str;
        this.analyticsHelper = kVar;
        this.time = xVar;
    }

    private final Map<String, String> getDefaultAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MADetailAnalyticsConstants.KEY_LINK_CATEGORY, "FastPassMod");
        return linkedHashMap;
    }

    private final String getFacilityIdWithoutEntity(String facilityId) {
        int iIndexOf$default = StringsKt.indexOf$default(facilityId, ENTITY_TYPE, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return facilityId;
        }
        String strSubstring = facilityId.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final String getMADetailsAnalyticsTimeFormat(LocalDateTime startDateTime, LocalDateTime endDateTime) {
        String str = "";
        if (startDateTime != null) {
            str = "" + startDateTime.format(DateTimeFormatter.ofPattern("hh:mm a"));
        }
        if (endDateTime == null) {
            return str;
        }
        return str + " - " + endDateTime.format(DateTimeFormatter.ofPattern("hh:mm a"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackSelectedParkPassDetails$lambda$0(MAParkPassDetailsAnalyticsHelper mAParkPassDetailsAnalyticsHelper, LocalDateTime localDateTime, LocalDateTime localDateTime2, MADetailAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar(MADetailAnalyticsConstants.EVAR42 + mAParkPassDetailsAnalyticsHelper.getMADetailsAnalyticsTimeFormat(localDateTime, localDateTime2));
        return Unit.INSTANCE;
    }

    public final void trackCancelParkPassAction() {
        this.analyticsHelper.b(MADetailAnalyticsConstants.ACTION_CANCEL_KEY, getDefaultAnalyticsMap());
    }

    public final void trackSelectedParkPassDetails(int partySize, @Nullable final LocalDateTime startDateTime, @Nullable final LocalDateTime endDateTime, @NotNull String experienceName, @NotNull String parkName, @NotNull String facilityId) {
        String str;
        String strValueOf;
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        String string = MADetailAnalyticsProductString.INSTANCE.createProductString("FastPassMod", getFacilityIdWithoutEntity(facilityId), partySize, new Function1() { // from class: dz.a
            public final Object invoke(Object obj) {
                return MAParkPassDetailsAnalyticsHelper.trackSelectedParkPassDetails$lambda$0(this.a, startDateTime, endDateTime, (MADetailAnalyticsProductString.Builder) obj);
            }
        }).toString();
        Map<String, String> defaultAnalyticsMap = getDefaultAnalyticsMap();
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_PARTY_SIZE, String.valueOf(partySize));
        String str2 = "";
        if (startDateTime == null || (str = startDateTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"))) == null) {
            str = "";
        }
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_DATE, str);
        if (startDateTime != null && (strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), startDateTime.toLocalDate()))) != null) {
            str2 = strValueOf;
        }
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_WINDOW, str2);
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_PAGE_DETAIL_NAME, experienceName);
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_FASTPASS_PARK, parkName);
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_LINK_CATEGORY, "FastPassMod");
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_STORE, "FastPass+");
        defaultAnalyticsMap.put(MADetailAnalyticsConstants.KEY_PRODUCTS, string);
        this.analyticsHelper.d(PAGE_NAME, this.callingClass, defaultAnalyticsMap);
    }
}
