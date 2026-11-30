package rl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lrl/a;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/a;", "Lcom/disney/wdpro/android/mdx/dashboard/commands/a;", "myPlansIDCManager", "<init>", "(Lcom/disney/wdpro/android/mdx/dashboard/commands/a;)V", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "a", "(Lcom/disney/wdpro/support/dashboard/Constraints;)Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "Lcom/disney/wdpro/android/mdx/dashboard/commands/a;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a extends com.disney.wdpro.park.dashboard.module.onboarding.a {

    @NotNull
    private final com.disney.wdpro.android.mdx.dashboard.commands.a myPlansIDCManager;

    @Inject
    public a(@NotNull com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "myPlansIDCManager");
        this.myPlansIDCManager = aVar;
    }

    @NotNull
    public GuestStage a(@NotNull Constraints constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return super.b(constraints, constraints.getAuthenticated() ? this.myPlansIDCManager.a() : null);
    }
}
