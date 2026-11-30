package com.threatmetrix.TrustDefenderMobile;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class InfoGatherer {
    private static final String TAG = "InfoGatherer";

    static class TZInfo {
        int gmtOffset = 0;
        int dstDiff = 0;

        TZInfo() {
        }
    }

    InfoGatherer() {
    }

    static List<String> checkURLs(Context context, List<String> list) throws InterruptedException {
        URI uri;
        String host;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            String[] strArrCheckURLs = NativeGatherer.INSTANCE.checkURLs((String[]) list.toArray(new String[list.size()]));
            String str = Build.TAGS;
            PackageManager packageManager = context.getPackageManager();
            Iterator<String> it = list.iterator();
            while (true) {
                zContains = false;
                zContains = false;
                zContains = false;
                zContains = false;
                zContains = false;
                boolean zContains = false;
                if (!it.hasNext()) {
                    list.size();
                    if (strArrCheckURLs != null && strArrCheckURLs.length > 0) {
                        for (String str2 : strArrCheckURLs) {
                            arrayList.add("z" + str2);
                        }
                    }
                    Collections.sort(arrayList);
                    if (arrayList.isEmpty() || !Log.isLoggable(TAG, 3)) {
                        break;
                        break;
                    }
                    StringUtils.ListToSeperatedString(arrayList, ";");
                    break;
                }
                String next = it.next();
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException();
                }
                try {
                    uri = new URI(next);
                } catch (URISyntaxException unused) {
                    uri = null;
                }
                if (uri != null) {
                    if (uri.getScheme().equals("file")) {
                        zContains = new File(uri).exists();
                    } else if (uri.getScheme().equals("tags")) {
                        if (str != null && (host = uri.getHost()) != null && !host.isEmpty()) {
                            zContains = str.contains(host);
                        }
                    } else if (uri.getScheme().equals("pkg") && packageManager != null) {
                        try {
                            packageManager.getPackageInfo(uri.getHost(), 1);
                            zContains = true;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                    if (zContains) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    private static String getCPUInfo() {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, "Processor", "BogoMips", "Hardware", "Serial");
        return getInfoFromFile("/proc/cpuinfo", arrayList, ":");
    }

    static String getDeviceFingerprint(Context context, Context context2) {
        StringBuilder sb = new StringBuilder();
        if (Thread.currentThread().isInterrupted()) {
            return Utils.Str.EMPTY_STRING;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService("phone");
        sb.append(telephonyManager.getPhoneType() == 1 ? telephonyManager.getNetworkOperatorName() : "Unknown");
        sb.append(telephonyManager.getSimCountryIso());
        StatWrapper statWrapper = new StatWrapper(Environment.getDataDirectory().getPath());
        sb.append((((statWrapper.getBlockCount() * statWrapper.getBlockSize()) / 1024.0f) / 1024.0f) / 1024.0f);
        DisplayWrapper displayWrapper = new DisplayWrapper(((WindowManager) context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX)).getDefaultDisplay());
        sb.append(displayWrapper.getWidth());
        sb.append("x");
        sb.append(displayWrapper.getHeight());
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, "Processor", "BogoMips", "Hardware", "Serial");
        sb.append(getInfoFromFile("/proc/cpuinfo", arrayList, ":"));
        ArrayList arrayList2 = new ArrayList();
        Collections.addAll(arrayList2, "MemTotal");
        sb.append(getInfoFromFile("/proc/meminfo", arrayList2, ":"));
        sb.append(Build.DEVICE);
        sb.append(Constants.SINGLE_SPACE);
        sb.append(Build.MODEL);
        sb.append(Constants.SINGLE_SPACE);
        sb.append(Build.PRODUCT);
        sb.append(Constants.SINGLE_SPACE);
        sb.append(Build.MANUFACTURER);
        sb.append(Constants.SINGLE_SPACE);
        sb.append(Build.VERSION.RELEASE);
        return StringUtils.MD5(sb.toString());
    }

    static String getDeviceState() {
        StringBuilder sb = new StringBuilder();
        StatWrapper statWrapper = new StatWrapper(Environment.getDataDirectory().getPath());
        long blockSize = statWrapper.getBlockSize();
        long availableBlocks = statWrapper.getAvailableBlocks();
        sb.append(availableBlocks * blockSize != 0 ? (((availableBlocks * blockSize) / 1024.0f) / 1024.0f) / 1024.0f : 1.0f);
        sb.append(" - ");
        sb.append(Long.toString((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000));
        StringUtils.MD5(sb.toString());
        return StringUtils.MD5(sb.toString());
    }

    static String getFontHashAndCount(StringBuilder sb) {
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            List<String> fontList = nativeGatherer.getFontList("/system/fonts");
            if (fontList == null || fontList.isEmpty() || fontList.size() != 2) {
                return null;
            }
            String str = fontList.get(0);
            sb.append(fontList.get(1));
            return str;
        }
        ArrayList arrayList = new ArrayList();
        String[] list = new File("/system/fonts/").list();
        if (list != null) {
            for (String str2 : list) {
                if (str2 != null && str2.endsWith(".ttf")) {
                    StringBuilder sb2 = new StringBuilder(str2);
                    arrayList.add(sb2.substring(0, sb2.length() - 4));
                }
            }
        }
        StringBuilder sb3 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb3.append((String) it.next());
        }
        sb.append(arrayList.size());
        return StringUtils.MD5(sb3.toString());
    }

    private static List<String> getFontList() {
        ArrayList arrayList = new ArrayList();
        String[] list = new File("/system/fonts/").list();
        if (list != null) {
            for (String str : list) {
                if (str != null && str.endsWith(".ttf")) {
                    StringBuilder sb = new StringBuilder(str);
                    arrayList.add(sb.substring(0, sb.length() - 4));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00aa A[Catch: all -> 0x0069, IOException -> 0x00b6, TryCatch #6 {IOException -> 0x00b6, all -> 0x0069, blocks: (B:9:0x0024, B:14:0x0030, B:16:0x0036, B:18:0x0040, B:20:0x0051, B:22:0x0057, B:24:0x005e, B:39:0x009e, B:41:0x00a4, B:43:0x00aa, B:44:0x00ad, B:27:0x006c, B:28:0x0075, B:30:0x007b, B:32:0x0087, B:34:0x008d, B:35:0x0090, B:36:0x0094, B:38:0x009a), top: B:65:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0024 A[SYNTHETIC] */
    private static String getInfoFromFile(String str, List<String> list, String str2) throws Throwable {
        StringBuilder sb = new StringBuilder();
        if (str != null && list != null && new File(str).exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(new File(str)));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String string = Utils.Str.EMPTY_STRING;
                            if (str2 == null || str2.isEmpty()) {
                                StringBuilder sb2 = new StringBuilder();
                                Iterator<String> it = list.iterator();
                                while (it.hasNext()) {
                                    if (line.contains(it.next())) {
                                        if (sb2.length() > 0) {
                                            sb2.append(",");
                                        }
                                        sb2.append(line);
                                    }
                                }
                                if (sb2.length() != 0) {
                                    string = sb2.toString();
                                }
                                if (string.isEmpty()) {
                                    if (sb.length() > 0) {
                                        sb.append(",");
                                    }
                                    sb.append(string);
                                }
                            } else {
                                List<String> listSplitNonRegex = StringUtils.splitNonRegex(line, str2);
                                if (!listSplitNonRegex.isEmpty()) {
                                    String strTrim = listSplitNonRegex.get(0).trim();
                                    if (strTrim.length() != 0) {
                                        if (list.contains(strTrim) && listSplitNonRegex.size() > 1) {
                                            string = listSplitNonRegex.get(1).trim();
                                        }
                                        if (string.isEmpty()) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(string);
                                        }
                                    }
                                }
                            }
                        } catch (IOException unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return sb.toString();
    }

    private static String getMemInfo() {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, "MemTotal");
        return getInfoFromFile("/proc/meminfo", arrayList, ":");
    }

    static boolean getTimeZoneInfo(TZInfo tZInfo) {
        if (tZInfo == null) {
            throw new IllegalArgumentException("tzInfo cannot be null");
        }
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone == null) {
            LogInstrumentation.w(TAG, "getTimeZoneInfo: FAILED");
            return false;
        }
        tZInfo.gmtOffset = timeZone.getRawOffset() / 60000;
        tZInfo.dstDiff = timeZone.getDSTSavings() / 60000;
        return true;
    }

    static String getURLs(List<URI> list) throws Throwable {
        Map<String, String> mapSplitQuery;
        boolean zContainsKey;
        String string;
        Object value;
        StringBuilder sb = new StringBuilder();
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (URI uri : list) {
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException();
            }
            if (uri != null) {
                if (uri.getScheme().equals("file")) {
                    File file = new File(uri.getPath());
                    String query = uri.getQuery();
                    if (query == null || query.isEmpty()) {
                        if (sb.length() > 0) {
                            sb.append(";");
                        }
                        sb.append(uri.getPath());
                        sb.append("=");
                        sb.append(file.exists() ? "true" : "false");
                    } else if (file.exists() && ((zContainsKey = (mapSplitQuery = StringUtils.splitQuery(query)).containsKey("grep")) || mapSplitQuery.containsKey("keys"))) {
                        String str = mapSplitQuery.get("sep");
                        if (!zContainsKey && (str == null || str.isEmpty())) {
                            str = ":";
                        }
                        String str2 = zContainsKey ? mapSplitQuery.get("grep") : mapSplitQuery.get("keys");
                        if (str2 == null || str2.isEmpty()) {
                            break;
                        }
                        String infoFromFile = getInfoFromFile(file.getAbsolutePath(), StringUtils.splitNonRegex(str2, ","), str);
                        if (infoFromFile != null && !infoFromFile.isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append(";");
                            }
                            sb.append(uri.getPath());
                            sb.append("=");
                            sb.append(infoFromFile);
                        }
                    }
                } else if (uri.getScheme().equals("intro")) {
                    try {
                        String host = uri.getHost();
                        String path = uri.getPath();
                        if (host != null && !host.isEmpty() && path != null && !path.isEmpty()) {
                            if (path.startsWith(Constants.SEPARATOR)) {
                                path = path.substring(1);
                            }
                            Class cls = WrapperHelper.getClass(host);
                            if (cls != null) {
                                Method method = WrapperHelper.getMethod(cls, path, new Class[0]);
                                if (method != null) {
                                    Object objInvoke = WrapperHelper.invoke(cls, method, new Object[0]);
                                    if (objInvoke != null && (string = objInvoke.toString()) != null) {
                                        if (sb.length() > 0) {
                                            sb.append(";");
                                        }
                                        sb.append(uri.getHost());
                                        sb.append(uri.getPath());
                                        sb.append("=");
                                        sb.append(string);
                                    }
                                } else {
                                    Field field = WrapperHelper.getField(cls, path);
                                    if (field != null && (value = WrapperHelper.getValue(cls, field)) != null && (value instanceof String)) {
                                        if (sb.length() > 0) {
                                            sb.append(";");
                                        }
                                        sb.append(uri.getHost());
                                        sb.append(uri.getPath());
                                        sb.append("=");
                                        sb.append((String) value);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        sb.length();
        return sb.toString();
    }
}
