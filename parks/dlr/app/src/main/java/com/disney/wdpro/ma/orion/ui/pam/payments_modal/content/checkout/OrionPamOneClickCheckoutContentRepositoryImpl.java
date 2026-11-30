package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OneClickContainer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Purchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OneClickErrorsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBW\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\f0\u0014j\b\u0012\u0004\u0012\u00020\f`\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u001e\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickCheckoutContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicDataDao", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;", "pamOneClickPurchaseCmsProvider", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "configDao", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "mapper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "pamFlowTypeRepo", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getContent", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickCheckoutContentRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickCheckoutContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,103:1\n27#2,5:104\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickCheckoutContentRepositoryImpl.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentRepositoryImpl\n*L\n31#1:104,5\n*E\n"})
public final class OrionPamOneClickCheckoutContentRepositoryImpl implements OrionPamOneClickCheckoutContentRepository {
    public static final int DEFAULT_EXPIRY_WARNING_AT_REMAINING_SECONDS = 120;
    public static final long DEFAULT_ONE_CLICK_GENIE_PLUS_EXPIRY = 420;

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent> mapper;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepo;

    @NotNull
    private final OrionPamOneClickPurchaseCmsProvider pamOneClickPurchaseCmsProvider;
    public static final int $stable = 8;

    @Inject
    public OrionPamOneClickCheckoutContentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull OrionPamOneClickPurchaseCmsProvider orionPamOneClickPurchaseCmsProvider, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, @NotNull ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent> modelMapper, @NotNull o oVar, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(orionPamOneClickPurchaseCmsProvider, "pamOneClickPurchaseCmsProvider");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepo");
        this.dynamicDataDao = magicAccessDynamicData;
        this.pamOneClickPurchaseCmsProvider = orionPamOneClickPurchaseCmsProvider;
        this.configDao = magicAccessDynamicData2;
        this.mapper = modelMapper;
        this.crashHelper = oVar;
        this.pamFlowTypeRepo = pamFlowTypeRepository;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Result<OrionPamOneClickPaymentScreenContent> getContent() throws NoWhenBranchMatchedException {
        Map<String, AssetsRawData> preArrivalMediaPaymentCardAssetsData;
        OneClickPurchase oneClickPurchase;
        PaymentFullScreenLoader paymentFullScreenLoader;
        Integer oneClickGeniePlusExpiryWarningAtRemainingSeconds;
        Long oneClickGeniePlusExpiry;
        o oVar = this.crashHelper;
        try {
            ConfirmRawData preArrivalMediaConfirmData = this.pamOneClickPurchaseCmsProvider.getPreArrivalMediaConfirmData();
            OneClickErrorsRawData preArrivalConflictOneClickErrorsData = this.pamOneClickPurchaseCmsProvider.getPreArrivalConflictOneClickErrorsData();
            boolean zIsPremierFlow = this.pamFlowTypeRepo.getFlowType().isPremierFlow();
            if (zIsPremierFlow) {
                preArrivalMediaPaymentCardAssetsData = this.pamOneClickPurchaseCmsProvider.getPremierMediaPaymentCardAssetsData();
            } else {
                if (zIsPremierFlow) {
                    throw new NoWhenBranchMatchedException();
                }
                preArrivalMediaPaymentCardAssetsData = this.pamOneClickPurchaseCmsProvider.getPreArrivalMediaPaymentCardAssetsData();
            }
            Map<String, AssetsRawData> map = preArrivalMediaPaymentCardAssetsData;
            Purchase premierPurchaseData = this.pamFlowTypeRepo.getFlowType().isPremierFlow() ? this.pamOneClickPurchaseCmsProvider.getPremierPurchaseData() : this.pamOneClickPurchaseCmsProvider.getPreArrivalPurchaseData();
            OneClickContainer premierOneClickData = this.pamFlowTypeRepo.getFlowType().isPremierFlow() ? this.pamOneClickPurchaseCmsProvider.getPremierOneClickData() : this.pamOneClickPurchaseCmsProvider.getPreArrivalOneClickData();
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
            if (orionCMSDocument != null && (oneClickPurchase = orionCMSDocument.getOneClickPurchase()) != null) {
                OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
                long jLongValue = (orionRawCmsConfiguration == null || (oneClickGeniePlusExpiry = orionRawCmsConfiguration.getOneClickGeniePlusExpiry()) == null) ? 420L : oneClickGeniePlusExpiry.longValue();
                OrionRawCmsConfiguration orionRawCmsConfiguration2 = (OrionRawCmsConfiguration) this.configDao.getDocument();
                int iIntValue = (orionRawCmsConfiguration2 == null || (oneClickGeniePlusExpiryWarningAtRemainingSeconds = orionRawCmsConfiguration2.getOneClickGeniePlusExpiryWarningAtRemainingSeconds()) == null) ? 120 : oneClickGeniePlusExpiryWarningAtRemainingSeconds.intValue();
                OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
                if (orionCMSDocument2 != null && (paymentFullScreenLoader = orionCMSDocument2.getPaymentFullScreenLoader()) != null) {
                    MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = oneClickPurchase.isValid();
                    if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Successful) {
                        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = (OrionPamOneClickPaymentScreenContent) this.mapper.map(new OneClickPurchaseCmsInfo(oneClickPurchase, iIntValue, paymentFullScreenLoader, jLongValue, preArrivalMediaConfirmData, map, preArrivalConflictOneClickErrorsData, premierOneClickData, premierPurchaseData));
                        return orionPamOneClickPaymentScreenContent != null ? new Result.Success(orionPamOneClickPaymentScreenContent) : new Result.Failure(new IllegalStateException("There was inconsistent information in the one click checkout document"));
                    }
                    if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
                        return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "paymentFullScreenLoader", (String) null, 4, (DefaultConstructorMarker) null));
            }
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "oneClickPurchase", (String) null, 4, (DefaultConstructorMarker) null));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
