package com.disney.wdpro.support.util;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.support.acp.model.vdm.VDMMigratedConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/util/VdmUtils;", "", "<init>", "()V", "transferAndSaveWithAcp", "", "hiddenFacilities", "", "", "vDMMigratedConfig", "Lcom/disney/wdpro/support/acp/model/vdm/VDMMigratedConfig;", "vendomatic", "Lcom/disney/wdpro/commons/config/Vendomatic;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VdmUtils {
    public static final VdmUtils INSTANCE = new VdmUtils();

    private VdmUtils() {
    }

    public final void transferAndSaveWithAcp(List<String> hiddenFacilities, VDMMigratedConfig vDMMigratedConfig, Vendomatic vendomatic) {
        Intrinsics.checkNotNullParameter(hiddenFacilities, "hiddenFacilities");
        Intrinsics.checkNotNullParameter(vDMMigratedConfig, "vDMMigratedConfig");
        Intrinsics.checkNotNullParameter(vendomatic, "vendomatic");
        RemoteConfig remoteConfig = new RemoteConfig();
        RemoteConfig.Values values = new RemoteConfig.Values(null, null, null, null, null, null, 63, null);
        values.setHiddenInFinderFacilities(hiddenFacilities);
        values.setInParkBounds(vDMMigratedConfig.getInParkBounds());
        values.setEnableGuestPhoto(Boolean.valueOf(vDMMigratedConfig.getEnableGuestPhoto()));
        values.setLocationScanSpan(vDMMigratedConfig.getLocationScanSpan());
        values.setMapTilesVersion(vDMMigratedConfig.getMapTilesVersion());
        values.setMinAppVersionForceUpgradeAndroid(vDMMigratedConfig.getMinAppVersionForceUpgradeAndroid());
        remoteConfig.setValues(values);
        vendomatic.saveConfiguration(remoteConfig);
    }
}
