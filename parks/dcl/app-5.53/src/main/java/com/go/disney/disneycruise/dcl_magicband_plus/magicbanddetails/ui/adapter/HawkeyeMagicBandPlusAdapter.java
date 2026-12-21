package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.ResourceProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusUiModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0017B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter$MagicBandPlusViewHolder;", "renderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "placeholderDrawable", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "magicBandPlusCallback", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/MagicBandPlusItemCallback;", "mResourceProvider", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/MADrawable;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/MagicBandPlusItemCallback;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/ResourceProvider;)V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MagicBandPlusViewHolder", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeMagicBandPlusAdapter extends ListAdapter<HawkeyeMagicBandPlusUiModel, MagicBandPlusViewHolder> {
    private final ResourceProvider mResourceProvider;
    private final MADrawable placeholderDrawable;
    private final MAAssetTypeRendererFactory renderersFactory;

    public static final /* synthetic */ HawkeyeMagicBandPlusUiModel access$getItem(HawkeyeMagicBandPlusAdapter hawkeyeMagicBandPlusAdapter, int i) {
        return (HawkeyeMagicBandPlusUiModel) hawkeyeMagicBandPlusAdapter.getItem(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public HawkeyeMagicBandPlusAdapter(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADrawable mADrawable, MagicBandPlusItemCallback magicBandPlusItemCallback, ResourceProvider resourceProvider) {
        super(magicBandPlusItemCallback);
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        Intrinsics.checkNotNullParameter(mADrawable, "placeholderDrawable");
        Intrinsics.checkNotNullParameter(magicBandPlusItemCallback, "magicBandPlusCallback");
        Intrinsics.checkNotNullParameter(resourceProvider, "mResourceProvider");
        this.renderersFactory = mAAssetTypeRendererFactory;
        this.placeholderDrawable = mADrawable;
        this.mResourceProvider = resourceProvider;
    }

    public void onBindViewHolder(MagicBandPlusViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindModel(position);
    }

    public MagicBandPlusViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MagicBandPlusViewHolder(this, parent);
    }

    /* JADX INFO: compiled from: HawkeyeMagicBandPlusAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter$MagicBandPlusViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;Landroid/view/ViewGroup;)V", "bindModel", "", "position", "", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class MagicBandPlusViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ HawkeyeMagicBandPlusAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MagicBandPlusViewHolder(HawkeyeMagicBandPlusAdapter hawkeyeMagicBandPlusAdapter, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R$layout.hawkeye_item_magicbands_plus, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = hawkeyeMagicBandPlusAdapter;
            ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.magicBandPlusAssetView).configure(new MAAssetView.MAAssetViewConfig(hawkeyeMagicBandPlusAdapter.renderersFactory, hawkeyeMagicBandPlusAdapter.placeholderDrawable, (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
        }

        public final void bindModel(int position) {
            HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModelAccess$getItem = HawkeyeMagicBandPlusAdapter.access$getItem(this.this$0, position);
            MAAssetType image = hawkeyeMagicBandPlusUiModelAccess$getItem.getImage();
            if (image != null) {
                ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.magicBandPlusAssetView).drawAsset(image);
            }
            ((RecyclerView.ViewHolder) this).itemView.setAlpha(hawkeyeMagicBandPlusUiModelAccess$getItem.getIsBandImageSemiTransparent() ? 0.5f : 1.0f);
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(this.this$0.mResourceProvider.getString(R$string.accessibility_management_band_page, hawkeyeMagicBandPlusUiModelAccess$getItem.getProductName().getText(), String.valueOf(position + 1), String.valueOf(this.this$0.getItemCount())));
        }
    }
}
