package com.disney.wdpro.support.util;

import android.content.Context;
import android.preference.PreferenceManager;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/util/SensorsToggleUtils;", "", "<init>", "()V", "isSensorToggleOff", "", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "context", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SensorsToggleUtils {
    public static final SensorsToggleUtils INSTANCE = new SensorsToggleUtils();

    private SensorsToggleUtils() {
    }

    public final boolean isSensorToggleOff(ACPUtils acpUtils, Context context) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = PreferenceManager.getDefaultSharedPreferences(context).getBoolean(SharedPreferenceUtility.ACP_RETRIEVED_KEY, false);
        if (z) {
            return (z && !acpUtils.isSensorToggleOff() && AppVersionUtils.isCurrentVersionAtLeast(context, acpUtils.getSensorAndroidLowestVersion())) ? false : true;
        }
        return false;
    }
}
