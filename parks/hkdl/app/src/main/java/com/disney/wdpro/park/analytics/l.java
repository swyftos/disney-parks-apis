package com.disney.wdpro.park.analytics;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/analytics/l;", "", "Le20/d;", "eventWatcherHelper", "Lbp/a;", "appVersionUtils", "<init>", "(Le20/d;Lbp/a;)V", "", "incomingActionName", "", "contextData", "", "a", "(Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "Le20/d;", "Lbp/a;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackConfig.kt\ncom/disney/wdpro/park/analytics/FeedbackConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1869#2,2:48\n*S KotlinDebug\n*F\n+ 1 FeedbackConfig.kt\ncom/disney/wdpro/park/analytics/FeedbackConfig\n*L\n25#1:48,2\n*E\n"})
public final class l {
    private final bp.a appVersionUtils;
    private final e20.d eventWatcherHelper;
    public static final int $stable = 8;

    @Inject
    public l(e20.d dVar, bp.a aVar) {
        Intrinsics.checkNotNullParameter(dVar, "eventWatcherHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.eventWatcherHelper = dVar;
        this.appVersionUtils = aVar;
    }

    public final List<String> a(String incomingActionName, Map<String, ? extends Object> contextData) {
        Intrinsics.checkNotNullParameter(incomingActionName, "incomingActionName");
        Intrinsics.checkNotNullParameter(contextData, "contextData");
        Map<String, List<gs.b>> mapE = this.eventWatcherHelper.e();
        if (!mapE.containsKey(incomingActionName)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        List<gs.b> list = mapE.get(incomingActionName);
        if (list != null) {
            for (gs.b bVar : list) {
                if (this.appVersionUtils.b(bVar.d(), true)) {
                    List listC = bVar.c();
                    if (listC != null) {
                        Iterator it = listC.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                String strA = bVar.a();
                                if (strA == null) {
                                    strA = bVar.b();
                                }
                                arrayList.add(strA);
                                break;
                            }
                            gs.b.a aVar = (gs.b.a) it.next();
                            String strA2 = aVar.a();
                            String strB = aVar.b();
                            if (!contextData.containsKey(strA2) || (!Intrinsics.areEqual(contextData.get(strA2), "") && !Intrinsics.areEqual(strB, contextData.get(strA2)))) {
                                break;
                            }
                        }
                    } else {
                        String strA3 = bVar.a();
                        if (strA3 == null) {
                            strA3 = bVar.b();
                        }
                        arrayList.add(strA3);
                    }
                }
            }
        }
        return arrayList;
    }
}
