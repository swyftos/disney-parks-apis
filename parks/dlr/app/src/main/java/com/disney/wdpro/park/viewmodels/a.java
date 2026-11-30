package com.disney.wdpro.park.viewmodels;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.park.settings.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t30.CustomHeader;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/viewmodels/a;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "<init>", "(Lcom/disney/wdpro/park/settings/u;)V", "", "Lt30/a;", "customCustomHeaders", "", "u", "(Ljava/util/List;)V", "s", "()Ljava/util/List;", "Lcom/disney/wdpro/park/settings/u;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/park/activities/c$b;", "navigationLiveData", "Landroidx/lifecycle/r0;", "t", "()Landroidx/lifecycle/r0;", "setNavigationLiveData", "(Landroidx/lifecycle/r0;)V", "Lcom/disney/wdpro/park/activities/c$a;", "addCustomHeaderLiveData", "r", "setAddCustomHeaderLiveData", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r1 {
    public static final int $stable = 8;

    @NotNull
    private r0<com.disney.wdpro.park.activities.c.a> addCustomHeaderLiveData;

    @NotNull
    private r0<com.disney.wdpro.park.activities.c.b> navigationLiveData;

    @NotNull
    private final u parkLibSecretConfig;

    public a(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        this.parkLibSecretConfig = uVar;
        this.navigationLiveData = new r0<>(com.disney.wdpro.park.activities.c.b.a.INSTANCE);
        this.addCustomHeaderLiveData = new r0<>(com.disney.wdpro.park.activities.c.a.C0000a.INSTANCE);
    }

    @NotNull
    public final r0<com.disney.wdpro.park.activities.c.a> r() {
        return this.addCustomHeaderLiveData;
    }

    @NotNull
    public final List<CustomHeader> s() {
        return this.parkLibSecretConfig.getCustomHeaders();
    }

    @NotNull
    public final r0<com.disney.wdpro.park.activities.c.b> t() {
        return this.navigationLiveData;
    }

    public final void u(@NotNull List<CustomHeader> customCustomHeaders) {
        Intrinsics.checkNotNullParameter(customCustomHeaders, "customCustomHeaders");
        this.parkLibSecretConfig.setCustomHeaders(customCustomHeaders);
    }
}
