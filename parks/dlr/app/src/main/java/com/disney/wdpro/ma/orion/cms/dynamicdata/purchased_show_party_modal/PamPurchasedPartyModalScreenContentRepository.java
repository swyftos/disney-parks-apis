package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u000bj\b\u0012\u0004\u0012\u00020\u0002`\fH\u0096@¢\u0006\u0002\u0010\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepository;", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "dynamicDataDatasource", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "screenContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedPartyModalScreenContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepository\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,26:1\n138#2,4:27\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyModalScreenContentRepository.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepository\n*L\n19#1:27,4\n*E\n"})
public final class PamPurchasedPartyModalScreenContentRepository implements MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> {

    @NotNull
    private final MagicAccessDynamicData<OrionCMSBundleBannerDocument> dynamicDataDatasource;

    @NotNull
    private final ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent> screenContentMapper;

    @Inject
    public PamPurchasedPartyModalScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSBundleBannerDocument> magicAccessDynamicData, @NotNull ModelMapper<OrionCMSBundleBannerDocument, PamPurchasedEntitlementModalScreenContent> modelMapper) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDatasource");
        Intrinsics.checkNotNullParameter(modelMapper, "screenContentMapper");
        this.dynamicDataDatasource = magicAccessDynamicData;
        this.screenContentMapper = modelMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException */
    @Nullable
    public Object getScreenContent(@NotNull Continuation<? super Result<PamPurchasedEntitlementModalScreenContent>> continuation) throws MagicAccessDocumentFieldsNotFoundException {
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent;
        try {
            OrionCMSBundleBannerDocument orionCMSBundleBannerDocument = (OrionCMSBundleBannerDocument) this.dynamicDataDatasource.getDocument();
            if (orionCMSBundleBannerDocument == null || (pamPurchasedEntitlementModalScreenContent = (PamPurchasedEntitlementModalScreenContent) this.screenContentMapper.map(orionCMSBundleBannerDocument)) == null) {
                throw new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDatasource.getDocumentId(), "multiPass", (String) null, 4, (DefaultConstructorMarker) null);
            }
            return new Result.Success(pamPurchasedEntitlementModalScreenContent);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
