package com.disney.wdpro.ma.das.ui.common.analytics;

import com.disney.wdpro.analytics.k;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics;", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics$DasLinkCategory;", "linkCategory", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "getDefaultAnalyticsMap", "(Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics$DasLinkCategory;)Ljava/util/Map;", "action", _UrlKt.FRAGMENT_ENCODE_SET, "trackActionWithDefaultMap", "(Ljava/lang/String;)V", _UrlKt.FRAGMENT_ENCODE_SET, "contextMap", "trackAction", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "DasLinkCategory", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class DasCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/analytics/DasCommonAnalytics$DasLinkCategory;", _UrlKt.FRAGMENT_ENCODE_SET, "value", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DasLinkCategory {
        DAS(DasCommonAnalyticsConstants.VALUE_DAS_LINK_CATEGORY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        DasLinkCategory(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<DasLinkCategory> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public DasCommonAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final Map<String, String> getDefaultAnalyticsMap(DasLinkCategory linkCategory) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(DasCommonAnalyticsConstants.KEY_LINK_CATEGORY, linkCategory.toString());
        return linkedHashMap;
    }

    static /* synthetic */ Map getDefaultAnalyticsMap$default(DasCommonAnalytics dasCommonAnalytics, DasLinkCategory dasLinkCategory, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDefaultAnalyticsMap");
        }
        if ((i & 1) != 0) {
            dasLinkCategory = DasLinkCategory.DAS;
        }
        return dasCommonAnalytics.getDefaultAnalyticsMap(dasLinkCategory);
    }

    @NotNull
    protected final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    protected final void trackAction(@NotNull String action, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        this.analyticsHelper.b(action, contextMap);
    }

    protected final void trackActionWithDefaultMap(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.analyticsHelper.b(action, getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
