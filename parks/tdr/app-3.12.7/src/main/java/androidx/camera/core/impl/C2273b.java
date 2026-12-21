package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import java.util.List;
import p261u.C5151x;
import p300x.u0;

/* JADX INFO: renamed from: androidx.camera.core.impl.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2273b extends AbstractC2272a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f16774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f16776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C5151x f16777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<E.b> f16778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f16779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f16780g;

    C2273b(u0 u0Var, int i10, Size size, C5151x c5151x, List<E.b> list, k kVar, Range<Integer> range) {
        if (u0Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f16774a = u0Var;
        this.f16775b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f16776c = size;
        if (c5151x == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f16777d = c5151x;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f16778e = list;
        this.f16779f = kVar;
        this.f16780g = range;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public List<E.b> b() {
        return this.f16778e;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public C5151x c() {
        return this.f16777d;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public int d() {
        return this.f16775b;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public k e() {
        return this.f16779f;
    }

    public boolean equals(Object obj) {
        k kVar;
        Range<Integer> range;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2272a) {
            AbstractC2272a abstractC2272a = (AbstractC2272a) obj;
            if (this.f16774a.equals(abstractC2272a.g()) && this.f16775b == abstractC2272a.d() && this.f16776c.equals(abstractC2272a.f()) && this.f16777d.equals(abstractC2272a.c()) && this.f16778e.equals(abstractC2272a.b()) && ((kVar = this.f16779f) != null ? kVar.equals(abstractC2272a.e()) : abstractC2272a.e() == null) && ((range = this.f16780g) != null ? range.equals(abstractC2272a.h()) : abstractC2272a.h() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public Size f() {
        return this.f16776c;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public u0 g() {
        return this.f16774a;
    }

    @Override // androidx.camera.core.impl.AbstractC2272a
    public Range<Integer> h() {
        return this.f16780g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f16774a.hashCode() ^ 1000003) * 1000003) ^ this.f16775b) * 1000003) ^ this.f16776c.hashCode()) * 1000003) ^ this.f16777d.hashCode()) * 1000003) ^ this.f16778e.hashCode()) * 1000003;
        k kVar = this.f16779f;
        int iHashCode2 = (iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Range<Integer> range = this.f16780g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f16774a + ", imageFormat=" + this.f16775b + ", size=" + this.f16776c + ", dynamicRange=" + this.f16777d + ", captureTypes=" + this.f16778e + ", implementationOptions=" + this.f16779f + ", targetFrameRate=" + this.f16780g + "}";
    }
}
