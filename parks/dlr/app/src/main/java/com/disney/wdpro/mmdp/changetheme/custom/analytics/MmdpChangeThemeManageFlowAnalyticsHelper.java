package com.disney.wdpro.mmdp.changetheme.custom.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductString;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeManageFlowAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "Lcom/disney/wdpro/mmdp/changetheme/custom/analytics/MmdpChangeThemeAnalyticsHelper;", "", "callerClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", "trackState", "()V", "changedAssetId", "previousAssetId", "passId", "trackThemeSelected", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpChangeThemeManageFlowAnalyticsHelper extends MmdpBaseAnalytics implements MmdpChangeThemeAnalyticsHelper {

    @NotNull
    private static final String ACTION_CHANGE_DESIGN_SAVE = "ChangeDesign_Save";

    @NotNull
    private static final String KEY_MODIFICATION_TYPE = "modification.type";

    @NotNull
    private static final String PAGE_NAME = "tools/digitalpass/modify/selecttheme";

    @NotNull
    private static final String VALUE_MODIFICATION_TYPE = "Design";

    @NotNull
    private final String callerClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpChangeThemeManageFlowAnalyticsHelper(@NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callerClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callerClass = str;
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper
    public void trackState() {
        getAnalyticsHelper().d(PAGE_NAME, this.callerClass, getDefaultAnalyticsMap(MmdpBaseAnalytics.DigitalPassLinkCategory.DIGITAL_PASS_MOD));
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.analytics.MmdpChangeThemeAnalyticsHelper
    public void trackThemeSelected(@NotNull String changedAssetId, @NotNull String previousAssetId, @Nullable String passId) {
        Intrinsics.checkNotNullParameter(changedAssetId, "changedAssetId");
        Intrinsics.checkNotNullParameter(previousAssetId, "previousAssetId");
        Map<String, String> defaultAnalyticsMap = getDefaultAnalyticsMap(MmdpBaseAnalytics.DigitalPassLinkCategory.DIGITAL_PASS_MOD);
        String string = MmdpAnalyticsProductString.Companion.createProductString$default(MmdpAnalyticsProductString.INSTANCE, MmdpAnalyticsConstants.VALUE_MANAGE_LINK_CATEGORY, changedAssetId, 1, null, null, 24, null).toString();
        defaultAnalyticsMap.put(MmdpAnalyticsConstants.KEY_ASSET_ID, previousAssetId);
        defaultAnalyticsMap.put(KEY_MODIFICATION_TYPE, VALUE_MODIFICATION_TYPE);
        defaultAnalyticsMap.put(MmdpAnalyticsConstants.KEY_PRODUCTS, string);
        getAnalyticsHelper().b(ACTION_CHANGE_DESIGN_SAVE, defaultAnalyticsMap);
    }
}
