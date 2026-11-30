package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent$TipBoardHalfStackContentRaw;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceModalScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,28:1\n138#2,4:29\n*S KotlinDebug\n*F\n+ 1 OrionBookedExperienceModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/OrionBookedExperienceModalScreenContentRepository\n*L\n19#1:29,4\n*E\n"})
public final class OrionBookedExperienceModalScreenContentRepository implements MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDatasource;

    @NotNull
    private final ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent> screenContentMapper;

    @Inject
    public OrionBookedExperienceModalScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<TipBoardContent.TipBoardHalfStackContentRaw, OrionBookedExperienceModalScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.screenContentMapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionBookedExperienceModalScreenContent>> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        TipBoardContent tipBoard;
        TipBoardContent.TipBoardHalfStackContentRaw halfStack;
        OrionBookedExperienceModalScreenContent orionBookedExperienceModalScreenContentCopy$default;
        CommonContent common;
        try {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
            String operationalDateToday = (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) ? null : common.getOperationalDateToday();
            if (operationalDateToday == null) {
                operationalDateToday = "";
            }
            String str = operationalDateToday;
            if (orionCMSDocument == null || (tipBoard = orionCMSDocument.getTipBoard()) == null || (halfStack = tipBoard.getHalfStack()) == null || (orionBookedExperienceModalScreenContentCopy$default = OrionBookedExperienceModalScreenContent.copy$default((OrionBookedExperienceModalScreenContent) this.screenContentMapper.map(halfStack), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131070, null)) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "tipBoard", (String) null, 4, (DefaultConstructorMarker) null);
            }
            return new Result.Success(orionBookedExperienceModalScreenContentCopy$default);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
