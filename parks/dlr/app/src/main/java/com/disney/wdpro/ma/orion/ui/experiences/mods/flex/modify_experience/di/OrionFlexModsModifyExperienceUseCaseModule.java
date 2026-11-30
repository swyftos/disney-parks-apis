package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCase;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.usecase.OrionFetchFlexPlanInformationUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceUseCaseModule;", "", "<init>", "()V", "provideFlexPlanInfoUseCase", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCase;", "impl", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/usecase/OrionFetchFlexPlanInformationUseCaseImpl;", "provideFlexPlanInfoUseCase$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsModifyExperienceUseCaseModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionFetchFlexPlanInformationUseCase provideFlexPlanInfoUseCase$orion_ui_release(@NotNull OrionFetchFlexPlanInformationUseCaseImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
