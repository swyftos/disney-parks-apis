package vp0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class i {
    public static byte[] a(String str) {
        return b(str, "US-ASCII");
    }

    public static byte[] b(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            throw d(str2);
        }
    }

    public static byte[] c(String str) {
        return b(str, Constants.UTF_8);
    }

    private static IllegalStateException d(String str) {
        return new IllegalStateException("Unknown or unsupported character set name: " + str);
    }

    public static String e(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            throw d(str);
        }
    }

    public static String f(byte[] bArr) {
        return e(bArr, Constants.UTF_8);
    }
}
