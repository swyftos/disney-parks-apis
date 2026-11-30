package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s43 implements LensesComponent.Lens {
    public final String a;
    public final String b;
    public final String c;
    public final Set d;
    public final Map e;
    public final Set f;
    public final LensesComponent.Lens.Facing g;
    public final Set h;
    public final String i;
    public final LensesComponent.Lens.Preview.Image j;

    public s43(String str, String str2, String str3, Set set, Map map, Set set2, LensesComponent.Lens.Facing facing, Set set3) {
        Object next;
        Object next2;
        vc0.j(str, "id");
        vc0.j(str2, "groupId");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
        this.e = map;
        this.f = set2;
        this.g = facing;
        this.h = set3;
        Iterator it = set.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((LensesComponent.Lens.Media.Image) next) instanceof LensesComponent.Lens.Media.Image.Png));
        LensesComponent.Lens.Media.Image image = (LensesComponent.Lens.Media.Image) next;
        this.i = image != null ? image.getUri() : null;
        Iterator it2 = this.f.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!(((LensesComponent.Lens.Media) next2) instanceof LensesComponent.Lens.Media.Image.Webp));
        LensesComponent.Lens.Media media = (LensesComponent.Lens.Media) next2;
        this.j = media != null ? new LensesComponent.Lens.Preview.Image(media.getUri()) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s43)) {
            return false;
        }
        s43 s43Var = (s43) obj;
        return vc0.f(this.a, s43Var.a) && vc0.f(this.b, s43Var.b) && vc0.f(this.c, s43Var.c) && vc0.f(this.d, s43Var.d) && vc0.f(this.e, s43Var.e) && vc0.f(this.f, s43Var.f) && this.g == s43Var.g && vc0.f(this.h, s43Var.h);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final LensesComponent.Lens.Facing getFacingPreference() {
        return this.g;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final String getGroupId() {
        return this.b;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final String getIconUri() {
        return this.i;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final Set getIcons() {
        return this.d;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final String getId() {
        return this.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final String getName() {
        return this.c;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final LensesComponent.Lens.Preview getPreview() {
        return this.j;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final Set getPreviews() {
        return this.f;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final Set getSnapcodes() {
        return this.h;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Lens
    public final Map getVendorData() {
        return this.e;
    }

    public final int hashCode() {
        int iA = c21.a(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iA + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        LensesComponent.Lens.Facing facing = this.g;
        return this.h.hashCode() + ((iHashCode + (facing != null ? facing.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Lens(id='" + this.a + "', groupId='" + this.b + "', name='" + this.c + "', icons='" + this.d + "', vendorData='" + this.e + "', previews='" + this.f + "', facingPreference='" + this.g + "', snapcodes='" + this.h + "')";
    }
}
