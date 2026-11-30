package com.disney.wdpro.mmdp.data.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentLandingScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentModalCardSelectionScreen;
import com.disney.wdpro.mmdp.data.endpoints.mappers.MmdpDigitalPassInformationToPassBodyRequestMapper;
import com.disney.wdpro.mmdp.data.endpoints.mappers.MmdpPassInfoToDigitalPassInformationMapper;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingScreenContent;
import com.disney.wdpro.mmdp.data.repositories.content.landing.mappers.MmdpLandingDynamicContentToScreenContentModelMapper;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesDynamicContent;
import com.disney.wdpro.mmdp.data.repositories.content.manage.mappers.MmdpManagePassesDynamicContentToScreenContentModelMapper;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.MmdpPartySelectionContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.AddPassesDynamicContent;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.MmdpAddPassesDynamicContentToScreenContent;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.MmdpPartySelectionDynamicContentToScreenContentModelMapper;
import com.disney.wdpro.mmdp.data.repositories.content.partyselection.mappers.PartySelectionDynamicContent;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignScreenContent;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.mappers.MmdpSelectYourDesignDynamicContentToScreenContentModelMapper;
import com.disney.wdpro.mmdp.services.models.PassBody;
import com.disney.wdpro.mmdp.services.models.get_passes.PassInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00052\u0006\u0010\b\u001a\u00020\u000eH!¢\u0006\u0002\b\u000fJ!\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\b\u001a\u00020\u0013H!¢\u0006\u0002\b\u0014J!\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00052\u0006\u0010\b\u001a\u00020\u0018H!¢\u0006\u0002\b\u0019J!\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00052\u0006\u0010\b\u001a\u00020\u001dH!¢\u0006\u0002\b\u001eJ#\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010!0\u00052\u0006\u0010\b\u001a\u00020\"H!¢\u0006\u0002\b#J#\u0010$\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010%0\u00052\u0006\u0010\b\u001a\u00020&H!¢\u0006\u0002\b'¨\u0006("}, d2 = {"Lcom/disney/wdpro/mmdp/data/di/MmdpUiDataBindingsModule;", "", "<init>", "()V", "bindLandingDynamicContentToScreenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "mapper", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/mappers/MmdpLandingDynamicContentToScreenContentModelMapper;", "bindLandingDynamicContentToScreenContentMapper$mmdp_data_release", "bindPartySelectionDynamicContentToScreenContentMapper", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/PartySelectionDynamicContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpEnrollmentScreenVariationContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/MmdpPartySelectionDynamicContentToScreenContentModelMapper;", "bindPartySelectionDynamicContentToScreenContentMapper$mmdp_data_release", "bindSelectYourDesignDynamicContentToScreenContentMapper", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/MmdpSelectYourDesignScreenContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/selectdesign/mappers/MmdpSelectYourDesignDynamicContentToScreenContentModelMapper;", "bindSelectYourDesignDynamicContentToScreenContentMapper$mmdp_data_release", "bindManagePassesDynamicContentToScreenContentMapper", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/mappers/MmdpManagePassesDynamicContentToScreenContentModelMapper;", "bindManagePassesDynamicContentToScreenContentMapper$mmdp_data_release", "bindAddPassesDynamicContentToPartySelectionContentMapper", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/AddPassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/MmdpPartySelectionContentRepository$MmdpPartySelectionScreenVariationContent$MmdpAddPassesScreenVariationContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/partyselection/mappers/MmdpAddPassesDynamicContentToScreenContent;", "bindAddPassesDynamicContentToPartySelectionContentMapper$mmdp_data_release", "bindPassInfoToMmdpDigitalPassInformationMapper", "Lcom/disney/wdpro/mmdp/services/models/get_passes/PassInfo;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/data/endpoints/mappers/MmdpPassInfoToDigitalPassInformationMapper;", "bindPassInfoToMmdpDigitalPassInformationMapper$mmdp_data_release", "bindPassInformationToPassBodyMapper", "Lcom/disney/wdpro/mmdp/services/models/PassBody;", "Lcom/disney/wdpro/mmdp/data/endpoints/mappers/MmdpDigitalPassInformationToPassBodyRequestMapper;", "bindPassInformationToPassBodyMapper$mmdp_data_release", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpUiDataBindingsModule {
    @NotNull
    public abstract ModelMapper<AddPassesDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpAddPassesScreenVariationContent> bindAddPassesDynamicContentToPartySelectionContentMapper$mmdp_data_release(@NotNull MmdpAddPassesDynamicContentToScreenContent mapper);

    @NotNull
    public abstract ModelMapper<MmdpDocumentLandingScreen, MmdpLandingScreenContent> bindLandingDynamicContentToScreenContentMapper$mmdp_data_release(@NotNull MmdpLandingDynamicContentToScreenContentModelMapper mapper);

    @NotNull
    public abstract ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent> bindManagePassesDynamicContentToScreenContentMapper$mmdp_data_release(@NotNull MmdpManagePassesDynamicContentToScreenContentModelMapper mapper);

    @NotNull
    public abstract ModelMapper<PartySelectionDynamicContent, MmdpPartySelectionContentRepository.MmdpPartySelectionScreenVariationContent.MmdpEnrollmentScreenVariationContent> bindPartySelectionDynamicContentToScreenContentMapper$mmdp_data_release(@NotNull MmdpPartySelectionDynamicContentToScreenContentModelMapper mapper);

    @NotNull
    public abstract ModelMapper<PassInfo, MmdpDigitalPassInformation> bindPassInfoToMmdpDigitalPassInformationMapper$mmdp_data_release(@NotNull MmdpPassInfoToDigitalPassInformationMapper mapper);

    @NotNull
    public abstract ModelMapper<MmdpDigitalPassInformation, PassBody> bindPassInformationToPassBodyMapper$mmdp_data_release(@NotNull MmdpDigitalPassInformationToPassBodyRequestMapper mapper);

    @NotNull
    public abstract ModelMapper<MmdpDocumentModalCardSelectionScreen, MmdpSelectYourDesignScreenContent> bindSelectYourDesignDynamicContentToScreenContentMapper$mmdp_data_release(@NotNull MmdpSelectYourDesignDynamicContentToScreenContentModelMapper mapper);
}
