package com.disney.wdpro.eservices_ui.resort.ui.ctas;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.Bus;
import gp.x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qo.c;
import qo.g;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0014B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/FindResortOnMapCTA;", "Lcom/disney/wdpro/support/views/j;", "Lgp/x;", "finderItem", "Lqo/c;", "actionLocationTracker", "Lcom/squareup/otto/Bus;", "bus", "<init>", "(Lgp/x;Lqo/c;Lcom/squareup/otto/Bus;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "", "iconStringResource", "()I", "textResource", "Lgp/x;", "Lqo/c;", "Lcom/squareup/otto/Bus;", "FindResortOnMapEvent", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FindResortOnMapCTA extends j {

    @NotNull
    private final c actionLocationTracker;

    @NotNull
    private final Bus bus;

    @Nullable
    private final x finderItem;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/FindResortOnMapCTA$FindResortOnMapEvent;", "", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class FindResortOnMapEvent {
    }

    public FindResortOnMapCTA(@Nullable x xVar, @NotNull c cVar, @NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(cVar, "actionLocationTracker");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.finderItem = xVar;
        this.actionLocationTracker = cVar;
        this.bus = bus;
    }

    @Nullable
    public NavigationEntry<?> getNavigationEntry() {
        this.actionLocationTracker.c("FindOnMap", new g(this.finderItem));
        this.bus.post(new FindResortOnMapEvent());
        return null;
    }

    public int iconStringResource() {
        return R.string.icon_maps;
    }

    public int textResource() {
        return o2.finder_detail_find_on_map;
    }
}
