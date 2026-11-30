package com.disney.wdpro.ma.orion.domain.repositories.tipboard.di;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardParksAvailabilityRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/di/OrionTipboardRepositoryModule;", "", "<init>", "()V", "providesTipboardParkRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepository;", "repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParksAvailabilityRepositoryImpl;", "providesTipboardExperienceRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepository;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardExperiencesAvailabilityRepositoryImpl;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipboardRepositoryModule {
    @NotNull
    public final OrionTipBoardExperiencesAvailabilityRepository providesTipboardExperienceRepository(@NotNull OrionTipBoardExperiencesAvailabilityRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @NotNull
    public final OrionTipBoardParksAvailabilityRepository providesTipboardParkRepository(@NotNull OrionTipBoardParksAvailabilityRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }
}
