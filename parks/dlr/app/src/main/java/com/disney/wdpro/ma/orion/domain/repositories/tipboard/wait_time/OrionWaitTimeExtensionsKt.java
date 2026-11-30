package com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b*\u0004\u0018\u00010\u0004¨\u0006\t"}, d2 = {"isValidWaitTime", "", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeForPartySize", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "partySize", "", "validWaitTimes", "", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionWaitTimeExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionWaitTimeExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n295#2,2:27\n774#2:29\n865#2,2:30\n*S KotlinDebug\n*F\n+ 1 OrionWaitTimeExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeExtensionsKt\n*L\n18#1:27,2\n25#1:29\n25#1:30,2\n*E\n"})
public final class OrionWaitTimeExtensionsKt {
    public static final boolean isValidWaitTime(@Nullable WaitTimeStatus waitTimeStatus) {
        return waitTimeStatus != null && waitTimeStatus.getPartySize().d() && waitTimeStatus.getStatus().d() && waitTimeStatus.getWaitMinutes().d() && Intrinsics.areEqual(waitTimeStatus.getStatus().c(), "Operating");
    }

    @Nullable
    public static final List<WaitTimeStatus> validWaitTimes(@Nullable WaitTimeInfo waitTimeInfo) {
        Collection collection;
        if (waitTimeInfo == null || !waitTimeInfo.getStatuses().d() || (collection = (Collection) waitTimeInfo.getStatuses().c()) == null || collection.isEmpty()) {
            return null;
        }
        Object objC = waitTimeInfo.getStatuses().c();
        Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objC) {
            if (isValidWaitTime((WaitTimeStatus) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final WaitTimeStatus waitTimeForPartySize(@Nullable WaitTimeInfo waitTimeInfo, int i) {
        Integer num;
        List<WaitTimeStatus> listValidWaitTimes = validWaitTimes(waitTimeInfo);
        Object obj = null;
        if (listValidWaitTimes == null) {
            return null;
        }
        for (Object obj2 : listValidWaitTimes) {
            p partySize = ((WaitTimeStatus) obj2).getPartySize();
            if (partySize != null && (num = (Integer) partySize.c()) != null && num.intValue() == i) {
                obj = obj2;
                break;
            }
        }
        return (WaitTimeStatus) obj;
    }
}
