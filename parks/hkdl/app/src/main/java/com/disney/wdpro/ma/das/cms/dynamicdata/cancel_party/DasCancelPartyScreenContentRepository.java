package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.ma.das.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0011j\b\u0012\u0004\u0012\u00020\u0002`\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartySpecificContent;", "cancelPartyMapper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/content/DasCommonScreenContent;", "commonMapper", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lqm/n;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lqm/n;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n*L\n1#1,63:1\n59#2,5:64\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContentRepository\n*L\n27#1:64,5\n*E\n"})
public final class DasCancelPartyScreenContentRepository implements MAScreenContentRepository<DasCancelPartyScreenContent> {
    private final ModelMapper<CancelParty, DasCancelPartySpecificContent> cancelPartyMapper;
    private final ModelMapper<CommonContent, DasCommonScreenContent> commonMapper;
    private final n crashHelper;
    private final MagicAccessDynamicData<DasCMSDocument> dynamicDataDao;

    @Inject
    public DasCancelPartyScreenContentRepository(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<CancelParty, DasCancelPartySpecificContent> modelMapper, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper2, n nVar) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "cancelPartyMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "commonMapper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.cancelPartyMapper = modelMapper;
        this.commonMapper = modelMapper2;
        this.crashHelper = nVar;
    }

    public Result<DasCancelPartyScreenContent> getScreenContent() {
        CancelParty cancelParty;
        n nVar = this.crashHelper;
        try {
            DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicDataDao.getDocument();
            if (dasCMSDocument != null && (cancelParty = dasCMSDocument.getCancelParty()) != null) {
                CommonContent common = dasCMSDocument.getCommon();
                if (common == null) {
                    return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
                }
                DasCommonScreenContent dasCommonScreenContent = (DasCommonScreenContent) this.commonMapper.map(common);
                DasCancelPartySpecificContent dasCancelPartySpecificContent = (DasCancelPartySpecificContent) this.cancelPartyMapper.map(cancelParty);
                return new Result.Success(new DasCancelPartyScreenContent(dasCancelPartySpecificContent.getPageTitle(), dasCancelPartySpecificContent.getLoaderText(), dasCancelPartySpecificContent.getSelectAllMessage(), dasCancelPartySpecificContent.getSelectedPartyTitle(), dasCancelPartySpecificContent.getSelectedPartyDisclaimerAsset(), dasCancelPartySpecificContent.getSelectedPartyDisclaimer(), dasCancelPartySpecificContent.getNonSelectedPartyTitle(), dasCancelPartySpecificContent.getSelectGuestAccessibility(), dasCancelPartySpecificContent.getDisabledSelectGuestAccessibility(), dasCancelPartySpecificContent.getGuestAddedAccessibilityAnnouncement(), dasCancelPartySpecificContent.getGuestRemovedAccessibilityAnnouncement(), dasCancelPartySpecificContent.getDisabledSelectedGuestDisclaimerAccessibility(), dasCancelPartySpecificContent.getContinueCTA(), dasCommonScreenContent.getRequiredGuestQualifier(), dasCommonScreenContent.getCurrentUserSuffix(), dasCommonScreenContent.getDlrAdmissionTypes(), new TextWithAccessibility(dasCommonScreenContent.getIdEnding(), (String) null, 2, (DefaultConstructorMarker) null)));
            }
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "cancelParty", (String) null, 4, (DefaultConstructorMarker) null));
        } catch (Exception e) {
            nVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
