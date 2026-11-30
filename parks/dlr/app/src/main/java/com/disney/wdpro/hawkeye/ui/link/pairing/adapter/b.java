package com.disney.wdpro.hawkeye.ui.link.pairing.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import gu.l;
import gu.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u000f\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$b;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$c;", "holder", "item", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$c;Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$b;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.commons.adapter.c<c, Model> {
    public static final int VIEW_TYPE = 521001;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$b;", "model", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$b;)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "kotlin.jvm.PlatformType", "landingImageView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "bandImageView", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends RecyclerView.g0 {
        private final MAAssetView bandImageView;
        private final MAAssetView landingImageView;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull b bVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_pairing_landing, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = bVar;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.landingImageView);
            this.landingImageView = mAAssetViewFindViewById;
            MAAssetView mAAssetViewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(l.bandImageView);
            this.bandImageView = mAAssetViewFindViewById2;
            mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(bVar.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            mAAssetViewFindViewById2.configure(new MAAssetView.MAAssetViewConfig(bVar.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        public final void c(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.landingImageView.drawAsset(model.getBgImageAsset());
            this.bandImageView.drawAsset(model.getBandImageAsset());
            if (model.getContentDescription() == null) {
                ((RecyclerView.g0) this).itemView.setImportantForAccessibility(2);
            } else {
                ((RecyclerView.g0) this).itemView.setImportantForAccessibility(1);
                ((RecyclerView.g0) this).itemView.setContentDescription(model.getContentDescription());
            }
        }
    }

    @Inject
    public b(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull c holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new c(this, parent);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.adapter.b$b, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/adapter/b$b;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bgImageAsset", "bandImageAsset", "", "contentDescription", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "Ljava/lang/String;", "c", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType bandImageAsset;

        @NotNull
        private final MAAssetType bgImageAsset;

        @Nullable
        private final String contentDescription;

        public Model(@NotNull MAAssetType mAAssetType, @NotNull MAAssetType mAAssetType2, @Nullable String str) {
            Intrinsics.checkNotNullParameter(mAAssetType, "bgImageAsset");
            Intrinsics.checkNotNullParameter(mAAssetType2, "bandImageAsset");
            this.bgImageAsset = mAAssetType;
            this.bandImageAsset = mAAssetType2;
            this.contentDescription = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getBandImageAsset() {
            return this.bandImageAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getBgImageAsset() {
            return this.bgImageAsset;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.bgImageAsset, model.bgImageAsset) && Intrinsics.areEqual(this.bandImageAsset, model.bandImageAsset) && Intrinsics.areEqual(this.contentDescription, model.contentDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.bgImageAsset, model.bgImageAsset) && Intrinsics.areEqual(this.bandImageAsset, model.bandImageAsset) && Intrinsics.areEqual(this.contentDescription, model.contentDescription);
        }

        public int getViewType() {
            return 521001;
        }

        public int hashCode() {
            int iHashCode = ((this.bgImageAsset.hashCode() * 31) + this.bandImageAsset.hashCode()) * 31;
            String str = this.contentDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(bgImageAsset=" + this.bgImageAsset + ", bandImageAsset=" + this.bandImageAsset + ", contentDescription=" + this.contentDescription + ")";
        }

        public /* synthetic */ Model(MAAssetType mAAssetType, MAAssetType mAAssetType2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetType, mAAssetType2, (i & 4) != 0 ? null : str);
        }
    }
}
