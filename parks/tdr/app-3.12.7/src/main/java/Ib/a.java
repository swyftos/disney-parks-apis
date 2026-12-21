package Ib;

import android.os.Build;

/* JADX INFO: compiled from: AndroidModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f3047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f3048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f3049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f3050d;

    public a(String str, String str2, String str3, String str4) {
        this.f3047a = str;
        this.f3048b = str2;
        this.f3049c = str3;
        this.f3050d = str4;
    }

    public static a a() {
        return new a(Build.VERSION.RELEASE, Build.ID, Build.MODEL, Build.MANUFACTURER);
    }

    public String b() {
        return this.f3048b;
    }

    public String c() {
        return this.f3050d;
    }

    public String d() {
        return this.f3049c;
    }

    public String e() {
        return this.f3047a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int f(a aVar) {
        boolean zEqualsIgnoreCase = this.f3050d.equalsIgnoreCase(aVar.f3050d);
        ?? r10 = zEqualsIgnoreCase;
        if (zEqualsIgnoreCase && this.f3049c.equals(aVar.f3049c)) {
            r10 = zEqualsIgnoreCase;
            r10 = 2;
        }
        r10 = zEqualsIgnoreCase;
        ?? r11 = r10;
        if (r10 == 2 && this.f3048b.equals(aVar.f3048b)) {
            r11 = r10;
            r11 = 3;
        }
        if (r11 == 3 && this.f3047a.equals(aVar.f3047a)) {
            r11 = 4;
        }
        Jb.d.a("AndroidModel", "Score is %s for %s compared to %s", Integer.valueOf((int) r11), toString(), aVar);
        return r11;
    }

    public String toString() {
        return "" + this.f3050d + ";" + this.f3049c + ";" + this.f3048b + ";" + this.f3047a;
    }
}
