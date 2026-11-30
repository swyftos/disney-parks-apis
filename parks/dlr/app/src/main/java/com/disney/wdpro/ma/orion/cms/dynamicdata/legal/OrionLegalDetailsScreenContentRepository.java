package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012 \u0010\b\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n\u0012\u0004\u0012\u00020\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n\u0012\u0004\u0012\u00020\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicPreArrivalImportantDetailsDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails;", "preArrivalScreenContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsScreenContentRepository implements OrionScreenContentRepository<OrionLegalDetailsScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> dynamicPreArrivalImportantDetailsDataDao;

    @NotNull
    private final ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> preArrivalScreenContentMapper;

    @NotNull
    private final ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> screenContentMapper;

    @Inject
    public OrionLegalDetailsScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicData2, @NotNull ModelMapper<Map<String, ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> modelMapper, @NotNull ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> modelMapper2) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "dynamicPreArrivalImportantDetailsDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "preArrivalScreenContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.dynamicPreArrivalImportantDetailsDataDao = magicAccessDynamicData2;
        this.screenContentMapper = modelMapper;
        this.preArrivalScreenContentMapper = modelMapper2;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionLegalDetailsScreenContent> getScreenContent() {
        Map<String, ReviewOrder.LegalDetails> legalDetails;
        Map<String, OrionLegalPolicyContent> mapEmptyMap;
        OrionCMSPreArrivalImportantDetailsDocument orionCMSPreArrivalImportantDetailsDocument = (OrionCMSPreArrivalImportantDetailsDocument) this.dynamicPreArrivalImportantDetailsDataDao.getDocument();
        if (orionCMSPreArrivalImportantDetailsDocument == null) {
            return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicPreArrivalImportantDetailsDataDao.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (legalDetails = orionCMSDocument.getLegalDetails()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null));
        }
        if (legalDetails.isEmpty()) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionLegalDetailsScreenContent orionLegalDetailsScreenContent = (OrionLegalDetailsScreenContent) this.screenContentMapper.map(legalDetails);
        LegalDetailsRawData legalDetails2 = orionCMSPreArrivalImportantDetailsDocument.getLegalDetails();
        OrionLegalDetailsScreenContent orionLegalDetailsScreenContent2 = legalDetails2 != null ? (OrionLegalDetailsScreenContent) this.preArrivalScreenContentMapper.map(legalDetails2) : null;
        Map<String, OrionLegalPolicyContent> legalPolicies = orionLegalDetailsScreenContent.getLegalPolicies();
        if (orionLegalDetailsScreenContent2 == null || (mapEmptyMap = orionLegalDetailsScreenContent2.getLegalPolicies()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new Result.Success(OrionLegalDetailsScreenContent.copy$default(orionLegalDetailsScreenContent, null, MapsKt.plus(legalPolicies, mapEmptyMap), 1, null));
    }
}
