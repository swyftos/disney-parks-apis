package p097t2;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f19887d = "\r";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19890c;

    public h(String str, float f5, float f6) {
        this.f19888a = str;
        this.f19890c = f6;
        this.f19889b = f5;
    }

    public boolean a(String str) {
        if (this.f19888a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f19888a.endsWith(f19887d)) {
            String str2 = this.f19888a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
