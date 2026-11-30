package com.disney.wdpro.ma.orion.ui.intro.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.OrionLandingImageBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0019\u001a\u0018B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "placeholderAsset", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "ViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIntroLandingImageDelegateAdapter implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 811;

    @NotNull
    private final MAImageLoader imageLoader;

    @NotNull
    private final MAImageAssetType.MAPeptasiaIcon placeholderAsset;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType imageAsset;

        public Model(@NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetType, "imageAsset");
            this.imageAsset = mAAssetType;
        }

        public static /* synthetic */ Model copy$default(Model model, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = model.imageAsset;
            }
            return model.copy(mAAssetType);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.imageAsset, ((Model) other).imageAsset);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        @NotNull
        public final Model copy(@NotNull MAAssetType imageAsset) {
            Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
            return new Model(imageAsset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.imageAsset, ((Model) other).imageAsset);
        }

        @NotNull
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        public int getViewType() {
            return 811;
        }

        public int hashCode() {
            return this.imageAsset.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(imageAsset=" + this.imageAsset + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionLandingImageBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionLandingImageBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLandingImageDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionLandingImageBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionLandingImageBinding;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "landingImageView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionLandingImageBinding binding;

        @NotNull
        private final MAAssetView landingImageView;
        final /* synthetic */ OrionIntroLandingImageDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionIntroLandingImageDelegateAdapter orionIntroLandingImageDelegateAdapter, OrionLandingImageBinding orionLandingImageBinding) {
            super(orionLandingImageBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionLandingImageBinding, "binding");
            this.this$0 = orionIntroLandingImageDelegateAdapter;
            this.binding = orionLandingImageBinding;
            MAAssetView mAAssetView = orionLandingImageBinding.landingImageView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView, "landingImageView");
            this.landingImageView = mAAssetView;
            MAImageLoader mAImageLoader = orionIntroLandingImageDelegateAdapter.imageLoader;
            MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = orionIntroLandingImageDelegateAdapter.placeholderAsset;
            ImageView imageView = orionLandingImageBinding.placeholderIconView;
            Intrinsics.checkNotNullExpressionValue(imageView, "placeholderIconView");
            MAImageLoader.load$default(mAImageLoader, mAPeptasiaIcon, imageView, (MAImageCropStrategy) null, 4, (Object) null);
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(orionIntroLandingImageDelegateAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.landingImageView.drawAsset(model.getImageAsset());
        }

        @NotNull
        public final OrionLandingImageBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public OrionIntroLandingImageDelegateAdapter(@NotNull MAImageLoader mAImageLoader, @NotNull MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(mAPeptasiaIcon, "placeholderAsset");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.imageLoader = mAImageLoader;
        this.placeholderAsset = mAPeptasiaIcon;
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionLandingImageBinding orionLandingImageBindingInflate = OrionLandingImageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionLandingImageBindingInflate, "inflate(...)");
        return new ViewHolder(this, orionLandingImageBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
