package com.disney.wdpro.ma.orion.ui.genie_intro.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailabilityUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusAvailableDatesUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/di/OrionGeniePlusV2IntroUseCaseModule;", "", "<init>", "()V", "provideGeniePlusAvailabilityUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailabilityUseCase;", "repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/OrionGeniePlusAvailabilityRepositoryImpl;", "provideGeniePlusAvailabilityUseCase$orion_ui_release", "provideGeniePlusAvailableDatesUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusAvailableDatesUseCase;", "provideGeniePlusAvailableDatesUseCase$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2IntroUseCaseModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionGeniePlusAvailabilityUseCase provideGeniePlusAvailabilityUseCase$orion_ui_release(@NotNull OrionGeniePlusAvailabilityRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new OrionGeniePlusAvailabilityUseCaseImpl(repository);
    }

    @NotNull
    public final OrionGeniePlusAvailableDatesUseCase provideGeniePlusAvailableDatesUseCase$orion_ui_release(@NotNull OrionGeniePlusAvailabilityRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new OrionGeniePlusAvailableDatesUseCaseImpl(repository);
    }
}
