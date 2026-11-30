package com.disney.wdpro.ma.orion.ui.jam;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.jam.MAJamAdapter;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.jam.MAJamSectionResolutionsViewBuilder;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u000e2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u00030\u0010j\u0002`\u0011H\u0016J\"\u0010\u0012\u001a\u00020\u000e2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u00030\u0010j\u0002`\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "listener", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "resolutionsViewBuilder", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilder;)V", "onRemoveSectionClicked", "", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "onResolveButtonClicked", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionJamAdapter extends MAJamAdapter implements MAJamSectionDelegateAdapterListener<OrionGuestModel> {
    public static final int $stable = 8;

    @NotNull
    private final MAJamSectionDelegateAdapterListener<OrionGuestModel> listener;

    public OrionJamAdapter(@NotNull MAJamSectionDelegateAdapterListener<OrionGuestModel> mAJamSectionDelegateAdapterListener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionJamScreenConfig orionJamScreenConfig, @NotNull MAJamSectionResolutionsViewBuilder mAJamSectionResolutionsViewBuilder) {
        Intrinsics.checkNotNullParameter(mAJamSectionDelegateAdapterListener, "listener");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionJamScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(mAJamSectionResolutionsViewBuilder, "resolutionsViewBuilder");
        this.listener = mAJamSectionDelegateAdapterListener;
        getDelegateAdapters().k(20011, new OrionJamSectionDelegateAdapter(getPartyMemberViewPool(), this, mAAssetTypeRendererFactory, orionJamScreenConfig, mAJamSectionResolutionsViewBuilder));
        getDelegateAdapters().k(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE(), new MAHorzLineDelegateAdapter());
    }

    public void onRemoveSectionClicked(@NotNull MAJamSection<OrionGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.listener.onRemoveSectionClicked(section);
    }

    public void onResolveButtonClicked(@NotNull MAJamSection<OrionGuestModel> section, @NotNull MAJamConflictResolution resolution) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.listener.onResolveButtonClicked(section, resolution);
    }
}
