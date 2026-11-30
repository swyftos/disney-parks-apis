package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.databinding.MaSwitchWithLoaderAdapterBinding;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00172\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0004\u0018\u0019\u001a\u0017B\u0019\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "loaderConfig", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "switchColors", "<init>", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "Companion", "ViewHolder", "MASwitchMessageConfig", "Model", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASwitchWithLoaderDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model>, MAViewGroupExtensions, MAViewAccessibilityExtensions {
    private static final int NO_ADDED_LINE_SPACING = 0;

    @NotNull
    private final MALoaderLayout.Config loaderConfig;

    @NotNull
    private final MASwitchWithLoader.MASwitchColors switchColors;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_toggle_switch_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "NO_ADDED_LINE_SPACING", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MASwitchWithLoaderDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/databinding/MaSwitchWithLoaderAdapterBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter;Lcom/disney/wdpro/ma/support/list_ui/databinding/MaSwitchWithLoaderAdapterBinding;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader;", "switchWithLoaderView", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader;", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ConstraintLayout container;

        @NotNull
        private final TextView messageTextView;

        @NotNull
        private final MASwitchWithLoader switchWithLoaderView;
        final /* synthetic */ MASwitchWithLoaderDelegateAdapter this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter, MaSwitchWithLoaderAdapterBinding maSwitchWithLoaderAdapterBinding) {
            super(maSwitchWithLoaderAdapterBinding.getRoot());
            Intrinsics.checkNotNullParameter(maSwitchWithLoaderAdapterBinding, "binding");
            this.this$0 = mASwitchWithLoaderDelegateAdapter;
            ConstraintLayout constraintLayout = maSwitchWithLoaderAdapterBinding.maToggleContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "maToggleContainer");
            this.container = constraintLayout;
            TextView textView = maSwitchWithLoaderAdapterBinding.maToggleTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "maToggleTitle");
            this.titleTextView = textView;
            TextView textView2 = maSwitchWithLoaderAdapterBinding.maToggleMessage;
            Intrinsics.checkNotNullExpressionValue(textView2, "maToggleMessage");
            this.messageTextView = textView2;
            MASwitchWithLoader mASwitchWithLoader = maSwitchWithLoaderAdapterBinding.maToggleSwitchWithLoader;
            mASwitchWithLoader.initialize(mASwitchWithLoaderDelegateAdapter.switchColors, mASwitchWithLoaderDelegateAdapter.loaderConfig);
            Intrinsics.checkNotNullExpressionValue(mASwitchWithLoader, "apply(...)");
            this.switchWithLoaderView = mASwitchWithLoader;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1(ViewHolder viewHolder, Model model, MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter) {
            ((RecyclerView.g0) viewHolder).itemView.setClickable(false);
            viewHolder.switchWithLoaderView.setSwitchState(MASwitchWithLoader.MASwitchState.LoaderShown.INSTANCE);
            model.getOnClick().invoke();
            String loaderAccessibilityText = model.getLoaderAccessibilityText();
            if (loaderAccessibilityText != null) {
                View view = ((RecyclerView.g0) viewHolder).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                mASwitchWithLoaderDelegateAdapter.announceForAccessibilityIfScreenReaderOn(view, loaderAccessibilityText);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0057  */
        public final void bind(@NotNull final Model item) {
            int px;
            Intrinsics.checkNotNullParameter(item, "item");
            this.this$0.applyContainerConfig(this.container, item.getContainerConfig());
            MATextStyleConfigKt.applyTextConfig(this.titleTextView, item.getTextConfig());
            if (item.getMessageConfig() != null) {
                MATextStyleConfigKt.applyTextConfig(this.messageTextView, item.getMessageConfig().getTextStyleConfig());
                this.messageTextView.setVisibility(0);
                MADimensionSpec addedLineSpacing = item.getMessageConfig().getAddedLineSpacing();
                if (addedLineSpacing != null) {
                    MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
                    Context context = this.messageTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    MADimensionSpec.MADimensionInPx mADimensionInPxTransform = mADimensionToPixelTransformer.transform(context, addedLineSpacing);
                    if (mADimensionInPxTransform != null) {
                        px = mADimensionInPxTransform.getPx();
                    } else {
                        px = 0;
                    }
                } else {
                    px = 0;
                }
                TextView textView = this.messageTextView;
                textView.setLineSpacing(TypedValue.applyDimension(0, px, textView.getResources().getDisplayMetrics()), 1.0f);
                this.messageTextView.setPadding(0, px, 0, 0);
            } else {
                this.messageTextView.setVisibility(8);
            }
            if (item.getSwitchState() instanceof MASwitchWithLoader.MASwitchState.Enabled) {
                ((RecyclerView.g0) this).itemView.setClickable(true);
                View view = ((RecyclerView.g0) this).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                final MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter = this.this$0;
                ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.c
                    public final Object invoke() {
                        return MASwitchWithLoaderDelegateAdapter.ViewHolder.bind$lambda$1(this.a, item, mASwitchWithLoaderDelegateAdapter);
                    }
                }, 1, (Object) null);
            } else {
                ((RecyclerView.g0) this).itemView.setOnClickListener(null);
                ((RecyclerView.g0) this).itemView.setClickable(false);
            }
            this.switchWithLoaderView.setSwitchState(item.getSwitchState());
        }
    }

    @Inject
    public MASwitchWithLoaderDelegateAdapter(@NotNull MALoaderLayout.Config config, @NotNull MASwitchWithLoader.MASwitchColors mASwitchColors) {
        Intrinsics.checkNotNullParameter(config, "loaderConfig");
        Intrinsics.checkNotNullParameter(mASwitchColors, "switchColors");
        this.loaderConfig = config;
        this.switchColors = mASwitchColors;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        super.applyContainerConfig(viewGroup, mAContainerConfig);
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
        MaSwitchWithLoaderAdapterBinding maSwitchWithLoaderAdapterBindingInflate = MaSwitchWithLoaderAdapterBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maSwitchWithLoaderAdapterBindingInflate, "inflate(...)");
        return new ViewHolder(this, maSwitchWithLoaderAdapterBindingInflate);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "", "textStyleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "addedLineSpacing", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "getTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getAddedLineSpacing", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MASwitchMessageConfig {

        @Nullable
        private final MADimensionSpec addedLineSpacing;

        @NotNull
        private final MATextStyleConfig textStyleConfig;

        public MASwitchMessageConfig(@NotNull MATextStyleConfig mATextStyleConfig, @Nullable MADimensionSpec mADimensionSpec) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyleConfig");
            this.textStyleConfig = mATextStyleConfig;
            this.addedLineSpacing = mADimensionSpec;
        }

        public static /* synthetic */ MASwitchMessageConfig copy$default(MASwitchMessageConfig mASwitchMessageConfig, MATextStyleConfig mATextStyleConfig, MADimensionSpec mADimensionSpec, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = mASwitchMessageConfig.textStyleConfig;
            }
            if ((i & 2) != 0) {
                mADimensionSpec = mASwitchMessageConfig.addedLineSpacing;
            }
            return mASwitchMessageConfig.copy(mATextStyleConfig, mADimensionSpec);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }

        @NotNull
        public final MASwitchMessageConfig copy(@NotNull MATextStyleConfig textStyleConfig, @Nullable MADimensionSpec addedLineSpacing) {
            Intrinsics.checkNotNullParameter(textStyleConfig, "textStyleConfig");
            return new MASwitchMessageConfig(textStyleConfig, addedLineSpacing);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASwitchMessageConfig)) {
                return false;
            }
            MASwitchMessageConfig mASwitchMessageConfig = (MASwitchMessageConfig) other;
            return Intrinsics.areEqual(this.textStyleConfig, mASwitchMessageConfig.textStyleConfig) && Intrinsics.areEqual(this.addedLineSpacing, mASwitchMessageConfig.addedLineSpacing);
        }

        @Nullable
        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }

        @NotNull
        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        public int hashCode() {
            int iHashCode = this.textStyleConfig.hashCode() * 31;
            MADimensionSpec mADimensionSpec = this.addedLineSpacing;
            return iHashCode + (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode());
        }

        @NotNull
        public String toString() {
            return "MASwitchMessageConfig(textStyleConfig=" + this.textStyleConfig + ", addedLineSpacing=" + this.addedLineSpacing + ")";
        }

        public /* synthetic */ MASwitchMessageConfig(MATextStyleConfig mATextStyleConfig, MADimensionSpec mADimensionSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mATextStyleConfig, (i & 2) != 0 ? null : mADimensionSpec);
        }
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0001H\u0016J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0001H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003JO\u0010)\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\"HÖ\u0001J\t\u0010-\u001a\u00020\u000eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "onClick", "Lkotlin/Function0;", "", "switchState", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "messageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "loaderAccessibilityText", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;Ljava/lang/String;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getSwitchState", "()Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getMessageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "getLoaderAccessibilityText", "()Ljava/lang/String;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "hashCode", "toString", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MAContainerConfig containerConfig;

        @Nullable
        private final String loaderAccessibilityText;

        @Nullable
        private final MASwitchMessageConfig messageConfig;

        @NotNull
        private final Function0<Unit> onClick;

        @NotNull
        private final MASwitchWithLoader.MASwitchState switchState;

        @NotNull
        private final MATextStyleConfig textConfig;

        public Model(@NotNull Function0<Unit> function0, @NotNull MASwitchWithLoader.MASwitchState mASwitchState, @NotNull MAContainerConfig mAContainerConfig, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable MASwitchMessageConfig mASwitchMessageConfig, @Nullable String str) {
            Intrinsics.checkNotNullParameter(function0, "onClick");
            Intrinsics.checkNotNullParameter(mASwitchState, "switchState");
            Intrinsics.checkNotNullParameter(mAContainerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textConfig");
            this.onClick = function0;
            this.switchState = mASwitchState;
            this.containerConfig = mAContainerConfig;
            this.textConfig = mATextStyleConfig;
            this.messageConfig = mASwitchMessageConfig;
            this.loaderAccessibilityText = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, Function0 function0, MASwitchWithLoader.MASwitchState mASwitchState, MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, MASwitchMessageConfig mASwitchMessageConfig, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                function0 = model.onClick;
            }
            if ((i & 2) != 0) {
                mASwitchState = model.switchState;
            }
            if ((i & 4) != 0) {
                mAContainerConfig = model.containerConfig;
            }
            if ((i & 8) != 0) {
                mATextStyleConfig = model.textConfig;
            }
            if ((i & 16) != 0) {
                mASwitchMessageConfig = model.messageConfig;
            }
            if ((i & 32) != 0) {
                str = model.loaderAccessibilityText;
            }
            MASwitchMessageConfig mASwitchMessageConfig2 = mASwitchMessageConfig;
            String str2 = str;
            return model.copy(function0, mASwitchState, mAContainerConfig, mATextStyleConfig, mASwitchMessageConfig2, str2);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        public final Function0<Unit> component1() {
            return this.onClick;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MASwitchWithLoader.MASwitchState getSwitchState() {
            return this.switchState;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MASwitchMessageConfig getMessageConfig() {
            return this.messageConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLoaderAccessibilityText() {
            return this.loaderAccessibilityText;
        }

        @NotNull
        public final Model copy(@NotNull Function0<Unit> onClick, @NotNull MASwitchWithLoader.MASwitchState switchState, @NotNull MAContainerConfig containerConfig, @NotNull MATextStyleConfig textConfig, @Nullable MASwitchMessageConfig messageConfig, @Nullable String loaderAccessibilityText) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(switchState, "switchState");
            Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(textConfig, "textConfig");
            return new Model(onClick, switchState, containerConfig, textConfig, messageConfig, loaderAccessibilityText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.onClick, model.onClick) && Intrinsics.areEqual(this.switchState, model.switchState) && Intrinsics.areEqual(this.containerConfig, model.containerConfig) && Intrinsics.areEqual(this.textConfig, model.textConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig) && Intrinsics.areEqual(this.loaderAccessibilityText, model.loaderAccessibilityText);
        }

        @NotNull
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @Nullable
        public final String getLoaderAccessibilityText() {
            return this.loaderAccessibilityText;
        }

        @Nullable
        public final MASwitchMessageConfig getMessageConfig() {
            return this.messageConfig;
        }

        @NotNull
        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        @NotNull
        public final MASwitchWithLoader.MASwitchState getSwitchState() {
            return this.switchState;
        }

        @NotNull
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MASwitchWithLoaderDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.onClick.hashCode() * 31) + this.switchState.hashCode()) * 31) + this.containerConfig.hashCode()) * 31) + this.textConfig.hashCode()) * 31;
            MASwitchMessageConfig mASwitchMessageConfig = this.messageConfig;
            int iHashCode2 = (iHashCode + (mASwitchMessageConfig == null ? 0 : mASwitchMessageConfig.hashCode())) * 31;
            String str = this.loaderAccessibilityText;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.textConfig, model.textConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig);
        }

        @NotNull
        public String toString() {
            return "Model(onClick=" + this.onClick + ", switchState=" + this.switchState + ", containerConfig=" + this.containerConfig + ", textConfig=" + this.textConfig + ", messageConfig=" + this.messageConfig + ", loaderAccessibilityText=" + this.loaderAccessibilityText + ")";
        }

        public /* synthetic */ Model(Function0 function0, MASwitchWithLoader.MASwitchState mASwitchState, MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, MASwitchMessageConfig mASwitchMessageConfig, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, mASwitchState, mAContainerConfig, mATextStyleConfig, (i & 16) != 0 ? null : mASwitchMessageConfig, (i & 32) != 0 ? null : str);
        }
    }
}
