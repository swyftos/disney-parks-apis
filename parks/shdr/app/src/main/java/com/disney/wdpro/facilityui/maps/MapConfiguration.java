package com.disney.wdpro.facilityui.maps;

import com.disney.wdpro.commons.CommonsMapConfiguration;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MapConfiguration extends CommonsMapConfiguration {
    float getClusterZoom();

    int getConnectTimeoutMillis();

    double getDefLat();

    double getDefLng();

    float getDefZoom();

    float getDefaultInitialZoom();

    String getDefaultTilesVersion();

    LatitudeLongitudeBounds getMapPanningBounds();

    String getMapUrl();

    float getMaxZoom();

    String getMbtilesDb();

    float getMinZoom();

    int getReadTimeoutMillis();

    String getTileMapVersion();

    int getTileSize();

    String getTilesDatabaseCompleteName();

    Float getUserLocationInitialZoom();
}
