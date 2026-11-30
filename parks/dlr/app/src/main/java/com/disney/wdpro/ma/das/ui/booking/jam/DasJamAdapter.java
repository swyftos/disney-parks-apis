package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.jam.MAJamAdapter;
import com.disney.wdpro.ma.support.jam.MAJamSectionDelegateAdapterListener;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamAdapter;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "listener", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/MAJamSectionDelegateAdapterListener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;)V", "onRemoveSectionClicked", "", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "onResolveButtonClicked", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasJamAdapter extends MAJamAdapter implements MAJamSectionDelegateAdapterListener<DasJamGuestModel> {
    public static final int $stable = 8;

    @NotNull
    private final MAJamSectionDelegateAdapterListener<DasJamGuestModel> listener;

    public DasJamAdapter(@NotNull MAJamSectionDelegateAdapterListener<DasJamGuestModel> mAJamSectionDelegateAdapterListener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull DasJamScreenConfig dasJamScreenConfig) {
        Intrinsics.checkNotNullParameter(mAJamSectionDelegateAdapterListener, "listener");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dasJamScreenConfig, "screenConfig");
        this.listener = mAJamSectionDelegateAdapterListener;
        getDelegateAdapters().k(DasJamSectionDelegateAdapter.INSTANCE.getVIEW_TYPE(), new DasJamSectionDelegateAdapter(getPartyMemberViewPool(), this, mAAssetTypeRendererFactory, dasJamScreenConfig));
        getDelegateAdapters().k(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE(), new MAHorzLineDelegateAdapter());
    }

    public void onRemoveSectionClicked(@NotNull MAJamSection<DasJamGuestModel> section) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.listener.onRemoveSectionClicked(section);
    }

    public void onResolveButtonClicked(@NotNull MAJamSection<DasJamGuestModel> section, @NotNull MAJamConflictResolution resolution) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
    }
}
