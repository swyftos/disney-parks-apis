package p074p;

import android.util.Size;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import p062m0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class p implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f19265a;

    /* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Surface> f19266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Size f19267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f19268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f19269d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f19270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f19271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f19272g;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f19267b.equals(aVar.f19267b) || this.f19268c != aVar.f19268c || this.f19269d != aVar.f19269d || this.f19271f != aVar.f19271f || this.f19272g != aVar.f19272g || !Objects.equals(this.f19270e, aVar.f19270e)) {
                return false;
            }
            int iMin = Math.min(this.f19266a.size(), aVar.f19266a.size());
            for (int i5 = 0; i5 < iMin; i5++) {
                if (this.f19266a.get(i5) != aVar.f19266a.get(i5)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f19266a.hashCode() ^ 31;
            int i5 = this.f19269d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f19267b.hashCode() ^ ((i5 << 5) - i5);
            int i6 = this.f19268c ^ ((iHashCode2 << 5) - iHashCode2);
            int i7 = (this.f19271f ? 1 : 0) ^ ((i6 << 5) - i6);
            int i8 = (i7 << 5) - i7;
            String str = this.f19270e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i8;
            return Long.hashCode(this.f19272g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    p(Object obj) {
        this.f19265a = obj;
    }

    @Override // p.k.a
    public Surface a() {
        List<Surface> list = ((a) this.f19265a).f19266a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    @Override // p.k.a
    public void c(Surface surface) {
        h.h(surface, "Surface must not be null");
        if (a() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!i()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // p.k.a
    public void d(long j5) {
        ((a) this.f19265a).f19272g = j5;
    }

    @Override // p.k.a
    public void e(String str) {
        ((a) this.f19265a).f19270e = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return Objects.equals(this.f19265a, ((p) obj).f19265a);
        }
        return false;
    }

    @Override // p.k.a
    public void f() {
        ((a) this.f19265a).f19271f = true;
    }

    @Override // p.k.a
    public Object h() {
        return null;
    }

    public int hashCode() {
        return this.f19265a.hashCode();
    }

    boolean i() {
        return ((a) this.f19265a).f19271f;
    }

    @Override // p.k.a
    public void b(long j5) {
    }

    @Override // p.k.a
    public void g(int i5) {
    }
}
