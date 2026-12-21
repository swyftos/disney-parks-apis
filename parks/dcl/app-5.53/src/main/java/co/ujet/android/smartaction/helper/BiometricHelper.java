package co.ujet.android.smartaction.helper;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.biometric.BiometricManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/helper/BiometricHelper;", "", "BiometricType", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class BiometricHelper {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/helper/BiometricHelper$BiometricType;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public enum BiometricType {
        FINGERPRINT,
        FACE,
        IRIS,
        NONE
    }

    public static BiometricType a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
        if (packageManager.hasSystemFeature("android.hardware.biometrics.face")) {
            return BiometricType.FACE;
        }
        if (packageManager.hasSystemFeature("android.hardware.biometrics.iris")) {
            return BiometricType.IRIS;
        }
        return packageManager.hasSystemFeature("android.hardware.fingerprint") ? BiometricType.FINGERPRINT : BiometricType.NONE;
    }

    public static boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return BiometricManager.from(context).canAuthenticate(255) == 0;
    }
}
