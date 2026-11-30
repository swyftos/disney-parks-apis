package com.disney.wdpro.recommender.ui.itinerary;

import android.annotation.SuppressLint;
import android.content.Context;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u0011¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Landroid/content/Context;", "context", "", "title", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "mustDos", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "", "buildList", "(Ljava/util/List;)V", "notifyAllChanged$recommender_lib_release", "()V", "notifyAllChanged", "collapse", "expand", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "", "collapsed", "Z", "collapsedStateMaxItems", "I", "getCollapsedStateMaxItems", "()I", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryMustDosContainerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryMustDosContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n1878#2,3:272\n*S KotlinDebug\n*F\n+ 1 ItineraryMustDosContainerAdapter.kt\ncom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter\n*L\n239#1:272,3\n*E\n"})
public final class ItineraryMustDosListAdapter extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;
    private boolean collapsed;
    private final int collapsedStateMaxItems;

    @NotNull
    private final Context context;

    @NotNull
    private List<MADiffUtilAdapterItem> items;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryMustDosListAdapter(@NotNull Context context, @NotNull String str, @NotNull List<? extends UIRecommenderItem> list, @NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (androidx.recyclerview.widget.h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(list, "mustDos");
        Intrinsics.checkNotNullParameter(map, "delegateAdapters");
        this.context = context;
        this.title = str;
        this.collapsed = true;
        this.items = new ArrayList();
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.collapsedStateMaxItems = getRecommenderThemer().getInt(MerlinIntType.ItineraryMustDosCollapsedListMaxItems);
        buildList(list);
    }

    private final void buildList(List<? extends UIRecommenderItem> mustDos) {
        this.items.clear();
        int i = 0;
        for (Object obj : mustDos) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((UIRecommenderItem) obj).setCardAccessibilityLabel(getRecommenderThemer().getString(MerlinStringType.ItineraryMustDoRecommendationAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("count", Integer.valueOf(mustDos.size()))})));
            i = i2;
        }
        this.items.addAll(mustDos);
        notifyAllChanged$recommender_lib_release();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void collapse() {
        this.collapsed = true;
        notifyAllChanged$recommender_lib_release();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void expand() {
        this.collapsed = false;
        notifyAllChanged$recommender_lib_release();
    }

    public final int getCollapsedStateMaxItems() {
        return this.collapsedStateMaxItems;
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
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final synchronized void notifyAllChanged$recommender_lib_release() {
        try {
            int size = this.items.size();
            if (this.collapsed) {
                size = Math.min(size, this.collapsedStateMaxItems);
            }
            if (size > 0) {
                submitList(this.items.subList(0, size));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setItems(@NotNull List<MADiffUtilAdapterItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public /* synthetic */ ItineraryMustDosListAdapter(Context context, String str, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, map);
    }
}
