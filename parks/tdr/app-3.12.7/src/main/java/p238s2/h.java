package p238s2;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f51328d = "\r";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f51330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f51331c;

    public h(String str, float f10, float f11) {
        this.f51329a = str;
        this.f51331c = f11;
        this.f51330b = f10;
    }

    public boolean a(String str) {
        if (this.f51329a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f51329a.endsWith(f51328d)) {
            String str2 = this.f51329a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
