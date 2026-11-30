package zt;

import com.baidu.mapapi.map.UrlTileProvider;
import com.disney.wdpro.facilityui.maps.r;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a extends UrlTileProvider {
    private volatile String currentTileUrl;
    private final r mapConfiguration;

    @Inject
    public a(r rVar) {
        this.mapConfiguration = rVar;
        this.currentTileUrl = rVar.n();
    }

    public void a(String str) {
        this.currentTileUrl = str;
    }

    public int getMaxDisLevel() {
        return (int) this.mapConfiguration.getMaxZoom();
    }

    public int getMinDisLevel() {
        return (int) this.mapConfiguration.getMinZoom();
    }

    public String getTileUrl() {
        return this.currentTileUrl;
    }
}
