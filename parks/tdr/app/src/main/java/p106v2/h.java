package p106v2;

import A2.d;
import p082q2.c;
import p082q2.l;

/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f20311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20312c;

    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a a(int i5) {
            if (i5 == 1) {
                return MERGE;
            }
            if (i5 == 2) {
                return ADD;
            }
            if (i5 == 3) {
                return SUBTRACT;
            }
            if (i5 != 4) {
                return i5 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public h(String str, a aVar, boolean z4) {
        this.f20310a = str;
        this.f20311b = aVar;
        this.f20312c = z4;
    }

    @Override // p106v2.b
    public c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        if (aVar.n()) {
            return new l(this);
        }
        d.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f20311b;
    }

    public String c() {
        return this.f20310a;
    }

    public boolean d() {
        return this.f20312c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f20311b + '}';
    }
}
