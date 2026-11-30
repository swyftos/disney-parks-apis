package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B;\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProviderImpl;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;", "dynamicBannerDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "dynamicPreArrivalDataDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "dynamicPremierDataDatasource", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "getPremierTitleData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductTitleRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "getBundleBannerRawData", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamDocumentProviderImpl implements PamDocumentProvider {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSBundleBannerDocument> dynamicBannerDataDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> dynamicPreArrivalDataDatasource;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSPremierCommonDocument> dynamicPremierDataDatasource;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public PamDocumentProviderImpl(@NotNull MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData, @NotNull MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData2, @NotNull MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData3, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicBannerDataDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData2, "dynamicPreArrivalDataDatasource");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData3, "dynamicPremierDataDatasource");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.dynamicBannerDataDatasource = magicAccessDynamicData;
        this.dynamicPreArrivalDataDatasource = magicAccessDynamicData2;
        this.dynamicPremierDataDatasource = magicAccessDynamicData3;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider
    @Nullable
    public Object getBundleBannerRawData(@NotNull Continuation<? super OrionCMSBundleBannerDocument> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        OrionCMSBundleBannerDocument orionCMSBundleBannerDocument = (OrionCMSBundleBannerDocument) this.dynamicBannerDataDatasource.getDocument();
        if (orionCMSBundleBannerDocument != null) {
            return orionCMSBundleBannerDocument;
        }
        throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicBannerDataDatasource.getDocumentId(), "multiPass", (String) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider
    @Nullable
    public Object getPremierTitleData(@NotNull Continuation<? super ProductTitleRaw> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        ProductTitleRaw productTitle;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPremierCommonDocument orionCMSPremierCommonDocument = (OrionCMSPremierCommonDocument) this.dynamicPremierDataDatasource.getDocument();
        if (orionCMSPremierCommonDocument == null || (productTitle = orionCMSPremierCommonDocument.getProductTitle()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPremierDataDatasource.getDocumentId(), "productTitle", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return productTitle;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider
    @Nullable
    public Object getProductTitleRawData(@NotNull Continuation<? super ProductTitle> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        ProductTitle productTitle;
        if (!this.parkAppConfiguration.isWDW()) {
            return null;
        }
        OrionCMSPreArrivalCommonDocument orionCMSPreArrivalCommonDocument = (OrionCMSPreArrivalCommonDocument) this.dynamicPreArrivalDataDatasource.getDocument();
        if (orionCMSPreArrivalCommonDocument == null || (productTitle = orionCMSPreArrivalCommonDocument.getProductTitle()) == null) {
            throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicPreArrivalDataDatasource.getDocumentId(), "productTitle", (String) null, 4, (DefaultConstructorMarker) null);
        }
        return productTitle;
    }
}
