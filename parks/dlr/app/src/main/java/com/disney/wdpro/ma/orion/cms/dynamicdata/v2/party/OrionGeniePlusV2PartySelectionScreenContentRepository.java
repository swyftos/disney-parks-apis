package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00020\fj\b\u0012\u0004\u0012\u00020\u0002`\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "contentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContentMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2PartySelectionScreenContentRepository implements MAScreenContentSuspendRepository<OrionGeniePlusV2PartySelectionScreenContent> {

    @NotNull
    private final OrionGeniePlusV2PartySelectionScreenContentMapper contentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @Inject
    public OrionGeniePlusV2PartySelectionScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull OrionGeniePlusV2PartySelectionScreenContentMapper orionGeniePlusV2PartySelectionScreenContentMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(orionGeniePlusV2PartySelectionScreenContentMapper, "contentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.contentMapper = orionGeniePlusV2PartySelectionScreenContentMapper;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionGeniePlusV2PartySelectionScreenContent>> continuation) {
        OrionGenieCommonV2RawContent common;
        OrionGenieSelectGuestV2RawContent selectGuest;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document == null || (common = orionCMSGeniePlusV2Document.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document2 = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        return (orionCMSGeniePlusV2Document2 == null || (selectGuest = orionCMSGeniePlusV2Document2.getSelectGuest()) == null) ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "selectGuest", (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(this.contentMapper.rawToContent(common, selectGuest));
    }
}
