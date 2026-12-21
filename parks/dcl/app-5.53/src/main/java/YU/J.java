package YU;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class J {
    public static char[] UdH;

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String UuL(String str) {
        if (UdH == null) {
            UdH = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 90) % 63;
                UdH[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ UdH[i3])));
        }
        return new String(cArr);
    }

    public static String encode(String str) {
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
