package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.model.TimeTracker;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryResponse;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerFunction;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.my_plans_ui.util.predicate.OnGoingResortsPredicate;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.u;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import com.google.common.collect.t1;
import com.google.common.collect.x0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/ItemMappingImpl;", "Lcom/disney/wdpro/my_plans_ui/util/ItemsMapping;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "myPlansConfiguration", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/my_plans_ui/model/transformer/ItineraryItemTransformerUtils;", "itineraryItemTransformerUtils", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/my_plans_ui/model/transformer/ItineraryItemTransformerUtils;Landroid/content/Context;)V", "Lcom/google/common/collect/e0;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "itineraryItems", "", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "transformItineraryItems", "(Lcom/google/common/collect/e0;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/commons/ItineraryResponse;", "itineraryResponse", "Lcom/disney/wdpro/my_plans_ui/model/TimeTracker;", "startTime", "Lcom/disney/wdpro/my_plans_ui/util/ItemsMapping$ItemsEvent;", "createMapFromItems", "(Lcom/disney/wdpro/service/model/commons/ItineraryResponse;Lcom/disney/wdpro/my_plans_ui/model/TimeTracker;)Lcom/disney/wdpro/my_plans_ui/util/ItemsMapping$ItemsEvent;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/my_plans_ui/MyPlansConfiguration;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/my_plans_ui/model/transformer/ItineraryItemTransformerUtils;", "Landroid/content/Context;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ItemMappingImpl implements ItemsMapping {

    @NotNull
    private final Context context;

    @NotNull
    private final ItineraryItemTransformerUtils itineraryItemTransformerUtils;

    @NotNull
    private final MyPlansConfiguration myPlansConfiguration;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Inject
    public ItemMappingImpl(@NotNull x xVar, @NotNull MyPlansConfiguration myPlansConfiguration, @NotNull MyPlansRepository myPlansRepository, @NotNull ItineraryItemTransformerUtils itineraryItemTransformerUtils, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansConfiguration, "myPlansConfiguration");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(itineraryItemTransformerUtils, "itineraryItemTransformerUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        this.time = xVar;
        this.myPlansConfiguration = myPlansConfiguration;
        this.myPlansRepository = myPlansRepository;
        this.itineraryItemTransformerUtils = itineraryItemTransformerUtils;
        this.context = context;
    }

    private final List<UIItineraryItem> transformItineraryItems(e0<ItineraryItem> itineraryItems) {
        ArrayList arrayListJ = n1.j(itineraryItems.k(new OnGoingResortsPredicate(this.time)).y(new ItineraryItemTransformerFunction(0, this.myPlansConfiguration.getTransformerMap())).k(u.j()).t());
        ArrayList arrayListI = n1.i();
        for (ItineraryItem itineraryItem : itineraryItems) {
            if (ItineraryType.RESORT_ITINERARY_TYPE == ItineraryType.findType(itineraryItem.getType())) {
                UIItineraryItemUtils.Companion companion = UIItineraryItemUtils.INSTANCE;
                Intrinsics.checkNotNull(itineraryItem);
                arrayListI.addAll(companion.createTruncatedResortCards(itineraryItem, this.time, this.itineraryItemTransformerUtils));
            }
        }
        arrayListJ.addAll(arrayListI);
        Intrinsics.checkNotNull(arrayListJ);
        return arrayListJ;
    }

    @Override // com.disney.wdpro.my_plans_ui.util.ItemsMapping
    @NotNull
    public ItemsMapping.ItemsEvent createMapFromItems(@NotNull ItineraryResponse itineraryResponse, @NotNull TimeTracker startTime) {
        Intrinsics.checkNotNullParameter(itineraryResponse, "itineraryResponse");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        ItemsMapping.ItemsEvent itemsEvent = new ItemsMapping.ItemsEvent();
        e0<ItineraryItem> e0VarP = e0.p(itineraryResponse.getItineraryItems());
        Intrinsics.checkNotNull(e0VarP);
        List<UIItineraryItem> listTransformItineraryItems = transformItineraryItems(e0VarP);
        UIItineraryItemUtils.Companion companion = UIItineraryItemUtils.INSTANCE;
        x0 x0VarP = t1.b(listTransformItineraryItems, companion.getGroupByStartDateFunction(this.time)).p();
        Intrinsics.checkNotNullExpressionValue(x0VarP, "asMap(...)");
        LinkedHashMap<String, List<UIItineraryItem>> itineraryItemsGroupedByDateAndSortedByType = companion.getItineraryItemsGroupedByDateAndSortedByType(this.context, this.myPlansRepository, x0VarP, this.time);
        UIItineraryResponse uIItineraryResponse = new UIItineraryResponse();
        uIItineraryResponse.setLoggedInGuestId(itineraryResponse.getLoggedInGuestId());
        uIItineraryResponse.setDestinationId(itineraryResponse.getDestinationId());
        uIItineraryResponse.setOnBoardingPartyToday(itineraryResponse.isOnBoardingPartyToday());
        uIItineraryResponse.setItems(itineraryItemsGroupedByDateAndSortedByType);
        itemsEvent.setResult(uIItineraryResponse);
        itemsEvent.setTimeTracker(startTime);
        return itemsEvent;
    }
}
