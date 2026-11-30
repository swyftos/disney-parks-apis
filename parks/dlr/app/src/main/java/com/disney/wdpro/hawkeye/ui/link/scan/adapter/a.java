package com.disney.wdpro.hawkeye.ui.link.scan.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import gu.l;
import gu.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$a;", "Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$c;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$a;", "holder", "item", "", "d", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$a;Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$c;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "a", "c", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c<C0105a, Model> {

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = l.hawkeye_asset_view_delegate_adapter;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.adapter.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$c;", "model", "", "c", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$c;)V", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "assetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class C0105a extends RecyclerView.g0 {

        @Nullable
        private final MAAssetView assetView;

        @NotNull
        private final ViewGroup parent;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0105a(@NotNull a aVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_scan_image, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aVar;
            MAAssetView mAAssetView = null;
            this.parent = viewGroup;
            MAAssetView mAAssetView2 = (MAAssetView) ((RecyclerView.g0) this).itemView.findViewById(l.assetView);
            if (mAAssetView2 != null) {
                mAAssetView2.configure(new MAAssetView.MAAssetViewConfig(aVar.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                mAAssetView = mAAssetView2;
            }
            this.assetView = mAAssetView;
        }

        public final void c(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            MAAssetView mAAssetView = this.assetView;
            if (mAAssetView != null) {
                mAAssetView.drawAsset(model.getAssetType());
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.adapter.a$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$b;", "", "<init>", "()V", "", "VIEW_TYPE", "I", "a", "()I", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return a.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.scan.adapter.a$c, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\r\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/scan/adapter/a$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "", "getViewType", "()I", "isTheSameAs", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;

        public Model(@NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            this.assetType = mAAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.assetType, ((Model) other).assetType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.assetType, ((Model) other).assetType);
        }

        public int getViewType() {
            return a.INSTANCE.a();
        }

        public int hashCode() {
            return this.assetType.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(assetType=" + this.assetType + ")";
        }
    }

    public a(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull C0105a holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C0105a onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0105a(this, parent);
    }
}
