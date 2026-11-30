package com.disney.wdpro.ma.orion.cms.dynamicdata.intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "contentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "documentDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIntroScreenContentRepository implements OrionScreenContentRepository<OrionIntroScreenContent> {

    @NotNull
    private final ModelMapper<OrionLandingIntro, OrionIntroScreenContent> contentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> documentDao;

    @Inject
    public OrionIntroScreenContentRepository(@NotNull ModelMapper<OrionLandingIntro, OrionIntroScreenContent> modelMapper, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(modelMapper, "contentMapper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        this.contentMapper = modelMapper;
        this.documentDao = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionIntroScreenContent> getScreenContent() {
        OrionLandingIntro landingIntro;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (landingIntro = orionCMSDocument.getLandingIntro()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "landingIntro", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = landingIntro.isValid();
        return failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(this.contentMapper.map(landingIntro));
    }
}
