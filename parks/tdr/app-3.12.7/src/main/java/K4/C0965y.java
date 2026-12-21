package K4;

import java.util.Arrays;

/* JADX INFO: renamed from: K4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C0965y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0963w f4566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0963w f4567c;

    /* synthetic */ C0965y(String str, C0964x c0964x) {
        C0963w c0963w = new C0963w();
        this.f4566b = c0963w;
        this.f4567c = c0963w;
        str.getClass();
        this.f4565a = str;
    }

    public final C0965y a(String str, Object obj) {
        C0963w c0963w = new C0963w();
        this.f4567c.f4564c = c0963w;
        this.f4567c = c0963w;
        c0963w.f4563b = obj;
        c0963w.f4562a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f4565a);
        sb2.append('{');
        C0963w c0963w = this.f4566b.f4564c;
        String str = "";
        while (c0963w != null) {
            Object obj = c0963w.f4563b;
            sb2.append(str);
            String str2 = c0963w.f4562a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c0963w = c0963w.f4564c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
