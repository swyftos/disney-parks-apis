package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.opp.dine.data.services.payment.model.FraudOrderInfo;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u001e\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u001e\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "orionCmsDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "configDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "dynamicPreArrivalDataDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "dynamicPremierCommonDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "dynamicPreArrivalMediaDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "dynamicPremierMediaDatasource", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedCmsInfo;", "screenContentMapper", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "getScreenContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContentRepository\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,90:1\n27#2,5:91\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContentRepository\n*L\n33#1:91,5\n*E\n"})
public final class OrionPamPaymentConfirmedScreenContentRepository implements MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> dynamicPreArrivalDataDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> dynamicPreArrivalMediaDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierCommonDocument> dynamicPremierCommonDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierMediaDocument> dynamicPremierMediaDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> orionCmsDynamicData;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent> screenContentMapper;

    @Inject
    public OrionPamPaymentConfirmedScreenContentRepository(@NotNull o oVar, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData3, @NotNull MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData4, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> magicAccessDynamicData5, @NotNull MagicAccessDynamicData<OrionCMSPremierMediaDocument> magicAccessDynamicData6, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "orionCmsDynamicData");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "dynamicPreArrivalDataDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData4, "dynamicPremierCommonDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData5, "dynamicPreArrivalMediaDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData6, "dynamicPremierMediaDatasource");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.crashHelper = oVar;
        this.orionCmsDynamicData = magicAccessDynamicData;
        this.configDao = magicAccessDynamicData2;
        this.dynamicPreArrivalDataDatasource = magicAccessDynamicData3;
        this.dynamicPremierCommonDatasource = magicAccessDynamicData4;
        this.dynamicPreArrivalMediaDatasource = magicAccessDynamicData5;
        this.dynamicPremierMediaDatasource = magicAccessDynamicData6;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.screenContentMapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentNotFoundException */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<OrionPamPaymentConfirmedScreenContent>> continuation) throws MagicAccessDocumentNotFoundException {
        OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument;
        OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument;
        String usd;
        CommonContent common;
        String operationalDateTomorrow;
        CommonContent common2;
        String operationalDateToday;
        CommonContent common3;
        String paymentContactUsPhoneNumber;
        o oVar = this.crashHelper;
        try {
            OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
            String str = (orionRawCmsConfiguration == null || (paymentContactUsPhoneNumber = orionRawCmsConfiguration.getPaymentContactUsPhoneNumber()) == null) ? "" : paymentContactUsPhoneNumber;
            if (this.parkAppConfiguration.isWDW()) {
                orionCMSPreArrivalCommonDocument = (OrionCMSPreArrivalCommonDocument) this.dynamicPreArrivalDataDatasource.getDocument();
                if (orionCMSPreArrivalCommonDocument == null) {
                    throw new MagicAccessDocumentNotFoundException(this.dynamicPreArrivalDataDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null);
                }
            } else {
                orionCMSPreArrivalCommonDocument = null;
            }
            OrionCMSPremierCommonDocument orionCMSPremierCommonDocument = (OrionCMSPremierCommonDocument) this.dynamicPremierCommonDatasource.getDocument();
            if (orionCMSPremierCommonDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicPremierCommonDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            if (this.parkAppConfiguration.isWDW()) {
                orionCMSPreArrivalMediaDocument = (OrionCMSPreArrivalMediaDocument) this.dynamicPreArrivalMediaDatasource.getDocument();
                if (orionCMSPreArrivalMediaDocument == null) {
                    throw new MagicAccessDocumentNotFoundException(this.dynamicPreArrivalMediaDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null);
                }
            } else {
                orionCMSPreArrivalMediaDocument = null;
            }
            OrionCMSPremierMediaDocument orionCMSPremierMediaDocument = (OrionCMSPremierMediaDocument) this.dynamicPremierMediaDatasource.getDocument();
            if (orionCMSPremierMediaDocument == null) {
                return new Result.Failure(new MagicAccessDocumentNotFoundException(this.dynamicPremierMediaDatasource.getDocumentId(), (String) null, 2, (DefaultConstructorMarker) null));
            }
            OrionPamPaymentConfirmedCmsInfo orionPamPaymentConfirmedCmsInfo = new OrionPamPaymentConfirmedCmsInfo(orionCMSPreArrivalCommonDocument, orionCMSPremierCommonDocument, orionCMSPreArrivalMediaDocument, orionCMSPremierMediaDocument);
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.orionCmsDynamicData.getDocument();
            if (orionCMSDocument == null || (common3 = orionCMSDocument.getCommon()) == null || (usd = common3.getUsd()) == null) {
                usd = FraudOrderInfo.CURRENCY_CODE_USD;
            }
            return new Result.Success(OrionPamPaymentConfirmedScreenContent.copy$default((OrionPamPaymentConfirmedScreenContent) this.screenContentMapper.map(orionPamPaymentConfirmedCmsInfo), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, null, usd, (orionCMSDocument == null || (common2 = orionCMSDocument.getCommon()) == null || (operationalDateToday = common2.getOperationalDateToday()) == null) ? "" : operationalDateToday, (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateTomorrow = common.getOperationalDateTomorrow()) == null) ? "" : operationalDateTomorrow, 133955583, null));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
