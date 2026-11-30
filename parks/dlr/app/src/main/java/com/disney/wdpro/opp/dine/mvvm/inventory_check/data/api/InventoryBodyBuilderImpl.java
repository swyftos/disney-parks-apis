package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilderImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "<init>", "()V", "buildBody", "Lcom/google/gson/JsonObject;", InventoryBodyBuilderImpl.BODY_UUIDS, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInventoryBodyBuilderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryBodyBuilderImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,23:1\n1869#2,2:24\n*S KotlinDebug\n*F\n+ 1 InventoryBodyBuilderImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilderImpl\n*L\n14#1:24,2\n*E\n"})
public final class InventoryBodyBuilderImpl implements InventoryBodyBuilder {
    public static final int $stable = 0;

    @NotNull
    private static final String BODY_UUIDS = "uuids";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilderImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "BODY_UUIDS", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryBodyBuilder
    @NotNull
    public JsonObject buildBody(@NotNull List<String> uuids) {
        Intrinsics.checkNotNullParameter(uuids, BODY_UUIDS);
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterator<T> it = uuids.iterator();
        while (it.hasNext()) {
            jsonArray.add((String) it.next());
        }
        jsonObject.add(BODY_UUIDS, jsonArray);
        return jsonObject;
    }
}
