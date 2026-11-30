package t90;

import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.provider.m;
import com.disney.wdpro.wayfinding.model.d;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00122\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006\u001f"}, d2 = {"Lt90/a;", "Lcom/disney/wdpro/facilityui/maps/provider/m;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/wayfindingui/manager/c;", "wayfindingUIManager", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/wayfindingui/manager/c;Lkotlinx/coroutines/l0;)V", "", "Lcom/disney/wdpro/wayfinding/model/a;", "directions", "", "d", "(Ljava/util/List;)Ljava/lang/Long;", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "a", "(Lgp/x;)Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "", "latitude", "longitude", "b", "(DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/util/List;)Lcom/disney/wdpro/facilityui/maps/provider/m$a;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/wayfindingui/manager/c;", "Lkotlinx/coroutines/l0;", "wayfinding-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements m {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final com.disney.wdpro.wayfindingui.manager.c wayfindingUIManager;

    @Inject
    public a(@NotNull l lVar, @NotNull com.disney.wdpro.wayfindingui.manager.c cVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(cVar, "wayfindingUIManager");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.locationMonitor = lVar;
        this.wayfindingUIManager = cVar;
        this.backgroundDispatcher = l0Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    private final Long d(List<? extends com.disney.wdpro.wayfinding.model.a> directions) {
        if (directions == null || directions.isEmpty()) {
            return null;
        }
        for (d dVar : com.disney.wdpro.wayfindingui.utils.m.b(directions)) {
            if (com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(dVar.m()) == com.disney.wdpro.wayfindingui.dataModels.d.WALKING) {
                if (dVar != null) {
                    return Long.valueOf(dVar.f());
                }
                return null;
            }
        }
        dVar = null;
        if (dVar != null) {
            return Long.valueOf(dVar.f());
        }
        return null;
    }

    @NotNull
    public m.a a(@NotNull x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Location locationC = this.locationMonitor.c(true);
        if (locationC != null) {
            com.disney.wdpro.wayfindingui.manager.c.a aVarF = this.wayfindingUIManager.f(new p(locationC.getLatitude(), locationC.getLongitude()), new p(finderItem.getLatitude(), finderItem.getLongitude()));
            if (aVarF.b()) {
                return e(aVarF.a());
            }
        }
        return new m.a((Long) null);
    }

    @Nullable
    public Object b(double d, double d2, @NotNull Continuation<? super Long> continuation) {
        Location locationC = this.locationMonitor.c(true);
        if (locationC == null) {
            return null;
        }
        com.disney.wdpro.wayfindingui.manager.c.a aVarF = this.wayfindingUIManager.f(new p(locationC.getLatitude(), locationC.getLongitude()), new p(d, d2));
        if (aVarF.b()) {
            return d(aVarF.a());
        }
        return null;
    }

    @NotNull
    public final m.a e(@Nullable List<? extends com.disney.wdpro.wayfinding.model.a> directions) {
        return new m.a(d(directions));
    }
}
