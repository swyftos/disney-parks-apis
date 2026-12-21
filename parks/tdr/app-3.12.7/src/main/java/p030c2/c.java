package p030c2;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: ContentUriTriggers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<a> f23102a = new HashSet();

    /* JADX INFO: compiled from: ContentUriTriggers.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f23103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f23104b;

        a(Uri uri, boolean z10) {
            this.f23103a = uri;
            this.f23104b = z10;
        }

        public Uri a() {
            return this.f23103a;
        }

        public boolean b() {
            return this.f23104b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f23104b == aVar.f23104b && this.f23103a.equals(aVar.f23103a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f23103a.hashCode() * 31) + (this.f23104b ? 1 : 0);
        }
    }

    public void a(Uri uri, boolean z10) {
        this.f23102a.add(new a(uri, z10));
    }

    public Set<a> b() {
        return this.f23102a;
    }

    public int c() {
        return this.f23102a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return this.f23102a.equals(((c) obj).f23102a);
    }

    public int hashCode() {
        return this.f23102a.hashCode();
    }
}
