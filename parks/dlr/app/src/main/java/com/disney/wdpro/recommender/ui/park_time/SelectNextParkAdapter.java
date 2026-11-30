package com.disney.wdpro.recommender.ui.park_time;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.SelectNextParkItemBinding;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003:\u0003)*(B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewType;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewType;)V", "position", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "getItemCount", "()I", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Companion", "SelectNextParkViewType", "SelectNextParkViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SelectNextParkAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements com.disney.wdpro.commons.adapter.c<SelectNextParkViewHolder, SelectNextParkViewType> {
    public static final int SELECT_NEXT_PARK_VIEW_TYPE = 10056;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/SelectNextParkItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/SelectNextParkItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/SelectNextParkItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectNextParkViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final SelectNextParkItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectNextParkViewHolder(@NotNull SelectNextParkItemBinding selectNextParkItemBinding) {
            Intrinsics.checkNotNullParameter(selectNextParkItemBinding, "binding");
            CardView root = selectNextParkItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = selectNextParkItemBinding;
        }

        @NotNull
        public final SelectNextParkItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "listener", "<init>", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "getListener", "()Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "setListener", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectNextParkViewType implements g {
        public static final int $stable = 8;

        @NotNull
        private SelectParkAdapter.SelectParkActions listener;

        public SelectNextParkViewType(@NotNull SelectParkAdapter.SelectParkActions selectParkActions) {
            Intrinsics.checkNotNullParameter(selectParkActions, "listener");
            this.listener = selectParkActions;
        }

        @NotNull
        public final SelectParkAdapter.SelectParkActions getListener() {
            return this.listener;
        }

        public int getViewType() {
            return SelectNextParkAdapter.SELECT_NEXT_PARK_VIEW_TYPE;
        }

        public final void setListener(@NotNull SelectParkAdapter.SelectParkActions selectParkActions) {
            Intrinsics.checkNotNullParameter(selectParkActions, "<set-?>");
            this.listener = selectParkActions;
        }
    }

    public SelectNextParkAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(SelectNextParkAdapter selectNextParkAdapter, SelectNextParkViewType selectNextParkViewType, View view) {
        selectNextParkAdapter.getSelectParkAnalytics().trackSelectPark();
        selectNextParkViewType.getListener().launchParkSelector(null);
    }

    public int getItemCount() {
        return 1;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
        return null;
    }

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectNextParkItemBinding selectNextParkItemBindingInflate = SelectNextParkItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectNextParkItemBindingInflate, "inflate(...)");
        return new SelectNextParkViewHolder(selectNextParkItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull SelectNextParkViewHolder holder, @NotNull final SelectNextParkViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        SelectNextParkItemBinding binding = holder.getBinding();
        binding.nextParkIcon.setText(getThemer().getPeptasiaIcon(MerlinIconType.SelectParkNextParkIcon));
        binding.nextParkLabel.setText(getThemer().getString(MerlinStringType.ParkTimeSelectNextParkCta));
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.park_time.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectNextParkAdapter.onBindViewHolder$lambda$0$0(this.a, item, view);
            }
        });
        binding.selectNextParkContainer.setContentDescription(getThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", holder.getBinding().nextParkLabel.getText().toString()))));
    }

    @NotNull
    public SelectNextParkViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SelectNextParkItemBinding selectNextParkItemBindingInflate = SelectNextParkItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(selectNextParkItemBindingInflate, "inflate(...)");
        return new SelectNextParkViewHolder(selectNextParkItemBindingInflate);
    }
}
