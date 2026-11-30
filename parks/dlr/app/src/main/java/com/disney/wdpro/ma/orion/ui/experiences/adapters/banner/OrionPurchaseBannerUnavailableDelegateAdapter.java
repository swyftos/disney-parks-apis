package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.OrionTipboardSmartBannerUnavailableContainerBinding;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardUnavailableBannerView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "PurchaseBannerViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPurchaseBannerUnavailableDelegateAdapter implements c<PurchaseBannerViewHolder, Model> {
    public static final int VIEW_TYPE = 816;

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerUnavailableContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerUnavailableContainerBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView;", "purchaseBannerView", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", ServicesConstants.VALUE, "geniePlusBannerDetail", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "getGeniePlusBannerDetail", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "setGeniePlusBannerDetail", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionPurchaseBannerUnavailableDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPurchaseBannerUnavailableDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
    public final class PurchaseBannerViewHolder extends RecyclerView.g0 {

        @Nullable
        private OrionTipBoardUnavailableBannerView.BannerConfig geniePlusBannerDetail;

        @NotNull
        private final OrionTipBoardUnavailableBannerView purchaseBannerView;
        final /* synthetic */ OrionPurchaseBannerUnavailableDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PurchaseBannerViewHolder(@NotNull OrionPurchaseBannerUnavailableDelegateAdapter orionPurchaseBannerUnavailableDelegateAdapter, OrionTipboardSmartBannerUnavailableContainerBinding orionTipboardSmartBannerUnavailableContainerBinding) {
            super(orionTipboardSmartBannerUnavailableContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionTipboardSmartBannerUnavailableContainerBinding, "binding");
            this.this$0 = orionPurchaseBannerUnavailableDelegateAdapter;
            OrionTipBoardUnavailableBannerView orionTipBoardUnavailableBannerView = orionTipboardSmartBannerUnavailableContainerBinding.purchaseBannerView;
            Intrinsics.checkNotNullExpressionValue(orionTipBoardUnavailableBannerView, "purchaseBannerView");
            this.purchaseBannerView = orionTipBoardUnavailableBannerView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1(Model model, Model model2) {
            model.getGeniePlusBannerSelection().invoke(model2);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            TextWithAccessibility purchaseBannerText;
            Intrinsics.checkNotNullParameter(model, "model");
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            ViewMargins viewMargins = model.getViewMargins();
            if (viewMargins != null) {
                Intrinsics.checkNotNull(resources);
                marginLayoutParams.setMargins(ResourcesExtensionsKt.px(resources, viewMargins.getLeftMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getTopMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getRightMargin()), ResourcesExtensionsKt.px(resources, viewMargins.getBottomMargin()));
            }
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            setGeniePlusBannerDetail(model.getGeniePlusBannerDetails());
            ConstraintLayout constraintLayout = this.purchaseBannerView;
            OrionTipBoardUnavailableBannerView.BannerConfig geniePlusBannerDetails = model.getGeniePlusBannerDetails();
            constraintLayout.setContentDescription((geniePlusBannerDetails == null || (purchaseBannerText = geniePlusBannerDetails.getPurchaseBannerText()) == null) ? null : purchaseBannerText.getAccessibilityText());
            r0.n0(this.purchaseBannerView, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerUnavailableDelegateAdapter$PurchaseBannerViewHolder$bind$1$2
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.purchaseBannerView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.b
                public final Object invoke() {
                    return OrionPurchaseBannerUnavailableDelegateAdapter.PurchaseBannerViewHolder.bind$lambda$0$1(model, model);
                }
            }, 1, (Object) null);
        }

        @Nullable
        public final OrionTipBoardUnavailableBannerView.BannerConfig getGeniePlusBannerDetail() {
            return this.geniePlusBannerDetail;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardUnavailableBannerView] */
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
        public final void setGeniePlusBannerDetail(@Nullable OrionTipBoardUnavailableBannerView.BannerConfig bannerConfig) {
            int i;
            this.geniePlusBannerDetail = bannerConfig;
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

    public OrionPurchaseBannerUnavailableDelegateAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PurchaseBannerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionTipboardSmartBannerUnavailableContainerBinding orionTipboardSmartBannerUnavailableContainerBindingInflate = OrionTipboardSmartBannerUnavailableContainerBinding.inflate(LayoutInflater.from(this.context));
        Intrinsics.checkNotNullExpressionValue(orionTipboardSmartBannerUnavailableContainerBindingInflate, "inflate(...)");
        return new PurchaseBannerViewHolder(this, orionTipboardSmartBannerUnavailableContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull PurchaseBannerViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003JC\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001aHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerUnavailableDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "headerText", "", "geniePlusBannerDetails", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "geniePlusBannerSelection", "Lkotlin/Function1;", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Lkotlin/jvm/functions/Function1;)V", "getHeaderText", "()Ljava/lang/String;", "getGeniePlusBannerDetails", "()Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getGeniePlusBannerSelection", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private final OrionTipBoardUnavailableBannerView.BannerConfig geniePlusBannerDetails;

        @NotNull
        private final Function1<Model, Unit> geniePlusBannerSelection;

        @NotNull
        private final String headerText;

        @Nullable
        private final ViewMargins viewMargins;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull String str, @Nullable OrionTipBoardUnavailableBannerView.BannerConfig bannerConfig, @Nullable ViewMargins viewMargins, @NotNull Function1<? super Model, Unit> function1) {
            Intrinsics.checkNotNullParameter(str, "headerText");
            Intrinsics.checkNotNullParameter(function1, "geniePlusBannerSelection");
            this.headerText = str;
            this.geniePlusBannerDetails = bannerConfig;
            this.viewMargins = viewMargins;
            this.geniePlusBannerSelection = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, OrionTipBoardUnavailableBannerView.BannerConfig bannerConfig, ViewMargins viewMargins, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.headerText;
            }
            if ((i & 2) != 0) {
                bannerConfig = model.geniePlusBannerDetails;
            }
            if ((i & 4) != 0) {
                viewMargins = model.viewMargins;
            }
            if ((i & 8) != 0) {
                function1 = model.geniePlusBannerSelection;
            }
            return model.copy(str, bannerConfig, viewMargins, function1);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).geniePlusBannerDetails, this.geniePlusBannerDetails);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionTipBoardUnavailableBannerView.BannerConfig getGeniePlusBannerDetails() {
            return this.geniePlusBannerDetails;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final Function1<Model, Unit> component4() {
            return this.geniePlusBannerSelection;
        }

        @NotNull
        public final Model copy(@NotNull String headerText, @Nullable OrionTipBoardUnavailableBannerView.BannerConfig geniePlusBannerDetails, @Nullable ViewMargins viewMargins, @NotNull Function1<? super Model, Unit> geniePlusBannerSelection) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(geniePlusBannerSelection, "geniePlusBannerSelection");
            return new Model(headerText, geniePlusBannerDetails, viewMargins, geniePlusBannerSelection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.headerText, model.headerText) && Intrinsics.areEqual(this.geniePlusBannerDetails, model.geniePlusBannerDetails) && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && Intrinsics.areEqual(this.geniePlusBannerSelection, model.geniePlusBannerSelection);
        }

        @Nullable
        public final OrionTipBoardUnavailableBannerView.BannerConfig getGeniePlusBannerDetails() {
            return this.geniePlusBannerDetails;
        }

        @NotNull
        public final Function1<Model, Unit> getGeniePlusBannerSelection() {
            return this.geniePlusBannerSelection;
        }

        @NotNull
        public final String getHeaderText() {
            return this.headerText;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return 816;
        }

        public int hashCode() {
            int iHashCode = this.headerText.hashCode() * 31;
            OrionTipBoardUnavailableBannerView.BannerConfig bannerConfig = this.geniePlusBannerDetails;
            int iHashCode2 = (iHashCode + (bannerConfig == null ? 0 : bannerConfig.hashCode())) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return ((iHashCode2 + (viewMargins != null ? viewMargins.hashCode() : 0)) * 31) + this.geniePlusBannerSelection.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).geniePlusBannerDetails, this.geniePlusBannerDetails);
        }

        @NotNull
        public String toString() {
            return "Model(headerText=" + this.headerText + ", geniePlusBannerDetails=" + this.geniePlusBannerDetails + ", viewMargins=" + this.viewMargins + ", geniePlusBannerSelection=" + this.geniePlusBannerSelection + ")";
        }

        public /* synthetic */ Model(String str, OrionTipBoardUnavailableBannerView.BannerConfig bannerConfig, ViewMargins viewMargins, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : bannerConfig, (i & 4) != 0 ? null : viewMargins, function1);
        }
    }
}
