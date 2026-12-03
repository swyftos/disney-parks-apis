package p066n;

import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.List;

/* JADX INFO: renamed from: n.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1218b extends L.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f18688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f18689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D<?> f18690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f18691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f18692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<E.b> f18693g;

    C1218b(String str, Class<?> cls, w wVar, D<?> d5, Size size, x xVar, List<E.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f18687a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f18688b = cls;
        if (wVar == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f18689c = wVar;
        if (d5 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f18690d = d5;
        this.f18691e = size;
        this.f18692f = xVar;
        this.f18693g = list;
    }

    @Override // n.L.k
    List<E.b> c() {
        return this.f18693g;
    }

    @Override // n.L.k
    w d() {
        return this.f18689c;
    }

    @Override // n.L.k
    x e() {
        return this.f18692f;
    }

    public boolean equals(Object obj) {
        Size size;
        x xVar;
        List<E.b> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof L.k) {
            L.k kVar = (L.k) obj;
            if (this.f18687a.equals(kVar.h()) && this.f18688b.equals(kVar.i()) && this.f18689c.equals(kVar.d()) && this.f18690d.equals(kVar.g()) && ((size = this.f18691e) != null ? size.equals(kVar.f()) : kVar.f() == null) && ((xVar = this.f18692f) != null ? xVar.equals(kVar.e()) : kVar.e() == null) && ((list = this.f18693g) != null ? list.equals(kVar.c()) : kVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // n.L.k
    Size f() {
        return this.f18691e;
    }

    @Override // n.L.k
    D<?> g() {
        return this.f18690d;
    }

    @Override // n.L.k
    String h() {
        return this.f18687a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f18687a.hashCode() ^ 1000003) * 1000003) ^ this.f18688b.hashCode()) * 1000003) ^ this.f18689c.hashCode()) * 1000003) ^ this.f18690d.hashCode()) * 1000003;
        Size size = this.f18691e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        x xVar = this.f18692f;
        int iHashCode3 = (iHashCode2 ^ (xVar == null ? 0 : xVar.hashCode())) * 1000003;
        List<E.b> list = this.f18693g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // n.L.k
    Class<?> i() {
        return this.f18688b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f18687a + ", useCaseType=" + this.f18688b + ", sessionConfig=" + this.f18689c + ", useCaseConfig=" + this.f18690d + ", surfaceResolution=" + this.f18691e + ", streamSpec=" + this.f18692f + ", captureTypes=" + this.f18693g + "}";
    }
}
