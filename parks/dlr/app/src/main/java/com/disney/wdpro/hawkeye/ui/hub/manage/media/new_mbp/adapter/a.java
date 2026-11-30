package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import gu.l;
import gu.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0019\u001aB!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$b;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "placeholderDrawable", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/b;", "magicBandPlusCallback", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/MADrawable;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/b;)V", "holder", "", "position", "", "L", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$b;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "M", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$b;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends r<MagicBandPlusImageModel, b> {
    public static final int $stable = 8;

    @NotNull
    private final MADrawable placeholderDrawable;

    @NotNull
    private final MAAssetTypeRendererFactory renderersFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B¨\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012u\u0010\u0011\u001aq\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0086\u0001\u0010\u0011\u001aq\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b(\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "", "productName", "vid", "Lkotlin/Function5;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "skuName", "", "isSelected", "isActivated", "", "currentPosition", "bandCount", CBDineDetailConstants.IMAGE_ACCESSIBILITY, "isSemiTransparent", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function5;ZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "c", "d", "Lkotlin/jvm/functions/Function5;", "b", "()Lkotlin/jvm/functions/Function5;", "Z", "f", "()Z", "e", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MagicBandPlusImageModel {
        public static final int $stable = 8;

        @Nullable
        private final MAAssetType image;

        @NotNull
        private final Function5<String, Boolean, Boolean, Integer, Integer, String> imageAccessibility;
        private final boolean isActivated;
        private final boolean isSemiTransparent;

        @NotNull
        private final String productName;

        @NotNull
        private final String vid;

        /* JADX WARN: Multi-variable type inference failed */
        public MagicBandPlusImageModel(@Nullable MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull Function5<? super String, ? super Boolean, ? super Boolean, ? super Integer, ? super Integer, String> function5, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "productName");
            Intrinsics.checkNotNullParameter(str2, "vid");
            Intrinsics.checkNotNullParameter(function5, CBDineDetailConstants.IMAGE_ACCESSIBILITY);
            this.image = mAAssetType;
            this.productName = str;
            this.vid = str2;
            this.imageAccessibility = function5;
            this.isSemiTransparent = z;
            this.isActivated = z2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getImage() {
            return this.image;
        }

        @NotNull
        public final Function5<String, Boolean, Boolean, Integer, Integer, String> b() {
            return this.imageAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsActivated() {
            return this.isActivated;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MagicBandPlusImageModel)) {
                return false;
            }
            MagicBandPlusImageModel magicBandPlusImageModel = (MagicBandPlusImageModel) other;
            return Intrinsics.areEqual(this.image, magicBandPlusImageModel.image) && Intrinsics.areEqual(this.productName, magicBandPlusImageModel.productName) && Intrinsics.areEqual(this.vid, magicBandPlusImageModel.vid) && Intrinsics.areEqual(this.imageAccessibility, magicBandPlusImageModel.imageAccessibility) && this.isSemiTransparent == magicBandPlusImageModel.isSemiTransparent && this.isActivated == magicBandPlusImageModel.isActivated;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSemiTransparent() {
            return this.isSemiTransparent;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.image;
            return ((((((((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.vid.hashCode()) * 31) + this.imageAccessibility.hashCode()) * 31) + Boolean.hashCode(this.isSemiTransparent)) * 31) + Boolean.hashCode(this.isActivated);
        }

        @NotNull
        public String toString() {
            return "MagicBandPlusImageModel(image=" + this.image + ", productName=" + this.productName + ", vid=" + this.vid + ", imageAccessibility=" + this.imageAccessibility + ", isSemiTransparent=" + this.isSemiTransparent + ", isActivated=" + this.isActivated + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a;Landroid/view/ViewGroup;)V", "", "position", "", "c", "(I)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "kotlin.jvm.PlatformType", "magicBandPlusAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {
        private final MAAssetView magicBandPlusAssetView;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a aVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_magicbands_plus, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aVar;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.magicBandPlusAssetView);
            this.magicBandPlusAssetView = mAAssetViewFindViewById;
            mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(aVar.renderersFactory, aVar.placeholderDrawable, (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null));
        }

        public final void c(int position) {
            MagicBandPlusImageModel magicBandPlusImageModelI = a.I(this.this$0, position);
            MAAssetType image = magicBandPlusImageModelI.getImage();
            if (image != null) {
                this.magicBandPlusAssetView.drawAsset(image);
            }
            ((RecyclerView.g0) this).itemView.setAlpha(magicBandPlusImageModelI.getIsSemiTransparent() ? 0.5f : 1.0f);
            ((RecyclerView.g0) this).itemView.setContentDescription((CharSequence) magicBandPlusImageModelI.b().invoke(magicBandPlusImageModelI.getProductName(), Boolean.TRUE, Boolean.valueOf(magicBandPlusImageModelI.getIsActivated()), Integer.valueOf(position + 1), Integer.valueOf(this.this$0.getItemCount())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADrawable mADrawable, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter.b bVar) {
        super(bVar);
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        Intrinsics.checkNotNullParameter(mADrawable, "placeholderDrawable");
        Intrinsics.checkNotNullParameter(bVar, "magicBandPlusCallback");
        this.renderersFactory = mAAssetTypeRendererFactory;
        this.placeholderDrawable = mADrawable;
    }

    public static final /* synthetic */ MagicBandPlusImageModel I(a aVar, int i) {
        return (MagicBandPlusImageModel) aVar.getItem(i);
    }

    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.c(position);
    }

    @NotNull
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
