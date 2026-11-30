package com.baidu.location.e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.c.m;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class i {
    public static int A = 0;
    public static int B = 0;
    public static int C = 1000;
    public static int D = Integer.MAX_VALUE;
    public static float E = 6.0f;
    public static float F = 10.0f;
    public static int G = 60;
    public static int H = 70;
    public static int I = 6;
    public static String J = null;
    public static boolean K = false;
    public static int L = 16;
    public static int M = 15;
    public static float N = 0.75f;
    public static double O = -0.10000000149011612d;
    public static int P = 0;
    public static int Q = 0;
    public static int R = 1;
    public static int S = 1;
    public static int T = 0;
    public static float U = 0.8f;
    public static float V = 0.2f;
    public static int W = 0;
    public static int[] X = null;
    public static boolean Y = false;
    public static int Z = 8;
    public static boolean a = false;
    public static int a0 = 4000;
    public static boolean b = false;
    public static int b0 = 1;
    public static int c = 0;
    public static int c0 = -1;
    public static String d = "no";
    public static int d0 = 10;
    public static int e = 4;
    public static int e0 = 3;
    public static boolean f = false;
    public static int f0 = 40;
    public static boolean g = false;
    public static double[] g0 = null;
    public static boolean h = false;
    public static int h0 = 1;
    public static boolean i = false;
    public static int i0 = 1;
    public static boolean j = false;
    public static int j0 = 1;
    public static boolean k = false;
    public static String l = "";
    public static int m = 3;
    public static int n = 0;
    public static int o = 0;
    public static float p = 2.0f;
    public static float q = 10.0f;
    public static float r = 50.0f;
    public static float s = 200.0f;
    public static int t = 16;
    public static int u = 10000;
    public static float v = 0.5f;
    public static float w = 0.0f;
    public static float x = 0.1f;
    public static int y = 30;
    public static int z;
    private static String k0 = Build.MANUFACTURER;
    public static boolean l0 = false;
    public static String m0 = null;
    public static int n0 = -1;
    public static String o0 = null;
    public static String p0 = null;

    class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                x509Certificate.checkValidity();
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    class b implements HostnameVerifier {
        b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    public static double a(double d2, double d3, double d4, double d5) {
        float[] fArr = new float[1];
        Location.distanceBetween(d2, d3, d4, d5, fArr);
        return fArr[0];
    }

    public static int b(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", -1);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static long c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str).getTime() / 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String d() {
        return e.g;
    }

    public static String e() {
        String absolutePath;
        if (com.baidu.location.f.getServiceContext() != null) {
            try {
                absolutePath = com.baidu.location.f.getServiceContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES).getAbsolutePath();
            } catch (Exception unused) {
                absolutePath = null;
            }
        } else {
            absolutePath = null;
        }
        if (absolutePath != null) {
            try {
                File file = new File(absolutePath + "/baidu/tempdata");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return absolutePath;
    }

    public static String f() {
        String strE = e();
        if (strE == null) {
            return null;
        }
        return strE + "/baidu/tempdata";
    }

    public static int g(Context context) {
        int iA = a(context, "android.permission.ACCESS_FINE_LOCATION") | a(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (b(context) != 0 && iA == 1) {
            return 1;
        }
        if (b(context) == 0 || iA == 1) {
            return (b(context) >= 1 || iA != 1) ? 0 : -1;
        }
        return -2;
    }

    public static String h() {
        try {
            File file = new File(com.baidu.location.f.getServiceContext().getFilesDir() + File.separator + "/baidu/tempdata");
            if (!file.exists()) {
                file.mkdirs();
            }
            return com.baidu.location.f.getServiceContext().getFilesDir().getPath();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String i() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(com.baidu.location.f.getServiceContext().getFilesDir());
            String str = File.separator;
            sb.append(str);
            sb.append("/baidu/tempdata");
            File file = new File(sb.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            return com.baidu.location.f.getServiceContext().getFilesDir().getPath() + str + "/baidu/tempdata";
        } catch (Exception unused) {
            return null;
        }
    }

    public static String j() {
        return b("ro.mediatek.platform");
    }

    public static SSLSocketFactory k() throws Exception {
        TrustManager[] trustManagerArr = {new a()};
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, trustManagerArr, new SecureRandom());
        return sSLContext.getSocketFactory();
    }

    public static HostnameVerifier l() {
        return new b();
    }

    public static int a(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Exception unused) {
            return 2;
        }
    }

    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), BmLocated.HALF_TOP);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                if (TextUtils.isEmpty(line)) {
                    return null;
                }
                return line;
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String c() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet6Address) && inetAddressNextElement.getHostAddress() != null && !inetAddressNextElement.getHostAddress().startsWith("fe80:")) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String d(Context context) {
        return "&per=" + a(context, "android.permission.ACCESS_COARSE_LOCATION") + "|" + a(context, "android.permission.ACCESS_FINE_LOCATION") + "|" + a(context, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static String e(Context context) {
        int type = -1;
        if (context != null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                    type = activeNetworkInfo.getType();
                }
            } catch (Throwable unused) {
            }
        }
        return "&netc=" + type;
    }

    public static String f(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String g() {
        try {
            File file = new File(com.baidu.location.f.getServiceContext().getFilesDir() + File.separator + "lldt");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean h(Context context) {
        if (context == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 31 && a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 && a(context, "android.permission.ACCESS_COARSE_LOCATION") == 1;
    }

    public static boolean i(Context context) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
        } catch (Exception unused) {
        }
    }

    public static int a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0 ? 1 : 0;
        } catch (Exception unused) {
            return 1;
        }
    }

    public static boolean b() {
        return false;
    }

    public static boolean c(Context context) {
        int iA;
        if (context != null) {
            try {
                iA = a(context, "android.permission.ACCESS_COARSE_LOCATION");
            } catch (Exception e2) {
                e2.printStackTrace();
                iA = 1;
            }
            boolean z2 = iA == 1;
            if (z2) {
                try {
                    if (Settings.Secure.getInt(context.getContentResolver(), "location_mode", 1) == 0) {
                        return false;
                    }
                } catch (Exception unused) {
                }
            }
            return z2;
        }
        return true;
    }

    public static String d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("enc3")) {
                return new String(b(Base64.decode(jSONObject.optString("enc3").getBytes(), 0)), "UTF-8");
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static int a(Object obj, String str) throws Exception {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return ((Integer) declaredMethod.invoke(obj, null)).intValue();
    }

    public static boolean b(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static int a(String str, String str2, String str3) {
        int iIndexOf;
        int length;
        int iIndexOf2;
        String strSubstring;
        if (str != null && !str.equals("") && (iIndexOf = str.indexOf(str2)) != -1 && (iIndexOf2 = str.indexOf(str3, (length = iIndexOf + str2.length()))) != -1 && (strSubstring = str.substring(length, iIndexOf2)) != null && !strSubstring.equals("")) {
            try {
                return Integer.parseInt(strSubstring);
            } catch (NumberFormatException unused) {
            }
        }
        return LinearLayoutManager.INVALID_OFFSET;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x002e: MOVE (r4 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:21:0x002d */
    public static byte[] b(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        IOException e2;
        GZIPInputStream gZIPInputStream2;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream3 = null;
        try {
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[2048];
                    while (true) {
                        int i2 = gZIPInputStream.read(bArr2);
                        if (i2 < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i2);
                    }
                } catch (IOException e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream3 = gZIPInputStream2;
                if (gZIPInputStream3 != null) {
                    try {
                        gZIPInputStream3.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            gZIPInputStream = null;
            e2 = e6;
        } catch (Throwable th3) {
            th = th3;
            if (gZIPInputStream3 != null) {
                gZIPInputStream3.close();
            }
            throw th;
        }
        gZIPInputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static String a() {
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        return String.format(Locale.CHINA, "%d-%02d-%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(i2), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    public static String a(com.baidu.location.c.b bVar, m mVar, Location location, String str, int i2) {
        return a(bVar, mVar, location, str, i2, false);
    }

    public static String a(com.baidu.location.c.b bVar, m mVar, Location location, String str, int i2, boolean z2) {
        String strB;
        StringBuffer stringBuffer = new StringBuffer(2048);
        if (bVar != null && (strB = com.baidu.location.c.h.a().b(bVar)) != null) {
            stringBuffer.append(strB);
        }
        if (mVar != null) {
            String strA = com.baidu.location.c.h.a().a(i2 == 0 ? t : M, true, mVar, L);
            if (strA != null) {
                stringBuffer.append(strA);
            }
        }
        if (location != null) {
            String strB2 = (c == 0 || i2 == 0) ? com.baidu.location.c.f.b(location) : com.baidu.location.c.f.c(location);
            if (strB2 != null) {
                stringBuffer.append(strB2);
            }
        }
        String strA2 = c.a().a(i2 == 0);
        if (strA2 != null) {
            stringBuffer.append(strA2);
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(com.baidu.location.c.f.a().m());
        String strA3 = com.baidu.location.c.h.a().a(bVar);
        if (strA3 != null && strA3.length() + stringBuffer.length() < 2000) {
            stringBuffer.append(strA3);
        }
        String string = stringBuffer.toString();
        if (location != null && mVar != null) {
            try {
                float speed = location.getSpeed();
                int i3 = c;
                int iA = com.baidu.location.c.h.a().a(mVar);
                int iA2 = mVar.a();
                boolean z3 = mVar.d;
                if (speed < E && ((i3 == 1 || i3 == 0) && (iA < G || z3))) {
                    m = 1;
                    return string;
                }
                if (speed < F && ((i3 == 1 || i3 == 0 || i3 == 3) && (iA < H || iA2 > I))) {
                    m = 2;
                    return string;
                }
            } catch (Exception unused) {
                m = 3;
                return string;
            }
        }
        m = 3;
        return string;
    }

    public static String a(String str) {
        return Jni.en1(l + ";" + str);
    }

    public static String a(byte[] bArr, String str, boolean z2) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (z2) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
            sb.append(str);
        }
        return sb.toString();
    }

    public static String a(byte[] bArr, boolean z2) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return a(messageDigest.digest(), "", z2);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static boolean a(double d2, double d3) {
        return Math.abs(d2 - d3) <= 1.192092896E-7d;
    }

    public static boolean a(float f2, float f3) {
        return Math.abs(f2 - f3) <= 1.1920929E-7f;
    }

    public static boolean a(Location location) {
        String str;
        if (location != null && (str = k0) != null && "huawei".equalsIgnoreCase(str)) {
            try {
                Bundle extras = location.getExtras();
                if (extras != null && (extras.getInt("SourceType") & BmTrackAnimation.TRACK_MOVE_FORWARD) == 128) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean a(BDLocation bDLocation) {
        int locType = bDLocation.getLocType();
        return (locType > 100 && locType < 200) || locType == 62;
    }

    public static boolean a(int[] iArr) {
        if (iArr != null && iArr.length >= 18) {
            for (int i2 : iArr) {
                if (i2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
