package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OneClickContainer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Purchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OneClickErrorsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0014H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\u0018\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0014H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProviderImpl;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;", "dynamicPreArrivalMediaDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "dynamicPreArrivalConflictDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OrionCMSPreArrivalConflictMessageDocument;", "dynamicPreArrivalCommonDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "dynamicPremierCommonDataDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "dynamicPremierMediaDao", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "getPreArrivalMediaConfirmData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/ConfirmRawData;", "getPreArrivalMediaPaymentCardAssetsData", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "getPreArrivalConflictOneClickErrorsData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OneClickErrorsRawData;", "getPreArrivalOneClickData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OneClickContainer;", "getPreArrivalPurchaseData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "getPremierOneClickData", "getPremierPurchaseData", "getPremierMediaPaymentCardAssetsData", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickPurchaseCmsProviderImpl implements OrionPamOneClickPurchaseCmsProvider {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> dynamicPreArrivalCommonDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument> dynamicPreArrivalConflictDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> dynamicPreArrivalMediaDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierCommonDocument> dynamicPremierCommonDataDao;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierMediaDocument> dynamicPremierMediaDao;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public OrionPamOneClickPurchaseCmsProviderImpl(@NotNull MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData3, @NotNull MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData4, @NotNull MagicAccessDynamicData<OrionCMSPremierMediaDocument> magicAccessDynamicData5, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicPreArrivalMediaDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "dynamicPreArrivalConflictDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "dynamicPreArrivalCommonDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData4, "dynamicPremierCommonDataDao");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData5, "dynamicPremierMediaDao");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.dynamicPreArrivalMediaDataDao = magicAccessDynamicData;
        this.dynamicPreArrivalConflictDataDao = magicAccessDynamicData2;
        this.dynamicPreArrivalCommonDataDao = magicAccessDynamicData3;
        this.dynamicPremierCommonDataDao = magicAccessDynamicData4;
        this.dynamicPremierMediaDao = magicAccessDynamicData5;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public OneClickErrorsRawData getPreArrivalConflictOneClickErrorsData() throws MagicAccessDocumentFieldsNotFoundException {
        OneClickErrorsRawData oneClickErrors;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalConflictMessageDocument orionCMSPreArrivalConflictMessageDocument = (OrionCMSPreArrivalConflictMessageDocument) this.dynamicPreArrivalConflictDataDao.getDocument();
        if (orionCMSPreArrivalConflictMessageDocument == null || (oneClickErrors = orionCMSPreArrivalConflictMessageDocument.getOneClickErrors()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalConflictDataDao.getDocumentId(), "oneClickErrors", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return oneClickErrors;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public ConfirmRawData getPreArrivalMediaConfirmData() throws MagicAccessDocumentFieldsNotFoundException {
        ConfirmRawData confirm;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument = (OrionCMSPreArrivalMediaDocument) this.dynamicPreArrivalMediaDataDao.getDocument();
        if (orionCMSPreArrivalMediaDocument == null || (confirm = orionCMSPreArrivalMediaDocument.getConfirm()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalMediaDataDao.getDocumentId(), "confirm", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return confirm;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public Map<String, AssetsRawData> getPreArrivalMediaPaymentCardAssetsData() throws MagicAccessDocumentFieldsNotFoundException {
        Map<String, AssetsRawData> paymentCardAssets;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalMediaDocument orionCMSPreArrivalMediaDocument = (OrionCMSPreArrivalMediaDocument) this.dynamicPreArrivalMediaDataDao.getDocument();
        if (orionCMSPreArrivalMediaDocument == null || (paymentCardAssets = orionCMSPreArrivalMediaDocument.getPaymentCardAssets()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalMediaDataDao.getDocumentId(), "paymentCardAssets", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return paymentCardAssets;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public OneClickContainer getPreArrivalOneClickData() throws MagicAccessDocumentFieldsNotFoundException {
        OneClickContainer oneClick;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument = (OrionCMSPreArrivalCommonDocument) this.dynamicPreArrivalCommonDataDao.getDocument();
        if (orionCMSPreArrivalCommonDocument == null || (oneClick = orionCMSPreArrivalCommonDocument.getOneClick()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalCommonDataDao.getDocumentId(), "oneClick", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return oneClick;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public Purchase getPreArrivalPurchaseData() throws MagicAccessDocumentFieldsNotFoundException {
        Purchase purchase;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument = (OrionCMSPreArrivalCommonDocument) this.dynamicPreArrivalCommonDataDao.getDocument();
        if (orionCMSPreArrivalCommonDocument == null || (purchase = orionCMSPreArrivalCommonDocument.getPurchase()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalCommonDataDao.getDocumentId(), OrionDeepLinkConstants.PAM_PURCHASE, (String) null, 4, (DefaultConstructorMarker) null);
        }
        return purchase;
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @Nullable
    public Map<String, AssetsRawData> getPremierMediaPaymentCardAssetsData() {
        OrionCMSPremierMediaDocument orionCMSPremierMediaDocument = (OrionCMSPremierMediaDocument) this.dynamicPremierMediaDao.getDocument();
        if (orionCMSPremierMediaDocument != null) {
            return orionCMSPremierMediaDocument.getPaymentCardAssets();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @NotNull
    public OneClickContainer getPremierOneClickData() throws MagicAccessDocumentFieldsNotFoundException {
        OneClickContainer oneClick;
        OrionCMSPremierCommonDocument orionCMSPremierCommonDocument = (OrionCMSPremierCommonDocument) this.dynamicPremierCommonDataDao.getDocument();
        if (orionCMSPremierCommonDocument == null || (oneClick = orionCMSPremierCommonDocument.getOneClick()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPremierCommonDataDao.getDocumentId(), "oneClick", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return oneClick;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider
    @NotNull
    public Purchase getPremierPurchaseData() throws MagicAccessDocumentFieldsNotFoundException {
        Purchase purchase;
        OrionCMSPremierCommonDocument orionCMSPremierCommonDocument = (OrionCMSPremierCommonDocument) this.dynamicPremierCommonDataDao.getDocument();
        if (orionCMSPremierCommonDocument == null || (purchase = orionCMSPremierCommonDocument.getPurchase()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPremierCommonDataDao.getDocumentId(), OrionDeepLinkConstants.PAM_PURCHASE, (String) null, 4, (DefaultConstructorMarker) null);
        }
        return purchase;
    }
}
