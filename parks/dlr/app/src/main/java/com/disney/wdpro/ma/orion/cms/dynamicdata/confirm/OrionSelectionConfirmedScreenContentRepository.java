package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.BookingConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm.OrionFlexModsSelectionConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0013j\b\u0012\u0004\u0012\u00020\u0002`\u0014H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "commonContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "selectionConfirmedMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmed;", "flexModsSelectionConfirmedMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionConfirmedScreenContentRepository implements OrionScreenContentRepository<OrionSelectionConfirmedScreenContent> {

    @NotNull
    private final ModelMapper<CommonContent, OrionCommonContent> commonContentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> flexModsSelectionConfirmedMapper;

    @NotNull
    private final ModelMapper<BookingConfirmed, OrionSelectionConfirmed> selectionConfirmedMapper;

    @Inject
    public OrionSelectionConfirmedScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<CommonContent, OrionCommonContent> modelMapper, @NotNull ModelMapper<BookingConfirmed, OrionSelectionConfirmed> modelMapper2, @NotNull ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> modelMapper3) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "commonContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "selectionConfirmedMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "flexModsSelectionConfirmedMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.commonContentMapper = modelMapper;
        this.selectionConfirmedMapper = modelMapper2;
        this.flexModsSelectionConfirmedMapper = modelMapper3;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionSelectionConfirmedScreenContent> getScreenContent() {
        CommonContent common;
        BookingConfirmed bookingConfirmed;
        OrionModifyRawContent mods;
        OrionModifyFlexRawContent flex;
        OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent selectionConfirmed;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument2 == null || (bookingConfirmed = orionCMSDocument2.getBookingConfirmed()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "bookingConfirmed", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSDocument orionCMSDocument3 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument3 == null || (mods = orionCMSDocument3.getMods()) == null || (flex = mods.getFlex()) == null || (selectionConfirmed = flex.getSelectionConfirmed()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "selectionConfirmed", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCommonContent orionCommonContent = (OrionCommonContent) this.commonContentMapper.map(common);
        OrionSelectionConfirmed orionSelectionConfirmed = (OrionSelectionConfirmed) this.selectionConfirmedMapper.map(bookingConfirmed);
        return new Result.Success(new OrionSelectionConfirmedScreenContent(orionSelectionConfirmed.getScreenTitle(), orionSelectionConfirmed.getHeroAsset(), orionSelectionConfirmed.getGeniePlusLightningLaneProductTitle(), orionSelectionConfirmed.getHeightRequirementAccessibility(), orionCommonContent.getValidOn(), orionCommonContent.getExpeditedAccess().getIncludedWithGeniePlus(), orionSelectionConfirmed.getImportantDetails(), ((OrionFlexModsSelectionConfirmedScreenContent) this.flexModsSelectionConfirmedMapper.map(selectionConfirmed)).getRedeemWindow(), orionSelectionConfirmed.getPartySectionTitle(), orionSelectionConfirmed.getCongratulationsMessage(), orionSelectionConfirmed.getBookAnotherMessage(), orionSelectionConfirmed.getContinueCta()));
    }
}
