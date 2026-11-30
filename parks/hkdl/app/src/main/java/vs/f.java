package vs;

import android.content.Context;
import au.q;
import au.x;
import bp.l;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.fragments.y0;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qs.u;
import qs.v;
import ts.FinderMapListItem;
import ts.MapPinCTA;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006#"}, d2 = {"Lvs/f;", "Lvs/k;", "Lqs/v;", "facilityStatusRule", "Lqs/u;", "facilityLocationRule", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Ljt/d;", "facilityDetailNavigationProvider", "Lbp/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Lqs/v;Lqs/u;Landroid/content/Context;Ljt/d;Lbp/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lau/x;", "finderItem", "Lws/i;", "waitTimesEvent", "Lws/g;", "schedulesEvent", "Lau/q;", "facilityFilter", "", "", "globalAnalytics", "Lts/d;", "i", "(Lau/x;Lws/i;Lws/g;Lau/q;Ljava/util/Map;)Lts/d;", "Lqs/v;", "Lqs/u;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends k {
    private final Context context;
    private final u facilityLocationRule;
    private final v facilityStatusRule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f(v vVar, u uVar, Context context, jt.d dVar, l lVar, LiveConfigurations liveConfigurations, y0 y0Var) {
        super(dVar, lVar, liveConfigurations, vVar, y0Var);
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.facilityStatusRule = vVar;
        this.facilityLocationRule = uVar;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA j(f fVar, x xVar, q qVar, Map map) {
        return k.d(fVar, fVar.context, xVar, qVar, map, 0, 16, null);
    }

    public final FinderMapListItem i(final x finderItem, ws.i waitTimesEvent, ws.g schedulesEvent, final q facilityFilter, final Map<String, String> globalAnalytics) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FinderMapListItem finderMapListItem = new FinderMapListItem(finderItem.getId(), finderItem.getName(), finderItem.M1(this.context), finderItem.i1(), this.facilityLocationRule.c(finderItem, 1), this.facilityStatusRule.f(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.a(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.g(finderItem, waitTimesEvent, schedulesEvent), f(finderItem, waitTimesEvent), this.facilityStatusRule.d(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.e(finderItem, waitTimesEvent, schedulesEvent), null, null, null, null, LazyKt.lazy(new Function0() { // from class: vs.e
            public final Object invoke() {
                return f.j(this.a, finderItem, facilityFilter, globalAnalytics);
            }
        }), null, false, null, finderItem.getType().name(), waitTimesEvent != null ? waitTimesEvent.j(finderItem) : null, 489472, null);
        e(this.context, finderItem, waitTimesEvent, finderMapListItem);
        return finderMapListItem;
    }
}
