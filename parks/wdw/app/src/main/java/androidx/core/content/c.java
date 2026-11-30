package androidx.core.content;

import android.content.LocusId;
import x4.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocusId f7093b;

    private static class a {
        static LocusId a(String str) {
            return new LocusId(str);
        }

        static String b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public c(String str) {
        this.f7092a = (String) j.n(str, "id cannot be empty");
        this.f7093b = a.a(str);
    }

    private String a() {
        return this.f7092a.length() + "_chars";
    }

    public static c c(LocusId locusId) {
        j.k(locusId, "locusId cannot be null");
        return new c((String) j.n(a.b(locusId), "id cannot be empty"));
    }

    public LocusId b() {
        return this.f7093b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f7092a;
        if (str == null) {
            return cVar.f7092a == null;
        }
        return str.equals(cVar.f7092a);
    }

    public int hashCode() {
        String str = this.f7092a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + a() + "]";
    }
}
