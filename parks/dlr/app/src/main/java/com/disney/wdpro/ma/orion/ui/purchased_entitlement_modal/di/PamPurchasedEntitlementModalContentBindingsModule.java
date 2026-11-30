package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContentModelMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContentRepositoryImpl;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.helper.PamDocumentProviderImpl;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0006\u001a\u00020\fH!¢\u0006\u0002\b\rJ!\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H!¢\u0006\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/di/PamPurchasedEntitlementModalContentBindingsModule;", "", "<init>", "()V", "providePamDocumentProvider", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProvider;", "repo", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/helper/PamDocumentProviderImpl;", "providePamDocumentProvider$orion_ui_release", "providePamPurchasedEntitlementModalContentSuspendRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl;", "providePamPurchasedEntitlementModalContentSuspendRepository$orion_ui_release", "providePamPurchasedEntitlementModalContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl$PamPurchasedEntitlementDocument;", "impl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentModelMapper;", "providePamPurchasedEntitlementModalContentMapper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PamPurchasedEntitlementModalContentBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract PamDocumentProvider providePamDocumentProvider$orion_ui_release(@NotNull PamDocumentProviderImpl repo);

    @NotNull
    public abstract ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent> providePamPurchasedEntitlementModalContentMapper$orion_ui_release(@NotNull PamPurchasedEntitlementModalScreenContentModelMapper impl);

    @NotNull
    public abstract MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> providePamPurchasedEntitlementModalContentSuspendRepository$orion_ui_release(@NotNull PamPurchasedEntitlementModalScreenContentRepositoryImpl repo);
}
