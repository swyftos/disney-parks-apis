package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.ViewUtils;
import com.disney.wdpro.recommender.databinding.ItineraryRecommendationsContainerBinding;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.common.DisclaimerFooterAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.common.RecommenderRACardAdapter;
import com.disney.wdpro.recommender.ui.decorator.ClickableRecommenderDelegateDecorator;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003)*(B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewType;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;", "childAdapter", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewType;)V", "Lcom/disney/wdpro/recommender/ui/decorator/ClickableRecommenderDelegateDecorator;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$w;", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter;", "rcListAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter;", "Companion", "ItineraryRecommendationsContainerAdapterViewType", "ItineraryRecommendationsContainerAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryRecommendationsContainerAdapter implements com.disney.wdpro.commons.adapter.c<ItineraryRecommendationsContainerAdapterViewHolder, ItineraryRecommendationsContainerAdapterViewType> {
    public static final int ITINERARY_RECOMMENDATIONS_CONTAINER_VIEW_TYPE = 1034;

    @NotNull
    private final ClickableRecommenderDelegateDecorator childAdapter;

    @Inject
    public PicassoUtils picassoUtils;

    @Nullable
    private ItineraryRCListAdapter rcListAdapter;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final RecyclerView.w viewPool;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/ItineraryRecommendationsContainerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ItineraryRecommendationsContainerBinding;)V", "", "textToUse", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommendations", "", "updateSList", "(Ljava/lang/String;Ljava/util/List;)V", RecommenderServiceConstants.ITINERARY_ITEM_ID, "", "removeItineraryItem", "(Ljava/lang/String;)Z", RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID, "newItineraryItem", "replaceItineraryItem", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Z", "updateRecommendationsList", "(Ljava/util/List;)V", "", "recommendationIndex", "notifyRecommendationChanged", "(I)V", "recommendationsCount", "()I", "viewHolder", "updateTitle", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/databinding/ItineraryRecommendationsContainerBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ItineraryRecommendationsContainerBinding;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nItineraryRecommendationsContainerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryRecommendationsContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n1878#2,3:327\n1869#2:330\n1869#2,2:331\n1870#2:333\n*S KotlinDebug\n*F\n+ 1 ItineraryRecommendationsContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder\n*L\n90#1:327,3\n146#1:330\n149#1:331,2\n146#1:333\n*E\n"})
    public static final class ItineraryRecommendationsContainerAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final ItineraryRecommendationsContainerBinding binding;

        @Inject
        public RecommenderThemer recommenderThemer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItineraryRecommendationsContainerAdapterViewHolder(@NotNull ItineraryRecommendationsContainerBinding itineraryRecommendationsContainerBinding) {
            super(itineraryRecommendationsContainerBinding.getRoot());
            Intrinsics.checkNotNullParameter(itineraryRecommendationsContainerBinding, "binding");
            this.binding = itineraryRecommendationsContainerBinding;
            RecommenderComponentProvider applicationContext = itineraryRecommendationsContainerBinding.getRoot().getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
            applicationContext.getRecommenderComponent().inject(this);
        }

        private final void updateSList(String textToUse, List<UIRecommenderItem> recommendations) {
            Iterator<T> it = recommendations.iterator();
            while (it.hasNext()) {
                List sListItems = ((UIRecommenderItem) it.next()).getSListItems();
                List list = sListItems;
                if (list != null && !list.isEmpty()) {
                    Iterator it2 = sListItems.iterator();
                    while (it2.hasNext()) {
                        ((SList1.Builder) it2.next()).section(textToUse);
                    }
                }
            }
        }

        @NotNull
        public final ItineraryRecommendationsContainerBinding getBinding() {
            return this.binding;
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

        public final void notifyRecommendationChanged(int recommendationIndex) {
            ItineraryRCListAdapter adapter = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            adapter.notifyItemChanged(recommendationIndex);
        }

        public final int recommendationsCount() {
            ItineraryRCListAdapter adapter = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            return adapter.getItems().size();
        }

        public final boolean removeItineraryItem(@NotNull String itineraryItemId) {
            Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
            ItineraryRCListAdapter adapter = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            if (!adapter.removeItineraryItem(itineraryItemId)) {
                return false;
            }
            ItineraryRCListAdapter adapter2 = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            updateTitle(this, adapter2.getRecommendations());
            return true;
        }

        public final boolean replaceItineraryItem(@NotNull String oldItineraryItemId, @NotNull UIRecommenderItem newItineraryItem) {
            Intrinsics.checkNotNullParameter(oldItineraryItemId, RecommenderServiceConstants.OLD_ITINERARY_ITEM_ID);
            Intrinsics.checkNotNullParameter(newItineraryItem, "newItineraryItem");
            ItineraryRCListAdapter adapter = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            List<MADiffUtilAdapterItem> items = adapter.getItems();
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) obj;
                if ((uIRecommenderItem instanceof UIRecommenderItem) && Intrinsics.areEqual(uIRecommenderItem.getId(), oldItineraryItemId)) {
                    items.set(i, newItineraryItem);
                    ItineraryRCListAdapter adapter2 = this.binding.rvChild.getAdapter();
                    Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
                    adapter2.notifyAllChanged$recommender_lib_release();
                    return true;
                }
                i = i2;
            }
            return false;
        }

        public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
            Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
            this.recommenderThemer = recommenderThemer;
        }

        public final void updateRecommendationsList(@NotNull List<UIRecommenderItem> recommendations) {
            Intrinsics.checkNotNullParameter(recommendations, "recommendations");
            ItineraryRCListAdapter adapter = this.binding.rvChild.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter");
            adapter.updateList(recommendations);
        }

        public final void updateTitle(@Nullable ItineraryRecommendationsContainerAdapterViewHolder viewHolder, @NotNull List<UIRecommenderItem> recommendations) {
            ItineraryRecommendationsContainerBinding itineraryRecommendationsContainerBinding;
            TextView textView;
            Intrinsics.checkNotNullParameter(recommendations, "recommendations");
            int size = recommendations.size();
            if (viewHolder == null || (itineraryRecommendationsContainerBinding = viewHolder.binding) == null || (textView = itineraryRecommendationsContainerBinding.recommendationsContainerTitleText) == null || textView.getVisibility() != 0) {
                return;
            }
            TextView textView2 = viewHolder.binding.recommendationsContainerTitleText;
            textView2.setText(size > 1 ? getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationMultipleHeader, MapsKt.mapOf(TuplesKt.to("count", Integer.valueOf(recommendations.size())))) : getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationSingleHeader));
            updateSList(getRecommenderThemer().getString(MerlinStringType.ItineraryAnalyticsRecommendationSection), recommendations);
            viewHolder.binding.recommendationsAccessibilityView.setContentDescription(size > 1 ? getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationMultipleHeaderAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", textView2.getText().toString()), TuplesKt.to("count", String.valueOf(size))})) : getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationSingleHeaderAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", textView2.getText().toString()), TuplesKt.to("count", String.valueOf(size))})));
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0001H\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0001H\u0016J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010#\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u001bHÖ\u0001J\t\u0010&\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "recommendations", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "clickActionsHandler", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "getRecommendations", "()Ljava/util/List;", "setRecommendations", "(Ljava/util/List;)V", "getClickActionsHandler", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "setClickActionsHandler", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "component1", "component2", "copy", "equals", "", "hashCode", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class ItineraryRecommendationsContainerAdapterViewType implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @Nullable
        private RecommenderItemActions clickActionsHandler;

        @NotNull
        private List<UIRecommenderItem> recommendations;

        @Nullable
        private String subtitle;

        @Nullable
        private String title;

        /* JADX WARN: Multi-variable type inference failed */
        public ItineraryRecommendationsContainerAdapterViewType() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItineraryRecommendationsContainerAdapterViewType copy$default(ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType, List list, RecommenderItemActions recommenderItemActions, int i, Object obj) {
            if ((i & 1) != 0) {
                list = itineraryRecommendationsContainerAdapterViewType.recommendations;
            }
            if ((i & 2) != 0) {
                recommenderItemActions = itineraryRecommendationsContainerAdapterViewType.clickActionsHandler;
            }
            return itineraryRecommendationsContainerAdapterViewType.copy(list, recommenderItemActions);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        public final List<UIRecommenderItem> component1() {
            return this.recommendations;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RecommenderItemActions getClickActionsHandler() {
            return this.clickActionsHandler;
        }

        @NotNull
        public final ItineraryRecommendationsContainerAdapterViewType copy(@NotNull List<UIRecommenderItem> recommendations, @Nullable RecommenderItemActions clickActionsHandler) {
            Intrinsics.checkNotNullParameter(recommendations, "recommendations");
            return new ItineraryRecommendationsContainerAdapterViewType(recommendations, clickActionsHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryRecommendationsContainerAdapterViewType)) {
                return false;
            }
            ItineraryRecommendationsContainerAdapterViewType itineraryRecommendationsContainerAdapterViewType = (ItineraryRecommendationsContainerAdapterViewType) other;
            return Intrinsics.areEqual(this.recommendations, itineraryRecommendationsContainerAdapterViewType.recommendations) && Intrinsics.areEqual(this.clickActionsHandler, itineraryRecommendationsContainerAdapterViewType.clickActionsHandler);
        }

        @Nullable
        public final RecommenderItemActions getClickActionsHandler() {
            return this.clickActionsHandler;
        }

        @NotNull
        public final List<UIRecommenderItem> getRecommendations() {
            return this.recommendations;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return ItineraryRecommendationsContainerAdapter.ITINERARY_RECOMMENDATIONS_CONTAINER_VIEW_TYPE;
        }

        public int hashCode() {
            int iHashCode = this.recommendations.hashCode() * 31;
            RecommenderItemActions recommenderItemActions = this.clickActionsHandler;
            return iHashCode + (recommenderItemActions == null ? 0 : recommenderItemActions.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof ItineraryRecommendationsContainerAdapterViewType;
        }

        public final void setClickActionsHandler(@Nullable RecommenderItemActions recommenderItemActions) {
            this.clickActionsHandler = recommenderItemActions;
        }

        public final void setRecommendations(@NotNull List<UIRecommenderItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.recommendations = list;
        }

        public final void setSubtitle(@Nullable String str) {
            this.subtitle = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public String toString() {
            return "ItineraryRecommendationsContainerAdapterViewType(recommendations=" + this.recommendations + ", clickActionsHandler=" + this.clickActionsHandler + ")";
        }

        public ItineraryRecommendationsContainerAdapterViewType(@NotNull List<UIRecommenderItem> list, @Nullable RecommenderItemActions recommenderItemActions) {
            Intrinsics.checkNotNullParameter(list, "recommendations");
            this.recommendations = list;
            this.clickActionsHandler = recommenderItemActions;
        }

        public /* synthetic */ ItineraryRecommendationsContainerAdapterViewType(List list, RecommenderItemActions recommenderItemActions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? null : recommenderItemActions);
        }
    }

    public ItineraryRecommendationsContainerAdapter(@NotNull Context context, @NotNull ClickableRecommenderDelegateDecorator clickableRecommenderDelegateDecorator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickableRecommenderDelegateDecorator, "childAdapter");
        this.childAdapter = clickableRecommenderDelegateDecorator;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.viewPool = new RecyclerView.w();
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

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public ItineraryRecommendationsContainerAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItineraryRecommendationsContainerBinding itineraryRecommendationsContainerBindingInflate = ItineraryRecommendationsContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itineraryRecommendationsContainerBindingInflate, "inflate(...)");
        return new ItineraryRecommendationsContainerAdapterViewHolder(itineraryRecommendationsContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull final ItineraryRecommendationsContainerAdapterViewHolder holder, @NotNull ItineraryRecommendationsContainerAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryRecommendationsContainerBinding binding = holder.getBinding();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(binding.rvChild.getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount(1);
        RecyclerView recyclerView = binding.rvChild;
        recyclerView.setLayoutManager(linearLayoutManager);
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<UIRecommenderItem> recommendations = item.getRecommendations();
        RecommenderItemActions clickActionsHandler = item.getClickActionsHandler();
        Pair pair = TuplesKt.to(5009, this.childAdapter);
        Context context2 = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ItineraryRCListAdapter itineraryRCListAdapter = new ItineraryRCListAdapter(context, recommendations, clickActionsHandler, MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to(1038, new DisclaimerFooterAdapter(context2)), TuplesKt.to(Integer.valueOf(RecommenderAdapterViewTypes.RECOMMENDED_ACTIVITY_CARD_VIEW_TYPE), new RecommenderRACardAdapter())}));
        this.rcListAdapter = itineraryRCListAdapter;
        recyclerView.setAdapter(itineraryRCListAdapter);
        recyclerView.setRecycledViewPool(this.viewPool);
        if (item.getTitle() != null && item.getSubtitle() != null) {
            binding.mustDosContainerTitle.setVisibility(0);
            binding.mustDosContainerSubtitle.setVisibility(0);
            binding.recommendationsContainerTitleText.setVisibility(8);
            binding.mustDosContainerTitle.setText(item.getTitle());
            binding.mustDosContainerSubtitle.setText(item.getSubtitle());
            LinearLayout linearLayout = binding.recommendationsAccessibilityView;
            String title = item.getTitle();
            if (title == null) {
                title = "";
            }
            String subtitle = item.getSubtitle();
            linearLayout.setContentDescription(title + ", " + (subtitle != null ? subtitle : ""));
        } else {
            binding.mustDosContainerTitle.setVisibility(8);
            binding.mustDosContainerSubtitle.setVisibility(8);
            binding.recommendationsContainerTitleText.setVisibility(0);
            holder.updateTitle(holder, item.getRecommendations());
        }
        String imageUrl = getRecommenderThemer().getImageUrl(getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationBackgroundImage));
        PicassoUtils picassoUtils = getPicassoUtils();
        LottieAnimationView lottieAnimationView = holder.getBinding().recommendationsContainerBackgroundImage;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "recommendationsContainerBackgroundImage");
        picassoUtils.loadImage(imageUrl, lottieAnimationView, new com.squareup.picasso.e() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryRecommendationsContainerAdapter$onBindViewHolder$1$2
            public void onError(Exception e) {
            }

            public void onSuccess() {
                final Drawable drawable = holder.getBinding().recommendationsContainerBackgroundImage.getDrawable();
                if (drawable == null) {
                    return;
                }
                final LottieAnimationView lottieAnimationView2 = holder.getBinding().recommendationsContainerBackgroundImage;
                final ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder = holder;
                lottieAnimationView2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryRecommendationsContainerAdapter$onBindViewHolder$1$2$onSuccess$$inlined$afterMeasured$1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        if (lottieAnimationView2.getMeasuredWidth() <= 0 || lottieAnimationView2.getMeasuredHeight() <= 0) {
                            if (ViewUtils.isVisible(lottieAnimationView2)) {
                                return;
                            }
                            lottieAnimationView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            return;
                        }
                        lottieAnimationView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                        float fCoerceAtLeast = RangesKt.coerceAtLeast(itineraryRecommendationsContainerAdapterViewHolder.getBinding().getRoot().getMeasuredWidth() / drawable.getIntrinsicWidth(), itineraryRecommendationsContainerAdapterViewHolder.getBinding().getRoot().getMeasuredHeight() / drawable.getIntrinsicHeight());
                        Matrix matrix = new Matrix();
                        if (fCoerceAtLeast > 0.0d) {
                            matrix.postScale(fCoerceAtLeast, fCoerceAtLeast);
                            itineraryRecommendationsContainerAdapterViewHolder.getBinding().recommendationsContainerBackgroundImage.setImageMatrix(matrix);
                        }
                    }
                });
            }
        });
    }
}
