package p264u2;

import p199p2.c;
import p199p2.l;
import p329z2.d;

/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f54890c;

    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a a(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public h(String str, a aVar, boolean z10) {
        this.f54888a = str;
        this.f54889b = aVar;
        this.f54890c = z10;
    }

    @Override // p264u2.b
    public c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        if (aVar.n()) {
            return new l(this);
        }
        d.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f54889b;
    }

    public String c() {
        return this.f54888a;
    }

    public boolean d() {
        return this.f54890c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f54889b + '}';
    }
}
