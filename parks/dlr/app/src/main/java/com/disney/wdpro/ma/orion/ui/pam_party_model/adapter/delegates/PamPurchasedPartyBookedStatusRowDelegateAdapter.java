package com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.compose.models.show_party.ShowPartyGuestComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.show_party.components.MAPamPartyGuestComposeKt;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\r\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$PamPurchasedPartyGuestsViewType;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "PamPurchasedPartyGuestsViewType", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyBookedStatusRowDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, PamPurchasedPartyGuestsViewType> {
    public static final int $stable = 0;
    public static final int BOOKED_STATUS_VIEW_TYPE = 1015;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$PamPurchasedPartyGuestsViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "showPartyGuest", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;)V", "getShowPartyGuest", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyGuestsViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final ShowPartyGuests showPartyGuest;

        public PamPurchasedPartyGuestsViewType(@NotNull ShowPartyGuests showPartyGuests) {
            Intrinsics.checkNotNullParameter(showPartyGuests, "showPartyGuest");
            this.showPartyGuest = showPartyGuests;
        }

        public static /* synthetic */ PamPurchasedPartyGuestsViewType copy$default(PamPurchasedPartyGuestsViewType pamPurchasedPartyGuestsViewType, ShowPartyGuests showPartyGuests, int i, Object obj) {
            if ((i & 1) != 0) {
                showPartyGuests = pamPurchasedPartyGuestsViewType.showPartyGuest;
            }
            return pamPurchasedPartyGuestsViewType.copy(showPartyGuests);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof PamPurchasedPartyGuestsViewType) && Intrinsics.areEqual(((PamPurchasedPartyGuestsViewType) other).showPartyGuest.getDisplayName(), this.showPartyGuest.getDisplayName());
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ShowPartyGuests getShowPartyGuest() {
            return this.showPartyGuest;
        }

        @NotNull
        public final PamPurchasedPartyGuestsViewType copy(@NotNull ShowPartyGuests showPartyGuest) {
            Intrinsics.checkNotNullParameter(showPartyGuest, "showPartyGuest");
            return new PamPurchasedPartyGuestsViewType(showPartyGuest);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PamPurchasedPartyGuestsViewType) && Intrinsics.areEqual(this.showPartyGuest, ((PamPurchasedPartyGuestsViewType) other).showPartyGuest);
        }

        @NotNull
        public final ShowPartyGuests getShowPartyGuest() {
            return this.showPartyGuest;
        }

        public int getViewType() {
            return 1015;
        }

        public int hashCode() {
            return this.showPartyGuest.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof PamPurchasedPartyGuestsViewType) && Intrinsics.areEqual(((PamPurchasedPartyGuestsViewType) other).showPartyGuest.getDisplayName(), this.showPartyGuest.getDisplayName());
        }

        @NotNull
        public String toString() {
            return "PamPurchasedPartyGuestsViewType(showPartyGuest=" + this.showPartyGuest + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "model", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$PamPurchasedPartyGuestsViewType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPamPurchasedPartyBookedStatusRowDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyBookedStatusRowDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$ViewHolder\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,80:1\n87#2:81\n83#2,10:82\n94#2:123\n80#3,6:92\n87#3,3:107\n90#3,2:116\n94#3:122\n391#4,9:98\n400#4:118\n401#4,2:120\n4360#5,6:110\n113#6:119\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyBookedStatusRowDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$ViewHolder\n*L\n42#1:81\n42#1:82,10\n42#1:123\n42#1:92,6\n42#1:107,3\n42#1:116,2\n42#1:122\n42#1:98,9\n42#1:118\n42#1:120,2\n42#1:110,6\n52#1:119\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ PamPurchasedPartyBookedStatusRowDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedPartyBookedStatusRowDelegateAdapter pamPurchasedPartyBookedStatusRowDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = pamPurchasedPartyBookedStatusRowDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(PamPurchasedPartyGuestsViewType pamPurchasedPartyGuestsViewType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(2118940407, i, -1, "com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.PamPurchasedPartyBookedStatusRowDelegateAdapter.ViewHolder.bind.<anonymous> (PamPurchasedPartyBookedStatusRowDelegateAdapter.kt:41)");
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
                String displayName = pamPurchasedPartyGuestsViewType.getShowPartyGuest().getDisplayName();
                if (displayName == null) {
                    displayName = "";
                }
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(displayName, (String) null, 2, (DefaultConstructorMarker) null);
                MAAssetType.MAImageAsset guestAvatars = pamPurchasedPartyGuestsViewType.getShowPartyGuest().getGuestAvatars();
                if (guestAvatars == null) {
                    guestAvatars = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
                }
                ShowPartyGuestComposableConfig showPartyGuestComposableConfig = new ShowPartyGuestComposableConfig(textWithAccessibility, guestAvatars);
                String displayName2 = pamPurchasedPartyGuestsViewType.getShowPartyGuest().getDisplayName();
                MAPamPartyGuestComposeKt.MAPamPartyGuestCompose((e) null, showPartyGuestComposableConfig, displayName2 == null ? "" : displayName2, mVar, ShowPartyGuestComposableConfig.$stable << 3, 1);
                l3.a(i3.i(aVar, x3.h.h(8)), mVar, 6);
                mVar.i();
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

        public final void bind(@NotNull final PamPurchasedPartyGuestsViewType model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.composeView.setContent(v.c(2118940407, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.a
                public final Object invoke(Object obj, Object obj2) {
                    return PamPurchasedPartyBookedStatusRowDelegateAdapter.ViewHolder.bind$lambda$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (PamPurchasedPartyGuestsViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m582onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (PamPurchasedPartyGuestsViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull PamPurchasedPartyGuestsViewType pamPurchasedPartyGuestsViewType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, pamPurchasedPartyGuestsViewType, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedPartyGuestsViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
