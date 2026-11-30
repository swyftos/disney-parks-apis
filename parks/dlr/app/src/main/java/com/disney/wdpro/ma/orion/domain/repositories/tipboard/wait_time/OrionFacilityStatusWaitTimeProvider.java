package com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.google.common.base.p;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.m;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionFacilityStatusWaitTimeProvider;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "Lyn/m;", "facilityStatusRepository", "<init>", "(Lyn/m;)V", "", "", "facilityIds", "", "partySize", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider$OrionWaitTimeInfo;", "getWaitTimes", "(Ljava/util/List;Ljava/lang/Integer;)Ljava/util/Map;", "Lyn/m;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFacilityStatusWaitTimeProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFacilityStatusWaitTimeProvider.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionFacilityStatusWaitTimeProvider\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n37#2,2:25\n1869#3,2:27\n*S KotlinDebug\n*F\n+ 1 OrionFacilityStatusWaitTimeProvider.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionFacilityStatusWaitTimeProvider\n*L\n12#1:25,2\n13#1:27,2\n*E\n"})
public final class OrionFacilityStatusWaitTimeProvider implements OrionWaitTimeProvider {

    @NotNull
    private final m facilityStatusRepository;

    @Inject
    public OrionFacilityStatusWaitTimeProvider(@NotNull m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "facilityStatusRepository");
        this.facilityStatusRepository = mVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider
    @NotNull
    public Map<String, OrionWaitTimeProvider.OrionWaitTimeInfo> getWaitTimes(@NotNull List<String> facilityIds, @Nullable Integer partySize) {
        p waitMinutes;
        Intrinsics.checkNotNullParameter(facilityIds, "facilityIds");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] strArr = (String[]) facilityIds.toArray(new String[0]);
        g gVarB = this.facilityStatusRepository.b((String[]) Arrays.copyOf(strArr, strArr.length));
        Intrinsics.checkNotNullExpressionValue(gVarB, "retrieveWaitTimesForFacilities(...)");
        for (WaitTimeInfo waitTimeInfo : CollectionsKt.filterNotNull(gVarB)) {
            Integer num = null;
            if (partySize != null) {
                WaitTimeStatus waitTimeStatusWaitTimeForPartySize = OrionWaitTimeExtensionsKt.waitTimeForPartySize(waitTimeInfo, partySize.intValue());
                if (waitTimeStatusWaitTimeForPartySize != null && (waitMinutes = waitTimeStatusWaitTimeForPartySize.getWaitMinutes()) != null) {
                    num = (Integer) waitMinutes.h();
                }
            } else {
                p waitTime = waitTimeInfo.getWaitTime();
                if (waitTime != null) {
                    num = (Integer) waitTime.h();
                }
            }
            linkedHashMap.put(waitTimeInfo.getFacilityId(), new OrionWaitTimeProvider.OrionWaitTimeInfo(waitTimeInfo, num));
        }
        return linkedHashMap;
    }
}
