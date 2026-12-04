package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p098u.C1402x;
import p112x.u0;

/* JADX INFO: renamed from: androidx.camera.core.impl.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0800b extends AbstractC0799a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f7422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f7424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1402x f7425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<E.b> f7426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f7427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f7428g;

    C0800b(u0 u0Var, int i5, Size size, C1402x c1402x, List<E.b> list, k kVar, Range<Integer> range) {
        if (u0Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f7422a = u0Var;
        this.f7423b = i5;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f7424c = size;
        if (c1402x == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f7425d = c1402x;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f7426e = list;
        this.f7427f = kVar;
        this.f7428g = range;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public List<E.b> b() {
        return this.f7426e;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public C1402x c() {
        return this.f7425d;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public int d() {
        return this.f7423b;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public k e() {
        return this.f7427f;
    }

    public boolean equals(Object obj) {
        k kVar;
        Range<Integer> range;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0799a) {
            AbstractC0799a abstractC0799a = (AbstractC0799a) obj;
            if (this.f7422a.equals(abstractC0799a.g()) && this.f7423b == abstractC0799a.d() && this.f7424c.equals(abstractC0799a.f()) && this.f7425d.equals(abstractC0799a.c()) && this.f7426e.equals(abstractC0799a.b()) && ((kVar = this.f7427f) != null ? kVar.equals(abstractC0799a.e()) : abstractC0799a.e() == null) && ((range = this.f7428g) != null ? range.equals(abstractC0799a.h()) : abstractC0799a.h() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public Size f() {
        return this.f7424c;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public u0 g() {
        return this.f7422a;
    }

    @Override // androidx.camera.core.impl.AbstractC0799a
    public Range<Integer> h() {
        return this.f7428g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f7422a.hashCode() ^ 1000003) * 1000003) ^ this.f7423b) * 1000003) ^ this.f7424c.hashCode()) * 1000003) ^ this.f7425d.hashCode()) * 1000003) ^ this.f7426e.hashCode()) * 1000003;
        k kVar = this.f7427f;
        int iHashCode2 = (iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Range<Integer> range = this.f7428g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f7422a + ", imageFormat=" + this.f7423b + ", size=" + this.f7424c + ", dynamicRange=" + this.f7425d + ", captureTypes=" + this.f7426e + ", implementationOptions=" + this.f7427f + ", targetFrameRate=" + this.f7428g + "}";
    }
}
