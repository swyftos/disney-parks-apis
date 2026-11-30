package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\b0\u0004j\u0002`\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\b0\u0004j\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentRepositoryV2;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "configDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCommonScreenContentRepositoryV2 implements MAScreenContentSuspendRepository<OrionCommonScreenContentV2> {

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> screenContentMapper;

    @Inject
    public OrionCommonScreenContentRepositoryV2(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, @NotNull ModelMapper<OrionGenieCommonV2RawContent, OrionCommonScreenContentV2> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.configDao = magicAccessDynamicData2;
        this.screenContentMapper = modelMapper;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionCommonScreenContentV2>> continuation) {
        OrionGenieCommonV2RawContent common;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document == null || (common = orionCMSGeniePlusV2Document.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        OrionCommonScreenContentV2 orionCommonScreenContentV2 = (OrionCommonScreenContentV2) this.screenContentMapper.map(common);
        return new Result.Success(OrionCommonScreenContentV2.copy$default(orionCommonScreenContentV2, OrionCommonScreenContentV2.OrionLoaderContentV2.copy$default(orionCommonScreenContentV2.getLoader(), null, null, orionRawCmsConfiguration != null ? orionRawCmsConfiguration.getLoaderMessageThresholdInSeconds() : null, 3, null), null, null, null, null, null, 62, null));
    }
}
