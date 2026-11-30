package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import gp.q;
import gp.x;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.FinderMapListItem;
import so.MapPinCTA;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/mappers/f;", "Lcom/disney/wdpro/facilityui/datasources/mappers/k;", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/u;", "facilityLocationRule", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/fragments/finder/d;", "facilityDetailNavigationProvider", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/facilityui/fragments/y0;", "facilityConfig", "<init>", "(Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/facilityui/business/u;Landroid/content/Context;Lcom/disney/wdpro/facilityui/fragments/finder/d;Lcom/disney/wdpro/commons/utils/l;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/facilityui/fragments/y0;)V", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "", "globalAnalytics", "Lso/d;", "b", "(Lgp/x;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lgp/q;Ljava/util/Map;)Lso/d;", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/business/u;", "Landroid/content/Context;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends k {

    @NotNull
    private final Context context;

    @NotNull
    private final u facilityLocationRule;

    @NotNull
    private final v facilityStatusRule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public f(@NotNull v vVar, @NotNull u uVar, @NotNull Context context, @NotNull com.disney.wdpro.facilityui.fragments.finder.d dVar, @NotNull l lVar, @NotNull LiveConfigurations liveConfigurations, @NotNull y0 y0Var) {
        super(dVar, lVar, liveConfigurations, vVar, y0Var);
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(uVar, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "facilityDetailNavigationProvider");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(y0Var, "facilityConfig");
        this.facilityStatusRule = vVar;
        this.facilityLocationRule = uVar;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapPinCTA c(f fVar, x xVar, q qVar, Map map) {
        return k.generateDetailScreenNavigationEntry$default(fVar, fVar.context, xVar, qVar, map, 0, 16, null);
    }

    @NotNull
    public final FinderMapListItem b(@NotNull final x finderItem, @Nullable com.disney.wdpro.facilityui.event.i waitTimesEvent, @Nullable com.disney.wdpro.facilityui.event.g schedulesEvent, @Nullable final q facilityFilter, @Nullable final Map<String, String> globalAnalytics) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        FinderMapListItem finderMapListItem = new FinderMapListItem(finderItem.getId(), finderItem.getName(), finderItem.getFinderIcon(this.context), finderItem.getSmallImageUrl(), this.facilityLocationRule.c(finderItem, 1), this.facilityStatusRule.f(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.a(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.g(finderItem, waitTimesEvent, schedulesEvent), getPartySize(finderItem, waitTimesEvent), this.facilityStatusRule.d(finderItem, waitTimesEvent, schedulesEvent), this.facilityStatusRule.e(finderItem, waitTimesEvent, schedulesEvent), null, null, null, null, LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.datasources.mappers.e
            public final Object invoke() {
                return f.c(this.a, finderItem, facilityFilter, globalAnalytics);
            }
        }), null, false, null, finderItem.getType().name(), waitTimesEvent != null ? waitTimesEvent.k(finderItem) : null, 489472, null);
        getFastPassDetails(this.context, finderItem, waitTimesEvent, finderMapListItem);
        return finderMapListItem;
    }
}
