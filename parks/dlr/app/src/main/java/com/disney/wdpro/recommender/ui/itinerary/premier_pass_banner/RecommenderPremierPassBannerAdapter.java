package com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeDelegateAdapter;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter$ViewType;", "recommenderItemActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderPremierPassBannerAdapter implements MAComposeDelegateAdapter<ViewHolder, ViewType> {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderItemActions recommenderItemActions;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "bind", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter$ViewType;", "recommenderItemActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends MAComposeViewHolder {
        public static final int $stable = MAComposeViewHolder.$stable | ComposeView.c;

        @NotNull
        private final ComposeView composeView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ComposeView composeView) {
            super(composeView);
            Intrinsics.checkNotNullParameter(composeView, "composeView");
            this.composeView = composeView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ViewType viewType, RecommenderItemActions recommenderItemActions, m mVar, int i) {
            if (mVar.e((i & 3) != 2, i & 1)) {
                if (w.P()) {
                    w.Y(396959044, i, -1, "com.disney.wdpro.recommender.ui.itinerary.premier_pass_banner.RecommenderPremierPassBannerAdapter.ViewHolder.bind.<anonymous> (RecommenderPremierPassBannerAdapter.kt:37)");
                }
                RecommenderPremierPassBannerComposableKt.RecommenderPremierPassBannerComposable(null, viewType.getLLPremierBannerItem$recommender_lib_release(), recommenderItemActions, mVar, 0, 1);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVar.n();
            }
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final ViewType item, @NotNull final RecommenderItemActions recommenderItemActions) {
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
            this.composeView.setContent(v.c(396959044, true, new Function2() { // from class: u50.a
                public final Object invoke(Object obj, Object obj2) {
                    return RecommenderPremierPassBannerAdapter.ViewHolder.bind$lambda$0(item, recommenderItemActions, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\rHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/premier_pass_banner/RecommenderPremierPassBannerAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "lLPremierBannerItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "getLLPremierBannerItem$recommender_lib_release", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component1$recommender_lib_release", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SuppressLint({"VisibleForTests"})
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final UIRecommenderItem lLPremierBannerItem;

        public ViewType(@NotNull UIRecommenderItem uIRecommenderItem) {
            Intrinsics.checkNotNullParameter(uIRecommenderItem, "lLPremierBannerItem");
            this.lLPremierBannerItem = uIRecommenderItem;
        }

        public static /* synthetic */ ViewType copy$default(ViewType viewType, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
            if ((i & 1) != 0) {
                uIRecommenderItem = viewType.lLPremierBannerItem;
            }
            return viewType.copy(uIRecommenderItem);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.lLPremierBannerItem, ((ViewType) other).lLPremierBannerItem);
        }

        @NotNull
        /* JADX INFO: renamed from: component1$recommender_lib_release, reason: from getter */
        public final UIRecommenderItem getLLPremierBannerItem() {
            return this.lLPremierBannerItem;
        }

        @NotNull
        public final ViewType copy(@NotNull UIRecommenderItem lLPremierBannerItem) {
            Intrinsics.checkNotNullParameter(lLPremierBannerItem, "lLPremierBannerItem");
            return new ViewType(lLPremierBannerItem);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewType) && Intrinsics.areEqual(this.lLPremierBannerItem, ((ViewType) other).lLPremierBannerItem);
        }

        @NotNull
        public final UIRecommenderItem getLLPremierBannerItem$recommender_lib_release() {
            return this.lLPremierBannerItem;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.LL_PREMIER_BANNER_VIEW_TYPE;
        }

        public int hashCode() {
            return this.lLPremierBannerItem.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(((ViewType) other).lLPremierBannerItem.getId(), this.lLPremierBannerItem.getId());
        }

        @NotNull
        public String toString() {
            return "ViewType(lLPremierBannerItem=" + this.lLPremierBannerItem + ")";
        }
    }

    public RecommenderPremierPassBannerAdapter(@NotNull RecommenderItemActions recommenderItemActions) {
        Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
        this.recommenderItemActions = recommenderItemActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((ViewHolder) g0Var, (ViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onViewRecycled(@NotNull ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
    }

    @NotNull
    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ViewHolder m68onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new ViewHolder(new ComposeView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(MAComposeViewHolder mAComposeViewHolder, g gVar, List list) {
        onBindViewHolder((ViewHolder) mAComposeViewHolder, (ViewType) gVar, (List<? extends Object>) list);
    }

    public /* bridge */ void onBindViewHolder(@NotNull ViewHolder viewHolder, @NotNull ViewType viewType, @Nullable List<? extends Object> list) {
        super.onBindViewHolder(viewHolder, viewType, list);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        holder.bind(item, this.recommenderItemActions);
    }
}
