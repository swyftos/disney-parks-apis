package com.disney.wdpro.myplanrevamp.utlis;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/ParkHoursUtils;", "", "<init>", "()V", "MYPLAN_OPEN_PARK_TIME", "", "MYPLAN_CLOSE_PARK_TIME", "getOpenParkHourTime", "context", "Landroid/content/Context;", "getCloseParkHourTime", "clearParkHourTime", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParkHoursUtils {
    public static final ParkHoursUtils INSTANCE = new ParkHoursUtils();
    public static final String MYPLAN_CLOSE_PARK_TIME = "myplan_close_park_time";
    public static final String MYPLAN_OPEN_PARK_TIME = "myplan_open_park_time";

    private ParkHoursUtils() {
    }

    public final void clearParkHourTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferenceUtility.putString(context, MYPLAN_OPEN_PARK_TIME, "");
        SharedPreferenceUtility.putString(context, MYPLAN_CLOSE_PARK_TIME, "");
    }

    public final String getCloseParkHourTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = SharedPreferenceUtility.getString(context, MYPLAN_CLOSE_PARK_TIME, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String getOpenParkHourTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = SharedPreferenceUtility.getString(context, MYPLAN_OPEN_PARK_TIME, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
