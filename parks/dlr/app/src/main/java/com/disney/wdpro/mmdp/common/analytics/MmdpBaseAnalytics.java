package com.disney.wdpro.mmdp.common.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.ext.NavigationEventExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "linkCategory", "", "", "getDefaultAnalyticsMap", "(Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;)Ljava/util/Map;", "action", "", "trackActionWithDefaultMap", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "trackBackAction", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "DigitalPassLinkCategory", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class MmdpBaseAnalytics {

    @NotNull
    private final k analyticsHelper;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics$DigitalPassLinkCategory;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "DIGITAL_PASS", "DIGITAL_PASS_MOD", "toString", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum DigitalPassLinkCategory {
        DIGITAL_PASS(MmdpAnalyticsConstants.VALUE_ENROLL_LINK_CATEGORY),
        DIGITAL_PASS_MOD(MmdpAnalyticsConstants.VALUE_MANAGE_LINK_CATEGORY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        DigitalPassLinkCategory(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<DigitalPassLinkCategory> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    public MmdpBaseAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    public static /* synthetic */ Map getDefaultAnalyticsMap$default(MmdpBaseAnalytics mmdpBaseAnalytics, DigitalPassLinkCategory digitalPassLinkCategory, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDefaultAnalyticsMap");
        }
        if ((i & 1) != 0) {
            digitalPassLinkCategory = DigitalPassLinkCategory.DIGITAL_PASS;
        }
        return mmdpBaseAnalytics.getDefaultAnalyticsMap(digitalPassLinkCategory);
    }

    @NotNull
    protected final k getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    @NotNull
    protected final Map<String, String> getDefaultAnalyticsMap(@NotNull DigitalPassLinkCategory linkCategory) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, linkCategory.toString());
        return linkedHashMap;
    }

    protected final void trackActionWithDefaultMap(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.analyticsHelper.b(action, getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    public void trackBackAction(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.analyticsHelper.b(NavigationEventExtensionsKt.toAnalyticsAction(event), getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
