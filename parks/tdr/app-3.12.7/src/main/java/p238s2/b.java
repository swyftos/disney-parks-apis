package p238s2;

/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f51300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f51301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f51303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f51304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f51305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f51306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f51307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f51308k;

    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10) {
        this.f51298a = str;
        this.f51299b = str2;
        this.f51300c = f10;
        this.f51301d = aVar;
        this.f51302e = i10;
        this.f51303f = f11;
        this.f51304g = f12;
        this.f51305h = i11;
        this.f51306i = i12;
        this.f51307j = f13;
        this.f51308k = z10;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f51298a.hashCode() * 31) + this.f51299b.hashCode()) * 31) + this.f51300c)) * 31) + this.f51301d.ordinal()) * 31) + this.f51302e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f51303f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f51305h;
    }
}
