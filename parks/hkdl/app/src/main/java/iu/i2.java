package iu;

import com.disney.id.android.uxproxy.UXProxyConstants;
import cu.ParkHoursSchedule;
import cu.ParkHoursScheduleData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0018"}, d2 = {"Liu/i2;", "Landroidx/lifecycle/r1;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Landroidx/lifecycle/m0;", "Ldp/g;", "Lcu/h;", "F", "()Landroidx/lifecycle/m0;", "", UXProxyConstants.FlowControl.TYPE_KEY, "Lcu/g;", "G", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lep/w;", "getDatabase", "()Lep/w;", "Lep/i;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkHoursScheduleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkHoursScheduleViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/ParkHoursScheduleViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n296#2,2:34\n*S KotlinDebug\n*F\n+ 1 ParkHoursScheduleViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/ParkHoursScheduleViewModel\n*L\n24#1:34,2\n*E\n"})
public final class i2 extends androidx.lifecycle.r1 {
    private final ln0.i channel;
    private final ln0.w database;

    public i2(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    private final androidx.lifecycle.m0<dp.g<ParkHoursScheduleData>> F() {
        ln0.w wVar = this.database;
        dp.g document = wVar.getDocument(wVar.getDocumentMetaId("schedule-information", this.channel), ParkHoursScheduleData.class, null);
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return gu.j0.a(document);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParkHoursSchedule H(String str, dp.g gVar) {
        List<ParkHoursSchedule> listA;
        Intrinsics.checkNotNullParameter(gVar, "it");
        ParkHoursScheduleData parkHoursScheduleData = (ParkHoursScheduleData) CollectionsKt.getOrNull(gVar, 0);
        Object obj = null;
        if (parkHoursScheduleData == null || (listA = parkHoursScheduleData.a()) == null) {
            return null;
        }
        for (Object obj2 : listA) {
            if (Intrinsics.areEqual(((ParkHoursSchedule) obj2).getType(), str)) {
                obj = obj2;
                break;
            }
        }
        return (ParkHoursSchedule) obj;
    }

    public final androidx.lifecycle.m0<ParkHoursSchedule> G(final String type) {
        Intrinsics.checkNotNullParameter(type, UXProxyConstants.FlowControl.TYPE_KEY);
        return to.k.b(F(), new Function1() { // from class: iu.h2
            public final Object invoke(Object obj) {
                return i2.H(type, (dp.g) obj);
            }
        });
    }
}
