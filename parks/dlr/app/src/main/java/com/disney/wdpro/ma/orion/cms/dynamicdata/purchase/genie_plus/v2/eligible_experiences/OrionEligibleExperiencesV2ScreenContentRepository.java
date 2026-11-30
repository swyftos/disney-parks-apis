package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieEligibleExperiencesV2RawContent;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\rj\b\u0012\u0004\u0012\u00020\u0002`\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContentMapper$OrionEligibleExperiencesMapperInput;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibleExperiencesV2ScreenContentRepository implements MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> screenContentMapper;

    @Inject
    public OrionEligibleExperiencesV2ScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull ModelMapper<OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput, OrionEligibleExperiencesV2ScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.screenContentMapper = modelMapper;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionEligibleExperiencesV2ScreenContent>> continuation) {
        OrionGenieEligibleExperiencesV2RawContent eligibleExperiences;
        OrionGenieCommonV2RawContent common;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document == null || (eligibleExperiences = orionCMSGeniePlusV2Document.getEligibleExperiences()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "eligibleExperiences", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document2 = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        return (orionCMSGeniePlusV2Document2 == null || (common = orionCMSGeniePlusV2Document2.getCommon()) == null) ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(this.screenContentMapper.map(new OrionEligibleExperiencesV2ScreenContentMapper.OrionEligibleExperiencesMapperInput(eligibleExperiences, common)));
    }
}
