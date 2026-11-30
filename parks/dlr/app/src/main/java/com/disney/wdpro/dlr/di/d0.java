package com.disney.wdpro.dlr.di;

import com.disney.wdpro.mmdp.api.DigitalPass;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dlr/di/d0;", "", "<init>", "()V", "Lcom/disney/wdpro/park/dashboard/module/onboarding/f;", "digitalPassNoOp", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "a", "(Lcom/disney/wdpro/park/dashboard/module/onboarding/f;)Lcom/disney/wdpro/mmdp/api/DigitalPass;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d0 {
    @Singleton
    @NotNull
    public final DigitalPass a(@NotNull com.disney.wdpro.park.dashboard.module.onboarding.f digitalPassNoOp) {
        Intrinsics.checkNotNullParameter(digitalPassNoOp, "digitalPassNoOp");
        return digitalPassNoOp;
    }
}
