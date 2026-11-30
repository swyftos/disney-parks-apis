package au;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.common.collect.i1;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, d2 = {"Lau/d0;", "Lau/b;", "", "sortingRegex", "Lws/i;", "waitTimesEvent", "Lws/g;", "schedulesEvent", "<init>", "(Ljava/lang/String;Lws/i;Lws/g;)V", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimeInfo", "Lau/x;", "finderItem", "", "f", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;Lau/x;)Z", "e", "(Lau/x;)Ljava/lang/String;", "left", "right", "", "b", "(Lau/x;Lau/x;)I", "Lws/i;", "Lws/g;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimesItemSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,61:1\n383#2,7:62\n*S KotlinDebug\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n*L\n54#1:62,7\n*E\n"})
public final class d0 extends b {
    private final ws.g schedulesEvent;
    private final ws.i waitTimesEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(String str, ws.i iVar, ws.g gVar) {
        Intrinsics.checkNotNullParameter(iVar, "waitTimesEvent");
        Intrinsics.checkNotNullParameter(gVar, "schedulesEvent");
        Pattern patternCompile = Pattern.compile(str, 2);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        super(patternCompile);
        ws.i iVarB = iVar.b();
        Intrinsics.checkNotNullExpressionValue(iVarB, "deadCopy(...)");
        this.waitTimesEvent = iVarB;
        this.schedulesEvent = gVar;
    }

    private final String e(x finderItem) {
        String strB = gu.n.INSTANCE.b(finderItem);
        HashMap<String, String> mapD = d();
        Intrinsics.checkNotNullExpressionValue(mapD, "<get-sortingMap>(...)");
        String str = mapD.get(strB);
        if (str == null) {
            str = (String) ns.d.c(a(finderItem), finderItem.getAncestorFacilityName(), finderItem.getAncestorThemePark(), finderItem.getAncestorEntertainmentVenue(), "");
            mapD.put(strB, str);
        }
        return str;
    }

    private final boolean f(WaitTimeInfo waitTimeInfo, x finderItem) {
        Schedule.ScheduleType scheduleTypeB = this.schedulesEvent.b(finderItem.getId());
        if (waitTimeInfo == null || !waitTimeInfo.isDown()) {
            return false;
        }
        return scheduleTypeB == Schedule.ScheduleType.OPERATING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING || scheduleTypeB == Schedule.ScheduleType.EXTRA_MAGIC_HOURS;
    }

    @Override // au.b, java.util.Comparator
    /* JADX INFO: renamed from: b */
    public int compare(x left, x right) {
        Integer num;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        WaitTimeInfo waitTimeInfoH = this.waitTimesEvent.h(left.getId());
        WaitTimeInfo waitTimeInfoH2 = this.waitTimesEvent.h(right.getId());
        boolean z = false;
        boolean z2 = waitTimeInfoH != null && waitTimeInfoH.getWaitTime().d() && ((Number) waitTimeInfoH.getWaitTime().c()).intValue() >= 0;
        if (waitTimeInfoH2 != null && waitTimeInfoH2.getWaitTime().d() && ((Number) waitTimeInfoH2.getWaitTime().c()).intValue() >= 0) {
            z = true;
        }
        Integer num2 = null;
        if (z2) {
            Intrinsics.checkNotNull(waitTimeInfoH);
            num = (Integer) waitTimeInfoH.getWaitTime().c();
        } else {
            num = null;
        }
        if (z) {
            Intrinsics.checkNotNull(waitTimeInfoH2);
            num2 = (Integer) waitTimeInfoH2.getWaitTime().c();
        }
        return com.google.common.collect.u.k().g(Boolean.valueOf(f(waitTimeInfoH, left)), Boolean.valueOf(f(waitTimeInfoH2, right)), i1.d()).g(num, num2, i1.d().f()).g(e(left), e(right), i1.d().f()).j();
    }
}
