package com.disney.wdpro.sag.store_list_uplift.domain;

import android.location.Location;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ym0.a;
import zm0.c0;
import zm0.i;
import zm0.j0;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/domain/LocationUpdatesProvider;", "", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/squareup/otto/StickyEventBus;", "stickyEventBus", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/squareup/otto/StickyEventBus;)V", "", "startUpdates", "()V", "stopUpdates", "Lcom/disney/wdpro/commons/monitor/m$d;", "event", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/squareup/otto/StickyEventBus;", "Lzm0/c0;", "Landroid/location/Location;", "_locationUpdates", "Lzm0/c0;", "Lzm0/i;", "locationUpdates", "Lzm0/i;", "getLocationUpdates", "()Lzm0/i;", "", "isRegistered", "Z", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class LocationUpdatesProvider {
    public static final long LOCATION_UPDATE_INTERVAL_MS = 5000;

    @NotNull
    private static final String TAG = "StoreListUpliftLocationUpdates";

    @NotNull
    private final c0<Location> _locationUpdates;
    private boolean isRegistered;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final i<Location> locationUpdates;

    @NotNull
    private final StickyEventBus stickyEventBus;
    public static final int $stable = 8;

    @Inject
    public LocationUpdatesProvider(@NotNull l lVar, @NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(stickyEventBus, "stickyEventBus");
        this.locationMonitor = lVar;
        this.stickyEventBus = stickyEventBus;
        c0<Location> c0VarB = j0.b(1, 0, (a) null, 6, (Object) null);
        this._locationUpdates = c0VarB;
        this.locationUpdates = k.b(c0VarB);
    }

    @NotNull
    public final i<Location> getLocationUpdates() {
        return this.locationUpdates;
    }

    @Subscribe
    public final void onLocationUpdate(@NotNull m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        c0<Location> c0Var = this._locationUpdates;
        Location locationA = event.a();
        Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
        c0Var.h(locationA);
    }

    public final void startUpdates() {
        if (this.isRegistered) {
            return;
        }
        this.locationMonitor.d(LOCATION_UPDATE_INTERVAL_MS, 2.0f, TAG, false);
        this.stickyEventBus.register(this);
        this.isRegistered = true;
    }

    public final void stopUpdates() {
        if (this.isRegistered) {
            this.locationMonitor.e(TAG);
            this.stickyEventBus.unregister(this);
            this.isRegistered = false;
        }
    }
}
