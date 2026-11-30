package com.disney.wdpro.recommender.ui.peek_views.swap_experience;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.di.RecommenderComponent;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ItineraryActions;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItinerarySwapExperienceCardBinding;
import com.disney.wdpro.recommender.ui.decorator.SwapExperiencesRecommenderDelegateDecorator;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00152\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R(\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00107\u001a\b\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "swapExperiencesActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;", "itineraryActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Landroidx/recyclerview/widget/RecyclerView;Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/recommender/core/interfaces/ItineraryActions;)V", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lkotlin/collections/ArrayList;", "options", "", "loadAlternateItineraryOptions", "(Ljava/util/ArrayList;)V", "", "position", "getItemViewType", "(I)I", "getItemCount", "()I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator;", "recommenderItemAdapter", "Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlternateItineraryItemsCarouselAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlternateItineraryItemsCarouselAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1878#2,3:113\n*S KotlinDebug\n*F\n+ 1 AlternateItineraryItemsCarouselAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter\n*L\n63#1:113,3\n*E\n"})
public final class AlternateItineraryItemsCarouselAdapter extends RecyclerView.h<RecyclerView.g0> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private m1<Object> delegateAdapters;

    @NotNull
    private List<g> items;

    @Nullable
    private SwapExperiencesRecommenderDelegateDecorator recommenderItemAdapter;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final RecyclerView recyclerView;

    public AlternateItineraryItemsCarouselAdapter(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @NotNull RecyclerView recyclerView, @NotNull SwapExperiencesActions swapExperiencesActions, @NotNull RecommenderItemActions recommenderItemActions, @NotNull ItineraryActions itineraryActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(swapExperiencesActions, "swapExperiencesActions");
        Intrinsics.checkNotNullParameter(recommenderItemActions, "clickActions");
        Intrinsics.checkNotNullParameter(itineraryActions, "itineraryActions");
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.recyclerView = recyclerView;
        this.items = new ArrayList();
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        RecommenderComponent recommenderComponent = applicationContext.getRecommenderComponent();
        recommenderComponent.inject(this);
        RecommenderDelegateAdapter forSwapCard = recommenderComponent.getRecommenderDelegateAdapter().withItineraryActions(itineraryActions).setForSwapCard();
        Intrinsics.checkNotNull(forSwapCard, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        SwapExperiencesRecommenderDelegateDecorator swapExperiencesRecommenderDelegateDecoratorBuild = new SwapExperiencesRecommenderDelegateDecorator.Builder(forSwapCard).withSwapExperiencesActions(swapExperiencesActions).withClickActions(recommenderItemActions).withMerlinThemer(recommenderThemer).build();
        this.delegateAdapters.k(5009, swapExperiencesRecommenderDelegateDecoratorBuild);
        this.recommenderItemAdapter = swapExperiencesRecommenderDelegateDecoratorBuild;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<g> getItems() {
        return this.items;
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void loadAlternateItineraryOptions(@NotNull ArrayList<UIRecommenderItem> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.items.clear();
        int i = 0;
        for (Object obj : options) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            g gVar = (UIRecommenderItem) obj;
            gVar.setShowRecommendationBackground(false);
            gVar.setCardAccessibilityLabel(this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationPlanAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", ""), TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("count", Integer.valueOf(options.size()))})));
            this.items.add(gVar);
            i = i2;
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        if (objE != null) {
            ((c) objE).onBindViewHolder(holder, gVar);
            if (objE instanceof SwapExperiencesRecommenderDelegateDecorator) {
                ItinerarySwapExperienceCardBinding swapExperienceCardBinding = ((RecommenderDelegateAdapter.RecommenderItemViewHolder) holder).getSwapExperienceCardBinding();
                CardView root = swapExperienceCardBinding != null ? swapExperienceCardBinding.getRoot() : null;
                if (root != null) {
                    ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    root.setRadius(16.0f);
                    root.setLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                }
            }
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void setItems(@NotNull List<g> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }
}
