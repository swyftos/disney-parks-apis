package com.go.disney.disneycruise.athome.database.reservations.entities;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Product;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SailingAssetEntity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/entities/SailingAssetEntity;", "", AnalyticsConstants.EVENT_ID, "", "product", "Lcom/go/disney/disneycruise/athome/model/reservation/Product;", OnBoardMetricsAnalyticsConstants.SHIP, "Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/athome/model/reservation/Product;Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;)V", "getId", "()Ljava/lang/String;", "getProduct", "()Lcom/go/disney/disneycruise/athome/model/reservation/Product;", "getShip", "()Lcom/go/disney/disneycruise/athome/model/reservation/ResShip;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class SailingAssetEntity {
    public static final int $stable = 8;
    private final String id;
    private final Product product;
    private final ResShip ship;

    public static /* synthetic */ SailingAssetEntity copy$default(SailingAssetEntity sailingAssetEntity, String str, Product product, ResShip resShip, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sailingAssetEntity.id;
        }
        if ((i & 2) != 0) {
            product = sailingAssetEntity.product;
        }
        if ((i & 4) != 0) {
            resShip = sailingAssetEntity.ship;
        }
        return sailingAssetEntity.copy(str, product, resShip);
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

    public final SailingAssetEntity copy(String id, Product product, ResShip ship) {
        return new SailingAssetEntity(id, product, ship);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SailingAssetEntity)) {
            return false;
        }
        SailingAssetEntity sailingAssetEntity = (SailingAssetEntity) other;
        return Intrinsics.areEqual(this.id, sailingAssetEntity.id) && Intrinsics.areEqual(this.product, sailingAssetEntity.product) && Intrinsics.areEqual(this.ship, sailingAssetEntity.ship);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Product product = this.product;
        int iHashCode2 = (iHashCode + (product == null ? 0 : product.hashCode())) * 31;
        ResShip resShip = this.ship;
        return iHashCode2 + (resShip != null ? resShip.hashCode() : 0);
    }

    public String toString() {
        return "SailingAssetEntity(id=" + this.id + ", product=" + this.product + ", ship=" + this.ship + ")";
    }

    public SailingAssetEntity(String str, Product product, ResShip resShip) {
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
}
