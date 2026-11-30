package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.premium;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import c1.h1;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionHasPremiumBundleDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle.HasPremiumBundleBannerKt;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Model;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "Model", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardHasPremiumBundleBannerDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, Model> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.orion_tipboard_dlr_has_premium_bundle_banner_delegate_adapter;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return OrionTipBoardHasPremiumBundleBannerDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "bundleBannerData", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasPremiumBundleDataConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasPremiumBundleDataConfig;)V", "getBundleBannerData", "()Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasPremiumBundleDataConfig;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = OrionHasPremiumBundleDataConfig.$stable;

        @NotNull
        private final OrionHasPremiumBundleDataConfig bundleBannerData;

        public Model(@NotNull OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig) {
            Intrinsics.checkNotNullParameter(orionHasPremiumBundleDataConfig, "bundleBannerData");
            this.bundleBannerData = orionHasPremiumBundleDataConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                orionHasPremiumBundleDataConfig = model.bundleBannerData;
            }
            return model.copy(orionHasPremiumBundleDataConfig);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionHasPremiumBundleDataConfig getBundleBannerData() {
            return this.bundleBannerData;
        }

        @NotNull
        public final Model copy(@NotNull OrionHasPremiumBundleDataConfig bundleBannerData) {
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
        public final OrionHasPremiumBundleDataConfig getBundleBannerData() {
            return this.bundleBannerData;
        }

        public int getViewType() {
            return OrionTipBoardHasPremiumBundleBannerDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.bundleBannerData.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).bundleBannerData.getPremiumContent().getHeading().getText(), this.bundleBannerData.getPremiumContent().getHeading().getText());
        }

        @NotNull
        public String toString() {
            return "Model(bundleBannerData=" + this.bundleBannerData + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "input", "Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$Model;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionTipBoardHasPremiumBundleBannerDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardHasPremiumBundleBannerDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$ViewHolder\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,60:1\n87#2:61\n83#2,10:62\n94#2:103\n80#3,6:72\n87#3,3:87\n90#3,2:96\n94#3:102\n391#4,9:78\n400#4:98\n401#4,2:100\n4360#5,6:90\n113#6:99\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardHasPremiumBundleBannerDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/dlr/adapter/premium/OrionTipBoardHasPremiumBundleBannerDelegateAdapter$ViewHolder\n*L\n31#1:61\n31#1:62,10\n31#1:103\n31#1:72,6\n31#1:87,3\n31#1:96,2\n31#1:102\n31#1:78,9\n31#1:98\n31#1:100,2\n31#1:90,6\n37#1:99\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ OrionTipBoardHasPremiumBundleBannerDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionTipBoardHasPremiumBundleBannerDelegateAdapter orionTipBoardHasPremiumBundleBannerDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = orionTipBoardHasPremiumBundleBannerDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model, m mVar, int i) {
            m mVar2;
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(259579361, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.premium.OrionTipBoardHasPremiumBundleBannerDelegateAdapter.ViewHolder.bind.<anonymous> (OrionTipBoardHasPremiumBundleBannerDelegateAdapter.kt:30)");
                }
                e.a aVar = e.a;
                d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVar, 0);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                e eVarE = c.e(mVar, aVar);
                g.a aVar2 = g.k0;
                Function0 function0A = aVar2.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.z()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                HasPremiumBundleBannerKt.OrionHasPremiumBundleBannerComposable(model.getBundleBannerData(), mVar, OrionHasPremiumBundleDataConfig.$stable);
                mVar.s(755344235);
                if (model.getBundleBannerData().isBothBannerDisplayed()) {
                    mVar.s(286882173);
                    mVar2 = mVar;
                    h1.b((e) null, MAHyperionColors.INSTANCE.getCoolGrey().getColor100-0d7_KjU(), x3.h.h(1), 0.0f, mVar2, 384, 9);
                } else {
                    mVar2 = mVar;
                    mVar2.s(301356233);
                }
                mVar2.q();
                mVar2.q();
                mVar2.i();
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
            this.composeView.setContent(v.c(259579361, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.dlr.adapter.premium.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardHasPremiumBundleBannerDelegateAdapter.ViewHolder.bind$lambda$0(input, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (Model) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m269onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, com.disney.wdpro.commons.adapter.g gVar, List list) {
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
