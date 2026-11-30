package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import c1.l0;
import c1.s6;
import c1.v7;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedRedemptionSectionKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u000e\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$MARedeemComposableType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "MARedeemComposableType", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MARedeemComposableDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, MARedeemComposableType>, MAViewAccessibilityExtensions {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_review_details_redemption_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MARedeemComposableDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$MARedeemComposableType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "message", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "<init>", "(Ljava/lang/String;Landroidx/compose/foundation/layout/s2;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "isTheSameAs", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "()Landroidx/compose/foundation/layout/s2;", "copy", "(Ljava/lang/String;Landroidx/compose/foundation/layout/s2;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$MARedeemComposableType;", "toString", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "Landroidx/compose/foundation/layout/s2;", "getPaddingValues", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MARedeemComposableType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        @NotNull
        private final s2 paddingValues;

        public MARedeemComposableType(@NotNull String str, @NotNull s2 s2Var) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
            this.message = str;
            this.paddingValues = s2Var;
        }

        public static /* synthetic */ MARedeemComposableType copy$default(MARedeemComposableType mARedeemComposableType, String str, s2 s2Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mARedeemComposableType.message;
            }
            if ((i & 2) != 0) {
                s2Var = mARedeemComposableType.paddingValues;
            }
            return mARedeemComposableType.copy(str, s2Var);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final s2 getPaddingValues() {
            return this.paddingValues;
        }

        @NotNull
        public final MARedeemComposableType copy(@NotNull String message, @NotNull s2 paddingValues) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            return new MARedeemComposableType(message, paddingValues);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MARedeemComposableType)) {
                return false;
            }
            MARedeemComposableType mARedeemComposableType = (MARedeemComposableType) other;
            return Intrinsics.areEqual(this.message, mARedeemComposableType.message) && Intrinsics.areEqual(this.paddingValues, mARedeemComposableType.paddingValues);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final s2 getPaddingValues() {
            return this.paddingValues;
        }

        public int getViewType() {
            return MARedeemComposableDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.paddingValues.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof MARedeemComposableType) && Intrinsics.areEqual(this.message, ((MARedeemComposableType) other).message);
        }

        @NotNull
        public String toString() {
            return "MARedeemComposableType(message=" + this.message + ", paddingValues=" + this.paddingValues + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "item", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MARedeemComposableDelegateAdapter$MARedeemComposableType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ MARedeemComposableDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MARedeemComposableDelegateAdapter mARedeemComposableDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = mARedeemComposableDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(final MARedeemComposableType mARedeemComposableType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1614210320, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter.ViewHolder.bind.<anonymous> (MARedeemComposableDelegateAdapter.kt:36)");
                }
                MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, v.e(-1741051589, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.e
                    public final Object invoke(Object obj, Object obj2) {
                        return MARedeemComposableDelegateAdapter.ViewHolder.bind$lambda$0$0(mARedeemComposableType, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 3072, 7);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(final MARedeemComposableType mARedeemComposableType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(-1741051589, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter.ViewHolder.bind.<anonymous>.<anonymous> (MARedeemComposableDelegateAdapter.kt:37)");
                }
                v7.c(p2.l(i3.C(androidx.compose.ui.e.a, (b2.e) null, false, 3, (Object) null), mARedeemComposableType.getPaddingValues()), (x1) null, k0.d(4294967295L), 0L, (t) null, 0.0f, v.e(1912352639, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MARedeemComposableDelegateAdapter.ViewHolder.bind$lambda$0$0$0(mARedeemComposableType, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 1573248, 58);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0$0(MARedeemComposableType mARedeemComposableType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1912352639, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter.ViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (MARedeemComposableDelegateAdapter.kt:43)");
                }
                OrionFlexModsSelectionConfirmedRedemptionSectionKt.OrionFlexModsSelectionConfirmedRedemptionSectionComposable(mARedeemComposableType.getMessage(), androidx.compose.ui.e.a, mVar, 48);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final MARedeemComposableType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.composeView.setContent(v.c(1614210320, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.d
                public final Object invoke(Object obj, Object obj2) {
                    return MARedeemComposableDelegateAdapter.ViewHolder.bind$lambda$0(item, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @Inject
    public MARedeemComposableDelegateAdapter() {
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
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

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (MARedeemComposableType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m378onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (MARedeemComposableType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull MARedeemComposableType mARedeemComposableType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, mARedeemComposableType, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull MARedeemComposableType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
