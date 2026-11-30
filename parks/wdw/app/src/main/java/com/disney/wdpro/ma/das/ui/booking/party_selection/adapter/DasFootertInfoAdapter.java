package com.disney.wdpro.ma.das.ui.booking.party_selection.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$ViewHolder;", "holder", "item", _UrlKt.FRAGMENT_ENCODE_SET, "onBindViewHolder", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$ViewHolder;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "ViewHolder", "Model", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasFootertInfoAdapter implements c<ViewHolder, Model>, MAViewAccessibilityExtensions {

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = R.id.das_party_footer_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "VIEW_TYPE", _UrlKt.FRAGMENT_ENCODE_SET, "getVIEW_TYPE", "()I", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return DasFootertInfoAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "textFooter", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "imageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;)V", "getTextFooter", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getImageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "compareContentTo", _UrlKt.FRAGMENT_ENCODE_SET, "other", "isTheSameAs", "getViewType", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAImageConfig imageConfig;

        @NotNull
        private final MATextStyleConfig textFooter;

        public Model(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MAImageConfig mAImageConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textFooter");
            Intrinsics.checkNotNullParameter(mAImageConfig, "imageConfig");
            this.textFooter = mATextStyleConfig;
            this.imageConfig = mAImageConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, MATextStyleConfig mATextStyleConfig, MAImageConfig mAImageConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = model.textFooter;
            }
            if ((i & 2) != 0) {
                mAImageConfig = model.imageConfig;
            }
            return model.copy(mATextStyleConfig, mAImageConfig);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTextFooter() {
            return this.textFooter;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAImageConfig getImageConfig() {
            return this.imageConfig;
        }

        @NotNull
        public final Model copy(@NotNull MATextStyleConfig textFooter, @NotNull MAImageConfig imageConfig) {
            Intrinsics.checkNotNullParameter(textFooter, "textFooter");
            Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
            return new Model(textFooter, imageConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.textFooter, model.textFooter) && Intrinsics.areEqual(this.imageConfig, model.imageConfig);
        }

        @NotNull
        public final MAImageConfig getImageConfig() {
            return this.imageConfig;
        }

        @NotNull
        public final MATextStyleConfig getTextFooter() {
            return this.textFooter;
        }

        public int getViewType() {
            return DasFootertInfoAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (this.textFooter.hashCode() * 31) + this.imageConfig.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(textFooter=" + this.textFooter + ", imageConfig=" + this.imageConfig + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;", "item", _UrlKt.FRAGMENT_ENCODE_SET, "bind", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "imageAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "textFooter", "Landroid/widget/TextView;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView imageAssetView;

        @NotNull
        private final TextView textFooter;
        final /* synthetic */ DasFootertInfoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull DasFootertInfoAdapter dasFootertInfoAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = dasFootertInfoAdapter;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.footer_image);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.imageAssetView = mAAssetView;
            View viewFindViewById = view.findViewById(R.id.footer_message_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.textFooter = (TextView) viewFindViewById;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(dasFootertInfoAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAImageConfigKt.applyImageConfig(this.imageAssetView, item.getImageConfig());
            MATextStyleConfigKt.applyTextConfig(this.textFooter, item.getTextFooter());
        }
    }

    public DasFootertInfoAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.das_footer_info_item, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
