package com.disney.wdpro.mblecore.utils;

import android.bluetooth.BluetoothAdapter;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mblecore/utils/AdvertisementUtils;", "", "<init>", "()V", "LOG_TAG", "", "showLog", "", "message", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "isBluetoothEnabled", "", "timestampToDateTime", "timestamp", "", "format", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdvertisementUtils {

    @NotNull
    public static final AdvertisementUtils INSTANCE = new AdvertisementUtils();

    @NotNull
    private static final String LOG_TAG = "MBLECore";

    private AdvertisementUtils() {
    }

    public static /* synthetic */ String timestampToDateTime$default(AdvertisementUtils advertisementUtils, long j, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "MMMM dd,yyyy HH:mm:ss";
        }
        return advertisementUtils.timestampToDateTime(j, str);
    }

    public final boolean isBluetoothEnabled() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        return false;
    }

    public final void showLog(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        showLog(message, null);
    }

    @NotNull
    public final String timestampToDateTime(long timestamp, @NotNull String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = new SimpleDateFormat(format).format(new Date(timestamp * ((long) 1000)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void showLog(@NotNull String message, @Nullable MbleCoreLogger mbleCoreLogger) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (mbleCoreLogger != null) {
            mbleCoreLogger.logD(message);
        }
    }
}
