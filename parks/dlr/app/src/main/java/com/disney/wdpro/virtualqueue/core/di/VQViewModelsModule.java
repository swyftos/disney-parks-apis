package com.disney.wdpro.virtualqueue.core.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/VQViewModelsModule;", "", "<init>", "()V", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "model", "Landroidx/lifecycle/r1;", "providePartyViewModel$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;)Landroidx/lifecycle/r1;", "providePartyViewModel", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel;", "provideHubLandingViewModel$virtual_queue_lib_release", "(Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel;)Landroidx/lifecycle/r1;", "provideHubLandingViewModel", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VQViewModelsModule {
    public static final int $stable = 0;

    @Named("view_models")
    @NotNull
    public final r1 provideHubLandingViewModel$virtual_queue_lib_release(@NotNull HubLandingViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Named("view_models")
    @NotNull
    public final r1 providePartyViewModel$virtual_queue_lib_release(@NotNull PartyViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }
}
