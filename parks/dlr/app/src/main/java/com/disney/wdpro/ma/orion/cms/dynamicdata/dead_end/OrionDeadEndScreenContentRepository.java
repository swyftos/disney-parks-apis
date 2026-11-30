package com.disney.wdpro.ma.orion.cms.dynamicdata.dead_end;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/dead_end/OrionDeadEndScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeadEndScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeadEndScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/dead_end/OrionDeadEndScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,27:1\n138#2,4:28\n*S KotlinDebug\n*F\n+ 1 OrionDeadEndScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/dead_end/OrionDeadEndScreenContentRepository\n*L\n20#1:28,4\n*E\n"})
public final class OrionDeadEndScreenContentRepository implements MAScreenContentSuspendRepository<OrionPartySelectionScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDatasource;

    @NotNull
    private final ModelMapper<PartySelection, OrionPartySelectionScreenContent> screenContentMapper;

    @Inject
    public OrionDeadEndScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<PartySelection, OrionPartySelectionScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.screenContentMapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionPartySelectionScreenContent>> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        PartySelection selectGuest;
        OrionPartySelectionScreenContent orionPartySelectionScreenContent;
        try {
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDatasource.getDocument();
            if (orionCMSDocument == null || (selectGuest = orionCMSDocument.getSelectGuest()) == null || (orionPartySelectionScreenContent = (OrionPartySelectionScreenContent) this.screenContentMapper.map(selectGuest)) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "selectGuest", (String) null, 4, (DefaultConstructorMarker) null);
            }
            return new Result.Success(orionPartySelectionScreenContent);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
