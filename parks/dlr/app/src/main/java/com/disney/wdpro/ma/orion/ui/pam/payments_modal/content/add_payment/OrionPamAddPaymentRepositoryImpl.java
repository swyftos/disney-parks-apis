package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PamAddPaymentRaw;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContent;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContentRepository;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B-\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\b0\fj\b\u0012\u0004\u0012\u00020\b`\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/add_payment/OrionPamAddPaymentRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContentRepository;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "mapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamAddPaymentRepositoryImpl implements OrionPamAddPaymentContentRepository {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent> mapper;

    @Inject
    public OrionPamAddPaymentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "mapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.mapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Result<OrionPamAddPaymentContent> getContent() throws NoWhenBranchMatchedException {
        PamAddPaymentRaw pamAddPayment;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (pamAddPayment = orionCMSDocument.getPamAddPayment()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "pamAddPayment", (String) null, 4, (DefaultConstructorMarker) null));
        }
        MagicAccessDocumentValidation.ValidationResult.Failed failedIsValid = pamAddPayment.isValid();
        if (Intrinsics.areEqual(failedIsValid, MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE)) {
            OrionPamAddPaymentContent orionPamAddPaymentContent = (OrionPamAddPaymentContent) this.mapper.map(pamAddPayment);
            return orionPamAddPaymentContent != null ? new Result.Success(orionPamAddPaymentContent) : new Result.Failure(new IllegalStateException("Some fields of add payment couldn't be mapped"));
        }
        if (failedIsValid instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), failedIsValid.getMissingFields().toString(), (String) null, 4, (DefaultConstructorMarker) null));
        }
        throw new NoWhenBranchMatchedException();
    }
}
