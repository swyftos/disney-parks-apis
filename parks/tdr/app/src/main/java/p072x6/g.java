package p072x6;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
import p068w6.a;
import p068w6.b;

/* JADX INFO: compiled from: StaticCluster.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class g<T extends b> implements a<T> {
    private final LatLng a;
    private final Collection<T> b = new LinkedHashSet();

    public g(LatLng latLng) {
        this.a = latLng;
    }

    @Override // p068w6.a
    public Collection<T> a() {
        return this.b;
    }

    public boolean b(T t) {
        return this.b.add(t);
    }

    public boolean c(T t) {
        return this.b.remove(t);
    }

    @Override // p068w6.a
    public int d() {
        return this.b.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.a.equals(this.a) && gVar.b.equals(this.b);
    }

    @Override // p068w6.a
    public LatLng getPosition() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.a + ", mItems.size=" + this.b.size() + '}';
    }
}
