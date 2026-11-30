package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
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
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModifyExperienceRawContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,34:1\n138#2,4:35\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContentRepository\n*L\n30#1:35,4\n*E\n"})
public final class OrionFlexModsModifyExperienceScreenContentRepository implements OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDatasource;

    @NotNull
    private final ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> mapper;

    @Inject
    public OrionFlexModsModifyExperienceScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent, OrionFlexModsModifyExperienceScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionFlexModsModifyExperienceScreenContent> getScreenContent() {
        OrionModifyRawContent mods;
        OrionModifyFlexRawContent flex;
        OrionModifyFlexRawContent.OrionFlexModifyExperienceRawContent modifyExperience;
        String operationalDateToday;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
        if (orionCMSDocument == null || (mods = orionCMSDocument.getMods()) == null || (flex = mods.getFlex()) == null || (modifyExperience = flex.getModifyExperience()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "modifyExperience", (String) null, 4, (DefaultConstructorMarker) null));
        }
        CommonContent common = orionCMSDocument.getCommon();
        if (common == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
            operationalDateToday = "Today";
        }
        try {
            return new Result.Success(OrionFlexModsModifyExperienceScreenContent.copy$default((OrionFlexModsModifyExperienceScreenContent) this.mapper.map(modifyExperience), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, operationalDateToday, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
