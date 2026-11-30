package co.ujet.android.common.util;

import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JwtUtil {
    public static boolean a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 3) {
            return false;
        }
        try {
            byte[] bArrDecode = Base64.decode(strArrSplit[1], 8);
            str2 = bArrDecode == null ? null : new String(bArrDecode, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
        }
        if (str2 == null) {
            return false;
        }
        try {
            new JSONObject(str2);
            return true;
        } catch (JSONException unused2) {
            return false;
        }
    }
}
