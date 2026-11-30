package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsSelectionConfirmedScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsSelectionConfirmedScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,30:1\n138#2,4:31\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsSelectionConfirmedScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContentRepository\n*L\n20#1:31,4\n*E\n"})
public final class OrionFlexModsSelectionConfirmedScreenContentRepository implements OrionScreenContentRepository<OrionFlexModsSelectionConfirmedScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> mapper;

    @Inject
    public OrionFlexModsSelectionConfirmedScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionFlexModsSelectionConfirmedScreenContent> getScreenContent() throws MagicAccessDocumentFieldsNotFoundException {
        OrionModifyRawContent mods;
        OrionModifyFlexRawContent flex;
        OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent selectionConfirmed;
        String heightRequirementAccessibility;
        OrionModifyFlexRawContent flex2;
        OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent reviewDetails;
        try {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
            if (orionCMSDocument != null && (mods = orionCMSDocument.getMods()) != null && (flex = mods.getFlex()) != null && (selectionConfirmed = flex.getSelectionConfirmed()) != null) {
                OrionModifyRawContent mods2 = orionCMSDocument.getMods();
                if (mods2 == null || (flex2 = mods2.getFlex()) == null || (reviewDetails = flex2.getReviewDetails()) == null || (heightRequirementAccessibility = reviewDetails.getHeightRequirementAccessibility()) == null) {
                    heightRequirementAccessibility = "Guest must be: {height}";
                }
                OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContentCopy$default = OrionFlexModsSelectionConfirmedScreenContent.copy$default((OrionFlexModsSelectionConfirmedScreenContent) this.mapper.map(selectionConfirmed), null, null, null, heightRequirementAccessibility, null, null, null, null, null, 503, null);
                if (orionFlexModsSelectionConfirmedScreenContentCopy$default != null) {
                    return new Result.Success(orionFlexModsSelectionConfirmedScreenContentCopy$default);
                }
            }
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "selectionConfirmed", (String) null, 4, (DefaultConstructorMarker) null);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
