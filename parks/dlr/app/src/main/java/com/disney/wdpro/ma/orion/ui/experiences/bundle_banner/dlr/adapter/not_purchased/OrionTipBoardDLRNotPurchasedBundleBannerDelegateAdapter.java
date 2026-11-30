package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.not_purchased;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionDLRNotPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.not_purchased.DLRNotPurchasedBundleBannerKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$Model;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_tipboard_dlr_not_purchased_bundle_banner_delegate_adapter;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "bundleBannerData", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;)V", "getBundleBannerData", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = OrionDLRNotPurchasedBannerDataConfig.$stable;

        @NotNull
        private final OrionDLRNotPurchasedBannerDataConfig bundleBannerData;

        public Model(@NotNull OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig) {
            Intrinsics.checkNotNullParameter(orionDLRNotPurchasedBannerDataConfig, "bundleBannerData");
            this.bundleBannerData = orionDLRNotPurchasedBannerDataConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                orionDLRNotPurchasedBannerDataConfig = model.bundleBannerData;
            }
            return model.copy(orionDLRNotPurchasedBannerDataConfig);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionDLRNotPurchasedBannerDataConfig getBundleBannerData() {
            return this.bundleBannerData;
        }

        @NotNull
        public final Model copy(@NotNull OrionDLRNotPurchasedBannerDataConfig bundleBannerData) {
            Intrinsics.checkNotNullParameter(bundleBannerData, "bundleBannerData");
            return new Model(bundleBannerData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.bundleBannerData, ((Model) other).bundleBannerData);
        }

        @NotNull
        public final OrionDLRNotPurchasedBannerDataConfig getBundleBannerData() {
            return this.bundleBannerData;
        }

        public int getViewType() {
            return OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.bundleBannerData.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).bundleBannerData.getNotPurchasedContent().getHeading().getText(), this.bundleBannerData.getNotPurchasedContent().getHeading().getText());
        }

        @NotNull
        public String toString() {
            return "Model(bundleBannerData=" + this.bundleBannerData + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "input", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/not_purchased/OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter orionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(349526833, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.not_purchased.OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter.kt:26)");
                }
                DLRNotPurchasedBundleBannerKt.OrionDLRNotPurchasedBundleBannerComposable(model.getBundleBannerData(), mVar, OrionDLRNotPurchasedBannerDataConfig.$stable);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull final Model input) {
            Intrinsics.checkNotNullParameter(input, "input");
            this.composeView.setContent(v.c(349526833, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.not_purchased.a
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardDLRNotPurchasedBundleBannerDelegateAdapter.ViewHolder.bind$lambda$0(input, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m265onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull Model model, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, model, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
