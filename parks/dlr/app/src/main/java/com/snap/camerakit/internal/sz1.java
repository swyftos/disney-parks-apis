package com.snap.camerakit.internal;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sz1 {
    public final Map a;
    public final Set b;
    public final Set c;
    public final Map d;
    public final Set e;

    public sz1(Map map, Set set, Set set2, Map map2, Set set3) {
        vc0.j(map, "vendorData");
        vc0.j(set, "icons");
        vc0.j(set2, "previews");
        vc0.j(map2, "featuresMetadata");
        vc0.j(set3, "snapcodes");
        this.a = map;
        this.b = set;
        this.c = set2;
        this.d = map2;
        this.e = set3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz1)) {
            return false;
        }
        sz1 sz1Var = (sz1) obj;
        return vc0.f(this.a, sz1Var.a) && vc0.f(this.b, sz1Var.b) && vc0.f(this.c, sz1Var.c) && vc0.f(this.d, sz1Var.d) && vc0.f(this.e, sz1Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CameraKitLensExtras(vendorData=" + this.a + ", icons=" + this.b + ", previews=" + this.c + ", featuresMetadata=" + this.d + ", snapcodes=" + this.e + ')';
    }
}
