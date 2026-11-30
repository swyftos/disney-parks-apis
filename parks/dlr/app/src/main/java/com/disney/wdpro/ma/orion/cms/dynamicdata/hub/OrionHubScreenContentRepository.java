package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/OrionHubScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubScreenContentRepository implements OrionScreenContentRepository<OrionHubScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDatasource;

    @NotNull
    private final ModelMapper<HubContent, OrionHubScreenContent> screenContentMapper;

    @Inject
    public OrionHubScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<HubContent, OrionHubScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.screenContentMapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionHubScreenContent> getScreenContent() throws NoWhenBranchMatchedException {
        HubContent orionLanding;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
        if (orionCMSDocument == null || (orionLanding = orionCMSDocument.getOrionLanding()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "orionLanding", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = orionLanding.isValid();
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Successful) {
            return new Result.Success(this.screenContentMapper.map(orionLanding));
        }
        throw new NoWhenBranchMatchedException();
    }
}
