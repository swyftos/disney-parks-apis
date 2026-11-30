package com.disney.wdpro.mmdp.allset.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.allset.di.MmdpAllSetFragmentModule;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0010\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/analytics/MmdpAllSetAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "selectedPasses", "", "trackState", "(Ljava/util/List;)V", "trackSetupNewPasses", "()V", "trackActionDone", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpAllSetAnalyticsHelper extends MmdpBaseAnalytics {

    @NotNull
    private static final String ACTION_CONFIRMATION_DONE = "Confirmation_Done";

    @NotNull
    private static final String ACTION_SETUP_NEW_PASSES = "Confirmation_SetUpNewPasses";

    @NotNull
    private static final String KEY_PARTY_SIZE = "partysize";

    @NotNull
    private static final String PAGE_NAME = "tools/digitalpass/enrollment/confirmation";

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpAllSetAnalyticsHelper(@Named(MmdpAllSetFragmentModule.ALL_SET_CALLING_CLASS) @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionDone(@NotNull List<MmdpAnalyticsPass> selectedPasses) {
        Intrinsics.checkNotNullParameter(selectedPasses, "selectedPasses");
        Map defaultAnalyticsMap$default = MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null);
        defaultAnalyticsMap$default.put(MmdpAnalyticsConstants.KEY_PRODUCTS, MmdpAnalyticsProductStringFunctionsKt.getProductString(selectedPasses));
        getAnalyticsHelper().b(ACTION_CONFIRMATION_DONE, defaultAnalyticsMap$default);
    }

    public final void trackSetupNewPasses() {
        getAnalyticsHelper().b(ACTION_SETUP_NEW_PASSES, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    public final void trackState(@NotNull List<MmdpAnalyticsPass> selectedPasses) {
        Intrinsics.checkNotNullParameter(selectedPasses, "selectedPasses");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(KEY_PARTY_SIZE, String.valueOf(selectedPasses.size()));
        linkedHashMap.put(MmdpAnalyticsConstants.KEY_PRODUCTS, MmdpAnalyticsProductStringFunctionsKt.getProductString(selectedPasses));
        getAnalyticsHelper().d(PAGE_NAME, this.callingClass, linkedHashMap);
    }
}
