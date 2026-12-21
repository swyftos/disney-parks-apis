package p171n;

import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.List;

/* JADX INFO: renamed from: n.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4564b extends L.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f48436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f48437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D<?> f48438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f48439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f48440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<E.b> f48441g;

    C4564b(String str, Class<?> cls, w wVar, D<?> d10, Size size, x xVar, List<E.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f48435a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f48436b = cls;
        if (wVar == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f48437c = wVar;
        if (d10 == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f48438d = d10;
        this.f48439e = size;
        this.f48440f = xVar;
        this.f48441g = list;
    }

    @Override // n.L.k
    List<E.b> c() {
        return this.f48441g;
    }

    @Override // n.L.k
    w d() {
        return this.f48437c;
    }

    @Override // n.L.k
    x e() {
        return this.f48440f;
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
            if (this.f48435a.equals(kVar.h()) && this.f48436b.equals(kVar.i()) && this.f48437c.equals(kVar.d()) && this.f48438d.equals(kVar.g()) && ((size = this.f48439e) != null ? size.equals(kVar.f()) : kVar.f() == null) && ((xVar = this.f48440f) != null ? xVar.equals(kVar.e()) : kVar.e() == null) && ((list = this.f48441g) != null ? list.equals(kVar.c()) : kVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // n.L.k
    Size f() {
        return this.f48439e;
    }

    @Override // n.L.k
    D<?> g() {
        return this.f48438d;
    }

    @Override // n.L.k
    String h() {
        return this.f48435a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f48435a.hashCode() ^ 1000003) * 1000003) ^ this.f48436b.hashCode()) * 1000003) ^ this.f48437c.hashCode()) * 1000003) ^ this.f48438d.hashCode()) * 1000003;
        Size size = this.f48439e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        x xVar = this.f48440f;
        int iHashCode3 = (iHashCode2 ^ (xVar == null ? 0 : xVar.hashCode())) * 1000003;
        List<E.b> list = this.f48441g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // n.L.k
    Class<?> i() {
        return this.f48436b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f48435a + ", useCaseType=" + this.f48436b + ", sessionConfig=" + this.f48437c + ", useCaseConfig=" + this.f48438d + ", surfaceResolution=" + this.f48439e + ", streamSpec=" + this.f48440f + ", captureTypes=" + this.f48441g + "}";
    }
}
