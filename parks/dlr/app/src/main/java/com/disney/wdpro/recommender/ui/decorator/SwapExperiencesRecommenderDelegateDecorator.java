package com.disney.wdpro.recommender.ui.decorator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.interfaces.SwapExperiencesActions;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardDetailBinding;
import com.disney.wdpro.recommender.databinding.ItinerarySwapExperienceCardBinding;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.ActionsView;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.recyclerview.f;
import com.disney.wdpro.support.recyclerview.h;
import com.disney.wdpro.support.views.n;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001d\u001cB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator;", "Lcom/disney/wdpro/support/recyclerview/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;)V", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/support/recyclerview/f;", "clickNavigationEntryProvider", "Lcom/disney/wdpro/support/recyclerview/f;", "Lcom/disney/wdpro/support/recyclerview/d;", "recyclerViewAnalyticsModelProvider", "Lcom/disney/wdpro/support/recyclerview/d;", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "swapExperiencesActions", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "Builder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SwapExperiencesRecommenderDelegateDecorator extends com.disney.wdpro.support.recyclerview.c<RecyclerView.g0, g> {
    private static final int DOUBLE_TAP_PROTECTION = 200;

    @Nullable
    private final RecommenderItemActions clickActions;

    @Nullable
    private final f<g> clickNavigationEntryProvider;

    @Nullable
    private final RecommenderThemer recommenderThemer;

    @Nullable
    private final com.disney.wdpro.support.recyclerview.d<g> recyclerViewAnalyticsModelProvider;

    @Nullable
    private final SwapExperiencesActions swapExperiencesActions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "", "Lcom/disney/wdpro/commons/adapter/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/commons/adapter/g;", "delegateAdapter", "<init>", "(Lcom/disney/wdpro/commons/adapter/c;)V", "Lcom/disney/wdpro/support/recyclerview/f;", "recyclerViewNavigationEntryProvider", "withClickNavigationEntryProvider", "(Lcom/disney/wdpro/support/recyclerview/f;)Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/support/recyclerview/d;", "recyclerViewAnalyticsModelProvider", "withAnalyticsModelProvider", "(Lcom/disney/wdpro/support/recyclerview/d;)Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "swapExperiencesActions", "withSwapExperiencesActions", "(Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;)Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "withClickActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "withMerlinThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator$Builder;", "Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator;", "build", "()Lcom/disney/wdpro/recommender/ui/decorator/SwapExperiencesRecommenderDelegateDecorator;", "Lcom/disney/wdpro/commons/adapter/c;", "getDelegateAdapter", "()Lcom/disney/wdpro/commons/adapter/c;", "clickNavigationEntryProvider", "Lcom/disney/wdpro/support/recyclerview/f;", "getClickNavigationEntryProvider", "()Lcom/disney/wdpro/support/recyclerview/f;", "setClickNavigationEntryProvider", "(Lcom/disney/wdpro/support/recyclerview/f;)V", "Lcom/disney/wdpro/support/recyclerview/d;", "getRecyclerViewAnalyticsModelProvider", "()Lcom/disney/wdpro/support/recyclerview/d;", "setRecyclerViewAnalyticsModelProvider", "(Lcom/disney/wdpro/support/recyclerview/d;)V", "Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "getSwapExperiencesActions", "()Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;", "setSwapExperiencesActions", "(Lcom/disney/wdpro/recommender/core/interfaces/SwapExperiencesActions;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private RecommenderItemActions clickActions;

        @Nullable
        private f<g> clickNavigationEntryProvider;

        @NotNull
        private final com.disney.wdpro.commons.adapter.c<RecyclerView.g0, g> delegateAdapter;

        @Nullable
        private RecommenderThemer recommenderThemer;

        @Nullable
        private com.disney.wdpro.support.recyclerview.d<g> recyclerViewAnalyticsModelProvider;

        @Nullable
        private SwapExperiencesActions swapExperiencesActions;

        public Builder(@NotNull com.disney.wdpro.commons.adapter.c<RecyclerView.g0, g> cVar) {
            Intrinsics.checkNotNullParameter(cVar, "delegateAdapter");
            this.delegateAdapter = cVar;
        }

        @NotNull
        public final SwapExperiencesRecommenderDelegateDecorator build() {
            return new SwapExperiencesRecommenderDelegateDecorator(this);
        }

        @Nullable
        public final RecommenderItemActions getClickActions() {
            return this.clickActions;
        }

        @Nullable
        public final f<g> getClickNavigationEntryProvider() {
            return this.clickNavigationEntryProvider;
        }

        @NotNull
        public final com.disney.wdpro.commons.adapter.c<RecyclerView.g0, g> getDelegateAdapter() {
            return this.delegateAdapter;
        }

        @Nullable
        public final RecommenderThemer getRecommenderThemer() {
            return this.recommenderThemer;
        }

        @Nullable
        public final com.disney.wdpro.support.recyclerview.d<g> getRecyclerViewAnalyticsModelProvider() {
            return this.recyclerViewAnalyticsModelProvider;
        }

        @Nullable
        public final SwapExperiencesActions getSwapExperiencesActions() {
            return this.swapExperiencesActions;
        }

        public final void setClickActions(@Nullable RecommenderItemActions recommenderItemActions) {
            this.clickActions = recommenderItemActions;
        }

        public final void setClickNavigationEntryProvider(@Nullable f<g> fVar) {
            this.clickNavigationEntryProvider = fVar;
        }

        public final void setRecommenderThemer(@Nullable RecommenderThemer recommenderThemer) {
            this.recommenderThemer = recommenderThemer;
        }

        public final void setRecyclerViewAnalyticsModelProvider(@Nullable com.disney.wdpro.support.recyclerview.d<g> dVar) {
            this.recyclerViewAnalyticsModelProvider = dVar;
        }

        public final void setSwapExperiencesActions(@Nullable SwapExperiencesActions swapExperiencesActions) {
            this.swapExperiencesActions = swapExperiencesActions;
        }

        @NotNull
        public final Builder withAnalyticsModelProvider(@Nullable com.disney.wdpro.support.recyclerview.d<g> recyclerViewAnalyticsModelProvider) {
            this.recyclerViewAnalyticsModelProvider = recyclerViewAnalyticsModelProvider;
            return this;
        }

        @NotNull
        public final Builder withClickActions(@Nullable RecommenderItemActions clickActions) {
            this.clickActions = clickActions;
            return this;
        }

        @NotNull
        public final Builder withClickNavigationEntryProvider(@Nullable f<g> recyclerViewNavigationEntryProvider) {
            this.clickNavigationEntryProvider = recyclerViewNavigationEntryProvider;
            return this;
        }

        @NotNull
        public final Builder withMerlinThemer(@Nullable RecommenderThemer recommenderThemer) {
            this.recommenderThemer = recommenderThemer;
            return this;
        }

        @NotNull
        public final Builder withSwapExperiencesActions(@Nullable SwapExperiencesActions swapExperiencesActions) {
            this.swapExperiencesActions = swapExperiencesActions;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwapExperiencesRecommenderDelegateDecorator(@NotNull Builder builder) {
        super(builder.getDelegateAdapter());
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.clickNavigationEntryProvider = builder.getClickNavigationEntryProvider();
        this.recyclerViewAnalyticsModelProvider = builder.getRecyclerViewAnalyticsModelProvider();
        this.swapExperiencesActions = builder.getSwapExperiencesActions();
        this.clickActions = builder.getClickActions();
        this.recommenderThemer = builder.getRecommenderThemer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(SwapExperiencesRecommenderDelegateDecorator swapExperiencesRecommenderDelegateDecorator, g gVar, View view) {
        SwapExperiencesActions swapExperiencesActions = swapExperiencesRecommenderDelegateDecorator.swapExperiencesActions;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) gVar;
        uIRecommenderItem.getId();
        Objects.toString(swapExperiencesActions);
        SwapExperiencesActions swapExperiencesActions2 = swapExperiencesRecommenderDelegateDecorator.swapExperiencesActions;
        if (swapExperiencesActions2 != null) {
            swapExperiencesActions2.onSwapExperienceButtonClick(uIRecommenderItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$0(RecommenderItemActions recommenderItemActions, g gVar, View view) {
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.model.UIRecommenderItem");
        RecommenderItemActions.displayItemDetails$default(recommenderItemActions, (UIRecommenderItem) gVar, false, 2, null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, @NotNull final g item) {
        CardView root;
        ItineraryItemCardDetailBinding itineraryItemCardDetailBinding;
        ActionsView actionsView;
        CardView root2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        super.onBindViewHolder(holder, item);
        RecommenderDelegateAdapter.RecommenderItemViewHolder recommenderItemViewHolder = (RecommenderDelegateAdapter.RecommenderItemViewHolder) holder;
        ItinerarySwapExperienceCardBinding swapExperienceCardBinding = recommenderItemViewHolder.getSwapExperienceCardBinding();
        if (swapExperienceCardBinding != null && (root2 = swapExperienceCardBinding.getRoot()) != null) {
            root2.setOnClickListener(null);
        }
        recommenderItemViewHolder.getItineraryFooterContainer().setVisibility(8);
        ItinerarySwapExperienceCardBinding swapExperienceCardBinding2 = recommenderItemViewHolder.getSwapExperienceCardBinding();
        if (swapExperienceCardBinding2 != null && (itineraryItemCardDetailBinding = swapExperienceCardBinding2.includes) != null && (actionsView = itineraryItemCardDetailBinding.actions) != null) {
            actionsView.setVisibility(8);
        }
        if (this.clickNavigationEntryProvider != null) {
            final com.disney.wdpro.support.recyclerview.e eVarD = h.d(holder);
            ItinerarySwapExperienceCardBinding swapExperienceCardBinding3 = recommenderItemViewHolder.getSwapExperienceCardBinding();
            if (swapExperienceCardBinding3 != null && (root = swapExperienceCardBinding3.getRoot()) != null) {
                root.setOnClickListener(new n() { // from class: com.disney.wdpro.recommender.ui.decorator.SwapExperiencesRecommenderDelegateDecorator.onBindViewHolder.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(200L);
                    }

                    public void onDebouncedClick(View v) {
                        m cardAnalyticsModel;
                        Intrinsics.checkNotNullParameter(v, "v");
                        NavigationEntry navigationEntry = SwapExperiencesRecommenderDelegateDecorator.this.clickNavigationEntryProvider.getNavigationEntry(item);
                        if (navigationEntry != null) {
                            eVarD.onItemClicked(navigationEntry, item);
                            if (SwapExperiencesRecommenderDelegateDecorator.this.recyclerViewAnalyticsModelProvider == null || (cardAnalyticsModel = SwapExperiencesRecommenderDelegateDecorator.this.recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(item)) == null) {
                                return;
                            }
                            eVarD.onAnalyticsModelFired(cardAnalyticsModel);
                        }
                    }
                });
            }
        }
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.swap_experiences_select_button, (ViewGroup) null);
        RecommenderDelegateAdapter.RecommenderItemViewHolder recommenderItemViewHolder2 = (RecommenderDelegateAdapter.RecommenderItemViewHolder) holder;
        recommenderItemViewHolder2.getSubmenuLink().setVisibility(8);
        if (recommenderItemViewHolder2.getItinerarySwapButtonContainer().getChildCount() == 0) {
            recommenderItemViewHolder2.getItinerarySwapButtonContainer().addView(viewInflate);
            PillButton pillButtonFindViewById = viewInflate.findViewById(R.id.swap_experiences_select_button);
            if (pillButtonFindViewById != null) {
                RecommenderThemer recommenderThemer = this.recommenderThemer;
                pillButtonFindViewById.setText(recommenderThemer != null ? recommenderThemer.getString(MerlinStringType.SwapExperienceSelectExperienceCta) : null);
                pillButtonFindViewById.setTextColor(androidx.core.content.a.getColor(view.getContext(), R.color.recommender_btn_blue));
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("text", pillButtonFindViewById.getText().toString()));
                RecommenderThemer recommenderThemer2 = this.recommenderThemer;
                pillButtonFindViewById.setContentDescription(recommenderThemer2 != null ? recommenderThemer2.getString(MerlinStringType.CommonAccessibilityButton, mapMapOf) : null);
                pillButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.decorator.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SwapExperiencesRecommenderDelegateDecorator.onBindViewHolder$lambda$0$0(this.a, item, view2);
                    }
                });
            }
        }
        final RecommenderItemActions recommenderItemActions = this.clickActions;
        if (recommenderItemActions != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.decorator.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SwapExperiencesRecommenderDelegateDecorator.onBindViewHolder$lambda$1$0(recommenderItemActions, item, view2);
                }
            });
        }
    }
}
