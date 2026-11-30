package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ResAsset implements Serializable {

    @SerializedName("id")
    private String id;

    @SerializedName("product")
    private Product product;

    @SerializedName(OnBoardMetricsAnalyticsConstants.SHIP)
    private ResShip ship;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return this.product;
    }

    public void setResShip(ResShip ship) {
        this.ship = ship;
    }

    public ResShip getResShip() {
        return this.ship;
    }
}
