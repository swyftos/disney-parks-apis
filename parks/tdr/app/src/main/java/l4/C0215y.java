package L4;

import java.util.Arrays;

/* JADX INFO: renamed from: L4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0215y {
    private final String a;
    private final C0213w b;
    private C0213w c;

    /* synthetic */ C0215y(String str, C0214x c0214x) {
        C0213w c0213w = new C0213w();
        this.b = c0213w;
        this.c = c0213w;
        str.getClass();
        this.a = str;
    }

    public final C0215y a(String str, Object obj) {
        C0213w c0213w = new C0213w();
        this.c.c = c0213w;
        this.c = c0213w;
        c0213w.b = obj;
        c0213w.a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        C0213w c0213w = this.b.c;
        String str = "";
        while (c0213w != null) {
            Object obj = c0213w.b;
            sb.append(str);
            String str2 = c0213w.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c0213w = c0213w.c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
