package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.park.dashboard.sources.NextPlanSourceModel;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.module.onboarding.GuestStage;
import java.util.Date;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/a;", "Lcom/disney/wdpro/park/dashboard/module/onboarding/i;", "<init>", "()V", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "Lcom/disney/wdpro/park/dashboard/sources/g0;", "nextPlan", "Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "b", "(Lcom/disney/wdpro/support/dashboard/Constraints;Lcom/disney/wdpro/park/dashboard/sources/g0;)Lcom/disney/wdpro/support/dashboard/module/onboarding/GuestStage;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements i {
    public static final int $stable = 0;

    @NotNull
    protected final GuestStage b(@NotNull Constraints constraints, @Nullable NextPlanSourceModel nextPlan) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        GuestStage guestStage = GuestStage.GENERAL;
        if (constraints.getOnProperty()) {
            guestStage = GuestStage.DURING_VISIT;
        } else if (constraints.getAuthenticated() && nextPlan != null) {
            Date date = new Date(System.currentTimeMillis());
            guestStage = (date.after(nextPlan.getStartDate()) && date.before(nextPlan.getEndDate())) ? GuestStage.DURING_VISIT : GuestStage.PLANNING;
        }
        Objects.toString(guestStage);
        constraints.toString();
        Objects.toString(nextPlan);
        return guestStage;
    }
}
