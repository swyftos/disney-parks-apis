package com.disney.wdpro.ma.orion.cms.dynamicdata.party.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u000e\u0010\u000f\u001a\u00020\u0010*\u0004\u0018\u00010\u0011H\u0002R\u001c\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\t0\bj\u0002`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent;", "errorBannersMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "configDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "map", "input", "toContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/genie_plus/v2/OrionGeniePlusV2PartySelectionScreenContent$OrionSelectGuestsV2ErrorBannerContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent$OrionSelectGuestsV2ErrorBannerRawContent;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2PartySelectionScreenContentMapper implements ModelMapper<OrionGenieSelectGuestV2RawContent, OrionGeniePlusV2PartySelectionScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> errorBannersMapper;

    @Inject
    public OrionGeniePlusV2PartySelectionScreenContentMapper(@NotNull ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> modelMapper, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(modelMapper, "errorBannersMapper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "configDao");
        this.errorBannersMapper = modelMapper;
        this.configDao = magicAccessDynamicData;
    }

    private final OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent toContent(OrionGenieSelectGuestV2RawContent.OrionSelectGuestsV2ErrorBannerRawContent orionSelectGuestsV2ErrorBannerRawContent) {
        return new OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent((OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getPurchaseTransactionLimit() : null), (OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getPurchaseTransactionLimitWithGuestsAlreadySelected() : null), (OrionErrorBannerScreenContent) this.errorBannersMapper.map(orionSelectGuestsV2ErrorBannerRawContent != null ? orionSelectGuestsV2ErrorBannerRawContent.getServiceError() : null));
    }

    @NotNull
    public OrionGeniePlusV2PartySelectionScreenContent map(@NotNull OrionGenieSelectGuestV2RawContent input) {
        Integer geniePlusBasketItemsLimit;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionGeniePlusV2PartySelectionScreenContent.OrionSelectGuestsV2ErrorBannerContent content = toContent(input.getErrorBanners());
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        return new OrionGeniePlusV2PartySelectionScreenContent(content, (orionRawCmsConfiguration == null || (geniePlusBasketItemsLimit = orionRawCmsConfiguration.getGeniePlusBasketItemsLimit()) == null) ? 20 : geniePlusBasketItemsLimit.intValue());
    }
}
