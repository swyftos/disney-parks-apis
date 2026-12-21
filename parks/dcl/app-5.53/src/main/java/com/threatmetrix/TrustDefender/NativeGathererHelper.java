package com.threatmetrix.TrustDefender;

import android.content.ContentResolver;
import android.content.Context;
import androidx.annotation.Keep;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
public class NativeGathererHelper {

    /* JADX INFO: renamed from: b044A044A044Aъъъ, reason: contains not printable characters */
    public static int f951b044A044A044A = 0;

    /* JADX INFO: renamed from: b044Aъъ044Aъъ, reason: contains not printable characters */
    public static int f952b044A044A = 2;

    /* JADX INFO: renamed from: bъ044A044Aъъъ, reason: contains not printable characters */
    public static int f953b044A044A = 80;

    /* JADX INFO: renamed from: bъъъ044Aъъ, reason: contains not printable characters */
    public static int f954b044A = 1;

    /* JADX INFO: renamed from: b044Aъ044Aъъъ, reason: contains not printable characters */
    private final String f955b044A044A = kkmkkk.m1514b041D041D041D(NativeGathererHelper.class);

    /* JADX INFO: renamed from: b04190419Й0419ЙЙ, reason: contains not printable characters */
    public static int m1103b041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: b0419Й04190419ЙЙ, reason: contains not printable characters */
    public static int m1104b041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: bЙЙ04190419ЙЙ, reason: contains not printable characters */
    public static int m1105b04190419() {
        return 85;
    }

    public native String[] attestStrongID(String str, String str2, Context context, int i);

    /* JADX INFO: renamed from: bЙ041904190419ЙЙ, reason: contains not printable characters */
    public boolean m1106b041904190419(String str, boolean z, boolean z2) throws Throwable {
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("vѢѣGLM^ѨѩMRSdѮ", (char) 30, '\n', (char) 0);
        Class cls = Character.TYPE;
        try {
            System.loadLibrary((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "dU_ )#*$/,'ejf", 'f', '\t', (char) 3));
            int iIntValue = ggdggd.numeric.intValue();
            int i = f953b044A044A;
            if (((f954b044A + i) * i) % m1103b041904190419() != f951b044A044A044A) {
                f953b044A044A = m1105b04190419();
                f951b044A044A044A = m1105b04190419();
            }
            return init(iIntValue, str, z, z2);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public native int cancel();

    public native String[] checkURLs(String[] strArr);

    public void finalize() throws Throwable {
        int iM1105b04190419 = m1105b04190419();
        if ((iM1105b04190419 * (m1104b041904190419() + iM1105b04190419)) % f952b044A044A != 0) {
            f953b044A044A = 14;
            f951b044A044A044A = m1105b04190419();
        }
        super.finalize();
        try {
            throw null;
        } catch (Exception unused) {
            f953b044A044A = 68;
            finit();
        }
    }

    public native Object findAllProcs(Context context, Class cls, int i);

    public native Object findInstalledProcs(Context context, Class cls, int i);

    public native void findPackages(String[] strArr, int i, int i2, int i3);

    public native String[] findPermissions(short[] sArr);

    public native short[] findPermissions(String[] strArr);

    public native Object findRunningProcs(Context context, Class cls, int i);

    public native void finit();

    public native Object getAddresses(Class cls);

    public native long getAppTime(String str);

    public native String getBinaryArch();

    public native String getConfig(String str);

    public native String getConnections(Context context);

    public native String[] getFontList(String str);

    public native String[] getNetworkInfo();

    public native String[] getPackageInfo(String[] strArr);

    public native String getRandomString(int i);

    public native int getSelinuxMode();

    public native long getTamperCode(String str);

    public native String hashFile(String str, int i);

    public native boolean init(int i, String str, boolean z, boolean z2);

    public native void initPackageManager();

    public native int jniDetectedDebugStatus();

    public native String md5(String str);

    public native int setConfig(String str, String str2);

    public native void setInfoLogging(int i);

    public native String sha1(byte[] bArr);

    public native String sha256(byte[] bArr);

    public native byte[] sign(byte[] bArr, ContentResolver contentResolver);

    public native String urlEncode(String str);

    public native String validatePackage(String str);

    public native int waitUntilCancelled();

    public native String xor(String str, String str2);
}
