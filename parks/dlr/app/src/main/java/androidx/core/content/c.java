package androidx.core.content;

import android.content.LocusId;
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocusId f7276b;

    private static class a {
        static LocusId a(String str) {
            return new LocusId(str);
        }

        static String b(LocusId locusId) {
            return locusId.getId();
        }
    }

    public c(String str) {
        this.f7275a = (String) j.n(str, "id cannot be empty");
        this.f7276b = a.a(str);
    }

    private String a() {
        return this.f7275a.length() + "_chars";
    }

    public static c c(LocusId locusId) {
        j.k(locusId, "locusId cannot be null");
        return new c((String) j.n(a.b(locusId), "id cannot be empty"));
    }

    public LocusId b() {
        return this.f7276b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.f7275a;
        if (str == null) {
            return cVar.f7275a == null;
        }
        return str.equals(cVar.f7275a);
    }

    public int hashCode() {
        String str = this.f7275a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + a() + "]";
    }
}
