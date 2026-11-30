package o90;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.wayfinding.model.g;
import com.google.common.base.s;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class b implements a {
    private static final String ALTERNATIVES_ROUTES = "alternatives";
    private static final String CLIENT_ID = "client";
    private static final String DESTINATION = "destination";
    private static final String DIRECTION_PATH = "/maps/api/directions/json";
    private static final String DIRECTION_URL = "https://maps.googleapis.com";
    private static final String LANGUAGE = "language";
    private static final String ORIGIN = "origin";
    private static final String TRAVEL_MODE = "mode";
    private static final String inputKey = "nkIkclbf86c2CZH6H3dwfSeGlX8=";
    private l client;
    private o crashHelper;
    private com.disney.wdpro.commons.i18n.a disneyLocale;

    @Inject
    public b(l lVar, o oVar, com.disney.wdpro.commons.i18n.a aVar) {
        this.client = lVar;
        this.crashHelper = oVar;
        this.disneyLocale = aVar;
    }

    @Override // o90.a
    public com.disney.wdpro.wayfinding.model.a a(String str, String str2, g gVar, boolean z, Set<String> set) throws NoSuchAlgorithmException, URISyntaxException, InvalidKeyException, IOException, p90.a {
        s.s(str);
        s.s(str2);
        s.s(gVar);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(DIRECTION_PATH);
        stringBuffer.append("?");
        stringBuffer.append("origin");
        stringBuffer.append("=");
        stringBuffer.append(str);
        stringBuffer.append("&");
        stringBuffer.append("destination");
        stringBuffer.append("=");
        stringBuffer.append(str2);
        stringBuffer.append("&");
        stringBuffer.append(ALTERNATIVES_ROUTES);
        stringBuffer.append("=");
        stringBuffer.append(z);
        stringBuffer.append("&");
        stringBuffer.append(TRAVEL_MODE);
        stringBuffer.append("=");
        stringBuffer.append(gVar.toString());
        stringBuffer.append("&");
        stringBuffer.append(CLIENT_ID);
        stringBuffer.append("=");
        stringBuffer.append("gme-waltdisneyparksand");
        stringBuffer.append("&");
        stringBuffer.append(LANGUAGE);
        stringBuffer.append("=");
        stringBuffer.append(this.disneyLocale.a());
        try {
            com.disney.wdpro.wayfinding.googlemaps.model.c cVar = (com.disney.wdpro.wayfinding.googlemaps.model.c) this.client.g(DIRECTION_URL, com.disney.wdpro.wayfinding.googlemaps.model.c.class).d().f(new d(inputKey).a(stringBuffer.toString())).y(new h.a()).i().c();
            if (cVar != null) {
                return new com.disney.wdpro.wayfinding.model.a(cVar, set);
            }
            throw new p90.a("Could not retrieve directions object");
        } catch (JsonSyntaxException | IOException | IllegalStateException e) {
            this.crashHelper.recordHandledException(new IOException("Failed to get googleMapsDirections object in wayfinding-services. Exception:" + e.getClass() + "; Message: " + e.getMessage(), e.getCause()));
            throw new p90.a("Could not retrieve directions object");
        }
    }
}
