package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.allset.MmdpAllSetContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpCouchbaseErrorMessageContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpCmsDeeplinkRepository;
import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepositoryImpl;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.learnmore.MmdpLearnMoreContentRepositoryImpl;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentRespository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepositoryImpl;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepositoryImpl;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCase;
import com.disney.wdpro.mmdp.data.use_case.eligibility.MmdpCheckEligibilityAndPassesUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u001fH\u0001¢\u0006\u0002\b J\u0015\u0010!\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020#H\u0001¢\u0006\u0002\b$J\u0015\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)J\u0015\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.J\u0015\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3¨\u00064"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/di/MmdpUiDataRepositoriesModule;", "", "<init>", "()V", "provideGuestDigitalPassInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;", "impl", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepositoryImpl;", "provideGuestDigitalPassInformationRepository$mmdp_data_release", "bindCheckEligibilityAndPassesUseCase", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCase;", "checkEligibilityAndPassesUseCaseImpl", "Lcom/disney/wdpro/mmdp/data/use_case/eligibility/MmdpCheckEligibilityAndPassesUseCaseImpl;", "provideGuestPassesDetailRepository", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepositoryImpl;", "provideGuestPassesDetailRepository$mmdp_data_release", "providesPartySelectionContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentCachedRepository;", "providesPartySelectionContentRepository$mmdp_data_release", "providesManagePassesContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentCachedRepository;", "providesManagePassesContentRepository$mmdp_data_release", "providesLearnMoreContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/learnmore/MmdpLearnMoreContentRepositoryImpl;", "providesLearnMoreContentRepository$mmdp_data_release", "providesAllSetContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/allset/MmdpAllSetContentCachedRepository;", "providesAllSetContentRepository$mmdp_data_release", "providesLandingContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingContentRepositoryImpl;", "providesLandingContentRepository$mmdp_data_release", "provideErrorBannersContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpErrorMessagesContentRepository;", "errorMessagesContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/common/MmdpCouchbaseErrorMessageContentRepository;", "provideErrorBannersContentRepository$mmdp_data_release", "provideSelectDesignContentRespository", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignContentRespository;", "contentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignContentCachedRepository;", "provideSelectDesignContentRespository$mmdp_data_release", "provideDeeplinkRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpDeeplinkRepository;", "cmsDeeplinkRepository", "Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpCmsDeeplinkRepository;", "provideDeeplinkRepository$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpUiDataRepositoriesModule {
    @NotNull
    public final MmdpCheckEligibilityAndPassesUseCase bindCheckEligibilityAndPassesUseCase(@NotNull MmdpCheckEligibilityAndPassesUseCaseImpl checkEligibilityAndPassesUseCaseImpl) {
        Intrinsics.checkNotNullParameter(checkEligibilityAndPassesUseCaseImpl, "checkEligibilityAndPassesUseCaseImpl");
        return checkEligibilityAndPassesUseCaseImpl;
    }

    @NotNull
    public final MmdpDeeplinkRepository provideDeeplinkRepository$mmdp_data_release(@NotNull MmdpCmsDeeplinkRepository cmsDeeplinkRepository) {
        Intrinsics.checkNotNullParameter(cmsDeeplinkRepository, "cmsDeeplinkRepository");
        return cmsDeeplinkRepository;
    }

    @NotNull
    public final MmdpErrorMessagesContentRepository provideErrorBannersContentRepository$mmdp_data_release(@NotNull MmdpCouchbaseErrorMessageContentRepository errorMessagesContent) {
        Intrinsics.checkNotNullParameter(errorMessagesContent, "errorMessagesContent");
        return errorMessagesContent;
    }

    @NotNull
    public final MmdpGuestDigitalPassInformationRepository provideGuestDigitalPassInformationRepository$mmdp_data_release(@NotNull MmdpGuestDigitalPassInformationRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpGuestPassesDetailRepository provideGuestPassesDetailRepository$mmdp_data_release(@NotNull MmdpGuestPassesDetailRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpSelectYourDesignContentRespository provideSelectDesignContentRespository$mmdp_data_release(@NotNull MmdpSelectYourDesignContentCachedRepository contentRepository) {
        Intrinsics.checkNotNullParameter(contentRepository, "contentRepository");
        return contentRepository;
    }

    @NotNull
    public final MmdpAllSetContentRepository providesAllSetContentRepository$mmdp_data_release(@NotNull MmdpAllSetContentCachedRepository impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpLandingContentRepository providesLandingContentRepository$mmdp_data_release(@NotNull MmdpLandingContentRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpLearnMoreContentRepository providesLearnMoreContentRepository$mmdp_data_release(@NotNull MmdpLearnMoreContentRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpManagePassesContentRepository providesManagePassesContentRepository$mmdp_data_release(@NotNull MmdpManagePassesContentCachedRepository impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final MmdpPartySelectionContentRepository providesPartySelectionContentRepository$mmdp_data_release(@NotNull MmdpPartySelectionContentCachedRepository impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
