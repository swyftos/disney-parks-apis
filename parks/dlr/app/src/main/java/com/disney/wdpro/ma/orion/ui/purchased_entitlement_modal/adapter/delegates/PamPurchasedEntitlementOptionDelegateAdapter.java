package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.PamPurchasedEntitlementOptionItemViewBinding;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0016\u0017\u0015B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$PamPurchasedEntitlementOptionViewType;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$PamPurchasedEntitlementOptionViewType;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Companion", "ViewHolder", "PamPurchasedEntitlementOptionViewType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementOptionDelegateAdapter implements c<ViewHolder, PamPurchasedEntitlementOptionViewType> {
    public static final int MODAL_OPTION_VIEW_TYPE = 1010;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementOptionItemViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementOptionItemViewBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$PamPurchasedEntitlementOptionViewType;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$PamPurchasedEntitlementOptionViewType;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementOptionItemViewBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/PamPurchasedEntitlementOptionItemViewBinding;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "iconWithTextView", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPamPurchasedEntitlementOptionDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementOptionDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
    public final class ViewHolder extends RecyclerView.g0 implements MAViewGroupExtensions {

        @NotNull
        private final PamPurchasedEntitlementOptionItemViewBinding binding;

        @NotNull
        private final MAIconWithTextCompoundView iconWithTextView;
        final /* synthetic */ PamPurchasedEntitlementOptionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedEntitlementOptionDelegateAdapter pamPurchasedEntitlementOptionDelegateAdapter, PamPurchasedEntitlementOptionItemViewBinding pamPurchasedEntitlementOptionItemViewBinding) {
            super(pamPurchasedEntitlementOptionItemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementOptionItemViewBinding, "binding");
            this.this$0 = pamPurchasedEntitlementOptionDelegateAdapter;
            this.binding = pamPurchasedEntitlementOptionItemViewBinding;
            MAIconWithTextCompoundView mAIconWithTextCompoundView = pamPurchasedEntitlementOptionItemViewBinding.iconWithTextView;
            Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "iconWithTextView");
            this.iconWithTextView = mAIconWithTextCompoundView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(PamPurchasedEntitlementOptionViewType pamPurchasedEntitlementOptionViewType) {
            Function0<Unit> onClick = pamPurchasedEntitlementOptionViewType.getOnClick();
            if (onClick != null) {
                onClick.invoke();
            }
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0062  */
        /* JADX WARN: Code duplicated, block: B:21:0x0082  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
        public final void bind(@NotNull final PamPurchasedEntitlementOptionViewType model) {
            int paddingTop;
            int paddingBottom;
            int paddingStart;
            int paddingEnd;
            Intrinsics.checkNotNullParameter(model, "model");
            this.iconWithTextView.configure(model.getConfig());
            this.iconWithTextView.setEnabled(model.getOnClick() != null);
            ((RecyclerView.g0) this).itemView.setEnabled(model.getOnClick() != null);
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.b
                public final Object invoke() {
                    return PamPurchasedEntitlementOptionDelegateAdapter.ViewHolder.bind$lambda$0(model);
                }
            }, 1, (Object) null);
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            MAPadding containerPaddingConfig = model.getContainerPaddingConfig();
            PamPurchasedEntitlementOptionDelegateAdapter pamPurchasedEntitlementOptionDelegateAdapter = this.this$0;
            MADimensionSpec top = containerPaddingConfig.getTop();
            if (top != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer = pamPurchasedEntitlementOptionDelegateAdapter.getDimensionTransformer();
                Intrinsics.checkNotNull(context);
                MADimensionSpec.MADimensionInPx mADimensionInPx = (MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, top);
                if (mADimensionInPx != null) {
                    paddingTop = mADimensionInPx.getPx();
                } else {
                    paddingTop = ((RecyclerView.g0) this).itemView.getPaddingTop();
                }
            } else {
                paddingTop = ((RecyclerView.g0) this).itemView.getPaddingTop();
            }
            MADimensionSpec bottom = containerPaddingConfig.getBottom();
            if (bottom != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer2 = pamPurchasedEntitlementOptionDelegateAdapter.getDimensionTransformer();
                Intrinsics.checkNotNull(context);
                MADimensionSpec.MADimensionInPx mADimensionInPx2 = (MADimensionSpec.MADimensionInPx) dimensionTransformer2.transform(context, bottom);
                if (mADimensionInPx2 != null) {
                    paddingBottom = mADimensionInPx2.getPx();
                } else {
                    paddingBottom = ((RecyclerView.g0) this).itemView.getPaddingBottom();
                }
            } else {
                paddingBottom = ((RecyclerView.g0) this).itemView.getPaddingBottom();
            }
            MADimensionSpec start = containerPaddingConfig.getStart();
            if (start != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer3 = pamPurchasedEntitlementOptionDelegateAdapter.getDimensionTransformer();
                Intrinsics.checkNotNull(context);
                MADimensionSpec.MADimensionInPx mADimensionInPx3 = (MADimensionSpec.MADimensionInPx) dimensionTransformer3.transform(context, start);
                if (mADimensionInPx3 != null) {
                    paddingStart = mADimensionInPx3.getPx();
                } else {
                    paddingStart = ((RecyclerView.g0) this).itemView.getPaddingStart();
                }
            } else {
                paddingStart = ((RecyclerView.g0) this).itemView.getPaddingStart();
            }
            MADimensionSpec end = containerPaddingConfig.getEnd();
            if (end != null) {
                MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer4 = pamPurchasedEntitlementOptionDelegateAdapter.getDimensionTransformer();
                Intrinsics.checkNotNull(context);
                MADimensionSpec.MADimensionInPx mADimensionInPx4 = (MADimensionSpec.MADimensionInPx) dimensionTransformer4.transform(context, end);
                if (mADimensionInPx4 != null) {
                    paddingEnd = mADimensionInPx4.getPx();
                } else {
                    paddingEnd = ((RecyclerView.g0) this).itemView.getPaddingEnd();
                }
            } else {
                paddingEnd = ((RecyclerView.g0) this).itemView.getPaddingEnd();
            }
            ((RecyclerView.g0) this).itemView.setPadding(paddingStart, paddingTop, paddingEnd, paddingBottom);
        }

        @NotNull
        public final PamPurchasedEntitlementOptionItemViewBinding getBinding() {
            return this.binding;
        }
    }

    public PamPurchasedEntitlementOptionDelegateAdapter(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        this.dimensionTransformer = mADimensionSpecTransformer;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
        return this.dimensionTransformer;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PamPurchasedEntitlementOptionItemViewBinding pamPurchasedEntitlementOptionItemViewBindingInflate = PamPurchasedEntitlementOptionItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(pamPurchasedEntitlementOptionItemViewBindingInflate, "inflate(...)");
        return new ViewHolder(this, pamPurchasedEntitlementOptionItemViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedEntitlementOptionViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementOptionDelegateAdapter$PamPurchasedEntitlementOptionViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "config", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "containerPaddingConfig", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Lkotlin/jvm/functions/Function0;)V", "getConfig", "()Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "getContainerPaddingConfig", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementOptionViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAIconWithTextCompoundView.Config config;

        @NotNull
        private final MAPadding containerPaddingConfig;

        @Nullable
        private final Function0<Unit> onClick;

        public PamPurchasedEntitlementOptionViewType(@NotNull MAIconWithTextCompoundView.Config config, @NotNull MAPadding mAPadding, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(mAPadding, "containerPaddingConfig");
            this.config = config;
            this.containerPaddingConfig = mAPadding;
            this.onClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PamPurchasedEntitlementOptionViewType copy$default(PamPurchasedEntitlementOptionViewType pamPurchasedEntitlementOptionViewType, MAIconWithTextCompoundView.Config config, MAPadding mAPadding, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                config = pamPurchasedEntitlementOptionViewType.config;
            }
            if ((i & 2) != 0) {
                mAPadding = pamPurchasedEntitlementOptionViewType.containerPaddingConfig;
            }
            if ((i & 4) != 0) {
                function0 = pamPurchasedEntitlementOptionViewType.onClick;
            }
            return pamPurchasedEntitlementOptionViewType.copy(config, mAPadding, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof PamPurchasedEntitlementOptionViewType)) {
                return false;
            }
            PamPurchasedEntitlementOptionViewType pamPurchasedEntitlementOptionViewType = (PamPurchasedEntitlementOptionViewType) other;
            return Intrinsics.areEqual(this.config, pamPurchasedEntitlementOptionViewType.config) && Intrinsics.areEqual(this.containerPaddingConfig, pamPurchasedEntitlementOptionViewType.containerPaddingConfig) && Intrinsics.areEqual(this.onClick, pamPurchasedEntitlementOptionViewType.onClick);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAIconWithTextCompoundView.Config getConfig() {
            return this.config;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAPadding getContainerPaddingConfig() {
            return this.containerPaddingConfig;
        }

        @Nullable
        public final Function0<Unit> component3() {
            return this.onClick;
        }

        @NotNull
        public final PamPurchasedEntitlementOptionViewType copy(@NotNull MAIconWithTextCompoundView.Config config, @NotNull MAPadding containerPaddingConfig, @Nullable Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(containerPaddingConfig, "containerPaddingConfig");
            return new PamPurchasedEntitlementOptionViewType(config, containerPaddingConfig, onClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedEntitlementOptionViewType)) {
                return false;
            }
            PamPurchasedEntitlementOptionViewType pamPurchasedEntitlementOptionViewType = (PamPurchasedEntitlementOptionViewType) other;
            return Intrinsics.areEqual(this.config, pamPurchasedEntitlementOptionViewType.config) && Intrinsics.areEqual(this.containerPaddingConfig, pamPurchasedEntitlementOptionViewType.containerPaddingConfig) && Intrinsics.areEqual(this.onClick, pamPurchasedEntitlementOptionViewType.onClick);
        }

        @NotNull
        public final MAIconWithTextCompoundView.Config getConfig() {
            return this.config;
        }

        @NotNull
        public final MAPadding getContainerPaddingConfig() {
            return this.containerPaddingConfig;
        }

        @Nullable
        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public int getViewType() {
            return 1010;
        }

        public int hashCode() {
            int iHashCode = ((this.config.hashCode() * 31) + this.containerPaddingConfig.hashCode()) * 31;
            Function0<Unit> function0 = this.onClick;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof PamPurchasedEntitlementOptionViewType;
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementOptionViewType(config=" + this.config + ", containerPaddingConfig=" + this.containerPaddingConfig + ", onClick=" + this.onClick + ")";
        }

        public /* synthetic */ PamPurchasedEntitlementOptionViewType(MAIconWithTextCompoundView.Config config, MAPadding mAPadding, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                mAPadding = new MAPadding(new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f), new MADimensionSpec.MADimensionInDp(16.0f));
            }
            this(config, mAPadding, (i & 4) != 0 ? null : function0);
        }
    }
}
