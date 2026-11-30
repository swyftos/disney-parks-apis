package com.disney.wdpro.facilityui.util;

import androidx.lifecycle.r0;
import com.coroutines.MMEConstants;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/facilityui/util/r;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/facilityui/manager/p$d;", "Lcom/squareup/otto/Bus;", "bus", "<init>", "(Lcom/squareup/otto/Bus;)V", "", "onActive", "()V", "onInactive", MMEConstants.CUSTOM_INFO_LOG, "a", "(Lcom/disney/wdpro/facilityui/manager/p$d;)V", "Lcom/squareup/otto/Bus;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r extends r0<com.disney.wdpro.facilityui.manager.p.d> {

    @NotNull
    private final Bus bus;

    public r(@NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.bus = bus;
    }

    @Subscribe
    public final void a(@NotNull com.disney.wdpro.facilityui.manager.p.d event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        setValue(event);
    }

    protected void onActive() {
        this.bus.register(this);
    }

    protected void onInactive() {
        this.bus.unregister(this);
    }
}
