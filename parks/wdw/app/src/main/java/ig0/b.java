package ig0;

import android.app.Activity;
import android.app.AlertDialog;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import wg0.i;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.microblink.blinkcard.view.f.values().length];
            a = iArr;
            try {
                iArr[com.microblink.blinkcard.view.f.CUSTOM_UI_FORBIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.microblink.blinkcard.view.f.INVALID_OR_MISSING_LICENSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.microblink.blinkcard.view.f.UNSUPPORTED_ANDROID_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.microblink.blinkcard.view.f.BLACKLISTED_DEVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.microblink.blinkcard.view.f.NO_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.microblink.blinkcard.view.f.UNSUPPORTED_PROCESSOR_ARCHITECTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static AlertDialog b(Activity activity, Runnable runnable, String str, String str2) {
        return new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setNeutralButton(activity.getString(i.mb_dismiss_error_dialog), new ig0.a(runnable)).setCancelable(false).create();
    }

    private static String c(Activity activity, com.microblink.blinkcard.view.f fVar) {
        switch (a.a[fVar.ordinal()]) {
            case 1:
                return activity.getString(i.mb_custom_ui_forbidden);
            case 2:
                return activity.getString(i.mb_invalid_license);
            case 3:
                return activity.getString(i.mb_feature_unsupported_android_version);
            case 4:
            case 5:
            case 6:
                return activity.getString(i.mb_feature_unsupported_device);
            default:
                return null;
        }
    }

    public AlertDialog a(Activity activity, Throwable th, Runnable runnable) {
        String string = activity.getString(i.mb_warning_title);
        if (th instanceof tg0.c) {
            com.microblink.blinkcard.util.b.c(this, th, "Camera resolution too low!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.mb_feature_unsupported_device));
        }
        if (th instanceof hh0.c) {
            com.microblink.blinkcard.util.b.c(this, th, "There was an error starting a native recognizer. Reason: {}", th.getMessage());
            return b(activity, runnable, string, activity.getString(i.mb_error_initializing));
        }
        if (th instanceof UnsatisfiedLinkError) {
            com.microblink.blinkcard.util.b.c(this, th, "Native library not loaded!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.mb_error_initializing));
        }
        if (th instanceof tg0.a) {
            com.microblink.blinkcard.util.b.c(this, th, "Autofocus required, but not supported!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.mb_feature_unsupported_autofocus));
        }
        if (th instanceof hh0.a) {
            return b(activity, runnable, string, c(activity, ((hh0.a) th).a()));
        }
        if (th instanceof SecurityException) {
            com.microblink.blinkcard.util.b.c(this, th, "Camera permission not given!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.mb_camera_not_allowed));
        }
        if (th instanceof LicenceLockedException) {
            return b(activity, runnable, "", activity.getString(i.mb_licence_locked));
        }
        return th instanceof RemoteLicenceCheckException ? b(activity, runnable, "", activity.getString(i.mb_licence_check_failed)) : b(activity, runnable, string, activity.getString(i.mb_camera_not_ready));
    }
}
