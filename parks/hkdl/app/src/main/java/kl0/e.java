package kl0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e {
    public static String a(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            int i3 = 1;
            while (i2 < length && cCharAt == str.charAt(i2)) {
                i3++;
                i2++;
            }
            if (i3 > 1) {
                sb.append(String.valueOf(i3));
            }
            sb.append(cCharAt);
            i = i2;
        }
        return sb.toString();
    }
}
