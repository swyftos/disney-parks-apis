package p097t2;

/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f19860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f19862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f19866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f19867k;

    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f5, a aVar, int i5, float f6, float f7, int i6, int i7, float f8, boolean z4) {
        this.f19857a = str;
        this.f19858b = str2;
        this.f19859c = f5;
        this.f19860d = aVar;
        this.f19861e = i5;
        this.f19862f = f6;
        this.f19863g = f7;
        this.f19864h = i6;
        this.f19865i = i7;
        this.f19866j = f8;
        this.f19867k = z4;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f19857a.hashCode() * 31) + this.f19858b.hashCode()) * 31) + this.f19859c)) * 31) + this.f19860d.ordinal()) * 31) + this.f19861e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f19862f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f19864h;
    }
}
