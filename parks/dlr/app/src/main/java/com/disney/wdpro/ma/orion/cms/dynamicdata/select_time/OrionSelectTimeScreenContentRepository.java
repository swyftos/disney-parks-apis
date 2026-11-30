package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.SelectTime;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u0011H\u0016J*\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0013H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "commonContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "selectTimeContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "mapToOrionPartyIneligibleReasons", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTime$OrionIneligibleReason;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectTimeScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectTimeScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContentRepository\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n463#2:86\n413#2:87\n1252#3,4:88\n*S KotlinDebug\n*F\n+ 1 OrionSelectTimeScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/select_time/OrionSelectTimeScreenContentRepository\n*L\n78#1:86\n78#1:87\n78#1:88,4\n*E\n"})
public final class OrionSelectTimeScreenContentRepository implements OrionScreenContentRepository<OrionSelectTimeScreenContent> {

    @NotNull
    private final ModelMapper<CommonContent, OrionCommonContent> commonContentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<SelectTime, OrionSelectTime> selectTimeContentMapper;

    @Inject
    public OrionSelectTimeScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<CommonContent, OrionCommonContent> modelMapper, @NotNull ModelMapper<SelectTime, OrionSelectTime> modelMapper2) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "commonContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "selectTimeContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.commonContentMapper = modelMapper;
        this.selectTimeContentMapper = modelMapper2;
    }

    private final Map<String, OrionPartyIneligibleReason> mapToOrionPartyIneligibleReasons(Map<String, OrionSelectTime.OrionIneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionPartyIneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((OrionSelectTime.OrionIneligibleReason) entry.getValue()).getDescription(), ((OrionSelectTime.OrionIneligibleReason) entry.getValue()).getDescriptionAccessibility())));
        }
        return linkedHashMap;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionSelectTimeScreenContent> getScreenContent() {
        SelectTime selectTime;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (selectTime = orionCMSDocument.getSelectTime()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "selectTime", (String) null, 4, (DefaultConstructorMarker) null));
        }
        CommonContent common = orionCMSDocument.getCommon();
        if (common == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCommonContent orionCommonContent = (OrionCommonContent) this.commonContentMapper.map(common);
        OrionSelectTime orionSelectTime = (OrionSelectTime) this.selectTimeContentMapper.map(selectTime);
        OrionTextWithIcon orionTextWithIcon = orionCommonContent.getYourParty().getState().get(OrionYourPartySection.EMPTY_ELIGIBLE_PARTY_KEY);
        if (orionTextWithIcon == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), TextWithAccessibility.Companion.empty());
        }
        return new Result.Success(new OrionSelectTimeScreenContent(new TextWithAccessibility(orionSelectTime.getTitle(), (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(orionSelectTime.getSearchByHourTitle(), (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(orionSelectTime.getReserveATimeTitle(), (String) null, 2, (DefaultConstructorMarker) null), orionCommonContent.getOtherPlans(), new OrionYourPartySection(orionCommonContent.getYourParty().getEligiblePartyTitle(), orionCommonContent.getYourParty().getIneligiblePartyTitle(), orionCommonContent.getYourParty().getChangePartyButton(), MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionYourPartySection.EMPTY_ELIGIBLE_PARTY_KEY, orionTextWithIcon), TuplesKt.to(OrionYourPartySection.INELIGIBLE_TO_PURCHASE_TITLE_KEY, new OrionTextWithIcon(new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("", (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.toAccessibilityText(orionSelectTime.getIneligibleGuestSectionTitle(), ""))), TuplesKt.to(OrionYourPartySection.INELIGIBLE_TO_PURCHASE_DESCRIPTION_KEY, orionSelectTime.getIneligibleGuestDescription())})), orionSelectTime.getContinueCta(), orionCommonContent.getFailedToLoadAnythingError(), orionSelectTime.getExperienceSoldOut(), orionSelectTime.getTimeOptionsLimitedError(), mapToOrionPartyIneligibleReasons(orionSelectTime.getIneligibleReasons())));
    }
}
