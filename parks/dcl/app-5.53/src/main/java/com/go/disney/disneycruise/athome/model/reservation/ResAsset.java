package com.go.disney.disneycruise.athome.model.reservation;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ResAsset implements Serializable {

    @SerializedName(AnalyticsConstants.EVENT_ID)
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
