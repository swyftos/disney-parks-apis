package gp;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.common.collect.g2;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgp/e0;", "Lgp/b;", "", "sortingRegex", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)V", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimeInfo", "Lgp/x;", "finderItem", "", "f", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;Lgp/x;)Z", "e", "(Lgp/x;)Ljava/lang/String;", "left", "right", "", "b", "(Lgp/x;Lgp/x;)I", "Lcom/disney/wdpro/facilityui/event/i;", "Lcom/disney/wdpro/facilityui/event/g;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimesItemSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,61:1\n383#2,7:62\n*S KotlinDebug\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n*L\n54#1:62,7\n*E\n"})
public final class e0 extends b {

    @NotNull
    private final com.disney.wdpro.facilityui.event.g schedulesEvent;

    @NotNull
    private final com.disney.wdpro.facilityui.event.i waitTimesEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(@Nullable String str, @NotNull com.disney.wdpro.facilityui.event.i iVar, @NotNull com.disney.wdpro.facilityui.event.g gVar) {
        Intrinsics.checkNotNullParameter(iVar, "waitTimesEvent");
        Intrinsics.checkNotNullParameter(gVar, "schedulesEvent");
        Pattern patternCompile = Pattern.compile(str, 2);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        super(patternCompile);
        com.disney.wdpro.facilityui.event.i iVarB = iVar.b();
        Intrinsics.checkNotNullExpressionValue(iVarB, "deadCopy(...)");
        this.waitTimesEvent = iVarB;
        this.schedulesEvent = gVar;
    }

    private final String e(x finderItem) {
        String strB = com.disney.wdpro.facilityui.util.n.INSTANCE.b(finderItem);
        HashMap<String, String> mapD = d();
        Intrinsics.checkNotNullExpressionValue(mapD, "<get-sortingMap>(...)");
        String str = mapD.get(strB);
        if (str == null) {
            str = (String) com.disney.wdpro.facilityui.adapters.d.c(a(finderItem), finderItem.getAncestorFacilityName(), finderItem.getAncestorThemePark(), finderItem.getAncestorEntertainmentVenue(), "");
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

    @Override // gp.b, java.util.Comparator
    /* JADX INFO: renamed from: b */
    public int compare(@NotNull x left, @NotNull x right) {
        Integer num;
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        WaitTimeInfo waitTimeInfoI = this.waitTimesEvent.i(left.getId());
        WaitTimeInfo waitTimeInfoI2 = this.waitTimesEvent.i(right.getId());
        boolean z = false;
        boolean z2 = waitTimeInfoI != null && waitTimeInfoI.getWaitTime().d() && ((Number) waitTimeInfoI.getWaitTime().c()).intValue() >= 0;
        if (waitTimeInfoI2 != null && waitTimeInfoI2.getWaitTime().d() && ((Number) waitTimeInfoI2.getWaitTime().c()).intValue() >= 0) {
            z = true;
        }
        Integer num2 = null;
        if (z2) {
            Intrinsics.checkNotNull(waitTimeInfoI);
            num = (Integer) waitTimeInfoI.getWaitTime().c();
        } else {
            num = null;
        }
        if (z) {
            Intrinsics.checkNotNull(waitTimeInfoI2);
            num2 = (Integer) waitTimeInfoI2.getWaitTime().c();
        }
        return com.google.common.collect.b0.k().g(Boolean.valueOf(f(waitTimeInfoI, left)), Boolean.valueOf(f(waitTimeInfoI2, right)), g2.natural()).g(num, num2, g2.natural().nullsLast()).g(e(left), e(right), g2.natural().nullsLast()).j();
    }
}
