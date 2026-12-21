package com.microblink.blinkcard.fragment.overlay.components;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.microblink.blinkcard.hardware.camera.AutoFocusRequiredButNotSupportedException;
import com.microblink.blinkcard.hardware.camera.CameraResolutionTooSmallException;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.licence.exception.LicenceLockedException;
import com.microblink.blinkcard.licence.exception.RemoteLicenceCheckException;
import com.microblink.blinkcard.recognition.FeatureNotSupportedException;
import com.microblink.blinkcard.recognition.RecognizerError;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.NotSupportedReason;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ErrorDialogFactory {

    /* JADX INFO: renamed from: com.microblink.blinkcard.fragment.overlay.components.ErrorDialogFactory$2, reason: invalid class name */
    /* JADX INFO: compiled from: line */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] llIIlIlIIl;

        static {
            int[] iArr = new int[NotSupportedReason.values().length];
            llIIlIlIIl = iArr;
            try {
                iArr[NotSupportedReason.CUSTOM_UI_FORBIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                llIIlIlIIl[NotSupportedReason.INVALID_OR_MISSING_LICENSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                llIIlIlIIl[NotSupportedReason.UNSUPPORTED_ANDROID_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                llIIlIlIIl[NotSupportedReason.BLACKLISTED_DEVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                llIIlIlIIl[NotSupportedReason.NO_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                llIIlIlIIl[NotSupportedReason.UNSUPPORTED_PROCESSOR_ARCHITECTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static AlertDialog llIIlIlIIl(Activity activity, final Runnable runnable, String str, String str2) {
        return new AlertDialog.Builder(activity).setTitle(str).setMessage(str2).setNeutralButton(activity.getString(R.string.mb_dismiss_error_dialog), new DialogInterface.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.components.ErrorDialogFactory.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                runnable.run();
            }
        }).setCancelable(false).create();
    }

    public AlertDialog createErrorDialog(Activity activity, Throwable th, Runnable runnable) {
        String string = activity.getString(R.string.mb_warning_title);
        if (th instanceof CameraResolutionTooSmallException) {
            Log.e(this, th, "Camera resolution too low!", new Object[0]);
            return llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_feature_unsupported_device));
        }
        if (th instanceof RecognizerError) {
            Log.e(this, th, "There was an error starting a native recognizer. Reason: {}", th.getMessage());
            return llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_error_initializing));
        }
        if (th instanceof UnsatisfiedLinkError) {
            Log.e(this, th, "Native library not loaded!", new Object[0]);
            return llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_error_initializing));
        }
        if (th instanceof AutoFocusRequiredButNotSupportedException) {
            Log.e(this, th, "Autofocus required, but not supported!", new Object[0]);
            return llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_feature_unsupported_autofocus));
        }
        if (th instanceof FeatureNotSupportedException) {
            return llIIlIlIIl(activity, runnable, string, llIIlIlIIl(activity, ((FeatureNotSupportedException) th).getReason()));
        }
        if (th instanceof SecurityException) {
            Log.e(this, th, "Camera permission not given!", new Object[0]);
            return llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_camera_not_allowed));
        }
        if (th instanceof LicenceLockedException) {
            return llIIlIlIIl(activity, runnable, "", activity.getString(R.string.mb_licence_locked));
        }
        return th instanceof RemoteLicenceCheckException ? llIIlIlIIl(activity, runnable, "", activity.getString(R.string.mb_licence_check_failed)) : llIIlIlIIl(activity, runnable, string, activity.getString(R.string.mb_camera_not_ready));
    }

    private static String llIIlIlIIl(Activity activity, NotSupportedReason notSupportedReason) {
        switch (AnonymousClass2.llIIlIlIIl[notSupportedReason.ordinal()]) {
            case 1:
                return activity.getString(R.string.mb_custom_ui_forbidden);
            case 2:
                return activity.getString(R.string.mb_invalid_license);
            case 3:
                return activity.getString(R.string.mb_feature_unsupported_android_version);
            case 4:
            case 5:
            case 6:
                return activity.getString(R.string.mb_feature_unsupported_device);
            default:
                return null;
        }
    }
}
