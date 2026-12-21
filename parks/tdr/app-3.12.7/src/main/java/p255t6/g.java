package p255t6;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
import p242s6.a;
import p242s6.b;

/* JADX INFO: compiled from: StaticCluster.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g<T extends b> implements a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LatLng f51896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<T> f51897b = new LinkedHashSet();

    public g(LatLng latLng) {
        this.f51896a = latLng;
    }

    @Override // p242s6.a
    public Collection<T> a() {
        return this.f51897b;
    }

    public boolean b(T t10) {
        return this.f51897b.add(t10);
    }

    public boolean c(T t10) {
        return this.f51897b.remove(t10);
    }

    @Override // p242s6.a
    public int d() {
        return this.f51897b.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return gVar.f51896a.equals(this.f51896a) && gVar.f51897b.equals(this.f51897b);
    }

    @Override // p242s6.a
    public LatLng getPosition() {
        return this.f51896a;
    }

    public int hashCode() {
        return this.f51896a.hashCode() + this.f51897b.hashCode();
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.f51896a + ", mItems.size=" + this.f51897b.size() + '}';
    }
}
