package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierLegalDetailsRawData;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProviderImpl;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProvider;", "dynamicPreArrivalImportantDetailsDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "dynamicPremierImportantDetailsDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/OrionCMSPremierImportantDetailsDocument;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "getLegalDetailsData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "getHalfStackData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/HalfStackRawData;", "getPremierImportantDetailsDocumentRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierLegalDetailsRawData;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamDocumentLegalDetailsProviderImpl implements PamDocumentLegalDetailsProvider {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> dynamicPreArrivalImportantDetailsDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> dynamicPremierImportantDetailsDataDao;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public PamDocumentLegalDetailsProviderImpl(@NotNull MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> magicAccessDynamicData2, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicPreArrivalImportantDetailsDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "dynamicPremierImportantDetailsDataDao");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.dynamicPreArrivalImportantDetailsDataDao = magicAccessDynamicData;
        this.dynamicPremierImportantDetailsDataDao = magicAccessDynamicData2;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider
    @Nullable
    public HalfStackRawData getHalfStackData() throws MagicAccessDocumentFieldsNotFoundException {
        HalfStackRawData halfStack;
        OrionCMSPreArrivalImportantDetailsDocument orionCMSPreArrivalImportantDetailsDocument = (OrionCMSPreArrivalImportantDetailsDocument) this.dynamicPreArrivalImportantDetailsDataDao.getDocument();
        if (orionCMSPreArrivalImportantDetailsDocument == null || (halfStack = orionCMSPreArrivalImportantDetailsDocument.getHalfStack()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalImportantDetailsDataDao.getDocumentId(), "halfStack", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return halfStack;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider
    @Nullable
    public LegalDetailsRawData getLegalDetailsData() throws MagicAccessDocumentFieldsNotFoundException {
        LegalDetailsRawData legalDetails;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalImportantDetailsDocument orionCMSPreArrivalImportantDetailsDocument = (OrionCMSPreArrivalImportantDetailsDocument) this.dynamicPreArrivalImportantDetailsDataDao.getDocument();
        if (orionCMSPreArrivalImportantDetailsDocument == null || (legalDetails = orionCMSPreArrivalImportantDetailsDocument.getLegalDetails()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalImportantDetailsDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return legalDetails;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider
    @NotNull
    public PremierLegalDetailsRawData getPremierImportantDetailsDocumentRawData() throws MagicAccessDocumentFieldsNotFoundException {
        PremierLegalDetailsRawData legalDetails;
        OrionCMSPremierImportantDetailsDocument orionCMSPremierImportantDetailsDocument = (OrionCMSPremierImportantDetailsDocument) this.dynamicPremierImportantDetailsDataDao.getDocument();
        if (orionCMSPremierImportantDetailsDocument == null || (legalDetails = orionCMSPremierImportantDetailsDocument.getLegalDetails()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPremierImportantDetailsDataDao.getDocumentId(), "legalDetails", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return legalDetails;
    }
}
