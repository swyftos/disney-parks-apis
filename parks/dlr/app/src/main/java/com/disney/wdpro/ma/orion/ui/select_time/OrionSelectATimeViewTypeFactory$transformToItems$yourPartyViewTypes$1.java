package com.disney.wdpro.ma.orion.ui.select_time;

import com.disney.wdpro.ma.orion.cms.dynamicdata.select_time.OrionSelectTimeScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectATimeViewTypeFactory$transformToItems$yourPartyViewTypes$1 extends FunctionReferenceImpl implements Function3<com.disney.wdpro.analytics.o, String, String, TextWithAccessibility> {
    OrionSelectATimeViewTypeFactory$transformToItems$yourPartyViewTypes$1(Object obj) {
        super(3, obj, OrionSelectTimeScreenContent.class, "getIneligibleMessage", "getIneligibleMessage(Lcom/disney/wdpro/analytics/CrashHelper;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", 0);
    }

    public final TextWithAccessibility invoke(com.disney.wdpro.analytics.o oVar, String str, String str2) {
        Intrinsics.checkNotNullParameter(oVar, "p0");
        return ((OrionSelectTimeScreenContent) ((CallableReference) this).receiver).getIneligibleMessage(oVar, str, str2);
    }
}
