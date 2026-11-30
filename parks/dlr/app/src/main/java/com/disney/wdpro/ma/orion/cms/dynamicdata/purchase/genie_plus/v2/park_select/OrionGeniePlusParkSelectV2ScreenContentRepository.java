package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieParkSelectV2RawContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B]\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectV2ScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "multipleParksMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;", "seeExperiencesMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "geniePlusProductMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectV2ScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectV2ScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectV2ScreenContentRepository\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n463#2:62\n413#2:63\n1252#3,4:64\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusParkSelectV2ScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGeniePlusParkSelectV2ScreenContentRepository\n*L\n56#1:62\n56#1:63\n56#1:64,4\n*E\n"})
public final class OrionGeniePlusParkSelectV2ScreenContentRepository implements MAScreenContentSuspendRepository<OrionGenieParkSelectV2ScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductMapper;

    @NotNull
    private final ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> multipleParksMapper;

    @NotNull
    private final ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> seeExperiencesMapper;

    @Inject
    public OrionGeniePlusParkSelectV2ScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull ModelMapper<OrionGenieParkSelectV2RawContent.OrionGenieMultipleParksRawContent, OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent> modelMapper, @NotNull ModelMapper<OrionImportantDetailsRawContent, OrionImportantDetailsScreenContent> modelMapper2, @NotNull ModelMapper<OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> modelMapper3) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "multipleParksMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "seeExperiencesMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "geniePlusProductMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.multipleParksMapper = modelMapper;
        this.seeExperiencesMapper = modelMapper2;
        this.geniePlusProductMapper = modelMapper3;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionGenieParkSelectV2ScreenContent>> continuation) {
        OrionGenieCommonV2RawContent common;
        OrionGenieParkSelectV2RawContent parkSelect;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document == null || (common = orionCMSGeniePlusV2Document.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document2 = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document2 == null || (parkSelect = orionCMSGeniePlusV2Document2.getParkSelect()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "parkSelect", (String) null, 4, (DefaultConstructorMarker) null));
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(parkSelect.getScreenTitle(), parkSelect.getScreenTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(parkSelect.getSelectAParkHeading(), parkSelect.getSelectAParkHeadingAccessibility());
        OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent orionGenieMultipleParksScreenContent = (OrionGenieParkSelectV2ScreenContent.OrionGenieMultipleParksScreenContent) this.multipleParksMapper.map(parkSelect.getMultipleParks());
        String parkOptionAccessibility = parkSelect.getParkOptionAccessibility();
        if (parkOptionAccessibility == null) {
            parkOptionAccessibility = "";
        }
        String str = parkOptionAccessibility;
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(parkSelect.getLegalDisclaimer(), parkSelect.getLegalDisclaimerAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(parkSelect.getContinueBtnCta(), parkSelect.getContinueBtnCtaAccessibility());
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(parkSelect.getUnavailableSectionHeading(), parkSelect.getUnavailableSectionHeadingAccessibility());
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(parkSelect.getPerGuest(), parkSelect.getPerGuestAccessibility());
        OrionImportantDetailsScreenContent orionImportantDetailsScreenContent = (OrionImportantDetailsScreenContent) this.seeExperiencesMapper.map(parkSelect.getSeeExperiences());
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(common.getToday(), common.getToday());
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(common.getTomorrow(), common.getTomorrow());
        Map<String, OrionGenieCommonV2RawContent.OrionGenieCommonV2ProductOptionRawContent> geniePlusProductOptions = common.getGeniePlusProductOptions();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(geniePlusProductOptions.size()));
        Iterator<T> it = geniePlusProductOptions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), (OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent) this.geniePlusProductMapper.map(entry.getValue()));
        }
        return new Result.Success(new OrionGenieParkSelectV2ScreenContent(accessibilityText, accessibilityText2, orionGenieMultipleParksScreenContent, str, accessibilityText3, accessibilityText4, accessibilityText5, accessibilityText6, orionImportantDetailsScreenContent, accessibilityText7, accessibilityText8, linkedHashMap));
    }
}
