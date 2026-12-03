package p019d2;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: ContentUriTriggers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<a> f16890a = new HashSet();

    /* JADX INFO: compiled from: ContentUriTriggers.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f16891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f16892b;

        a(Uri uri, boolean z4) {
            this.f16891a = uri;
            this.f16892b = z4;
        }

        public Uri a() {
            return this.f16891a;
        }

        public boolean b() {
            return this.f16892b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f16892b == aVar.f16892b && this.f16891a.equals(aVar.f16891a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f16891a.hashCode() * 31) + (this.f16892b ? 1 : 0);
        }
    }

    public void a(Uri uri, boolean z4) {
        this.f16890a.add(new a(uri, z4));
    }

    public Set<a> b() {
        return this.f16890a;
    }

    public int c() {
        return this.f16890a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f16890a.equals(((c) obj).f16890a);
    }

    public int hashCode() {
        return this.f16890a.hashCode();
    }
}
