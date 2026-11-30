package com.threatmetrix.TrustDefenderMobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.UByte;
import org.apache.http.Header;
import org.apache.http.message.BasicHeader;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class StringUtils {
    private static final String TAG = "StringUtils";
    private static final char[] hexArray = "0123456789abcdef".toCharArray();
    private static final MessageDigest m_md5Digest;
    private static final MessageDigest m_sha1Digest;

    static {
        MessageDigest messageDigest;
        MessageDigest messageDigest2 = null;
        if (NativeGatherer.INSTANCE.isAvailable()) {
            messageDigest = null;
        } else {
            try {
                messageDigest = MessageDigest.getInstance("SHA1");
            } catch (NoSuchAlgorithmException unused) {
                messageDigest = null;
            }
        }
        m_sha1Digest = messageDigest;
        if (!NativeGatherer.INSTANCE.isAvailable()) {
            try {
                messageDigest2 = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        m_md5Digest = messageDigest2;
    }

    StringUtils() {
    }

    static String ListToSeperatedString(List<String> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : list) {
            if (!str2.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(str);
                }
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    static String MD5(String str) {
        String strBytesToHex;
        if (str == null || str.isEmpty()) {
            return Utils.Str.EMPTY_STRING;
        }
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            return nativeGatherer.md5(str);
        }
        MessageDigest messageDigest = m_md5Digest;
        if (messageDigest == null) {
            return Utils.Str.EMPTY_STRING;
        }
        synchronized (messageDigest) {
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            messageDigest.reset();
            strBytesToHex = bytesToHex(bArrDigest);
        }
        return strBytesToHex;
    }

    static String SHA1(String str) {
        String strBytesToHex;
        if (str == null || str.isEmpty()) {
            return Utils.Str.EMPTY_STRING;
        }
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            return nativeGatherer.sha1(str);
        }
        MessageDigest messageDigest = m_sha1Digest;
        if (messageDigest == null) {
            return Utils.Str.EMPTY_STRING;
        }
        synchronized (messageDigest) {
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            messageDigest.reset();
            strBytesToHex = bytesToHex(bArrDigest);
        }
        return strBytesToHex;
    }

    private static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = b & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = hexArray;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    private static Header[] mapToHeader(Map<String, String> map) {
        Header[] headerArr = new Header[map.size()];
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!entry.getKey().isEmpty() && !entry.getValue().isEmpty()) {
                headerArr[i] = new BasicHeader(entry.getKey(), entry.getValue());
                i++;
            }
        }
        return (Header[]) Arrays.copyOf(headerArr, i);
    }

    static String new_session_id() {
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        return nativeGatherer.isAvailable() ? nativeGatherer.getRandomString(32) : UUID.randomUUID().toString().toLowerCase(Locale.US).replaceAll("-", Utils.Str.EMPTY_STRING);
    }

    static List<String> splitNonRegex(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            int iIndexOf = str.indexOf(str2);
            if (iIndexOf == -1) {
                break;
            }
            if (iIndexOf > 1) {
                arrayList.add(str.substring(0, iIndexOf));
            }
            str = str.substring(iIndexOf + str2.length());
        }
        if (!str.isEmpty()) {
            arrayList.add(str);
        }
        return arrayList;
    }

    static Map<String, String> splitQuery(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : splitNonRegex(str, "&")) {
            int iIndexOf = str2.indexOf("=");
            try {
                linkedHashMap.put(URLDecoder.decode(str2.substring(0, iIndexOf), Constants.UTF_8), URLDecoder.decode(str2.substring(iIndexOf + 1), Constants.UTF_8));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return linkedHashMap;
    }

    static String urlEncode(String str) {
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            return nativeGatherer.urlEncode(str);
        }
        try {
            return URLEncoder.encode(str, Constants.UTF_8);
        } catch (UnsupportedEncodingException e) {
            LogInstrumentation.e(TAG, "Failed url encoding", e);
            return null;
        }
    }

    static String xor(String str, String str2) {
        NativeGatherer nativeGatherer = NativeGatherer.INSTANCE;
        if (nativeGatherer.isAvailable()) {
            return nativeGatherer.xor(str, str2);
        }
        String str3 = str.length() + "&";
        byte[] bArr = new byte[str.length() + str3.length()];
        int length = str2.length();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < str3.length()) {
            int i4 = i2 + 1;
            int i5 = i3 + 1;
            bArr[i2] = (byte) ((((byte) str2.charAt(i3)) & 10) ^ ((byte) str3.charAt(i)));
            i3 = i5 >= length ? 0 : i5;
            i++;
            i2 = i4;
        }
        int i6 = 0;
        while (i6 < str.length()) {
            int i7 = i2 + 1;
            int i8 = i3 + 1;
            bArr[i2] = (byte) ((((byte) str2.charAt(i3)) & 10) ^ ((byte) str.charAt(i6)));
            i3 = i8 >= length ? 0 : i8;
            i6++;
            i2 = i7;
        }
        return bytesToHex(bArr);
    }
}
