package a6;

import com.google.common.base.p;
import x5.u;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class e implements u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f606b;

    public e(float f6, float f7) {
        p.e(f6 >= -90.0f && f6 <= 90.0f && f7 >= -180.0f && f7 <= 180.0f, "Invalid latitude or longitude");
        this.f605a = f6;
        this.f606b = f7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f605a == eVar.f605a && this.f606b == eVar.f606b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + com.google.common.primitives.d.a(this.f605a)) * 31) + com.google.common.primitives.d.a(this.f606b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f605a + ", longitude=" + this.f606b;
    }
}
