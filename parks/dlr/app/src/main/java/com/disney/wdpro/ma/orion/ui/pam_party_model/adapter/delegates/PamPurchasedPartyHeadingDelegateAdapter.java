package com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import g3.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import v1.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$PamPurchasedPartyHeadingViewType;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "PamPurchasedPartyHeadingViewType", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyHeadingDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, PamPurchasedPartyHeadingViewType> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1016;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$PamPurchasedPartyHeadingViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyHeadingViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility title;

        public PamPurchasedPartyHeadingViewType(@NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ PamPurchasedPartyHeadingViewType copy$default(PamPurchasedPartyHeadingViewType pamPurchasedPartyHeadingViewType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedPartyHeadingViewType.title;
            }
            return pamPurchasedPartyHeadingViewType.copy(textWithAccessibility);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof PamPurchasedPartyHeadingViewType) && Intrinsics.areEqual(((PamPurchasedPartyHeadingViewType) other).title.getText(), this.title.getText());
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final PamPurchasedPartyHeadingViewType copy(@NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new PamPurchasedPartyHeadingViewType(title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PamPurchasedPartyHeadingViewType) && Intrinsics.areEqual(this.title, ((PamPurchasedPartyHeadingViewType) other).title);
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 1016;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof PamPurchasedPartyHeadingViewType) && Intrinsics.areEqual(((PamPurchasedPartyHeadingViewType) other).title.getText(), this.title.getText());
        }

        @NotNull
        public String toString() {
            return "PamPurchasedPartyHeadingViewType(title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "model", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$PamPurchasedPartyHeadingViewType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPamPurchasedPartyHeadingDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyHeadingDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$ViewHolder\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,99:1\n87#2:100\n83#2,10:101\n94#2:151\n80#3,6:111\n87#3,3:126\n90#3,2:135\n94#3:150\n391#4,9:117\n400#4:137\n401#4,2:148\n4360#5,6:129\n113#6:138\n113#6:139\n113#6:140\n113#6:147\n1282#7,6:141\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyHeadingDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$ViewHolder\n*L\n45#1:100\n45#1:101,10\n45#1:151\n45#1:111,6\n45#1:126,3\n45#1:135,2\n45#1:150\n45#1:117,9\n45#1:137\n45#1:148,2\n45#1:129,6\n49#1:138\n54#1:139\n55#1:140\n70#1:147\n56#1:141,6\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ PamPurchasedPartyHeadingDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedPartyHeadingDelegateAdapter pamPurchasedPartyHeadingDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = pamPurchasedPartyHeadingDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(final PamPurchasedPartyHeadingViewType pamPurchasedPartyHeadingViewType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-1142650256, i, -1, "com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.PamPurchasedPartyHeadingDelegateAdapter.ViewHolder.bind.<anonymous> (PamPurchasedPartyHeadingDelegateAdapter.kt:44)");
                }
                e.a aVar = e.a;
                d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVar, 0);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, aVar);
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
                float f = 16;
                l3.a(i3.i(aVar, x3.h.h(f)), mVar, 6);
                e eVarR = p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                boolean zP = mVar.P(pamPurchasedPartyHeadingViewType);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.c
                        public final Object invoke(Object obj) {
                            return PamPurchasedPartyHeadingDelegateAdapter.ViewHolder.bind$lambda$0$0$0$0(pamPurchasedPartyHeadingViewType, (g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                oa.l(pamPurchasedPartyHeadingViewType.getTitle().getText(), u.f(eVarR, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 18, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 27, 8, (Object) null), mVar, 0, 0, 65532);
                l3.a(i3.i(aVar, x3.h.h(f)), mVar, 6);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0$0$0(PamPurchasedPartyHeadingViewType pamPurchasedPartyHeadingViewType, g3.g0 g0Var) {
            Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
            g3.d0.f0(g0Var, pamPurchasedPartyHeadingViewType.getTitle().getAccessibilityText());
            return Unit.INSTANCE;
        }

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        public final void bind(@NotNull final PamPurchasedPartyHeadingViewType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.composeView.setContent(v.c(-1142650256, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.b
                public final Object invoke(Object obj, Object obj2) {
                    return PamPurchasedPartyHeadingDelegateAdapter.ViewHolder.bind$lambda$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (PamPurchasedPartyHeadingViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m585onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (PamPurchasedPartyHeadingViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull PamPurchasedPartyHeadingViewType pamPurchasedPartyHeadingViewType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, pamPurchasedPartyHeadingViewType, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedPartyHeadingViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
