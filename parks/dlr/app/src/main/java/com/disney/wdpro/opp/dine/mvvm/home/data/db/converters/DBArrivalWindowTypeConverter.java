package com.disney.wdpro.opp.dine.mvvm.home.data.db.converters;

import com.disney.wdpro.fnb.commons.shared.a;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/converters/DBArrivalWindowTypeConverter;", "Lcom/disney/wdpro/fnb/commons/shared/a;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;", "itemList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fromDBArrivalWindowItemListToString", "(Ljava/util/List;)Ljava/lang/String;", "joinedItemList", "toDBArrivalWindowItemListFromString", "(Ljava/lang/String;)Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class DBArrivalWindowTypeConverter extends a {
    public static final int $stable = a.$stable;

    @NotNull
    public final String fromDBArrivalWindowItemListToString(@NotNull List<DBArrivalWindow> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Gson gson = getGson();
        String json = gson == null ? gson.toJson(itemList) : GsonInstrumentation.toJson(gson, itemList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final List<DBArrivalWindow> toDBArrivalWindowItemListFromString(@NotNull String joinedItemList) {
        Intrinsics.checkNotNullParameter(joinedItemList, "joinedItemList");
        Gson gson = getGson();
        Object objFromJson = gson == null ? gson.fromJson(joinedItemList, DBArrivalWindow[].class) : GsonInstrumentation.fromJson(gson, joinedItemList, DBArrivalWindow[].class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return ArraysKt.toList((Object[]) objFromJson);
    }
}
