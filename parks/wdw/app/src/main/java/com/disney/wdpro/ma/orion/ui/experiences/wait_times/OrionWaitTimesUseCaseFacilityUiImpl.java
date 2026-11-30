package com.disney.wdpro.ma.orion.ui.experiences.wait_times;

import androidx.lifecycle.m0;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.facilityui.util.p0;
import com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionWaitTimesUseCaseFacilityUiImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionWaitTimesUseCaseFacilityUiImpl;", "Lcom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionRealTimeWaitTimesUseCase;", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityUIManager", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;)V", "Landroidx/lifecycle/m0;", "", "", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "receiveWaitTimes", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/p;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionRealTimeWaitTimesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionRealTimeWaitTimesUseCase.kt\ncom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionWaitTimesUseCaseFacilityUiImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1563#2:25\n1634#2,3:26\n*S KotlinDebug\n*F\n+ 1 OrionRealTimeWaitTimesUseCase.kt\ncom/disney/wdpro/ma/orion/ui/experiences/wait_times/OrionWaitTimesUseCaseFacilityUiImpl\n*L\n18#1:25\n18#1:26,3\n*E\n"})
public final class OrionWaitTimesUseCaseFacilityUiImpl implements OrionRealTimeWaitTimesUseCase {
    public static final int $stable = 8;

    @NotNull
    private final p facilityUIManager;

    @Inject
    public OrionWaitTimesUseCaseFacilityUiImpl(@NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "facilityUIManager");
        this.facilityUIManager = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map receiveWaitTimes$lambda$0(i iVar) {
        List listFilterNotNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listN = iVar.n();
        if (listN != null && (listFilterNotNull = CollectionsKt.filterNotNull(listN)) != null) {
            List<WaitTimeInfo> list = listFilterNotNull;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (WaitTimeInfo waitTimeInfo : list) {
                linkedHashMap.put(waitTimeInfo.getFacilityId(), waitTimeInfo);
                arrayList.add(Unit.INSTANCE);
            }
        }
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.ma.orion.ui.experiences.wait_times.OrionRealTimeWaitTimesUseCase
    @NotNull
    public m0<Map<String, WaitTimeInfo>> receiveWaitTimes() {
        p0 p0VarL = this.facilityUIManager.l();
        Intrinsics.checkNotNullExpressionValue(p0VarL, "lookupWaitTimes(...)");
        return k.b(p0VarL, new Function1() { // from class: z10.a
            public final Object invoke(Object obj) {
                return OrionWaitTimesUseCaseFacilityUiImpl.receiveWaitTimes$lambda$0((i) obj);
            }
        });
    }
}
