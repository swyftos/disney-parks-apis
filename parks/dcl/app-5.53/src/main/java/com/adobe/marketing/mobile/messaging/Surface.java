package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Surface implements Serializable {
    private static final String LOG_TAG = "Messaging";
    private static final String SELF_TAG = "Surface";
    private static final String SURFACE_BASE = "mobileapp://";
    private static final String UNKNOWN_SURFACE = "unknown";
    private static final String URI_KEY = "uri";
    private String uri;

    public Surface(String str) {
        this(false, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Surface() {
        String str;
        if (StringUtils.isNullOrEmpty(ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName())) {
            str = null;
        } else {
            str = SURFACE_BASE + ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName();
        }
        this(true, str);
    }

    private Surface(boolean z, String str) {
        String str2 = "unknown";
        if (z) {
            this.uri = StringUtils.isNullOrEmpty(str) ? "unknown" : str;
            return;
        }
        String applicationPackageName = ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName();
        if (!StringUtils.isNullOrEmpty(applicationPackageName)) {
            if (StringUtils.isNullOrEmpty(str)) {
                str2 = SURFACE_BASE + applicationPackageName;
            } else {
                str2 = SURFACE_BASE + applicationPackageName + File.separator + str;
            }
        }
        this.uri = str2;
    }

    public String getUri() {
        return this.uri;
    }

    public boolean isValid() {
        try {
            new URI(this.uri);
            return this.uri.startsWith(SURFACE_BASE);
        } catch (URISyntaxException unused) {
            Log.warning("Messaging", SELF_TAG, "Invalid surface URI found: %s", this.uri);
            return false;
        }
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Surface) {
            return ((Surface) obj).getUri().equals(this.uri);
        }
        return false;
    }

    static Surface fromUriString(String str) {
        Surface surface = new Surface(true, str);
        if (surface.isValid()) {
            return surface;
        }
        return null;
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put("uri", this.uri);
        return map;
    }

    public static Surface fromEventData(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map) || !map.containsKey("uri")) {
            Log.debug("Messaging", SELF_TAG, "Cannot create Surface object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(map, "uri", (String) null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug("Messaging", SELF_TAG, "Cannot create Surface object, provided data does not contain a valid uri.", new Object[0]);
            return null;
        }
        return fromUriString(strOptString);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.uri = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.uri);
    }
}
