package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewOriginalFooterType;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.OrionReviewSelectionOriginalFooterViewKt;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u000e\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$MAOriginalFooterComposableType;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "MAOriginalFooterComposableType", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAOriginalFooterComposeDelegateAdapter implements MAComposeDelegateAdapter<ViewHolder, MAOriginalFooterComposableType>, MAViewAccessibilityExtensions {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_review_details_original_footer_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "getVIEW_TYPE", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAOriginalFooterComposeDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$MAOriginalFooterComposableType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "originalFooter", "Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;)V", "getOriginalFooter", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/mods/OrionReviewOriginalFooterType;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAOriginalFooterComposableType implements MADiffUtilAdapterItem {
        public static final int $stable = 0;

        @NotNull
        private final OrionReviewOriginalFooterType originalFooter;

        public MAOriginalFooterComposableType(@NotNull OrionReviewOriginalFooterType orionReviewOriginalFooterType) {
            Intrinsics.checkNotNullParameter(orionReviewOriginalFooterType, "originalFooter");
            this.originalFooter = orionReviewOriginalFooterType;
        }

        public static /* synthetic */ MAOriginalFooterComposableType copy$default(MAOriginalFooterComposableType mAOriginalFooterComposableType, OrionReviewOriginalFooterType orionReviewOriginalFooterType, int i, Object obj) {
            if ((i & 1) != 0) {
                orionReviewOriginalFooterType = mAOriginalFooterComposableType.originalFooter;
            }
            return mAOriginalFooterComposableType.copy(orionReviewOriginalFooterType);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionReviewOriginalFooterType getOriginalFooter() {
            return this.originalFooter;
        }

        @NotNull
        public final MAOriginalFooterComposableType copy(@NotNull OrionReviewOriginalFooterType originalFooter) {
            Intrinsics.checkNotNullParameter(originalFooter, "originalFooter");
            return new MAOriginalFooterComposableType(originalFooter);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAOriginalFooterComposableType) && Intrinsics.areEqual(this.originalFooter, ((MAOriginalFooterComposableType) other).originalFooter);
        }

        @NotNull
        public final OrionReviewOriginalFooterType getOriginalFooter() {
            return this.originalFooter;
        }

        public int getViewType() {
            return MAOriginalFooterComposeDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return this.originalFooter.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof MAOriginalFooterComposableType)) {
                return false;
            }
            MAOriginalFooterComposableType mAOriginalFooterComposableType = (MAOriginalFooterComposableType) other;
            return Intrinsics.areEqual(this.originalFooter.getExperienceName(), mAOriginalFooterComposableType.originalFooter.getExperienceName()) && Intrinsics.areEqual(this.originalFooter.getOriginalTitle(), mAOriginalFooterComposableType.originalFooter.getOriginalTitle()) && Intrinsics.areEqual(this.originalFooter.getRedeemBetween(), mAOriginalFooterComposableType.originalFooter.getRedeemBetween()) && Intrinsics.areEqual(this.originalFooter.getPartySize(), mAOriginalFooterComposableType.originalFooter.getPartySize()) && Intrinsics.areEqual(this.originalFooter.getDescription(), mAOriginalFooterComposableType.originalFooter.getDescription());
        }

        @NotNull
        public String toString() {
            return "MAOriginalFooterComposableType(originalFooter=" + this.originalFooter + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter;Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", "item", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/adapter/delegates/MAOriginalFooterComposeDelegateAdapter$MAOriginalFooterComposableType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends MAComposeViewHolder {

        @NotNull
        private final ComposeView composeView;
        final /* synthetic */ MAOriginalFooterComposeDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAOriginalFooterComposeDelegateAdapter mAOriginalFooterComposeDelegateAdapter, ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.this$0 = mAOriginalFooterComposeDelegateAdapter;
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(final MAOriginalFooterComposableType mAOriginalFooterComposableType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(1343719126, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MAOriginalFooterComposeDelegateAdapter.ViewHolder.bind.<anonymous> (MAOriginalFooterComposeDelegateAdapter.kt:31)");
                }
                OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterTheme(v.e(881844025, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MAOriginalFooterComposeDelegateAdapter.ViewHolder.bind$lambda$0$0(mAOriginalFooterComposableType, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar, 54), mVar, 6);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(MAOriginalFooterComposableType mAOriginalFooterComposableType, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(881844025, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MAOriginalFooterComposeDelegateAdapter.ViewHolder.bind.<anonymous>.<anonymous> (MAOriginalFooterComposeDelegateAdapter.kt:32)");
                }
                OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterComposable(mAOriginalFooterComposableType.getOriginalFooter(), null, mVar, 0, 2);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final MAOriginalFooterComposableType item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.composeView.setContent(v.c(1343719126, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.a
                public final Object invoke(Object obj, Object obj2) {
                    return MAOriginalFooterComposeDelegateAdapter.ViewHolder.bind$lambda$0(item, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @Inject
    public MAOriginalFooterComposeDelegateAdapter() {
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
        onBindViewHolder((ViewHolder) g0Var, (MAOriginalFooterComposableType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m375onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(this, new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (MAOriginalFooterComposableType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull MAOriginalFooterComposableType mAOriginalFooterComposableType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, mAOriginalFooterComposableType, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull MAOriginalFooterComposableType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
