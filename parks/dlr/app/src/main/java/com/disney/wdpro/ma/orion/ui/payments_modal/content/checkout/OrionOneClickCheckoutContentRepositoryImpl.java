package com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B?\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000fj\b\u0012\u0004\u0012\u00020\u000b`\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickCheckoutContentRepository;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "configDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickCheckoutContentRepositoryImpl implements OrionOneClickCheckoutContentRepository {
    public static final int DEFAULT_EXPIRY_WARNING_AT_REMAINING_SECONDS = 120;
    public static final long DEFAULT_ONE_CLICK_GENIE_PLUS_EXPIRY = 420;

    @NotNull
    private final MagicAccessDynamicData<OrionRawCmsConfiguration> configDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent> mapper;
    public static final int $stable = 8;

    @Inject
    public OrionOneClickCheckoutContentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, @NotNull ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "configDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.configDao = magicAccessDynamicData2;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Result<OrionOneClickPaymentScreenContent> getContent() throws NoWhenBranchMatchedException {
        OneClickPurchase oneClickPurchase;
        PaymentFullScreenLoader paymentFullScreenLoader;
        Integer oneClickGeniePlusExpiryWarningAtRemainingSeconds;
        Long oneClickGeniePlusExpiry;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (oneClickPurchase = orionCMSDocument.getOneClickPurchase()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "oneClickPurchase", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionRawCmsConfiguration orionRawCmsConfiguration = (OrionRawCmsConfiguration) this.configDao.getDocument();
        long jLongValue = (orionRawCmsConfiguration == null || (oneClickGeniePlusExpiry = orionRawCmsConfiguration.getOneClickGeniePlusExpiry()) == null) ? 420L : oneClickGeniePlusExpiry.longValue();
        OrionRawCmsConfiguration orionRawCmsConfiguration2 = (OrionRawCmsConfiguration) this.configDao.getDocument();
        int iIntValue = (orionRawCmsConfiguration2 == null || (oneClickGeniePlusExpiryWarningAtRemainingSeconds = orionRawCmsConfiguration2.getOneClickGeniePlusExpiryWarningAtRemainingSeconds()) == null) ? 120 : oneClickGeniePlusExpiryWarningAtRemainingSeconds.intValue();
        OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument2 == null || (paymentFullScreenLoader = orionCMSDocument2.getPaymentFullScreenLoader()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "paymentFullScreenLoader", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = oneClickPurchase.isValid();
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Successful) {
            OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = (OrionOneClickPaymentScreenContent) this.mapper.map(new OneClickPurchaseCmsInfo(oneClickPurchase, iIntValue, paymentFullScreenLoader, jLongValue));
            return orionOneClickPaymentScreenContent != null ? new Result.Success(orionOneClickPaymentScreenContent) : new Result.Failure(new IllegalStateException("There was inconsistent information in the one click checkout document"));
        }
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
