package com.disney.wdpro.recommender.ui.itinerary.genie_plus;

import android.content.Context;
import android.graphics.Outline;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickType;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.databinding.ItineraryGeniePlusReminderCardBinding;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002)*B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0014\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "recommenderItemActions", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;", "", "ctaLabel", "Lcom/disney/wdpro/support/dashboard/Action;", "ctaAction", "Lkotlin/Function0;", "", "analyticsAction", "configureCta", "(Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Action;Lkotlin/jvm/functions/Function0;)V", "onReminderTapped", "(Lcom/disney/wdpro/support/dashboard/Action;)V", "Landroidx/cardview/widget/CardView;", "cardView", "addCardCorners", "(Landroidx/cardview/widget/CardView;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewType;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "ViewType", "ViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class RecommenderGeniePlusReminderPreArrivalAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, ViewType> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final RecommenderItemActions recommenderItemActions;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryGeniePlusReminderCardBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryGeniePlusReminderCardBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ItineraryGeniePlusReminderCardBinding itineraryGeniePlusReminderCardBinding) {
            super(itineraryGeniePlusReminderCardBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryGeniePlusReminderCardBinding, "binding");
            this.binding = itineraryGeniePlusReminderCardBinding;
        }

        @NotNull
        public final ItineraryGeniePlusReminderCardBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u001a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0014HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR%\u0010\u0004\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter$ViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "reminderItem", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "cardClickTypeListener", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "", "trackingContent", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "<init>", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;)V", "getReminderItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getCardClickTypeListener", "()Lkotlin/jvm/functions/Function2;", "getTrackingContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$ReminderCardTrackingContent;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> cardClickTypeListener;

        @NotNull
        private final UIRecommenderItem reminderItem;

        @Nullable
        private final RecommenderTrackingContent.ReminderCardTrackingContent trackingContent;

        /* JADX WARN: Multi-variable type inference failed */
        public ViewType(@NotNull UIRecommenderItem uIRecommenderItem, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2, @Nullable RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent) {
            Intrinsics.checkNotNullParameter(uIRecommenderItem, "reminderItem");
            Intrinsics.checkNotNullParameter(function2, "cardClickTypeListener");
            this.reminderItem = uIRecommenderItem;
            this.cardClickTypeListener = function2;
            this.trackingContent = reminderCardTrackingContent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewType copy$default(ViewType viewType, UIRecommenderItem uIRecommenderItem, Function2 function2, RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent, int i, Object obj) {
            if ((i & 1) != 0) {
                uIRecommenderItem = viewType.reminderItem;
            }
            if ((i & 2) != 0) {
                function2 = viewType.cardClickTypeListener;
            }
            if ((i & 4) != 0) {
                reminderCardTrackingContent = viewType.trackingContent;
            }
            return viewType.copy(uIRecommenderItem, function2, reminderCardTrackingContent);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.reminderItem, ((ViewType) other).reminderItem);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIRecommenderItem getReminderItem() {
            return this.reminderItem;
        }

        @NotNull
        public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component2() {
            return this.cardClickTypeListener;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RecommenderTrackingContent.ReminderCardTrackingContent getTrackingContent() {
            return this.trackingContent;
        }

        @NotNull
        public final ViewType copy(@NotNull UIRecommenderItem reminderItem, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> cardClickTypeListener, @Nullable RecommenderTrackingContent.ReminderCardTrackingContent trackingContent) {
            Intrinsics.checkNotNullParameter(reminderItem, "reminderItem");
            Intrinsics.checkNotNullParameter(cardClickTypeListener, "cardClickTypeListener");
            return new ViewType(reminderItem, cardClickTypeListener, trackingContent);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewType)) {
                return false;
            }
            ViewType viewType = (ViewType) other;
            return Intrinsics.areEqual(this.reminderItem, viewType.reminderItem) && Intrinsics.areEqual(this.cardClickTypeListener, viewType.cardClickTypeListener) && Intrinsics.areEqual(this.trackingContent, viewType.trackingContent);
        }

        @NotNull
        public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getCardClickTypeListener() {
            return this.cardClickTypeListener;
        }

        @NotNull
        public final UIRecommenderItem getReminderItem() {
            return this.reminderItem;
        }

        @Nullable
        public final RecommenderTrackingContent.ReminderCardTrackingContent getTrackingContent() {
            return this.trackingContent;
        }

        public int getViewType() {
            return RecommenderAdapterViewTypes.ITINERARY_GENIE_PLUS_REMINDER_CARD_VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = ((this.reminderItem.hashCode() * 31) + this.cardClickTypeListener.hashCode()) * 31;
            RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContent = this.trackingContent;
            return iHashCode + (reminderCardTrackingContent == null ? 0 : reminderCardTrackingContent.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof ViewType) && Intrinsics.areEqual(this.reminderItem.getId(), ((ViewType) other).reminderItem.getId());
        }

        @NotNull
        public String toString() {
            return "ViewType(reminderItem=" + this.reminderItem + ", cardClickTypeListener=" + this.cardClickTypeListener + ", trackingContent=" + this.trackingContent + ")";
        }
    }

    public RecommenderGeniePlusReminderPreArrivalAdapter(@NotNull Context context, @NotNull RecommenderItemActions recommenderItemActions, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderItemActions, "recommenderItemActions");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.context = context;
        this.recommenderItemActions = recommenderItemActions;
        this.rendererFactory = mAAssetTypeRendererFactory;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    private final void addCardCorners(final CardView cardView) {
        final float dimension = cardView.getContext().getResources().getDimension(R.dimen.recommender_itinerary_item_card_corner);
        cardView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderPreArrivalAdapter$addCardCorners$1$outlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, cardView.getWidth() + ((int) dimension), cardView.getHeight(), dimension);
                }
            }
        });
        cardView.setClipToOutline(true);
    }

    private final void configureCta(ItineraryGeniePlusReminderCardBinding itineraryGeniePlusReminderCardBinding, String str, final Action action, final Function0<Unit> function0) {
        if (StringsKt.isBlank(str) || str.length() == 0) {
            itineraryGeniePlusReminderCardBinding.gpReminderBtn.setVisibility(8);
            return;
        }
        itineraryGeniePlusReminderCardBinding.gpReminderBtn.setVisibility(0);
        itineraryGeniePlusReminderCardBinding.gpReminderBtn.setText(str);
        HyperionButton hyperionButton = itineraryGeniePlusReminderCardBinding.gpReminderBtn;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "gpReminderBtn");
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.genie_plus.d
            public final Object invoke() {
                return RecommenderGeniePlusReminderPreArrivalAdapter.configureCta$lambda$0(function0, this, action);
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCta$lambda$0(Function0 function0, RecommenderGeniePlusReminderPreArrivalAdapter recommenderGeniePlusReminderPreArrivalAdapter, Action action) {
        function0.invoke();
        recommenderGeniePlusReminderPreArrivalAdapter.onReminderTapped(action);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$1(RecommenderGeniePlusReminderPreArrivalAdapter recommenderGeniePlusReminderPreArrivalAdapter, ViewType viewType) {
        RecommenderItemActions.displayTopSubMenu$default(recommenderGeniePlusReminderPreArrivalAdapter.recommenderItemActions, viewType.getReminderItem(), "REMOVE_GENIE_REMINDER", null, false, 8, null);
        viewType.getCardClickTypeListener().invoke(viewType.getTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.ADDITIONAL_CTA, "Ellipsis"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$2(ViewType viewType, UIRecommenderItem uIRecommenderItem) {
        Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> cardClickTypeListener = viewType.getCardClickTypeListener();
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent = viewType.getTrackingContent();
        RecommenderAnalyticsCardClickType recommenderAnalyticsCardClickType = RecommenderAnalyticsCardClickType.PRIMARY_CTA;
        String primaryCTALabel = uIRecommenderItem.getPrimaryCTALabel();
        if (primaryCTALabel == null) {
            primaryCTALabel = "";
        }
        cardClickTypeListener.invoke(trackingContent, new RecommenderAnalyticsCardClickTypeInfo(recommenderAnalyticsCardClickType, primaryCTALabel));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$3(ViewType viewType, RecommenderGeniePlusReminderPreArrivalAdapter recommenderGeniePlusReminderPreArrivalAdapter, Action action) {
        viewType.getCardClickTypeListener().invoke(viewType.getTrackingContent(), new RecommenderAnalyticsCardClickTypeInfo(RecommenderAnalyticsCardClickType.CONTENT, ""));
        recommenderGeniePlusReminderPreArrivalAdapter.onReminderTapped(action);
        return Unit.INSTANCE;
    }

    private final void onReminderTapped(Action ctaAction) {
        if (ctaAction instanceof Action.MethodCall) {
            ((Action.MethodCall) ctaAction).getMethod().invoke();
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryGeniePlusReminderCardBinding itineraryGeniePlusReminderCardBindingInflate = ItineraryGeniePlusReminderCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryGeniePlusReminderCardBindingInflate, "inflate(...)");
        return new ViewHolder(itineraryGeniePlusReminderCardBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull final ViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryGeniePlusReminderCardBinding binding = holder.getBinding();
        final UIRecommenderItem reminderItem = item.getReminderItem();
        MAAssetType thumbnail = reminderItem.getThumbnail();
        if (thumbnail != null) {
            binding.itineraryReminderImage.configure(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            binding.itineraryReminderImage.drawAsset(thumbnail);
        }
        TextView textView = binding.reminderActivityTypeIcon;
        String avatarURL = reminderItem.getAvatarURL();
        textView.setText(avatarURL != null ? StringExtensionsKt.fromHtml(avatarURL) : null);
        binding.reminderActivityTypeTitle.setText(reminderItem.getActivityType());
        binding.itineraryReminderTitle.setText(reminderItem.getName());
        binding.itineraryReminderStatusDescriptionText.setText(reminderItem.getStatusDescription());
        TextView textView2 = binding.reminderSubmenuLink;
        Intrinsics.checkNotNullExpressionValue(textView2, "reminderSubmenuLink");
        ViewExtensionsKt.setOnDebouncedClickListener$default(textView2, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.genie_plus.e
            public final Object invoke() {
                return RecommenderGeniePlusReminderPreArrivalAdapter.onBindViewHolder$lambda$0$1(this.a, item);
            }
        }, 1, (Object) null);
        CardView cardView = binding.reminderContainerCardView;
        Intrinsics.checkNotNullExpressionValue(cardView, "reminderContainerCardView");
        addCardCorners(cardView);
        final Action primaryCTAAction = reminderItem.getPrimaryCTAAction();
        String primaryCTALabel = reminderItem.getPrimaryCTALabel();
        Function0<Unit> function0 = new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.genie_plus.f
            public final Object invoke() {
                return RecommenderGeniePlusReminderPreArrivalAdapter.onBindViewHolder$lambda$0$2(item, reminderItem);
            }
        };
        if (primaryCTALabel != null && primaryCTAAction != null) {
            CardView root = holder.getBinding().getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionsKt.setOnDebouncedClickListener$default(root, 0, new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.genie_plus.g
                public final Object invoke() {
                    return RecommenderGeniePlusReminderPreArrivalAdapter.onBindViewHolder$lambda$0$3(item, this, primaryCTAAction);
                }
            }, 1, (Object) null);
            configureCta(binding, primaryCTALabel, primaryCTAAction, function0);
            return;
        }
        holder.getBinding().getRoot().setOnClickListener(null);
        binding.gpReminderBtn.setOnClickListener(null);
    }
}
