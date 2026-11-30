package de;

import ud.z;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class j implements c {
    private final String a;
    private final a b;
    private final boolean c;

    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a forId(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i != 4) {
                return i != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public j(String str, a aVar, boolean z) {
        this.a = str;
        this.b = aVar;
        this.c = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        if (pVar.k0(z.MergePathsApi19)) {
            return new wd.l(this);
        }
        ie.e.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.b + '}';
    }
}
