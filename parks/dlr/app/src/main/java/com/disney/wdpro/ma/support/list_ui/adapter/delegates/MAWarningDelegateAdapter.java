package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.databinding.MaWarningViewAdapterBinding;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "ViewHolder", "Model", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAWarningDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_warning_view_type;

    @NotNull
    private final MAAssetTypeRendererFactory renderersFactory;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAWarningDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/databinding/MaWarningViewAdapterBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter;Lcom/disney/wdpro/ma/support/list_ui/databinding/MaWarningViewAdapterBinding;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "warningView", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        final /* synthetic */ MAWarningDelegateAdapter this$0;

        @NotNull
        private final MAWarningView warningView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAWarningDelegateAdapter mAWarningDelegateAdapter, MaWarningViewAdapterBinding maWarningViewAdapterBinding) {
            super(maWarningViewAdapterBinding.getRoot());
            Intrinsics.checkNotNullParameter(maWarningViewAdapterBinding, "binding");
            this.this$0 = mAWarningDelegateAdapter;
            MAWarningView mAWarningView = maWarningViewAdapterBinding.warningView;
            Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningView");
            this.warningView = mAWarningView;
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.warningView.setConfig(new MAWarningView.Config(item.getImageAsset(), item.getIconColor(), item.getIconBackgroundColor(), item.getText(), this.this$0.renderersFactory, item.getViewMargins(), false, 0, item.isImportantForAccessibility(), (MAWarningView.RetryAction) null, 704, (DefaultConstructorMarker) null));
        }
    }

    @Inject
    public MAWarningDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        this.renderersFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaWarningViewAdapterBinding maWarningViewAdapterBindingInflate = MaWarningViewAdapterBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maWarningViewAdapterBindingInflate, "inflate(...)");
        return new ViewHolder(this, maWarningViewAdapterBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JE\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010$\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAWarningDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "iconColor", "", "iconBackgroundColor", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "isImportantForAccessibility", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;IILcom/disney/wdpro/ma/support/core/common/ViewMargins;Z)V", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getIconColor", "()I", "getIconBackgroundColor", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "()Z", "compareContentTo", "other", "isTheSameAs", "getViewType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final int iconBackgroundColor;
        private final int iconColor;

        @NotNull
        private final MAAssetType imageAsset;
        private final boolean isImportantForAccessibility;

        @NotNull
        private final TextWithAccessibility text;

        @NotNull
        private final ViewMargins viewMargins;

        public Model(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, int i, int i2, @NotNull ViewMargins viewMargins, boolean z) {
            Intrinsics.checkNotNullParameter(mAAssetType, "imageAsset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            this.imageAsset = mAAssetType;
            this.text = textWithAccessibility;
            this.iconColor = i;
            this.iconBackgroundColor = i2;
            this.viewMargins = viewMargins;
            this.isImportantForAccessibility = z;
        }

        public static /* synthetic */ Model copy$default(Model model, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, int i2, ViewMargins viewMargins, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mAAssetType = model.imageAsset;
            }
            if ((i3 & 2) != 0) {
                textWithAccessibility = model.text;
            }
            if ((i3 & 4) != 0) {
                i = model.iconColor;
            }
            if ((i3 & 8) != 0) {
                i2 = model.iconBackgroundColor;
            }
            if ((i3 & 16) != 0) {
                viewMargins = model.viewMargins;
            }
            if ((i3 & 32) != 0) {
                z = model.isImportantForAccessibility;
            }
            ViewMargins viewMargins2 = viewMargins;
            boolean z2 = z;
            return model.copy(mAAssetType, textWithAccessibility, i, i2, viewMargins2, z2);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.imageAsset, model.imageAsset) && Intrinsics.areEqual(this.text, model.text);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIconColor() {
            return this.iconColor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsImportantForAccessibility() {
            return this.isImportantForAccessibility;
        }

        @NotNull
        public final Model copy(@NotNull MAAssetType imageAsset, @NotNull TextWithAccessibility text, int iconColor, int iconBackgroundColor, @NotNull ViewMargins viewMargins, boolean isImportantForAccessibility) {
            Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(viewMargins, "viewMargins");
            return new Model(imageAsset, text, iconColor, iconBackgroundColor, viewMargins, isImportantForAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.imageAsset, model.imageAsset) && Intrinsics.areEqual(this.text, model.text) && this.iconColor == model.iconColor && this.iconBackgroundColor == model.iconBackgroundColor && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && this.isImportantForAccessibility == model.isImportantForAccessibility;
        }

        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        @NotNull
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MAWarningDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((((((((this.imageAsset.hashCode() * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.iconBackgroundColor)) * 31) + this.viewMargins.hashCode()) * 31) + Boolean.hashCode(this.isImportantForAccessibility);
        }

        public final boolean isImportantForAccessibility() {
            return this.isImportantForAccessibility;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.text, ((Model) other).text);
        }

        @NotNull
        public String toString() {
            return "Model(imageAsset=" + this.imageAsset + ", text=" + this.text + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ", viewMargins=" + this.viewMargins + ", isImportantForAccessibility=" + this.isImportantForAccessibility + ")";
        }

        public /* synthetic */ Model(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, int i2, ViewMargins viewMargins, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetType, textWithAccessibility, i, i2, viewMargins, (i3 & 32) != 0 ? false : z);
        }
    }
}
