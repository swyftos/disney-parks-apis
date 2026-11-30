package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;", "", "getPremierTitleData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/ProductTitleRaw;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProductTitleRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/ProductTitle;", "getBundleBannerRawData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PamDocumentProvider {
    @Nullable
    Object getBundleBannerRawData(@NotNull Continuation<? super OrionCMSBundleBannerDocument> continuation);

    @Nullable
    Object getPremierTitleData(@NotNull Continuation<? super ProductTitleRaw> continuation);

    @Nullable
    Object getProductTitleRawData(@NotNull Continuation<? super ProductTitle> continuation);
}
