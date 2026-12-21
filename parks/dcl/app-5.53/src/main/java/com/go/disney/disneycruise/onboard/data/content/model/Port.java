package com.go.disney.disneycruise.onboard.data.content.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Port implements Serializable {

    @SerializedName(AnalyticsConstants.EVENT_ID)
    private String id;

    @SerializedName("images")
    private Images images;

    @SerializedName("mapAvailable")
    private boolean mapAvailable;

    @SerializedName("mapType")
    private String mapType;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private String name;
    private int primaryKey;

    public int getPrimaryKey() {
        return this.primaryKey;
    }

    public void setPrimaryKey(int primaryKey) {
        this.primaryKey = primaryKey;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortName() {
        return this.name.replaceFirst(ConfigValueConstants.AFFILIATE_ID_DEFAULT, "").trim();
    }

    public Images getImages() {
        return this.images;
    }

    public void setImages(Images images) {
        this.images = images;
    }

    public boolean isMapAvailable() {
        return this.mapAvailable;
    }

    public void setMapAvailable(boolean mapAvailable) {
        this.mapAvailable = mapAvailable;
    }

    public String getHeroImageUrl() {
        Images images = this.images;
        if (images != null && images.getHero() != null && this.images.getHero().getUrl() != null) {
            return this.images.getHero().getUrl();
        }
        return "";
    }

    public String getMapImageUrl() {
        Images images = this.images;
        if (images != null && images.getMap() != null && this.images.getMap().getUrl() != null) {
            return this.images.getMap().getUrl();
        }
        return "";
    }

    public String getMapType() {
        return this.mapType;
    }

    public void setMapType(String mapType) {
        this.mapType = mapType;
    }

    public static final class Images implements Serializable {

        @SerializedName("hero")
        private ImageAsset hero;

        @SerializedName(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX)
        private ImageAsset map;

        @SerializedName("thumbnail")
        private ImageAsset thumbnail;

        public ImageAsset getHero() {
            return this.hero;
        }

        public void setHero(ImageAsset hero) {
            this.hero = hero;
        }

        public ImageAsset getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(ImageAsset thumbnail) {
            this.thumbnail = thumbnail;
        }

        public ImageAsset getMap() {
            return this.map;
        }

        public void setMap(ImageAsset map) {
            this.map = map;
        }
    }
}
