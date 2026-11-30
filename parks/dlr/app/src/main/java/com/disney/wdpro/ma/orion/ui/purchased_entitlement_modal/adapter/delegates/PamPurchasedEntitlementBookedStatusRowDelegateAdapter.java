package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableConfig;
import com.disney.wdpro.ma.compose.party.avatars_party_section.MAAvatarsPartySectionComposableKt;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.BookingStatusGroupAvatarsComposableConfig;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.BookingStatusGroupEntitlementComposableConfig;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.BookingStatusGroupHeadlineComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupAvatarsComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupEntitlementComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupHeadlineComposableKt;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementBookedStatusType;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$PamPurchasedEntitlementBookingStatusViewType;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "PamPurchasedEntitlementBookingStatusViewType", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementBookedStatusRowDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, PamPurchasedEntitlementBookingStatusViewType> {
    public static final int BOOKED_STATUS_VIEW_TYPE = 1012;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$PamPurchasedEntitlementBookingStatusViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "bookedStatusGroup", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;)V", "getBookedStatusGroup", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementBookingStatusViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final PamPurchasedEntitlementModalBookedStatusGroup bookedStatusGroup;

        public PamPurchasedEntitlementBookingStatusViewType(@NotNull PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup) {
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalBookedStatusGroup, "bookedStatusGroup");
            this.bookedStatusGroup = pamPurchasedEntitlementModalBookedStatusGroup;
        }

        public static /* synthetic */ PamPurchasedEntitlementBookingStatusViewType copy$default(PamPurchasedEntitlementBookingStatusViewType pamPurchasedEntitlementBookingStatusViewType, PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup, int i, Object obj) {
            if ((i & 1) != 0) {
                pamPurchasedEntitlementModalBookedStatusGroup = pamPurchasedEntitlementBookingStatusViewType.bookedStatusGroup;
            }
            return pamPurchasedEntitlementBookingStatusViewType.copy(pamPurchasedEntitlementModalBookedStatusGroup);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof PamPurchasedEntitlementBookingStatusViewType)) {
                return false;
            }
            PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup = ((PamPurchasedEntitlementBookingStatusViewType) other).bookedStatusGroup;
            if (pamPurchasedEntitlementModalBookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) {
                PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup2 = this.bookedStatusGroup;
                Intrinsics.checkNotNull(pamPurchasedEntitlementModalBookedStatusGroup2, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow");
                PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow canBookNow = (PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) pamPurchasedEntitlementModalBookedStatusGroup2;
                PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow canBookNow2 = (PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) pamPurchasedEntitlementModalBookedStatusGroup;
                return canBookNow.getGuestAvatars().containsAll(canBookNow2.getGuestAvatars()) && Intrinsics.areEqual(canBookNow.getGuestHeader(), canBookNow2.getGuestHeader());
            }
            if (pamPurchasedEntitlementModalBookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) {
                PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup3 = this.bookedStatusGroup;
                Intrinsics.checkNotNull(pamPurchasedEntitlementModalBookedStatusGroup3, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter");
                PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter canBookAfter = (PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementModalBookedStatusGroup3;
                PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter canBookAfter2 = (PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementModalBookedStatusGroup;
                return canBookAfter.getGuestAvatars().containsAll(canBookAfter2.getGuestAvatars()) && Intrinsics.areEqual(canBookAfter.getEntitlementName(), canBookAfter2.getEntitlementName());
            }
            if (!(pamPurchasedEntitlementModalBookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable)) {
                throw new NoWhenBranchMatchedException();
            }
            PamPurchasedEntitlementModalBookedStatusGroup pamPurchasedEntitlementModalBookedStatusGroup4 = this.bookedStatusGroup;
            Intrinsics.checkNotNull(pamPurchasedEntitlementModalBookedStatusGroup4, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable");
            PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable notAvailable = (PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable) pamPurchasedEntitlementModalBookedStatusGroup4;
            return notAvailable.getGuestAvatars().containsAll(pamPurchasedEntitlementModalBookedStatusGroup.getGuestAvatars()) && Intrinsics.areEqual(notAvailable.getGuestHeader(), pamPurchasedEntitlementModalBookedStatusGroup.getGuestHeader());
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PamPurchasedEntitlementModalBookedStatusGroup getBookedStatusGroup() {
            return this.bookedStatusGroup;
        }

        @NotNull
        public final PamPurchasedEntitlementBookingStatusViewType copy(@NotNull PamPurchasedEntitlementModalBookedStatusGroup bookedStatusGroup) {
            Intrinsics.checkNotNullParameter(bookedStatusGroup, "bookedStatusGroup");
            return new PamPurchasedEntitlementBookingStatusViewType(bookedStatusGroup);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PamPurchasedEntitlementBookingStatusViewType) && Intrinsics.areEqual(this.bookedStatusGroup, ((PamPurchasedEntitlementBookingStatusViewType) other).bookedStatusGroup);
        }

        @NotNull
        public final PamPurchasedEntitlementModalBookedStatusGroup getBookedStatusGroup() {
            return this.bookedStatusGroup;
        }

        public int getViewType() {
            return 1012;
        }

        public int hashCode() {
            return this.bookedStatusGroup.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof PamPurchasedEntitlementBookingStatusViewType) && this.bookedStatusGroup == ((PamPurchasedEntitlementBookingStatusViewType) other).bookedStatusGroup;
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementBookingStatusViewType(bookedStatusGroup=" + this.bookedStatusGroup + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewGroupExtensions;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "model", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$PamPurchasedEntitlementBookingStatusViewType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPamPurchasedEntitlementBookedStatusRowDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementBookedStatusRowDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$ViewHolder\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,180:1\n87#2:181\n83#2,10:182\n94#2:228\n80#3,6:192\n87#3,3:207\n90#3,2:216\n94#3:227\n391#4,9:198\n400#4:218\n401#4,2:225\n4360#5,6:210\n113#6:219\n113#6:220\n113#6:221\n113#6:222\n113#6:223\n113#6:224\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementBookedStatusRowDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$ViewHolder\n*L\n63#1:181\n63#1:182,10\n63#1:228\n63#1:192,6\n63#1:207,3\n63#1:216,2\n63#1:227\n63#1:198,9\n63#1:218\n63#1:225,2\n63#1:210,6\n67#1:219\n89#1:220\n90#1:221\n109#1:222\n110#1:223\n129#1:224\n*E\n"})
    public final class ViewHolder extends MAComposeViewHolder implements MAViewGroupExtensions {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ PamPurchasedEntitlementBookedStatusRowDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PamPurchasedEntitlementBookedStatusRowDelegateAdapter pamPurchasedEntitlementBookedStatusRowDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = pamPurchasedEntitlementBookedStatusRowDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit bind$lambda$0(PamPurchasedEntitlementBookingStatusViewType pamPurchasedEntitlementBookingStatusViewType, m mVar, int i) throws NoWhenBranchMatchedException {
            String text;
            String accessibilityText;
            String text2;
            String accessibilityText2;
            String text3;
            String accessibilityText3;
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-155162034, i, -1, "com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.PamPurchasedEntitlementBookedStatusRowDelegateAdapter.ViewHolder.bind.<anonymous> (PamPurchasedEntitlementBookedStatusRowDelegateAdapter.kt:62)");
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
                float f = 12;
                l3.a(i3.i(aVar, x3.h.h(f)), mVar, 6);
                PamPurchasedEntitlementModalBookedStatusGroup bookedStatusGroup = pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup();
                String str = "";
                if (bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) {
                    mVar.s(-1682807758);
                    TextWithAccessibility guestHeader = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestHeader();
                    if (guestHeader == null || (text2 = guestHeader.getText()) == null) {
                        text2 = "";
                    }
                    TextWithAccessibility guestHeader2 = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestHeader();
                    if (guestHeader2 == null || (accessibilityText2 = guestHeader2.getAccessibilityText()) == null) {
                        accessibilityText2 = "";
                    }
                    BookingStatusGroupHeadlineComposableKt.BookingStatusGroupHeadlineComposable((e) null, new BookingStatusGroupHeadlineComposableConfig(new TextWithAccessibility(text2, accessibilityText2)), mVar, BookingStatusGroupHeadlineComposableConfig.$stable << 3, 1);
                    TextWithAccessibility entitlementName = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getEntitlementName();
                    if (entitlementName == null || (text3 = entitlementName.getText()) == null) {
                        text3 = "";
                    }
                    TextWithAccessibility entitlementName2 = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getEntitlementName();
                    if (entitlementName2 != null && (accessibilityText3 = entitlementName2.getAccessibilityText()) != null) {
                        str = accessibilityText3;
                    }
                    BookingStatusGroupEntitlementComposableKt.BookingStatusGroupEntitlementComposable((e) null, new BookingStatusGroupEntitlementComposableConfig(new TextWithAccessibility(text3, str)), mVar, BookingStatusGroupEntitlementComposableConfig.$stable << 3, 1);
                    MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable(p2.o(aVar, x3.h.h(16), x3.h.h(4)), new MAAvatarsPartySectionComposableConfig(((PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestAvatars()), mVar, (MAAvatarsPartySectionComposableConfig.$stable << 3) | 6, 0);
                    mVar.q();
                } else if (bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) {
                    mVar.s(-1681202702);
                    TextWithAccessibility guestHeader3 = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestHeader();
                    if (guestHeader3 == null || (text = guestHeader3.getText()) == null) {
                        text = "";
                    }
                    TextWithAccessibility guestHeader4 = ((PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestHeader();
                    if (guestHeader4 != null && (accessibilityText = guestHeader4.getAccessibilityText()) != null) {
                        str = accessibilityText;
                    }
                    BookingStatusGroupHeadlineComposableKt.BookingStatusGroupHeadlineComposable((e) null, new BookingStatusGroupHeadlineComposableConfig(new TextWithAccessibility(text, str)), mVar, BookingStatusGroupHeadlineComposableConfig.$stable << 3, 1);
                    MAAvatarsPartySectionComposableKt.MAAvatarsPartySectionComposable(p2.o(aVar, x3.h.h(16), x3.h.h(4)), new MAAvatarsPartySectionComposableConfig(((PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup()).getGuestAvatars()), mVar, (MAAvatarsPartySectionComposableConfig.$stable << 3) | 6, 0);
                    mVar.q();
                } else {
                    if (!(bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable)) {
                        mVar.s(1331188315);
                        mVar.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar.s(-1680141231);
                    BookingStatusGroupAvatarsComposableKt.BookingStatusGroupAvatarsComposable((e) null, new BookingStatusGroupAvatarsComposableConfig(pamPurchasedEntitlementBookingStatusViewType.getBookedStatusGroup().getGuestAvatars()), mVar, BookingStatusGroupAvatarsComposableConfig.$stable << 3, 1);
                    mVar.q();
                }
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

        public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
            super.applyContainerConfig(viewGroup, mAContainerConfig);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull final PamPurchasedEntitlementBookingStatusViewType model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            PamPurchasedEntitlementModalBookedStatusGroup bookedStatusGroup = model.getBookedStatusGroup();
            if (!(bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookAfter) && !(bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.CanBookNow) && !(bookedStatusGroup instanceof PamPurchasedEntitlementModalBookedStatusGroup.NotAvailable)) {
                throw new NoWhenBranchMatchedException();
            }
            PamPurchasedEntitlementBookedStatusType pamPurchasedEntitlementBookedStatusType = PamPurchasedEntitlementBookedStatusType.BOOK_LL_NOW;
            this.composeView.setContent(v.c(-155162034, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.a
                public final Object invoke(Object obj, Object obj2) {
                    return PamPurchasedEntitlementBookedStatusRowDelegateAdapter.ViewHolder.bind$lambda$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public PamPurchasedEntitlementBookedStatusRowDelegateAdapter(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        this.dimensionTransformer = mADimensionSpecTransformer;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
        return this.dimensionTransformer;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (PamPurchasedEntitlementBookingStatusViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m789onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, com.disney.wdpro.commons.adapter.g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (PamPurchasedEntitlementBookingStatusViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull PamPurchasedEntitlementBookingStatusViewType pamPurchasedEntitlementBookingStatusViewType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, pamPurchasedEntitlementBookingStatusViewType, list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull PamPurchasedEntitlementBookingStatusViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
