package ff0;

import com.coroutines.MMEConstants;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class h {
    public static String a(String str, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(d(str, 0, obj, sb)));
        return sb.toString();
    }

    public static String b(String str, Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(d(str, d(str, 0, obj, sb), obj2, sb)));
        return sb.toString();
    }

    public static String c(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        int iD = 0;
        for (Object obj : objArr) {
            iD = d(str, iD, obj, sb);
        }
        sb.append(str.substring(iD));
        return sb.toString();
    }

    private static int d(String str, int i, Object obj, StringBuilder sb) {
        while (i < str.length()) {
            int iIndexOf = str.indexOf("{}", i);
            if (iIndexOf < 0) {
                sb.append(str.substring(i));
                return str.length();
            }
            if (iIndexOf > 0) {
                int i2 = iIndexOf - 1;
                if (str.charAt(i2) == '\\') {
                    sb.append(str.substring(i, i2));
                    i = iIndexOf + 2;
                    sb.append(str.substring(iIndexOf, i));
                }
            }
            sb.append(str.substring(i, iIndexOf));
            sb.append(obj == null ? MMEConstants.EMPTY : obj.toString());
            return iIndexOf + 2;
        }
        return str.length();
    }
}
