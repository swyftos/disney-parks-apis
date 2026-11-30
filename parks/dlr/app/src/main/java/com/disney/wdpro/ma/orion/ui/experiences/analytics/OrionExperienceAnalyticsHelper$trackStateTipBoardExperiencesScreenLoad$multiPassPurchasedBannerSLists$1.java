package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionExperienceAnalyticsHelper$trackStateTipBoardExperiencesScreenLoad$multiPassPurchasedBannerSLists$1 extends FunctionReferenceImpl implements Function2<String, Boolean, String> {
    OrionExperienceAnalyticsHelper$trackStateTipBoardExperiencesScreenLoad$multiPassPurchasedBannerSLists$1(Object obj) {
        super(2, obj, OrionGlobalCtaAnalyticsHelper.class, "getMultiPassBannerSLists", "getMultiPassBannerSLists(Ljava/lang/String;Z)Ljava/lang/String;", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((String) obj, ((Boolean) obj2).booleanValue());
    }

    public final String invoke(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "p0");
        return ((OrionGlobalCtaAnalyticsHelper) ((CallableReference) this).receiver).getMultiPassBannerSLists(str, z);
    }
}
