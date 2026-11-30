package com.threatmetrix.TrustDefender;

import android.content.ContentResolver;
import android.content.Context;
import androidx.annotation.Keep;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class NativeGathererHelper {

    /* JADX INFO: renamed from: b044A044A044Aъъъ, reason: contains not printable characters */
    public static int f992b044A044A044A = 0;

    /* JADX INFO: renamed from: b044Aъъ044Aъъ, reason: contains not printable characters */
    public static int f993b044A044A = 2;

    /* JADX INFO: renamed from: bъ044A044Aъъъ, reason: contains not printable characters */
    public static int f994b044A044A = 80;

    /* JADX INFO: renamed from: bъъъ044Aъъ, reason: contains not printable characters */
    public static int f995b044A = 1;

    /* JADX INFO: renamed from: b044Aъ044Aъъъ, reason: contains not printable characters */
    private final String f996b044A044A = kkmkkk.m6355b041D041D041D(NativeGathererHelper.class);

    /* JADX INFO: renamed from: b04190419Й0419ЙЙ, reason: contains not printable characters */
    public static int m5944b041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: b0419Й04190419ЙЙ, reason: contains not printable characters */
    public static int m5945b041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: bЙЙ04190419ЙЙ, reason: contains not printable characters */
    public static int m5946b04190419() {
        return 85;
    }

    public native String[] attestStrongID(String str, String str2, Context context, int i);

    /* JADX INFO: renamed from: bЙ041904190419ЙЙ, reason: contains not printable characters */
    public boolean m5947b041904190419(String str, boolean z, boolean z2) throws Throwable {
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("vѢѣGLM^ѨѩMRSdѮ", (char) 30, '\n', (char) 0);
        Class cls = Character.TYPE;
        try {
            System.loadLibrary((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "dU_ )#*$/,'ejf", 'f', '\t', (char) 3));
            int iIntValue = ggdggd.numeric.intValue();
            int i = f994b044A044A;
            if (((f995b044A + i) * i) % m5944b041904190419() != f992b044A044A044A) {
                f994b044A044A = m5946b04190419();
                f992b044A044A044A = m5946b04190419();
            }
            return init(iIntValue, str, z, z2);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    public native int cancel();

    public native String[] checkURLs(String[] strArr);

    public void finalize() throws Throwable {
        int iM5946b04190419 = m5946b04190419();
        if ((iM5946b04190419 * (m5945b041904190419() + iM5946b04190419)) % f993b044A044A != 0) {
            f994b044A044A = 14;
            f992b044A044A044A = m5946b04190419();
        }
        super.finalize();
        try {
            throw null;
        } catch (Exception unused) {
            f994b044A044A = 68;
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
