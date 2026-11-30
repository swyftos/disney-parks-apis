package com.disney.wdpro.ma.das.cms.dynamicdata.crash;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a8\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0006\b\u0000\u0010\u0005\u0018\u0001\"\u0006\b\u0001\u0010\u0006\u0018\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0006\b\u0000\u0010\n\u0018\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/analytics/o;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "field", "recordMissingFieldAndReturnString", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Ljava/lang/String;", "K", "V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "recordMissingFieldAndReturnMap", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Ljava/util/Map;", "T", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "recordMissingFieldAndReturnList", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Ljava/util/List;", "ma-das-cms_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CrashHelperExtensionsKt {
    public static final /* synthetic */ <T> List<T> recordMissingFieldAndReturnList(o oVar, String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "field");
        oVar.recordHandledException(new DasMissingMappingException(str));
        return CollectionsKt.emptyList();
    }

    public static final /* synthetic */ <K, V> Map<K, V> recordMissingFieldAndReturnMap(o oVar, String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "field");
        oVar.recordHandledException(new DasMissingMappingException(str));
        return MapsKt.emptyMap();
    }

    @NotNull
    public static final String recordMissingFieldAndReturnString(@NotNull o oVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "field");
        oVar.recordHandledException(new DasMissingMappingException(str));
        return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
    }
}
