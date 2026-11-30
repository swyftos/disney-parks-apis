package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectUseCaseModule;", "", "<init>", "()V", "provideGeniePlusAvailabilityUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "repositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl;", "provideGeniePlusAvailabilityUseCase$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusParkSelectUseCaseModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionGeniePlusAvailabilityUseCase provideGeniePlusAvailabilityUseCase$orion_ui_release(@NotNull OrionGeniePlusAvailabilityRepositoryImpl repositoryImpl) {
        Intrinsics.checkNotNullParameter(repositoryImpl, "repositoryImpl");
        return new OrionGeniePlusAvailabilityUseCaseImpl(repositoryImpl);
    }
}
