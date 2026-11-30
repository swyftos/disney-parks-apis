package com.disney.wdpro.mmdp.changetheme.custom.analytics;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeEnrollAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "", "callerClass", "Lqm/j;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lqm/j;)V", "", "trackState", "()V", "changedAssetId", "previousAssetId", "passId", "trackThemeSelected", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpChangeThemeEnrollAnalyticsHelper extends MmdpBaseAnalytics implements MmdpChangeThemeAnalyticsHelper {
    private static final String ACTION_SELECT_THEME_SAVE = "SelectTheme_Save";
    public static final String PAGE_NAME = "tools/digitalpass/enrollment/selecttheme";
    private final String callerClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpChangeThemeEnrollAnalyticsHelper(String str, j jVar) {
        super(jVar);
        Intrinsics.checkNotNullParameter(str, "callerClass");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.callerClass = str;
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper
    public void trackState() {
        getAnalyticsHelper().d(PAGE_NAME, this.callerClass, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper
    public void trackThemeSelected(String changedAssetId, String previousAssetId, String passId) {
        Intrinsics.checkNotNullParameter(changedAssetId, "changedAssetId");
        Intrinsics.checkNotNullParameter(previousAssetId, "previousAssetId");
        Map defaultAnalyticsMap$default = MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null);
        defaultAnalyticsMap$default.put(MmdpAnalyticsConstants.KEY_ASSET_ID, changedAssetId);
        getAnalyticsHelper().b(ACTION_SELECT_THEME_SAVE, defaultAnalyticsMap$default);
    }
}
