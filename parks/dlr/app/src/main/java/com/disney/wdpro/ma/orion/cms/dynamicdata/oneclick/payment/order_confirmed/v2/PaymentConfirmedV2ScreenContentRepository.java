package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieCommonV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieOrderConfirmedV2RawContent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n\u0012\u0010\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\f0\u0005j\u0002`\r\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u001e\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001e\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001e\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\f0\u0005j\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/PaymentConfirmedV2ScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "dynamicDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "configDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "screenContentMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaymentConfirmedV2ScreenContentRepository implements MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> dynamicDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> orionCmsDao;

    @NotNull
    private final ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> screenContentMapper;

    @Inject
    public PaymentConfirmedV2ScreenContentRepository(@NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSGeniePlusV2Document> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData3, @NotNull ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "orionCmsDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "configDao");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.crashHelper = oVar;
        this.dynamicDataDao = magicAccessDynamicData;
        this.orionCmsDao = magicAccessDynamicData2;
        this.configDao = magicAccessDynamicData3;
        this.screenContentMapper = modelMapper;
    }

    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionPaymentOrderConfirmedV2ScreenContent>> continuation) {
        String strRecordMissingFieldAndReturnString;
        String usd;
        OrionGenieOrderConfirmedV2RawContent orderConfirmed;
        String tomorrow;
        String today;
        CommonContent common;
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        if (orionRawCmsConfiguration == null || (strRecordMissingFieldAndReturnString = orionRawCmsConfiguration.getPaymentContactUsPhoneNumber()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paymentContactUsPhoneNumber");
        }
        String str = strRecordMissingFieldAndReturnString;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDao.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (usd = common.getUsd()) == null) {
            usd = "USD";
        }
        String str2 = usd;
        OrionCMSGeniePlusV2Document orionCMSGeniePlusV2Document = (OrionCMSGeniePlusV2Document) this.dynamicDataDao.getDocument();
        OrionGenieCommonV2RawContent common2 = orionCMSGeniePlusV2Document != null ? orionCMSGeniePlusV2Document.getCommon() : null;
        return (orionCMSGeniePlusV2Document == null || (orderConfirmed = orionCMSGeniePlusV2Document.getOrderConfirmed()) == null) ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "orderConfirmed", (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(OrionPaymentOrderConfirmedV2ScreenContent.copy$default((OrionPaymentOrderConfirmedV2ScreenContent) this.screenContentMapper.map(orderConfirmed), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, str2, null, (common2 == null || (today = common2.getToday()) == null) ? "" : today, (common2 == null || (tomorrow = common2.getTomorrow()) == null) ? "" : tomorrow, 5242879, null));
    }
}
