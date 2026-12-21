package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.Decoder;
import com.google.common.base.Strings;
import com.google.gson.JsonSyntaxException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
public class Vendomatic {
    private final AppVersionUtils appVersionUtils;
    private final Context context;
    private final ParkAppConfiguration parkAppConfiguration;
    private RemoteConfig.Values values;

    @Inject
    public Vendomatic(Context context, ParkAppConfiguration parkAppConfiguration, AppVersionUtils appVersionUtils) {
        this(context, parkAppConfiguration, null, null, appVersionUtils);
    }

    public Vendomatic(Context context, ParkAppConfiguration parkAppConfiguration, String str, DecryptionHandler decryptionHandler, AppVersionUtils appVersionUtils) {
        this.values = new RemoteConfig.Values();
        this.appVersionUtils = appVersionUtils;
        this.context = context;
        this.parkAppConfiguration = parkAppConfiguration;
        RemoteConfig remoteConfigFetchLocalConfiguration = (RemoteConfig) SharedPreferenceUtility.getObject(context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
        if (remoteConfigFetchLocalConfiguration == null && (remoteConfigFetchLocalConfiguration = fetchLocalConfiguration(str, decryptionHandler)) == null) {
            remoteConfigFetchLocalConfiguration = (RemoteConfig) SharedPreferenceUtility.getObject(context, RemoteConfig.class.getSimpleName(), "{\"values\": {}}", RemoteConfig.class);
        }
        RemoteConfig.Values values = remoteConfigFetchLocalConfiguration.getValues();
        if (values != null) {
            this.values = values;
        }
    }

    private RemoteConfig fetchLocalConfiguration(String str, DecryptionHandler decryptionHandler) {
        if (!Strings.isNullOrEmpty(str) && decryptionHandler != null) {
            String strDecryptFile = decryptionHandler.decryptFile(str);
            if (!strDecryptFile.isEmpty()) {
                try {
                    RemoteConfig remoteConfig = (RemoteConfig) new Decoder.GsonDecoder().decode(new ByteArrayInputStream(strDecryptFile.getBytes(StandardCharsets.UTF_8)), RemoteConfig.class);
                    saveConfiguration(remoteConfig);
                    return remoteConfig;
                } catch (JsonSyntaxException | IOException e) {
                    DLog.e(e, "Error decoding vendomatic configuration file", new Object[0]);
                }
            }
        }
        return null;
    }

    public void saveConfiguration(RemoteConfig remoteConfig) {
        this.values = remoteConfig.getValues();
        SharedPreferenceUtility.putObject(this.context, RemoteConfig.class.getSimpleName(), remoteConfig, RemoteConfig.class);
    }

    public boolean isLowerOrEqualThanTheAppVersion(String str, boolean z) {
        return this.appVersionUtils.lowerThanAppVersion(str, z);
    }

    public boolean isMepForWebEnabled() {
        return isLowerOrEqualThanTheAppVersion(this.values.getMinAppVersionForMEPWeb(), false);
    }
}
