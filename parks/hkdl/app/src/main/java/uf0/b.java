package uf0;

import android.app.Activity;
import android.app.AlertDialog;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import ig0.i;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
        return new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setNeutralButton(activity.getString(i.z), new uf0.a(runnable)).setCancelable(false).create();
    }

    private static String c(Activity activity, com.microblink.blinkcard.view.f fVar) {
        switch (a.a[fVar.ordinal()]) {
            case 1:
                return activity.getString(i.y);
            case InMobileRootLogCallback.f210442 /* 2 */:
                return activity.getString(i.Z);
            case 3:
                return activity.getString(i.U);
            case 4:
            case 5:
            case 6:
                return activity.getString(i.W);
            default:
                return null;
        }
    }

    public AlertDialog a(Activity activity, Throwable th, Runnable runnable) {
        String string = activity.getString(i.e0);
        if (th instanceof fg0.c) {
            zg0.e.c(this, th, "Camera resolution too low!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.W));
        }
        if (th instanceof tg0.c) {
            zg0.e.c(this, th, "There was an error starting a native recognizer. Reason: {}", th.getMessage());
            return b(activity, runnable, string, activity.getString(i.T));
        }
        if (th instanceof UnsatisfiedLinkError) {
            zg0.e.c(this, th, "Native library not loaded!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.T));
        }
        if (th instanceof fg0.a) {
            zg0.e.c(this, th, "Autofocus required, but not supported!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.V));
        }
        if (th instanceof tg0.a) {
            return b(activity, runnable, string, c(activity, ((tg0.a) th).a()));
        }
        if (th instanceof SecurityException) {
            zg0.e.c(this, th, "Camera permission not given!", new Object[0]);
            return b(activity, runnable, string, activity.getString(i.w));
        }
        if (th instanceof LicenceLockedException) {
            return b(activity, runnable, MMEConstants.EMPTY, activity.getString(i.b0));
        }
        return th instanceof RemoteLicenceCheckException ? b(activity, runnable, MMEConstants.EMPTY, activity.getString(i.a0)) : b(activity, runnable, string, activity.getString(i.x));
    }
}
