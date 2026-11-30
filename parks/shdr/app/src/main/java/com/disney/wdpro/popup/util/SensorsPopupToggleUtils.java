package com.disney.wdpro.popup.util;

import android.content.Context;
import android.preference.PreferenceManager;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SensorsPopupToggleUtils {
    public static final SensorsPopupToggleUtils INSTANCE = new SensorsPopupToggleUtils();

    private SensorsPopupToggleUtils() {
    }

    public final boolean isPopupToggleOff(ACPUtils acpUtils, Context context) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        if (PreferenceManager.getDefaultSharedPreferences(context).getBoolean(SharedPreferenceUtility.ACP_RETRIEVED_KEY, false)) {
            return acpUtils.isPopupToggleOff() || !AppVersionUtils.isCurrentVersionAtLeast(context, acpUtils.geAndroidPopupLowestVersion());
        }
        return false;
    }
}
