package com.disney.wdpro.dinecheckin.walkup.search.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.dine.adapter.da.ResultsHeaderRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleHeaderRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.da.SimpleTextRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LandingMessageRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.model.PreciseLocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJY\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "", "titleHeader", "headerRestaurantsNearMe", "headerOtherLocations", "", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "searchResultListNearMe", "searchResultListOtherLocations", "noNearRestaurants", "noOtherRestaurants", "disclaimer", "", "resultsWalkUpList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWalkUpSearchResultDAModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;", "loaderMessageModel", "loadingResults", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "preciseLocationServicesRecyclerModel", "locationServices", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "landingMessageRecyclerModel", "walkUpListUnavailable", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpSearchResultsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchResultsAdapter.kt\ncom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1869#2,2:95\n1869#2,2:97\n808#2,11:99\n*S KotlinDebug\n*F\n+ 1 WalkUpSearchResultsAdapter.kt\ncom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter\n*L\n49#1:95,2\n63#1:97,2\n74#1:99,11\n*E\n"})
public final class WalkUpSearchResultsAdapter extends e<g> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalkUpSearchResultsAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @NotNull
    public final List<WalkUpSearchResultDA.Model> getWalkUpSearchResultDAModels() {
        List list = ((e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof WalkUpSearchResultDA.Model) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void loadingResults(@NotNull LoaderMessageDA.Model loaderMessageModel) {
        Intrinsics.checkNotNullParameter(loaderMessageModel, "loaderMessageModel");
        ((e) this).items.clear();
        ((e) this).items.add(loaderMessageModel);
        notifyDataSetChanged();
    }

    public final void locationServices(@NotNull PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel) {
        Intrinsics.checkNotNullParameter(preciseLocationServicesRecyclerModel, "preciseLocationServicesRecyclerModel");
        ((e) this).items.clear();
        ((e) this).items.add(preciseLocationServicesRecyclerModel);
        notifyDataSetChanged();
    }

    public final void resultsWalkUpList(@NotNull String titleHeader, @NotNull String headerRestaurantsNearMe, @NotNull String headerOtherLocations, @NotNull List<WalkUpSearchResultDA.Model> searchResultListNearMe, @NotNull List<WalkUpSearchResultDA.Model> searchResultListOtherLocations, @NotNull String noNearRestaurants, @NotNull String noOtherRestaurants, @NotNull String disclaimer) {
        Intrinsics.checkNotNullParameter(titleHeader, "titleHeader");
        Intrinsics.checkNotNullParameter(headerRestaurantsNearMe, "headerRestaurantsNearMe");
        Intrinsics.checkNotNullParameter(headerOtherLocations, "headerOtherLocations");
        Intrinsics.checkNotNullParameter(searchResultListNearMe, "searchResultListNearMe");
        Intrinsics.checkNotNullParameter(searchResultListOtherLocations, "searchResultListOtherLocations");
        Intrinsics.checkNotNullParameter(noNearRestaurants, "noNearRestaurants");
        Intrinsics.checkNotNullParameter(noOtherRestaurants, "noOtherRestaurants");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        ((e) this).items.clear();
        ((e) this).items.add(new ResultsHeaderRecyclerModel(titleHeader, true));
        ((e) this).items.add(new SimpleHeaderRecyclerModel(headerRestaurantsNearMe, true));
        List<WalkUpSearchResultDA.Model> list = searchResultListNearMe;
        if (list.isEmpty()) {
            ((e) this).items.add(new EmptyWalkUpListDA.Model(noNearRestaurants));
        } else {
            Iterator<T> it = searchResultListNearMe.iterator();
            while (it.hasNext()) {
                ((WalkUpSearchResultDA.Model) it.next()).setHeaderSection(headerRestaurantsNearMe);
            }
            ((e) this).items.addAll(list);
        }
        ((e) this).items.add(new SimpleHeaderRecyclerModel(headerOtherLocations, true));
        List<WalkUpSearchResultDA.Model> list2 = searchResultListOtherLocations;
        if (list2.isEmpty()) {
            ((e) this).items.add(new EmptyWalkUpListDA.Model(noOtherRestaurants));
        } else {
            Iterator<T> it2 = searchResultListOtherLocations.iterator();
            while (it2.hasNext()) {
                ((WalkUpSearchResultDA.Model) it2.next()).setHeaderSection(headerOtherLocations);
            }
            ((e) this).items.addAll(list2);
        }
        ((e) this).items.add(new SimpleTextRecyclerModel(disclaimer, Integer.valueOf(R.color.dine_check_in_text), Float.valueOf(12.0f), false, 8, null));
        notifyDataSetChanged();
    }

    public final void walkUpListUnavailable(@NotNull LandingMessageRecyclerModel landingMessageRecyclerModel) {
        Intrinsics.checkNotNullParameter(landingMessageRecyclerModel, "landingMessageRecyclerModel");
        ((e) this).items.clear();
        ((e) this).items.add(landingMessageRecyclerModel);
        notifyDataSetChanged();
    }
}
