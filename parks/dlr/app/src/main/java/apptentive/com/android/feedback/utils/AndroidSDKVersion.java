package apptentive.com.android.feedback.utils;

import android.os.Build;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/utils/AndroidSDKVersion;", "", "()V", "getSDKVersion", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AndroidSDKVersion {

    @NotNull
    public static final AndroidSDKVersion INSTANCE = new AndroidSDKVersion();

    private AndroidSDKVersion() {
    }

    public final int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
