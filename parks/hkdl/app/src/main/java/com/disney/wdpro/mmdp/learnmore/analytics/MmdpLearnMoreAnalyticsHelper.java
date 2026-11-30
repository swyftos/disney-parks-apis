package com.disney.wdpro.mmdp.learnmore.analytics;

import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.learnmore.di.MmdpLearnMoreModule;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/analytics/MmdpLearnMoreAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "", "callingClass", "Lqm/j;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lqm/j;)V", "", "trackStateLearnMoreScreenLoad", "()V", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLearnMoreAnalyticsHelper extends MmdpBaseAnalytics {
    private static final String PAGE_NAME = "tools/digitalpass/moreinformation";
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpLearnMoreAnalyticsHelper(@Named(MmdpLearnMoreModule.LEARN_MORE_CALLING_CLASS) String str, j jVar) {
        super(jVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackStateLearnMoreScreenLoad() {
        getAnalyticsHelper().d(PAGE_NAME, this.callingClass, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
