package com.disney.wdpro.ma.support.list_ui.adapter.delegates;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MADrawableSpecButton;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactoryProvider", "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "getDrawableFactoryProvider", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "Companion", "ViewHolder", "Model", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADrawableSpecButtonDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_drawable_spec_button_view_type;

    @NotNull
    private final MADrawableFactoryProvider drawableFactoryProvider;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MADrawableSpecButtonDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Model;)V", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {
        final /* synthetic */ MADrawableSpecButtonDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MADrawableSpecButtonDelegateAdapter mADrawableSpecButtonDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ma_drawable_spec_button_adapter_view, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = mADrawableSpecButtonDelegateAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$1(Model model) {
            model.getClickListener().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            MADrawableSpecButton mADrawableSpecButtonFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.ma_drawable_spec_button);
            Resources resources = mADrawableSpecButtonFindViewById.getResources();
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.height = mADimensionToPixelTransformer.transform(context, item.getDimensionSpec()).getPx();
            ViewMargins viewMargins = item.getViewMargins();
            if (viewMargins != null) {
                Intrinsics.checkNotNull(resources);
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            mADrawableSpecButtonFindViewById.setLayoutParams(marginLayoutParams);
            Intrinsics.checkNotNull(mADrawableSpecButtonFindViewById);
            ViewExtensionsKt.setOnDebouncedClickListener$default(mADrawableSpecButtonFindViewById, 0, new Function0() { // from class: com.disney.wdpro.ma.support.list_ui.adapter.delegates.a
                public final Object invoke() {
                    return MADrawableSpecButtonDelegateAdapter.ViewHolder.bind$lambda$1(item);
                }
            }, 1, (Object) null);
            mADrawableSpecButtonFindViewById.configure(this.this$0.getDrawableFactoryProvider(), new MADrawableSpecButton.Config(item.getButtonDrawableSpecConfig().getTextStyle(), item.getButtonDrawableSpecConfig().getBackgroundDrawableSpec(), item.getButtonDrawableSpecConfig().getBackgroundDrawableSpecPressed(), item.getButtonDrawableSpecConfig().getIconConfig()));
        }
    }

    @Inject
    public MADrawableSpecButtonDelegateAdapter(@NotNull MADrawableFactoryProvider mADrawableFactoryProvider) {
        Intrinsics.checkNotNullParameter(mADrawableFactoryProvider, "drawableFactoryProvider");
        this.drawableFactoryProvider = mADrawableFactoryProvider;
    }

    @NotNull
    public final MADrawableFactoryProvider getDrawableFactoryProvider() {
        return this.drawableFactoryProvider;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010 \u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001aHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADrawableSpecButtonDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "dimensionSpec", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "clickListener", "Lkotlin/Function0;", "", "buttonDrawableSpecConfig", "Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getDimensionSpec", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getClickListener", "()Lkotlin/jvm/functions/Function0;", "getButtonDrawableSpecConfig", "()Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MADrawableSpecButton.Config buttonDrawableSpecConfig;

        @NotNull
        private final Function0<Unit> clickListener;

        @NotNull
        private final MADimensionSpec dimensionSpec;

        @Nullable
        private final ViewMargins viewMargins;

        public Model(@NotNull MADimensionSpec mADimensionSpec, @NotNull Function0<Unit> function0, @NotNull MADrawableSpecButton.Config config, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(mADimensionSpec, "dimensionSpec");
            Intrinsics.checkNotNullParameter(function0, "clickListener");
            Intrinsics.checkNotNullParameter(config, "buttonDrawableSpecConfig");
            this.dimensionSpec = mADimensionSpec;
            this.clickListener = function0;
            this.buttonDrawableSpecConfig = config;
            this.viewMargins = viewMargins;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, MADimensionSpec mADimensionSpec, Function0 function0, MADrawableSpecButton.Config config, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                mADimensionSpec = model.dimensionSpec;
            }
            if ((i & 2) != 0) {
                function0 = model.clickListener;
            }
            if ((i & 4) != 0) {
                config = model.buttonDrawableSpecConfig;
            }
            if ((i & 8) != 0) {
                viewMargins = model.viewMargins;
            }
            return model.copy(mADimensionSpec, function0, config, viewMargins);
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.dimensionSpec, model.dimensionSpec) && Intrinsics.areEqual(this.viewMargins, model.viewMargins);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MADimensionSpec getDimensionSpec() {
            return this.dimensionSpec;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.clickListener;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MADrawableSpecButton.Config getButtonDrawableSpecConfig() {
            return this.buttonDrawableSpecConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final Model copy(@NotNull MADimensionSpec dimensionSpec, @NotNull Function0<Unit> clickListener, @NotNull MADrawableSpecButton.Config buttonDrawableSpecConfig, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(dimensionSpec, "dimensionSpec");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            Intrinsics.checkNotNullParameter(buttonDrawableSpecConfig, "buttonDrawableSpecConfig");
            return new Model(dimensionSpec, clickListener, buttonDrawableSpecConfig, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.dimensionSpec, model.dimensionSpec) && Intrinsics.areEqual(this.clickListener, model.clickListener) && Intrinsics.areEqual(this.buttonDrawableSpecConfig, model.buttonDrawableSpecConfig) && Intrinsics.areEqual(this.viewMargins, model.viewMargins);
        }

        @NotNull
        public final MADrawableSpecButton.Config getButtonDrawableSpecConfig() {
            return this.buttonDrawableSpecConfig;
        }

        @NotNull
        public final Function0<Unit> getClickListener() {
            return this.clickListener;
        }

        @NotNull
        public final MADimensionSpec getDimensionSpec() {
            return this.dimensionSpec;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public int getViewType() {
            return MADrawableSpecButtonDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((this.dimensionSpec.hashCode() * 31) + this.clickListener.hashCode()) * 31) + this.buttonDrawableSpecConfig.hashCode()) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode());
        }

        @Override // com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem
        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.buttonDrawableSpecConfig.getTextStyle(), ((Model) other).buttonDrawableSpecConfig.getTextStyle());
        }

        @NotNull
        public String toString() {
            return "Model(dimensionSpec=" + this.dimensionSpec + ", clickListener=" + this.clickListener + ", buttonDrawableSpecConfig=" + this.buttonDrawableSpecConfig + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ Model(MADimensionSpec mADimensionSpec, Function0 function0, MADrawableSpecButton.Config config, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mADimensionSpec, function0, config, (i & 8) != 0 ? null : viewMargins);
        }
    }
}
