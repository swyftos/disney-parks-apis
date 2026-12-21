package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Product;
import com.go.disney.disneycruise.athome.model.reservation.ResAsset;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResAssetEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResAssetEntity;", "", AnalyticsConstants.EVENT_ID, "", "product", "Lcom/go/disney/disneycruise/athome/model/reservation/Product;", OnBoardMetricsAnalyticsConstants.SHIP, "Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/Product;Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;)V", "getId", "()Ljava/lang/String;", "getProduct", "()Lcom/go/disney/disneycruise/athome/model/reservation/Product;", "getShip", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "toResAsset", "Lcom/go/disney/disneycruise/athome/model/reservation/ResAsset;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class ResAssetEntity {
    private final String id;
    private final Product product;
    private final ResShip ship;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ResAssetEntity copy$default(ResAssetEntity resAssetEntity, String str, Product product, ResShip resShip, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resAssetEntity.id;
        }
        if ((i & 2) != 0) {
            product = resAssetEntity.product;
        }
        if ((i & 4) != 0) {
            resShip = resAssetEntity.ship;
        }
        return resAssetEntity.copy(str, product, resShip);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResShip getShip() {
        return this.ship;
    }

    public final ResAssetEntity copy(String id, Product product, ResShip ship) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        return new ResAssetEntity(id, product, ship);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResAssetEntity)) {
            return false;
        }
        ResAssetEntity resAssetEntity = (ResAssetEntity) other;
        return Intrinsics.areEqual(this.id, resAssetEntity.id) && Intrinsics.areEqual(this.product, resAssetEntity.product) && Intrinsics.areEqual(this.ship, resAssetEntity.ship);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Product product = this.product;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        ResShip resShip = this.ship;
        return iHashCode2 + (resShip != null ? resShip.hashCode() : 0);
    }

    public String toString() {
        return "ResAssetEntity(id=" + this.id + ", product=" + this.product + ", ship=" + this.ship + ")";
    }

    public ResAssetEntity(String str, Product product, ResShip resShip) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
        this.id = str;
        this.product = product;
        this.ship = resShip;
    }

    public final String getId() {
        return this.id;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final ResShip getShip() {
        return this.ship;
    }

    public final ResAsset toResAsset() {
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, this), ResAsset.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ResAsset) objFromJson;
    }

    /* JADX INFO: compiled from: ResAssetEntity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResAssetEntity$Companion;", "", "<init>", "()V", "fromResAsset", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResAssetEntity;", "resAsset", "Lcom/go/disney/disneycruise/athome/model/reservation/ResAsset;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ResAssetEntity fromResAsset(ResAsset resAsset) {
            Intrinsics.checkNotNullParameter(resAsset, "resAsset");
            Gson gson = new Gson();
            Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, resAsset), ResAssetEntity.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (ResAssetEntity) objFromJson;
        }
    }
}
