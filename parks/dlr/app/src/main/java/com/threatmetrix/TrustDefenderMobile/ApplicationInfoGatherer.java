package com.threatmetrix.TrustDefenderMobile;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class ApplicationInfoGatherer {
    private static final String TAG = "ApplicationInfoGatherer";

    ApplicationInfoGatherer() {
    }

    private static void checkInstalledPackages(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Iterator<ApplicationInfo> it = packageManager.getInstalledApplications(0).iterator();
            while (it.hasNext()) {
                getHashForPackage(it.next().sourceDir);
            }
        }
    }

    private static void checkRunningPackages(Context context) {
        try {
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(IntCompanionObject.MAX_VALUE);
            PackageManager packageManager = context.getPackageManager();
            for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                ComponentName componentName = runningTaskInfo.baseActivity;
                if (componentName != null) {
                    componentName.toShortString();
                }
                String packageName = runningTaskInfo.baseActivity.getPackageName();
                if (packageManager != null) {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getPackageInfo(packageName, 0).applicationInfo;
                        if (applicationInfo != null) {
                            getHashForPackage(applicationInfo.sourceDir);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            }
        } catch (SecurityException e) {
            LogInstrumentation.e(TAG, "No perms: ", e);
        }
    }

    static String checkThisPackage(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return getHashForPackage(applicationInfo.sourceDir);
        }
        return null;
    }

    private static String getHashForPackage(String str) {
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            return nativeGatherer.hashFile(str);
        }
        String strReplace = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(str);
                byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
                while (true) {
                    try {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                        } catch (IOException e) {
                            LogInstrumentation.e(TAG, "Unable to process file for MD5", e);
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e2) {
                            LogInstrumentation.e(TAG, "Exception on closing MD5 input stream", e2);
                        }
                        throw th;
                    }
                }
                strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                try {
                    fileInputStream.close();
                } catch (IOException e3) {
                    LogInstrumentation.e(TAG, "Exception on closing MD5 input stream", e3);
                }
                return strReplace;
            } catch (FileNotFoundException e4) {
                LogInstrumentation.e(TAG, "Exception while getting FileInputStream", e4);
                return null;
            }
        } catch (NoSuchAlgorithmException e5) {
            LogInstrumentation.e(TAG, "Exception while getting digest", e5);
            return null;
        }
    }
}
