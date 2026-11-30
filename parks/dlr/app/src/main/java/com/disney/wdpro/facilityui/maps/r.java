package com.disney.wdpro.facilityui.maps;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface r extends com.disney.wdpro.commons.k {
    default void endTileRequest(int i, int i2, int i3, String str) {
    }

    float getClusterZoom();

    int getConnectTimeoutMillis();

    double getDefLat();

    double getDefLng();

    float getDefZoom();

    float getDefaultInitialZoom();

    com.disney.wdpro.commons.utils.q getMapPanningBounds();

    default String getMapTileSubPath() {
        return null;
    }

    String getMapUrl();

    float getMaxZoom();

    float getMinZoom();

    int getReadTimeoutMillis();

    String getTileMapVersion();

    int getTileSize();

    default void startTileRequest(int i, int i2, int i3, String str) {
    }
}
