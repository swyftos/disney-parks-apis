package qo;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.maps.r;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileProvider;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import ja0.c;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Instrumented
public class a implements TileProvider {
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private volatile String currentTileUrl;
    private FinderConfigurationModel.DestinationConfig destinationConfig;
    private r mapConfiguration;
    private final String URL_FORMAT = "%s/%d/%d/%d.%s";
    private final boolean debugHttpCache = false;

    @Inject
    public a(r rVar, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.a aVar) {
        this.mapConfiguration = rVar;
        this.currentTileUrl = rVar.getMapUrl();
        this.destinationConfig = liveConfigurations.getDestinationConfig();
        this.appVersionUtils = aVar;
    }

    private boolean a() {
        FinderConfigurationModel.DestinationConfig destinationConfig = this.destinationConfig;
        if (destinationConfig == null) {
            return false;
        }
        return this.appVersionUtils.b(destinationConfig.getMinAppVersionForHeicTilesAndroid(), false);
    }

    public void b(String str) {
        this.currentTileUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.net.HttpURLConnection] */
    public Tile getTile(int i, int i2, int i3) throws Throwable {
        Throwable th;
        float maxZoom = this.mapConfiguration.getMaxZoom();
        float minZoom = this.mapConfiguration.getMinZoom();
        float f = i3;
        if (f > maxZoom || f < minZoom) {
            return TileProvider.NO_TILE;
        }
        String str = a() ? "heic" : "jpg";
        String str2 = this.currentTileUrl;
        Integer numValueOf = Integer.valueOf(i3);
        ?? ValueOf = Integer.valueOf(i);
        String str3 = String.format("%s/%d/%d/%d.%s", str2, numValueOf, ValueOf, Integer.valueOf(i2), str);
        boolean z = false;
        try {
            try {
                ValueOf = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str3).openConnection());
                try {
                    ValueOf.setDefaultUseCaches(true);
                    ValueOf.setUseCaches(true);
                    ValueOf.setConnectTimeout(this.mapConfiguration.getConnectTimeoutMillis());
                    ValueOf.setReadTimeout(this.mapConfiguration.getReadTimeoutMillis());
                    ValueOf.connect();
                    try {
                        this.mapConfiguration.startTileRequest(i, i2, i3, str3);
                        Tile tile = new Tile(this.mapConfiguration.getTileSize(), this.mapConfiguration.getTileSize(), c.b(ValueOf.getInputStream()));
                        this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                        ValueOf.disconnect();
                        return tile;
                    } catch (SocketTimeoutException unused) {
                        z = true;
                        if (ValueOf != 0) {
                            if (z) {
                                this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                            }
                            ValueOf.disconnect();
                        }
                        return null;
                    } catch (Exception unused2) {
                        z = true;
                        if (ValueOf == 0) {
                            if (ValueOf != 0) {
                                if (z) {
                                    this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                                }
                                ValueOf.disconnect();
                            }
                            return null;
                        }
                        try {
                            if (ValueOf.getResponseCode() < 400 || ValueOf.getResponseCode() >= 500) {
                                if (z) {
                                    this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                                }
                                ValueOf.disconnect();
                                return null;
                            }
                            Tile tile2 = TileProvider.NO_TILE;
                            if (z) {
                                this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                            }
                            ValueOf.disconnect();
                            return tile2;
                        } catch (Exception unused3) {
                            if (z) {
                                this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                            }
                            ValueOf.disconnect();
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        if (ValueOf != 0) {
                            if (z) {
                                this.mapConfiguration.endTileRequest(i, i2, i3, str3);
                            }
                            ValueOf.disconnect();
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException unused4) {
                } catch (Exception unused5) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SocketTimeoutException unused6) {
            ValueOf = 0;
        } catch (Exception unused7) {
            ValueOf = 0;
        } catch (Throwable th4) {
            ValueOf = 0;
            th = th4;
        }
    }
}
