package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001e\u0010\n\u001a\f\u0012\u0004\u0012\u00020\b0\u0005j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "documentDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "configDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "mapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getScreenContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentOrderConfirmedScreenContentRepository implements OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> documentDao;

    @NotNull
    private final ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> mapper;

    @Inject
    public OrionPaymentOrderConfirmedScreenContentRepository(@NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, @NotNull ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.crashHelper = oVar;
        this.documentDao = magicAccessDynamicData;
        this.configDao = magicAccessDynamicData2;
        this.mapper = modelMapper;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionPaymentOrderConfirmedScreenContent> getScreenContent() {
        String strRecordMissingFieldAndReturnString;
        String usd;
        PaymentConfirmed paymentConfirmed;
        CommonContent common;
        String operationalDateTomorrow;
        CommonContent common2;
        String operationalDateToday;
        CommonContent common3;
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        if (orionRawCmsConfiguration == null || (strRecordMissingFieldAndReturnString = orionRawCmsConfiguration.getPaymentContactUsPhoneNumber()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paymentContactUsPhoneNumber");
        }
        String str = strRecordMissingFieldAndReturnString;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (common3 = orionCMSDocument.getCommon()) == null || (usd = common3.getUsd()) == null) {
            usd = "USD";
        }
        return (orionCMSDocument == null || (paymentConfirmed = orionCMSDocument.getPaymentConfirmed()) == null) ? new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "paymentConfirmed", (String) null, 4, (DefaultConstructorMarker) null)) : new Result.Success(OrionPaymentOrderConfirmedScreenContent.copy$default((OrionPaymentOrderConfirmedScreenContent) this.mapper.map(paymentConfirmed), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, usd, (orionCMSDocument == null || (common2 = orionCMSDocument.getCommon()) == null || (operationalDateToday = common2.getOperationalDateToday()) == null) ? "" : operationalDateToday, (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateTomorrow = common.getOperationalDateTomorrow()) == null) ? "" : operationalDateTomorrow, 33554431, null));
    }
}
