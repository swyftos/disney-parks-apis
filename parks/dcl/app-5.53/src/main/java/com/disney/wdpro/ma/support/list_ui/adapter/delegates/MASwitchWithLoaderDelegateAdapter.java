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
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.list_ui.R$id;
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
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MASwitchWithLoaderDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0004\u0012\u0013\u0014\u0015B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0014\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "loaderConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "switchColors", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "Companion", "MASwitchMessageConfig", "Model", "ViewHolder", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MASwitchWithLoaderDelegateAdapter implements DelegateAdapter<ViewHolder, Model>, MAViewGroupExtensions, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R$id.ma_toggle_switch_view_type;
    private final MALoaderLayout.Config loaderConfig;
    private final MASwitchWithLoader.MASwitchColors switchColors;

    @Inject
    public MASwitchWithLoaderDelegateAdapter(MALoaderLayout.Config loaderConfig, MASwitchWithLoader.MASwitchColors switchColors) {
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        Intrinsics.checkNotNullParameter(switchColors, "switchColors");
        this.loaderConfig = loaderConfig;
        this.switchColors = switchColors;
    }

    public void announceForAccessibilityIfScreenReaderOn(View view, String str) {
        MAViewAccessibilityExtensions.DefaultImpls.announceForAccessibilityIfScreenReaderOn(this, view, str);
    }

    public void applyContainerConfig(ViewGroup viewGroup, MAContainerConfig mAContainerConfig) {
        MAViewGroupExtensions.DefaultImpls.applyContainerConfig(this, viewGroup, mAContainerConfig);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MaSwitchWithLoaderAdapterBinding maSwitchWithLoaderAdapterBindingInflate = MaSwitchWithLoaderAdapterBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(maSwitchWithLoaderAdapterBindingInflate, "inflate(inflater, parent, false)");
        return new ViewHolder(this, maSwitchWithLoaderAdapterBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, Model item) throws NoWhenBranchMatchedException, MAAssetView.MARendererFactoryNotSetException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    /* JADX INFO: compiled from: MASwitchWithLoaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/disney/wdpro/ma/support/list_ui/databinding/MaSwitchWithLoaderAdapterBinding;", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter;Lcom/disney/wdpro/ma/support/list_ui/databinding/MaSwitchWithLoaderAdapterBinding;)V", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "messageTextView", "Landroid/widget/TextView;", "switchWithLoaderView", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader;", "titleTextView", "bind", "", "item", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final ConstraintLayout container;
        private final TextView messageTextView;
        private final MASwitchWithLoader switchWithLoaderView;
        final /* synthetic */ MASwitchWithLoaderDelegateAdapter this$0;
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter, MaSwitchWithLoaderAdapterBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = mASwitchWithLoaderDelegateAdapter;
            ConstraintLayout constraintLayout = binding.maToggleContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.maToggleContainer");
            this.container = constraintLayout;
            TextView textView = binding.maToggleTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.maToggleTitle");
            this.titleTextView = textView;
            TextView textView2 = binding.maToggleMessage;
            Intrinsics.checkNotNullExpressionValue(textView2, "binding.maToggleMessage");
            this.messageTextView = textView2;
            MASwitchWithLoader mASwitchWithLoader = binding.maToggleSwitchWithLoader;
            mASwitchWithLoader.initialize(mASwitchWithLoaderDelegateAdapter.switchColors, mASwitchWithLoaderDelegateAdapter.loaderConfig);
            Intrinsics.checkNotNullExpressionValue(mASwitchWithLoader, "binding.maToggleSwitchWi…, loaderConfig)\n        }");
            this.switchWithLoaderView = mASwitchWithLoader;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:9:0x0057  */
        public final void bind(final Model item) throws NoWhenBranchMatchedException, MAAssetView.MARendererFactoryNotSetException {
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
                    Intrinsics.checkNotNullExpressionValue(context, "messageTextView.context");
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
                ((RecyclerView.ViewHolder) this).itemView.setClickable(true);
                View itemView = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                final MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter = this.this$0;
                ViewExtensionsKt.setOnDebouncedClickListener$default(itemView, 0, new Function0<Unit>() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.MASwitchWithLoaderDelegateAdapter$ViewHolder$bind$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws MAAssetView.MARendererFactoryNotSetException {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() throws MAAssetView.MARendererFactoryNotSetException {
                        ((RecyclerView.ViewHolder) this.this$0).itemView.setClickable(false);
                        this.this$0.switchWithLoaderView.setSwitchState(MASwitchWithLoader.MASwitchState.LoaderShown.INSTANCE);
                        item.getOnClick().invoke();
                        String loaderAccessibilityText = item.getLoaderAccessibilityText();
                        if (loaderAccessibilityText != null) {
                            MASwitchWithLoaderDelegateAdapter mASwitchWithLoaderDelegateAdapter2 = mASwitchWithLoaderDelegateAdapter;
                            View itemView2 = ((RecyclerView.ViewHolder) this.this$0).itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                            mASwitchWithLoaderDelegateAdapter2.announceForAccessibilityIfScreenReaderOn(itemView2, loaderAccessibilityText);
                        }
                    }
                }, 1, null);
            } else {
                ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
                ((RecyclerView.ViewHolder) this).itemView.setClickable(false);
            }
            this.switchWithLoaderView.setSwitchState(item.getSwitchState());
        }
    }

    /* JADX INFO: compiled from: MASwitchWithLoaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textStyleConfig", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "addedLineSpacing", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextStyleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getAddedLineSpacing", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MASwitchMessageConfig {
        private final MADimensionSpec addedLineSpacing;
        private final MATextStyleConfig textStyleConfig;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASwitchMessageConfig)) {
                return false;
            }
            MASwitchMessageConfig mASwitchMessageConfig = (MASwitchMessageConfig) other;
            return Intrinsics.areEqual(this.textStyleConfig, mASwitchMessageConfig.textStyleConfig) && Intrinsics.areEqual(this.addedLineSpacing, mASwitchMessageConfig.addedLineSpacing);
        }

        public int hashCode() {
            int iHashCode = this.textStyleConfig.hashCode() * 31;
            MADimensionSpec mADimensionSpec = this.addedLineSpacing;
            return iHashCode + (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode());
        }

        public String toString() {
            return "MASwitchMessageConfig(textStyleConfig=" + this.textStyleConfig + ", addedLineSpacing=" + this.addedLineSpacing + ")";
        }

        public MASwitchMessageConfig(MATextStyleConfig textStyleConfig, MADimensionSpec mADimensionSpec) {
            Intrinsics.checkNotNullParameter(textStyleConfig, "textStyleConfig");
            this.textStyleConfig = textStyleConfig;
            this.addedLineSpacing = mADimensionSpec;
        }

        public /* synthetic */ MASwitchMessageConfig(MATextStyleConfig mATextStyleConfig, MADimensionSpec mADimensionSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mATextStyleConfig, (i & 2) != 0 ? null : mADimensionSpec);
        }

        public final MATextStyleConfig getTextStyleConfig() {
            return this.textStyleConfig;
        }

        public final MADimensionSpec getAddedLineSpacing() {
            return this.addedLineSpacing;
        }
    }

    /* JADX INFO: compiled from: MASwitchWithLoaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u001a\u0010\u001d\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u0010\u001a¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lkotlin/Function0;", "", "onClick", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "switchState", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "containerConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "messageConfig", "", "loaderAccessibilityText", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;Ljava/lang/String;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "getSwitchState", "()Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "getContainerConfig", "()Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "getMessageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$MASwitchMessageConfig;", "Ljava/lang/String;", "getLoaderAccessibilityText", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        private final MAContainerConfig containerConfig;
        private final String loaderAccessibilityText;
        private final MASwitchMessageConfig messageConfig;
        private final Function0<Unit> onClick;
        private final MASwitchWithLoader.MASwitchState switchState;
        private final MATextStyleConfig textConfig;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.onClick, model.onClick) && Intrinsics.areEqual(this.switchState, model.switchState) && Intrinsics.areEqual(this.containerConfig, model.containerConfig) && Intrinsics.areEqual(this.textConfig, model.textConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig) && Intrinsics.areEqual(this.loaderAccessibilityText, model.loaderAccessibilityText);
        }

        public int hashCode() {
            int iHashCode = ((((((this.onClick.hashCode() * 31) + this.switchState.hashCode()) * 31) + this.containerConfig.hashCode()) * 31) + this.textConfig.hashCode()) * 31;
            MASwitchMessageConfig mASwitchMessageConfig = this.messageConfig;
            int iHashCode2 = (iHashCode + (mASwitchMessageConfig == null ? 0 : mASwitchMessageConfig.hashCode())) * 31;
            String str = this.loaderAccessibilityText;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Model(onClick=" + this.onClick + ", switchState=" + this.switchState + ", containerConfig=" + this.containerConfig + ", textConfig=" + this.textConfig + ", messageConfig=" + this.messageConfig + ", loaderAccessibilityText=" + this.loaderAccessibilityText + ")";
        }

        public Model(Function0<Unit> onClick, MASwitchWithLoader.MASwitchState switchState, MAContainerConfig containerConfig, MATextStyleConfig textConfig, MASwitchMessageConfig mASwitchMessageConfig, String str) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            Intrinsics.checkNotNullParameter(switchState, "switchState");
            Intrinsics.checkNotNullParameter(containerConfig, "containerConfig");
            Intrinsics.checkNotNullParameter(textConfig, "textConfig");
            this.onClick = onClick;
            this.switchState = switchState;
            this.containerConfig = containerConfig;
            this.textConfig = textConfig;
            this.messageConfig = mASwitchMessageConfig;
            this.loaderAccessibilityText = str;
        }

        public /* synthetic */ Model(Function0 function0, MASwitchWithLoader.MASwitchState mASwitchState, MAContainerConfig mAContainerConfig, MATextStyleConfig mATextStyleConfig, MASwitchMessageConfig mASwitchMessageConfig, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, mASwitchState, mAContainerConfig, mATextStyleConfig, (i & 16) != 0 ? null : mASwitchMessageConfig, (i & 32) != 0 ? null : str);
        }

        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public final MASwitchWithLoader.MASwitchState getSwitchState() {
            return this.switchState;
        }

        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        public final MASwitchMessageConfig getMessageConfig() {
            return this.messageConfig;
        }

        public final String getLoaderAccessibilityText() {
            return this.loaderAccessibilityText;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.textConfig, model.textConfig) && Intrinsics.areEqual(this.messageConfig, model.messageConfig);
        }

        public int getViewType() {
            return MASwitchWithLoaderDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }
    }

    /* JADX INFO: compiled from: MASwitchWithLoaderDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MASwitchWithLoaderDelegateAdapter$Companion;", "", "()V", "NO_ADDED_LINE_SPACING", "", "VIEW_TYPE", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getVIEW_TYPE() {
            return MASwitchWithLoaderDelegateAdapter.VIEW_TYPE;
        }
    }
}
