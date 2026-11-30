package com.disney.wdpro.recommender.ui.itinerary;

import android.content.Context;
import com.disney.wdpro.dinecheckin.ext.ListExtKt;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.common.DisclaimerFooterAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderRACardAdapter;
import com.disney.wdpro.recommender.ui.interfaces.RecommenderItemActions;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import javax.inject.Inject;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010$\u001a\u0004\b2\u0010&\"\u0004\b3\u0010\u0011R\u0016\u00104\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Landroid/content/Context;", "context", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommendations", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "clickActionsHandler", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;Ljava/util/Map;)V", "", "buildList", "(Ljava/util/List;)V", "", "items", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "buildDisclaimerFooterItem", "(Ljava/util/List;)Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "newRecommendations", "updateList", "notifyAllChanged$recommender_lib_release", "()V", "notifyAllChanged", "", RecommenderServiceConstants.ITINERARY_ITEM_ID, "", "removeItineraryItem", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/List;", "getRecommendations", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "getClickActionsHandler", "()Lcom/disney/wdpro/recommender/ui/interfaces/RecommenderItemActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getItems", "setItems", "disclaimerFooterViewType", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter$ViewType;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryRecommendationsContainerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryRecommendationsContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n1878#2,3:327\n1869#2,2:330\n*S KotlinDebug\n*F\n+ 1 ItineraryRecommendationsContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter\n*L\n265#1:327,3\n273#1:330,2\n*E\n"})
public final class ItineraryRCListAdapter extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;

    @Nullable
    private final RecommenderItemActions clickActionsHandler;

    @NotNull
    private final Context context;
    private DisclaimerFooterAdapter.ViewType disclaimerFooterViewType;

    @NotNull
    private List<MADiffUtilAdapterItem> items;

    @NotNull
    private final List<UIRecommenderItem> recommendations;

    @Inject
    public RecommenderThemer recommenderThemer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryRCListAdapter(@NotNull Context context, @NotNull List<UIRecommenderItem> list, @Nullable RecommenderItemActions recommenderItemActions, @NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (androidx.recyclerview.widget.h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "recommendations");
        Intrinsics.checkNotNullParameter(map, "delegateAdapters");
        this.context = context;
        this.recommendations = list;
        this.clickActionsHandler = recommenderItemActions;
        this.items = new ArrayList();
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        buildList(list);
        notifyAllChanged$recommender_lib_release();
    }

    private final DisclaimerFooterAdapter.ViewType buildDisclaimerFooterItem(List<? extends UIRecommenderItem> items) {
        DisclaimerFooterAdapter.ViewType viewType = new DisclaimerFooterAdapter.ViewType(items.size() > 1 ? getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterText) : getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterSingularText));
        this.disclaimerFooterViewType = viewType;
        return viewType;
    }

    private final void buildList(List<UIRecommenderItem> recommendations) {
        this.items.clear();
        List<UIRecommenderItem> list = recommendations;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((UIRecommenderItem) obj).setCardAccessibilityLabel(getRecommenderThemer().getString(MerlinStringType.ItineraryRecommendationPlanAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("count", Integer.valueOf(recommendations.size()))})));
            i = i2;
        }
        DisclaimerFooterAdapter.ViewType viewTypeBuildDisclaimerFooterItem = buildDisclaimerFooterItem(recommendations);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MADiffUtilAdapterItem mADiffUtilAdapterItem = (UIRecommenderItem) it.next();
            if (Intrinsics.areEqual(mADiffUtilAdapterItem.getItemType(), ItineraryItem.ItemType.RECOMMENDED_ACTIVITIES.getValue())) {
                this.items.add(new RecommenderRACardAdapter.ViewType(mADiffUtilAdapterItem, this.clickActionsHandler));
            } else {
                this.items.add(mADiffUtilAdapterItem);
            }
        }
        this.items.add(viewTypeBuildDisclaimerFooterItem);
    }

    @Nullable
    public final RecommenderItemActions getClickActionsHandler() {
        return this.clickActionsHandler;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getItems() {
        return this.items;
    }

    @NotNull
    public final List<UIRecommenderItem> getRecommendations() {
        return this.recommendations;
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

    public final synchronized void notifyAllChanged$recommender_lib_release() {
        submitList(CollectionsKt.toList(this.items));
    }

    public final boolean removeItineraryItem(@NotNull String itineraryItemId) {
        Intrinsics.checkNotNullParameter(itineraryItemId, RecommenderServiceConstants.ITINERARY_ITEM_ID);
        ListIterator<MADiffUtilAdapterItem> listIterator = this.items.listIterator();
        boolean z = false;
        while (listIterator.hasNext()) {
            UIRecommenderItem uIRecommenderItem = (MADiffUtilAdapterItem) listIterator.next();
            if (((uIRecommenderItem instanceof UIRecommenderItem) && Intrinsics.areEqual(uIRecommenderItem.getId(), itineraryItemId)) || ((uIRecommenderItem instanceof RecommenderRACardAdapter.ViewType) && Intrinsics.areEqual(((RecommenderRACardAdapter.ViewType) uIRecommenderItem).getRaCardItem().getId(), itineraryItemId))) {
                listIterator.remove();
                List<MADiffUtilAdapterItem> list = this.items;
                DisclaimerFooterAdapter.ViewType viewType = this.disclaimerFooterViewType;
                if (viewType == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disclaimerFooterViewType");
                    viewType = null;
                }
                if (ListExtKt.containsOnly(list, CollectionsKt.listOf(viewType))) {
                    z = true;
                }
                if (!z) {
                    notifyAllChanged$recommender_lib_release();
                    return true;
                }
            }
        }
        if (!z) {
            return false;
        }
        this.items.clear();
        notifyAllChanged$recommender_lib_release();
        return true;
    }

    public final void setItems(@NotNull List<MADiffUtilAdapterItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void updateList(@NotNull List<UIRecommenderItem> newRecommendations) {
        Intrinsics.checkNotNullParameter(newRecommendations, "newRecommendations");
        buildList(newRecommendations);
        notifyAllChanged$recommender_lib_release();
    }

    public /* synthetic */ ItineraryRCListAdapter(Context context, List list, RecommenderItemActions recommenderItemActions, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? null : recommenderItemActions, map);
    }
}
