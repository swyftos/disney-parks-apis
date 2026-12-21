package apptentive.com.android.feedback.utils;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: compiled from: RosterUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/utils/AndroidSDKVersion;", "", "()V", "getSDKVersion", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidSDKVersion {
    public static final AndroidSDKVersion INSTANCE = new AndroidSDKVersion();

    private AndroidSDKVersion() {
    }

    public final int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
