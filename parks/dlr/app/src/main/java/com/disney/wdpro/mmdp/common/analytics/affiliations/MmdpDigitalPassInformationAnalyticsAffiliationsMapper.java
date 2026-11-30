package com.disney.wdpro.mmdp.common.analytics.affiliations;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\u0002¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper;", "", "<init>", "()V", "invoke", "", "passInformation", "", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpDigitalPassInformationAnalyticsAffiliationsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpDigitalPassInformationAnalyticsAffiliationsMapper.kt\ncom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,20:1\n1374#2:21\n1460#2,5:22\n1491#2:27\n1516#2,3:28\n1519#2,3:38\n1252#2,4:43\n382#3,7:31\n463#3:41\n413#3:42\n126#4:47\n153#4,3:48\n*S KotlinDebug\n*F\n+ 1 MmdpDigitalPassInformationAnalyticsAffiliationsMapper.kt\ncom/disney/wdpro/mmdp/common/analytics/affiliations/MmdpDigitalPassInformationAnalyticsAffiliationsMapper\n*L\n9#1:21\n9#1:22,5\n10#1:27\n10#1:28,3\n10#1:38,3\n11#1:43,4\n10#1:31,7\n11#1:41\n11#1:42\n12#1:47\n12#1:48,3\n*E\n"})
public final class MmdpDigitalPassInformationAnalyticsAffiliationsMapper {

    @NotNull
    private static final String COMMA_SEPARATION = ",";

    @Inject
    public MmdpDigitalPassInformationAnalyticsAffiliationsMapper() {
    }

    @NotNull
    public final String invoke(@NotNull List<MmdpDigitalPassInformation> passInformation) {
        Intrinsics.checkNotNullParameter(passInformation, "passInformation");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = passInformation.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((MmdpDigitalPassInformation) it.next()).getGuest().getAffiliations());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            String str = (String) obj;
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), Integer.valueOf(((List) entry.getValue()).size()));
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            arrayList3.add(entry2.getKey() + ":" + entry2.getValue());
        }
        return CollectionsKt.joinToString$default(arrayList3, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
