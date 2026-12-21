package p196p;

import android.util.Size;
import android.view.Surface;
import java.util.List;
import java.util.Objects;
import p146l0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class p implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f49816a;

    /* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Surface> f49817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Size f49818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f49819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f49820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f49821e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f49822f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f49823g;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f49818b.equals(aVar.f49818b) || this.f49819c != aVar.f49819c || this.f49820d != aVar.f49820d || this.f49822f != aVar.f49822f || this.f49823g != aVar.f49823g || !Objects.equals(this.f49821e, aVar.f49821e)) {
                return false;
            }
            int iMin = Math.min(this.f49817a.size(), aVar.f49817a.size());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.f49817a.get(i10) != aVar.f49817a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f49817a.hashCode() ^ 31;
            int i10 = this.f49820d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f49818b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f49819c ^ ((iHashCode2 << 5) - iHashCode2);
            int i12 = (this.f49822f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f49821e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i13;
            return Long.hashCode(this.f49823g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    p(Object obj) {
        this.f49816a = obj;
    }

    @Override // p.k.a
    public Surface a() {
        List<Surface> list = ((a) this.f49816a).f49817a;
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
    public void d(long j10) {
        ((a) this.f49816a).f49823g = j10;
    }

    @Override // p.k.a
    public void e(String str) {
        ((a) this.f49816a).f49821e = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return Objects.equals(this.f49816a, ((p) obj).f49816a);
        }
        return false;
    }

    @Override // p.k.a
    public void f() {
        ((a) this.f49816a).f49822f = true;
    }

    @Override // p.k.a
    public Object h() {
        return null;
    }

    public int hashCode() {
        return this.f49816a.hashCode();
    }

    boolean i() {
        return ((a) this.f49816a).f49822f;
    }

    @Override // p.k.a
    public void b(long j10) {
    }

    @Override // p.k.a
    public void g(int i10) {
    }
}
