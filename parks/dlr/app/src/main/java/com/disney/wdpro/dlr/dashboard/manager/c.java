package com.disney.wdpro.dlr.dashboard.manager;

import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dlr/dashboard/manager/c;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/a;", "Lcom/disney/wdpro/park/dashboard/manager/a;", "dashboardManager", "<init>", "(Lcom/disney/wdpro/park/dashboard/manager/a;)V", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "a", "(Lcom/disney/wdpro/support/dashboard/Constraints;)Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "Lcom/disney/wdpro/park/dashboard/manager/a;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends com.disney.wdpro.park.dashboard.module.onboarding.a {

    @NotNull
    private final com.disney.wdpro.park.dashboard.manager.a dashboardManager;

    @Inject
    public c(@NotNull com.disney.wdpro.park.dashboard.manager.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "dashboardManager");
        this.dashboardManager = aVar;
    }

    @NotNull
    public GuestStage a(@NotNull Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return super.b(constraints, constraints.getAuthenticated() ? this.dashboardManager.a(false) : null);
    }
}
