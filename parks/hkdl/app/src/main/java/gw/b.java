package gw;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.park.analytics.f;
import dl0.e;
import dl0.j;
import il.a0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<f> analyticsUtilProvider;
    private final j<AuthenticationDataProvider> authenticationDataProvider;
    private final j<js.j> experienceRepositoryProvider;
    private final j<HKDLCommonResourceManager> hKDLCommonResourceManagerProvider;
    private final j<cw.a> hubCampaignAuxiliaryDataProvider;
    private final j<fl.a> myExperienceRepositoryProvider;
    private final j<a0> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private b(j<f> jVar, j<fl.a> jVar2, j<HKDLCommonResourceManager> jVar3, j<a0> jVar4, j<UiConfigUseCase> jVar5, j<AuthenticationDataProvider> jVar6, j<cw.a> jVar7, j<js.j> jVar8) {
        this.analyticsUtilProvider = jVar;
        this.myExperienceRepositoryProvider = jVar2;
        this.hKDLCommonResourceManagerProvider = jVar3;
        this.translationUseCaseProvider = jVar4;
        this.uiConfigUseCaseProvider = jVar5;
        this.authenticationDataProvider = jVar6;
        this.hubCampaignAuxiliaryDataProvider = jVar7;
        this.experienceRepositoryProvider = jVar8;
    }

    public static b a(j<f> jVar, j<fl.a> jVar2, j<HKDLCommonResourceManager> jVar3, j<a0> jVar4, j<UiConfigUseCase> jVar5, j<AuthenticationDataProvider> jVar6, j<cw.a> jVar7, j<js.j> jVar8) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static a c(f fVar, fl.a aVar, HKDLCommonResourceManager hKDLCommonResourceManager, a0 a0Var, UiConfigUseCase uiConfigUseCase, AuthenticationDataProvider authenticationDataProvider, cw.a aVar2) {
        return new a(fVar, aVar, hKDLCommonResourceManager, a0Var, uiConfigUseCase, authenticationDataProvider, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        a aVarC = c((f) this.analyticsUtilProvider.get(), (fl.a) this.myExperienceRepositoryProvider.get(), (HKDLCommonResourceManager) this.hKDLCommonResourceManagerProvider.get(), (a0) this.translationUseCaseProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (AuthenticationDataProvider) this.authenticationDataProvider.get(), (cw.a) this.hubCampaignAuxiliaryDataProvider.get());
        c.a(aVarC, (js.j) this.experienceRepositoryProvider.get());
        return aVarC;
    }
}
