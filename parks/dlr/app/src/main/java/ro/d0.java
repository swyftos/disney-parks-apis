package ro;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.d2;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, d2 = {"Lro/d0;", "Lro/b;", "", "sortingRegex", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)V", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimeInfo", "Lro/x;", "finderItem", "", "f", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;Lro/x;)Z", "e", "(Lro/x;)Ljava/lang/String;", TtmlNode.LEFT, TtmlNode.RIGHT, "", "b", "(Lro/x;Lro/x;)I", "Lcom/disney/wdpro/facilityui/event/i;", "Lcom/disney/wdpro/facilityui/event/g;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWaitTimesItemSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,61:1\n383#2,7:62\n*S KotlinDebug\n*F\n+ 1 WaitTimesItemSorter.kt\ncom/disney/wdpro/facilityui/model/WaitTimesItemSorter\n*L\n54#1:62,7\n*E\n"})
public final class d0 extends b {

    @NotNull
    private final com.disney.wdpro.facilityui.event.g schedulesEvent;

    @NotNull
    private final com.disney.wdpro.facilityui.event.i waitTimesEvent;

    /* JADX WARN: Illegal instructions before constructor call */
    public d0(@Nullable String str, @NotNull com.disney.wdpro.facilityui.event.i iVar, @NotNull com.disney.wdpro.facilityui.event.g gVar) {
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

    @Override // ro.b, java.util.Comparator
    /* JADX INFO: renamed from: b */
    public int compare(@NotNull x left, @NotNull x right) {
        Integer num;
        Intrinsics.checkNotNullParameter(left, TtmlNode.LEFT);
        Intrinsics.checkNotNullParameter(right, TtmlNode.RIGHT);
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
        return com.google.common.collect.z.k().g(Boolean.valueOf(f(waitTimeInfoH, left)), Boolean.valueOf(f(waitTimeInfoH2, right)), d2.natural()).g(num, num2, d2.natural().nullsLast()).g(e(left), e(right), d2.natural().nullsLast()).j();
    }
}
