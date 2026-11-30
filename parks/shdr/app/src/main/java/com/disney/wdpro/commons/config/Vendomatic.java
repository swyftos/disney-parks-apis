package com.disney.wdpro.commons.config;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.google.common.base.Strings;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
public class Vendomatic {
    private final Context context;
    private String mapTilesVersion;
    private RemoteConfig remoteConfig;
    private final RemoteConfig.Values values;

    @Inject
    public Vendomatic(Context context) {
        RemoteConfig.Values values = new RemoteConfig.Values();
        this.values = values;
        this.context = context;
        RemoteConfig currentInMemoryRemoteConfig = getCurrentInMemoryRemoteConfig();
        if (currentInMemoryRemoteConfig == null || currentInMemoryRemoteConfig.getValues() == null) {
            return;
        }
        this.mapTilesVersion = values.getMapTilesVersion();
    }

    private RemoteConfig getSavedConfiguration() {
        return (RemoteConfig) SharedPreferenceUtility.getObject(this.context, RemoteConfig.class.getSimpleName(), null, RemoteConfig.class);
    }

    public RemoteConfig getCurrentInMemoryRemoteConfig() {
        if (this.remoteConfig == null) {
            this.remoteConfig = getSavedConfiguration();
        }
        return this.remoteConfig;
    }

    public List<String> getHiddenInFinderFacilities() {
        RemoteConfig currentInMemoryRemoteConfig = getCurrentInMemoryRemoteConfig();
        if (currentInMemoryRemoteConfig == null || currentInMemoryRemoteConfig.getValues() == null || currentInMemoryRemoteConfig.getValues().getHiddenInFinderFacilities() == null) {
            return null;
        }
        return currentInMemoryRemoteConfig.getValues().getHiddenInFinderFacilities();
    }

    public int getLocationScanSpan() {
        int integer = this.context.getResources().getInteger(R.integer.default_location_scan_span);
        RemoteConfig currentInMemoryRemoteConfig = getCurrentInMemoryRemoteConfig();
        if (currentInMemoryRemoteConfig != null) {
            RemoteConfig.Values values = currentInMemoryRemoteConfig.getValues();
            if (!TextUtils.isEmpty(values.getLocationScanSpan())) {
                return Integer.parseInt(values.getLocationScanSpan());
            }
        }
        return integer;
    }

    public String getMapTilesVersionOrDefault(String str) {
        return (Strings.isNullOrEmpty(this.mapTilesVersion) || Integer.parseInt(this.mapTilesVersion) <= Integer.parseInt(str)) ? str : this.mapTilesVersion;
    }

    public void saveConfiguration(RemoteConfig remoteConfig) {
        SharedPreferenceUtility.putObject(this.context, RemoteConfig.class.getSimpleName(), remoteConfig, RemoteConfig.class);
        this.mapTilesVersion = remoteConfig.getValues().getMapTilesVersion();
    }
}
