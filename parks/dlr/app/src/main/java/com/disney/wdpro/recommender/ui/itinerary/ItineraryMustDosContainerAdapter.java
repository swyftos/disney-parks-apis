package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.core.analytics.itinerary.ItineraryAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.ItineraryMustDosContainerBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.recommender.ui.utils.VerticalListDividerNotAffectingLastItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002>?B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0014R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/recyclerview/c;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "childAdapterDelegate", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/recyclerview/c;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "holder", "", "setupAccessibility", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;)V", ScanAndGoApiPathConstants.PATH_ITEM, "setupExpandListToggle", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ViewType;)V", "collapseList", "expandList", "Landroidx/cardview/widget/CardView;", "cardView", "addCardCorners", "(Landroidx/cardview/widget/CardView;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;", "onBindViewHolder", "Lcom/disney/wdpro/support/recyclerview/c;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "itineraryAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "getItineraryAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "setItineraryAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "ViewType", "ItineraryMustDosContainerViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryMustDosContainerAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryMustDosContainerViewHolder, ViewType> {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.support.recyclerview.c<RecyclerView.g0, MADiffUtilAdapterItem> childAdapterDelegate;

    @NotNull
    private final RecommenderItemActions clickActions;

    @Inject
    public ItineraryAnalytics itineraryAnalytics;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public RecommenderThemer recommenderThemer;

    @Inject
    public OldOnboardingViewModel viewModel;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosContainerBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosContainerBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryMustDosContainerBinding;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;", "mustDosListAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;", "getMustDosListAdapter", "()Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;", "setMustDosListAdapter", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;)V", "", "expandToggleText", "Ljava/lang/String;", "getExpandToggleText", "()Ljava/lang/String;", "setExpandToggleText", "(Ljava/lang/String;)V", "", "collapsed", "Z", "getCollapsed", "()Z", "setCollapsed", "(Z)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ItineraryMustDosContainerViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryMustDosContainerBinding binding;
        private boolean collapsed;

        @NotNull
        private String expandToggleText;

        @Nullable
        private ItineraryMustDosListAdapter mustDosListAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryMustDosContainerViewHolder(@NotNull ItineraryMustDosContainerBinding itineraryMustDosContainerBinding) {
            super(itineraryMustDosContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryMustDosContainerBinding, "binding");
            this.binding = itineraryMustDosContainerBinding;
            this.expandToggleText = "";
            this.collapsed = true;
        }

        @NotNull
        public final ItineraryMustDosContainerBinding getBinding() {
            return this.binding;
        }

        public final boolean getCollapsed() {
            return this.collapsed;
        }

        @NotNull
        public final String getExpandToggleText() {
            return this.expandToggleText;
        }

        @Nullable
        public final ItineraryMustDosListAdapter getMustDosListAdapter() {
            return this.mustDosListAdapter;
        }

        public final void setCollapsed(boolean z) {
            this.collapsed = z;
        }

        public final void setExpandToggleText(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.expandToggleText = str;
        }

        public final void setMustDosListAdapter(@Nullable ItineraryMustDosListAdapter itineraryMustDosListAdapter) {
            this.mustDosListAdapter = itineraryMustDosListAdapter;
        }
    }

    public ItineraryMustDosContainerAdapter(@NotNull Context context, @NotNull com.disney.wdpro.support.recyclerview.c<RecyclerView.g0, MADiffUtilAdapterItem> cVar, @NotNull RecommenderItemActions recommenderItemActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "childAdapterDelegate");
        Intrinsics.checkNotNullParameter(recommenderItemActions, "clickActions");
        this.childAdapterDelegate = cVar;
        this.clickActions = recommenderItemActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void addCardCorners(final CardView cardView) {
        final float dimension = cardView.getContext().getResources().getDimension(R.dimen.recommender_itinerary_item_card_corner);
        cardView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosContainerAdapter$addCardCorners$1$outlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, cardView.getWidth() + ((int) dimension), cardView.getHeight(), dimension);
                }
            }
        });
        cardView.setClipToOutline(true);
    }

    private final void collapseList(ItineraryMustDosContainerViewHolder holder) {
        holder.getBinding().mustDosListToggleText.setText(holder.getExpandToggleText());
        ItineraryMustDosListAdapter mustDosListAdapter = holder.getMustDosListAdapter();
        if (mustDosListAdapter != null) {
            mustDosListAdapter.collapse();
        }
    }

    private final void expandList(ItineraryMustDosContainerViewHolder holder) {
        holder.getBinding().mustDosListToggleText.setText(getRecommenderThemer().getString(MerlinStringType.ItineraryMustDosCollapseListCta));
        ItineraryMustDosListAdapter mustDosListAdapter = holder.getMustDosListAdapter();
        if (mustDosListAdapter != null) {
            mustDosListAdapter.expand();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(ViewType viewType, ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, View view) {
        UIRecommenderItem uIRecommenderItem = (UIRecommenderItem) CollectionsKt.first(viewType.getRecommendations());
        uIRecommenderItem.updateSubmenuTypes(CollectionsKt.listOf(SubMenuType.EDIT_MUST_DOS));
        Map analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null) {
        }
        itineraryMustDosContainerAdapter.clickActions.displayTopSubMenu(viewType.getRecommendations(), viewType.getActivityType(), viewType.getParkId());
    }

    private final void setupAccessibility(ItineraryMustDosContainerViewHolder holder) {
        ItineraryMustDosContainerBinding binding = holder.getBinding();
        binding.mustDosSubmenuLink.setContentDescription(getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", getRecommenderThemer().getString(MerlinStringType.ItineraryAccessibilityMoreOptions)))));
    }

    private final void setupExpandListToggle(final ItineraryMustDosContainerViewHolder holder, final ViewType item) {
        ItineraryMustDosContainerBinding binding = holder.getBinding();
        holder.setExpandToggleText(getRecommenderThemer().getThemedString(item.getExpandToggleText(), MapsKt.mapOf(TuplesKt.to("count", Integer.valueOf(item.getRecommendations().size())))));
        binding.mustDosListToggle.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItineraryMustDosContainerAdapter.setupExpandListToggle$lambda$0$0(holder, this, item, view);
            }
        });
        int size = item.getRecommendations().size();
        ItineraryMustDosListAdapter mustDosListAdapter = holder.getMustDosListAdapter();
        Intrinsics.checkNotNull(mustDosListAdapter);
        if (size <= mustDosListAdapter.getCollapsedStateMaxItems()) {
            binding.mustDosListToggle.setVisibility(8);
        } else {
            binding.mustDosListToggle.setVisibility(0);
            collapseList(holder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupExpandListToggle$lambda$0$0(ItineraryMustDosContainerViewHolder itineraryMustDosContainerViewHolder, ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter, ViewType viewType, View view) {
        if (itineraryMustDosContainerViewHolder.getCollapsed()) {
            itineraryMustDosContainerAdapter.expandList(itineraryMustDosContainerViewHolder);
            int i = itineraryMustDosContainerAdapter.getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
            itineraryMustDosContainerAdapter.getItineraryAnalytics().trackPreArrivalExpandList(String.valueOf(viewType.getGroupType().getId()), viewType.getRecommendations().size() > i ? viewType.getRecommendations().subList(i, viewType.getRecommendations().size()) : null, viewType.getExpansionSList1());
        } else {
            itineraryMustDosContainerAdapter.collapseList(itineraryMustDosContainerViewHolder);
            itineraryMustDosContainerAdapter.getItineraryAnalytics().trackPreArrivalCollapseList(String.valueOf(viewType.getGroupType().getId()));
        }
        itineraryMustDosContainerViewHolder.setCollapsed(!itineraryMustDosContainerViewHolder.getCollapsed());
    }

    @NotNull
    public final ItineraryAnalytics getItineraryAnalytics() {
        ItineraryAnalytics itineraryAnalytics = this.itineraryAnalytics;
        if (itineraryAnalytics != null) {
            return itineraryAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itineraryAnalytics");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final OldOnboardingViewModel getViewModel() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            return oldOnboardingViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setItineraryAnalytics(@NotNull ItineraryAnalytics itineraryAnalytics) {
        Intrinsics.checkNotNullParameter(itineraryAnalytics, "<set-?>");
        this.itineraryAnalytics = itineraryAnalytics;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setViewModel(@NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "<set-?>");
        this.viewModel = oldOnboardingViewModel;
    }

    @NotNull
    public ItineraryMustDosContainerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryMustDosContainerBinding itineraryMustDosContainerBindingInflate = ItineraryMustDosContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryMustDosContainerBindingInflate, "inflate(...)");
        return new ItineraryMustDosContainerViewHolder(itineraryMustDosContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ItineraryMustDosContainerViewHolder holder, @NotNull final ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryMustDosContainerBinding binding = holder.getBinding();
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        holder.setMustDosListAdapter(new ItineraryMustDosListAdapter(context, item.getTitle(), item.getRecommendations(), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(5009, this.childAdapterDelegate)})));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(binding.mustDosRvChild.getContext(), 1, false);
        PicassoUtils picassoUtils = getPicassoUtils();
        String titleImage = item.getTitleImage();
        ImageView imageView = binding.mustDosContainerTitleImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "mustDosContainerTitleImage");
        picassoUtils.loadImage(titleImage, imageView, null);
        binding.mustDosActivityTypeIcon.setText(getRecommenderThemer().getSpannedTextForHtmlChar(item.getActivityTypeIcon()).toString());
        binding.mustDosContainerTitle.setText(item.getTitle());
        binding.mustDosContainerSubtitle.setText(item.getSubtitle());
        binding.mustDosActivityTypeTitle.setText(item.getActivityType());
        binding.mustDosSubmenuLink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItineraryMustDosContainerAdapter.onBindViewHolder$lambda$0$0(item, this, view);
            }
        });
        CardView cardView = binding.mustDosContainerCardView;
        Intrinsics.checkNotNullExpressionValue(cardView, "mustDosContainerCardView");
        addCardCorners(cardView);
        RecyclerView recyclerView = binding.mustDosRvChild;
        Drawable drawable = androidx.core.content.a.getDrawable(recyclerView.getContext(), R.drawable.horizontal_divider_line);
        Intrinsics.checkNotNull(drawable);
        Context context2 = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        recyclerView.addItemDecoration(new VerticalListDividerNotAffectingLastItem(drawable, context2));
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(holder.getMustDosListAdapter());
        setupExpandListToggle(holder, item);
        setupAccessibility(holder);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0001H\u0016J\u0010\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0001H\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005HÆ\u0003J\u0087\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005HÆ\u0001J\u0013\u00106\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020%HÖ\u0001J\t\u00109\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018¨\u0006:"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "groupType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "recommendations", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "title", "", "subtitle", "titleImage", "activityType", "activityTypeIcon", "expandToggleText", "groupTypeId", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", RecommenderServiceConstants.PARK_ID, "expansionSList1", "Lcom/disney/wdpro/recommender/core/model/SList1;", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;Ljava/lang/String;Ljava/util/List;)V", "getGroupType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "getRecommendations", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getTitleImage", "getActivityType", "getActivityTypeIcon", "getExpandToggleText", "getGroupTypeId", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData$GroupTypeID;", "getParkId", "getExpansionSList1", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final String activityType;

        @NotNull
        private final String activityTypeIcon;

        @NotNull
        private final String expandToggleText;

        @Nullable
        private final List<SList1> expansionSList1;

        @NotNull
        private final MustDosGroupTypeData groupType;

        @Nullable
        private final MustDosGroupTypeData.GroupTypeID groupTypeId;

        @NotNull
        private final String parkId;

        @NotNull
        private final List<UIRecommenderItem> recommendations;

        @NotNull
        private final String subtitle;

        @NotNull
        private final String title;

        @NotNull
        private final String titleImage;

        public ViewType(@NotNull MustDosGroupTypeData mustDosGroupTypeData, @NotNull List<? extends UIRecommenderItem> list, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable MustDosGroupTypeData.GroupTypeID groupTypeID, @NotNull String str7, @Nullable List<? extends SList1> list2) {
            Intrinsics.checkNotNullParameter(mustDosGroupTypeData, "groupType");
            Intrinsics.checkNotNullParameter(list, "recommendations");
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subtitle");
            Intrinsics.checkNotNullParameter(str3, "titleImage");
            Intrinsics.checkNotNullParameter(str4, "activityType");
            Intrinsics.checkNotNullParameter(str5, "activityTypeIcon");
            Intrinsics.checkNotNullParameter(str6, "expandToggleText");
            Intrinsics.checkNotNullParameter(str7, RecommenderServiceConstants.PARK_ID);
            this.groupType = mustDosGroupTypeData;
            this.recommendations = list;
            this.title = str;
            this.subtitle = str2;
            this.titleImage = str3;
            this.activityType = str4;
            this.activityTypeIcon = str5;
            this.expandToggleText = str6;
            this.groupTypeId = groupTypeID;
            this.parkId = str7;
            this.expansionSList1 = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewType copy$default(ViewType viewType, MustDosGroupTypeData mustDosGroupTypeData, List list, String str, String str2, String str3, String str4, String str5, String str6, MustDosGroupTypeData.GroupTypeID groupTypeID, String str7, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                mustDosGroupTypeData = viewType.groupType;
            }
            if ((i & 2) != 0) {
                list = viewType.recommendations;
            }
            if ((i & 4) != 0) {
                str = viewType.title;
            }
            if ((i & 8) != 0) {
                str2 = viewType.subtitle;
            }
            if ((i & 16) != 0) {
                str3 = viewType.titleImage;
            }
            if ((i & 32) != 0) {
                str4 = viewType.activityType;
            }
            if ((i & 64) != 0) {
                str5 = viewType.activityTypeIcon;
            }
            if ((i & 128) != 0) {
                str6 = viewType.expandToggleText;
            }
            if ((i & 256) != 0) {
                groupTypeID = viewType.groupTypeId;
            }
            if ((i & 512) != 0) {
                str7 = viewType.parkId;
            }
            if ((i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
                list2 = viewType.expansionSList1;
            }
            String str8 = str7;
            List list3 = list2;
            String str9 = str6;
            MustDosGroupTypeData.GroupTypeID groupTypeID2 = groupTypeID;
            String str10 = str4;
            String str11 = str5;
            String str12 = str3;
            String str13 = str;
            return viewType.copy(mustDosGroupTypeData, list, str13, str2, str12, str10, str11, str9, groupTypeID2, str8, list3);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MustDosGroupTypeData getGroupType() {
            return this.groupType;
        }

        @NotNull
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @Nullable
        public final List<SList1> component11() {
            return this.expansionSList1;
        }

        @NotNull
        public final List<UIRecommenderItem> component2() {
            return this.recommendations;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTitleImage() {
            return this.titleImage;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActivityType() {
            return this.activityType;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getActivityTypeIcon() {
            return this.activityTypeIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getExpandToggleText() {
            return this.expandToggleText;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final MustDosGroupTypeData.GroupTypeID getGroupTypeId() {
            return this.groupTypeId;
        }

        @NotNull
        public final ViewType copy(@NotNull MustDosGroupTypeData groupType, @NotNull List<? extends UIRecommenderItem> recommendations, @NotNull String title, @NotNull String subtitle, @NotNull String titleImage, @NotNull String activityType, @NotNull String activityTypeIcon, @NotNull String expandToggleText, @Nullable MustDosGroupTypeData.GroupTypeID groupTypeId, @NotNull String parkId, @Nullable List<? extends SList1> expansionSList1) {
            Intrinsics.checkNotNullParameter(groupType, "groupType");
            Intrinsics.checkNotNullParameter(recommendations, "recommendations");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(titleImage, "titleImage");
            Intrinsics.checkNotNullParameter(activityType, "activityType");
            Intrinsics.checkNotNullParameter(activityTypeIcon, "activityTypeIcon");
            Intrinsics.checkNotNullParameter(expandToggleText, "expandToggleText");
            Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
            return new ViewType(groupType, recommendations, title, subtitle, titleImage, activityType, activityTypeIcon, expandToggleText, groupTypeId, parkId, expansionSList1);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.areEqual(this.groupType, viewType.groupType) && Intrinsics.areEqual(this.recommendations, viewType.recommendations) && Intrinsics.areEqual(this.title, viewType.title) && Intrinsics.areEqual(this.subtitle, viewType.subtitle) && Intrinsics.areEqual(this.titleImage, viewType.titleImage) && Intrinsics.areEqual(this.activityType, viewType.activityType) && Intrinsics.areEqual(this.activityTypeIcon, viewType.activityTypeIcon) && Intrinsics.areEqual(this.expandToggleText, viewType.expandToggleText) && this.groupTypeId == viewType.groupTypeId && Intrinsics.areEqual(this.parkId, viewType.parkId) && Intrinsics.areEqual(this.expansionSList1, viewType.expansionSList1);
        }

        @NotNull
        public final String getActivityType() {
            return this.activityType;
        }

        @NotNull
        public final String getActivityTypeIcon() {
            return this.activityTypeIcon;
        }

        @NotNull
        public final String getExpandToggleText() {
            return this.expandToggleText;
        }

        @Nullable
        public final List<SList1> getExpansionSList1() {
            return this.expansionSList1;
        }

        @NotNull
        public final MustDosGroupTypeData getGroupType() {
            return this.groupType;
        }

        @Nullable
        public final MustDosGroupTypeData.GroupTypeID getGroupTypeId() {
            return this.groupTypeId;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final List<UIRecommenderItem> getRecommendations() {
            return this.recommendations;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitleImage() {
            return this.titleImage;
        }

        public int getViewType() {
            return 1037;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.groupType.hashCode() * 31) + this.recommendations.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.titleImage.hashCode()) * 31) + this.activityType.hashCode()) * 31) + this.activityTypeIcon.hashCode()) * 31) + this.expandToggleText.hashCode()) * 31;
            MustDosGroupTypeData.GroupTypeID groupTypeID = this.groupTypeId;
            int iHashCode2 = (((iHashCode + (groupTypeID == null ? 0 : groupTypeID.hashCode())) * 31) + this.parkId.hashCode()) * 31;
            List<SList1> list = this.expansionSList1;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ViewType;
        }

        @NotNull
        public String toString() {
            return "ViewType(groupType=" + this.groupType + ", recommendations=" + this.recommendations + ", title=" + this.title + ", subtitle=" + this.subtitle + ", titleImage=" + this.titleImage + ", activityType=" + this.activityType + ", activityTypeIcon=" + this.activityTypeIcon + ", expandToggleText=" + this.expandToggleText + ", groupTypeId=" + this.groupTypeId + ", parkId=" + this.parkId + ", expansionSList1=" + this.expansionSList1 + ")";
        }

        public /* synthetic */ ViewType(MustDosGroupTypeData mustDosGroupTypeData, List list, String str, String str2, String str3, String str4, String str5, String str6, MustDosGroupTypeData.GroupTypeID groupTypeID, String str7, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mustDosGroupTypeData, list, str, str2, str3, str4, str5, str6, groupTypeID, str7, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : list2);
        }
    }
}
