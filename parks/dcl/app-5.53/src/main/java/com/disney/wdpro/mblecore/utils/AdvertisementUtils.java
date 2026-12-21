package com.disney.wdpro.mblecore.utils;

import android.bluetooth.BluetoothAdapter;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdvertisementUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mblecore/utils/AdvertisementUtils;", "", "<init>", "()V", "", "message", "", "showLog", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "(Ljava/lang/String;Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "", "isBluetoothEnabled", "()Z", "", "timestamp", "format", "timestampToDateTime", "(JLjava/lang/String;)Ljava/lang/String;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdvertisementUtils {
    public static final AdvertisementUtils INSTANCE = new AdvertisementUtils();

    private AdvertisementUtils() {
    }

    public final void showLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        showLog(message, null);
    }

    public final void showLog(String message, MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(message, "message");
        DLog.d("MBLECore " + message, new Object[0]);
        if (mbleCoreLogger != null) {
            mbleCoreLogger.logD(message);
        }
    }

    public final boolean isBluetoothEnabled() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        return false;
    }

    public static /* synthetic */ String timestampToDateTime$default(AdvertisementUtils advertisementUtils, long j, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "MMMM dd,yyyy HH:mm:ss";
        }
        return advertisementUtils.timestampToDateTime(j, str);
    }

    public final String timestampToDateTime(long timestamp, String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = new SimpleDateFormat(format).format(new Date(timestamp * ((long) 1000)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
