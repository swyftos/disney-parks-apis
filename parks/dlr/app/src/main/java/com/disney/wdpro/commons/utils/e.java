package com.disney.wdpro.commons.utils;

import android.location.Location;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/utils/e;", "", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/k;)V", "", "defaultValue", "refreshLocation", "a", "(ZZ)Z", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/k;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final com.disney.wdpro.commons.k mapConfiguration;

    @Inject
    public e(@NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull com.disney.wdpro.commons.k kVar) {
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar, "mapConfiguration");
        this.locationMonitor = lVar;
        this.mapConfiguration = kVar;
    }

    public static /* synthetic */ boolean b(e eVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return eVar.a(z, z2);
    }

    public final boolean a(boolean defaultValue, boolean refreshLocation) {
        Location locationC = this.locationMonitor.c(refreshLocation);
        return locationC != null ? t.c(this.mapConfiguration.getDestinationPropertyBounds(), locationC) : defaultValue;
    }
}
