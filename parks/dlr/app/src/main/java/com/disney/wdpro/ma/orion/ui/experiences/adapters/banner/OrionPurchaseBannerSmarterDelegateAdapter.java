package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.ui.databinding.OrionTipboardSmartBannerContainerBinding;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0016\u0017\u0015B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$PurchaseBannerViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$PurchaseBannerViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$PurchaseBannerViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "PurchaseBannerViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseBannerSmarterDelegateAdapter implements c<PurchaseBannerViewHolder, Model>, MAViewAccessibilityExtensions {
    public static final int VIEW_TYPE = 815;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$PurchaseBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerContainerBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView;", "purchaseBannerView", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", ServicesConstants.VALUE, "vhGeniePlusBannerConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "getVhGeniePlusBannerConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "setVhGeniePlusBannerConfig", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionPurchaseBannerSmarterDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPurchaseBannerSmarterDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$PurchaseBannerViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
    public final class PurchaseBannerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionTipBoardSmartBannerView purchaseBannerView;
        final /* synthetic */ OrionPurchaseBannerSmarterDelegateAdapter this$0;

        @Nullable
        private OrionTipBoardSmartBannerView.BannerConfig vhGeniePlusBannerConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PurchaseBannerViewHolder(@NotNull OrionPurchaseBannerSmarterDelegateAdapter orionPurchaseBannerSmarterDelegateAdapter, OrionTipboardSmartBannerContainerBinding orionTipboardSmartBannerContainerBinding) {
            super(orionTipboardSmartBannerContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionTipboardSmartBannerContainerBinding, "binding");
            this.this$0 = orionPurchaseBannerSmarterDelegateAdapter;
            OrionTipBoardSmartBannerView orionTipBoardSmartBannerView = orionTipboardSmartBannerContainerBinding.purchaseBannerView;
            Intrinsics.checkNotNullExpressionValue(orionTipBoardSmartBannerView, "purchaseBannerView");
            this.purchaseBannerView = orionTipBoardSmartBannerView;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull Model model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = model.getViewMargins();
            if (viewMargins != null) {
                Intrinsics.checkNotNull(resources);
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            setVhGeniePlusBannerConfig(model.getGeniePlusBannerConfig());
        }

        @Nullable
        public final OrionTipBoardSmartBannerView.BannerConfig getVhGeniePlusBannerConfig() {
            return this.vhGeniePlusBannerConfig;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void setVhGeniePlusBannerConfig(@Nullable OrionTipBoardSmartBannerView.BannerConfig bannerConfig) throws NoWhenBranchMatchedException {
            int i;
            this.vhGeniePlusBannerConfig = bannerConfig;
            ?? r0 = this.purchaseBannerView;
            if (bannerConfig != null) {
                r0.setUpView(bannerConfig);
                i = 0;
            } else {
                i = 8;
            }
            r0.setVisibility(i);
        }
    }

    public OrionPurchaseBannerSmarterDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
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
    public PurchaseBannerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionTipboardSmartBannerContainerBinding orionTipboardSmartBannerContainerBindingInflate = OrionTipboardSmartBannerContainerBinding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(orionTipboardSmartBannerContainerBindingInflate, "inflate(...)");
        return new PurchaseBannerViewHolder(this, orionTipboardSmartBannerContainerBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull PurchaseBannerViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerSmarterDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "geniePlusBannerConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getGeniePlusBannerConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardSmartBannerView$BannerConfig;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final OrionTipBoardSmartBannerView.BannerConfig geniePlusBannerConfig;

        @NotNull
        private final MAAssetTypeRendererFactory rendererFactory;

        @Nullable
        private final ViewMargins viewMargins;

        public Model(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @Nullable OrionTipBoardSmartBannerView.BannerConfig bannerConfig, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
            this.rendererFactory = mAAssetTypeRendererFactory;
            this.geniePlusBannerConfig = bannerConfig;
            this.viewMargins = viewMargins;
        }

        public static /* synthetic */ Model copy$default(Model model, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionTipBoardSmartBannerView.BannerConfig bannerConfig, ViewMargins viewMargins, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetTypeRendererFactory = model.rendererFactory;
            }
            if ((i & 2) != 0) {
                bannerConfig = model.geniePlusBannerConfig;
            }
            if ((i & 4) != 0) {
                viewMargins = model.viewMargins;
            }
            return model.copy(mAAssetTypeRendererFactory, bannerConfig, viewMargins);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).geniePlusBannerConfig, this.geniePlusBannerConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionTipBoardSmartBannerView.BannerConfig getGeniePlusBannerConfig() {
            return this.geniePlusBannerConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final Model copy(@NotNull MAAssetTypeRendererFactory rendererFactory, @Nullable OrionTipBoardSmartBannerView.BannerConfig geniePlusBannerConfig, @Nullable ViewMargins viewMargins) {
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            return new Model(rendererFactory, geniePlusBannerConfig, viewMargins);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.rendererFactory, model.rendererFactory) && Intrinsics.areEqual(this.geniePlusBannerConfig, model.geniePlusBannerConfig) && Intrinsics.areEqual(this.viewMargins, model.viewMargins);
        }

        @Nullable
        public final OrionTipBoardSmartBannerView.BannerConfig getGeniePlusBannerConfig() {
            return this.geniePlusBannerConfig;
        }

        @NotNull
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return 815;
        }

        public int hashCode() {
            int iHashCode = this.rendererFactory.hashCode() * 31;
            OrionTipBoardSmartBannerView.BannerConfig bannerConfig = this.geniePlusBannerConfig;
            int iHashCode2 = (iHashCode + (bannerConfig == null ? 0 : bannerConfig.hashCode())) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return iHashCode2 + (viewMargins != null ? viewMargins.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            OrionTipBoardSmartBannerView.BannerConfig bannerConfig;
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && (bannerConfig = ((Model) other).geniePlusBannerConfig) != null && bannerConfig.isTheSameAs(this.geniePlusBannerConfig);
        }

        @NotNull
        public String toString() {
            return "Model(rendererFactory=" + this.rendererFactory + ", geniePlusBannerConfig=" + this.geniePlusBannerConfig + ", viewMargins=" + this.viewMargins + ")";
        }

        public /* synthetic */ Model(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, OrionTipBoardSmartBannerView.BannerConfig bannerConfig, ViewMargins viewMargins, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetTypeRendererFactory, (i & 2) != 0 ? null : bannerConfig, (i & 4) != 0 ? null : viewMargins);
        }
    }
}
