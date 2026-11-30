package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieReviewDetailsV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\b\u0007\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "mainDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusV2ReviewDetailScreenContentRepository implements MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> mainDynamicData;

    @NotNull
    private final ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> screenContentMapper;

    @Inject
    public GeniePlusV2ReviewDetailScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData2, @NotNull ModelMapper<OrionGenieReviewDetailsV2RawContent, OrionGenieReviewDetailsV2ScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "mainDynamicData");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.mainDynamicData = magicAccessDynamicData2;
        this.screenContentMapper = modelMapper;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionGenieReviewDetailsV2ScreenContent>> continuation) {
        OrionGenieReviewDetailsV2RawContent reviewDetails;
        String operationalDateToday;
        CommonContent common;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        if (orionCMSGeniePlusV2Document == null || (reviewDetails = orionCMSGeniePlusV2Document.getReviewDetails()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "reviewDetails", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.mainDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) {
            operationalDateToday = "Today";
        }
        String str = operationalDateToday;
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = (OrionGenieReviewDetailsV2ScreenContent) this.screenContentMapper.map(reviewDetails);
        return new Result.Success(orionGenieReviewDetailsV2ScreenContent.copy((32766 & 1) != 0 ? orionGenieReviewDetailsV2ScreenContent.operationalDateToday : str, (32766 & 2) != 0 ? orionGenieReviewDetailsV2ScreenContent.screenTitle : null, (32766 & 4) != 0 ? orionGenieReviewDetailsV2ScreenContent.validDateLabel : null, (32766 & 8) != 0 ? orionGenieReviewDetailsV2ScreenContent.subTotal : null, (32766 & 16) != 0 ? orionGenieReviewDetailsV2ScreenContent.importantDetails : null, (32766 & 32) != 0 ? orionGenieReviewDetailsV2ScreenContent.legalDisclaimerText : null, (32766 & 64) != 0 ? orionGenieReviewDetailsV2ScreenContent.primaryCTA : null, (32766 & Gestures.TYPE_LONG_PRESS) != 0 ? orionGenieReviewDetailsV2ScreenContent.secondaryCTA : null, (32766 & 256) != 0 ? orionGenieReviewDetailsV2ScreenContent.removeCTA : null, (32766 & 512) != 0 ? orionGenieReviewDetailsV2ScreenContent.loading : null, (32766 & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionGenieReviewDetailsV2ScreenContent.errorBanners : null, (32766 & 2048) != 0 ? orionGenieReviewDetailsV2ScreenContent.dialogs : null, (32766 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionGenieReviewDetailsV2ScreenContent.emptyState : null, (32766 & 8192) != 0 ? orionGenieReviewDetailsV2ScreenContent.experienceLoadingFailedError : null, (32766 & 16384) != 0 ? orionGenieReviewDetailsV2ScreenContent.warningStates : null));
    }
}
