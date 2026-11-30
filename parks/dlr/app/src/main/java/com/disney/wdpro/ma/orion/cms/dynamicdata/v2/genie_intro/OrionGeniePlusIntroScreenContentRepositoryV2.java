package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieIntroV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentRepositoryV2;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "contentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentMapperV2$OrionGeniePlusIntroScreenContentMapperV2Input;", "documentDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusIntroScreenContentRepositoryV2 implements OrionScreenContentRepository<OrionGeniePlusIntroScreenContentV2> {

    @NotNull
    private final ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> contentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> documentDao;

    @Inject
    public OrionGeniePlusIntroScreenContentRepositoryV2(@NotNull ModelMapper<OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input, OrionGeniePlusIntroScreenContentV2> modelMapper, @NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        this.contentMapper = modelMapper;
        this.documentDao = magicAccessDynamicData;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionGeniePlusIntroScreenContentV2> getScreenContent() throws NoWhenBranchMatchedException {
        OrionGenieIntroV2RawContent genieIntro;
        OrionGenieCommonV2RawContent common;
        OrionGenieIntroV2RawContent genieIntro2;
        this.documentDao.refreshDocument();
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.documentDao.getDocument();
        OrionGenieIntroV2RawContent.OrionMultiPassIntroCtaColorRaw primaryCTAStateColors = (orionCMSGeniePlusV2Document == null || (genieIntro2 = orionCMSGeniePlusV2Document.getGenieIntro()) == null) ? null : genieIntro2.getPrimaryCTAStateColors();
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document2 = (OrionCMSGeniePlusV2Document) this.documentDao.getDocument();
        if (orionCMSGeniePlusV2Document2 == null || (genieIntro = orionCMSGeniePlusV2Document2.getGenieIntro()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "genieIntro", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document3 = (OrionCMSGeniePlusV2Document) this.documentDao.getDocument();
        if (orionCMSGeniePlusV2Document3 == null || (common = orionCMSGeniePlusV2Document3.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = genieIntro.isValid();
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Successful) {
            return new Result.Success(this.contentMapper.map(new OrionGeniePlusIntroScreenContentMapperV2.OrionGeniePlusIntroScreenContentMapperV2Input(common, genieIntro, primaryCTAStateColors)));
        }
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
