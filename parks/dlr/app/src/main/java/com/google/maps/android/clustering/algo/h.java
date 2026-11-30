package com.google.maps.android.clustering.algo;

import com.google.android.gms.maps.model.LatLng;
import dc0.b;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class h<T extends dc0.b> implements dc0.a<T> {
    private final LatLng a;
    private final Collection<T> b = new LinkedHashSet();

    public h(LatLng latLng) {
        this.a = latLng;
    }

    public boolean a(T t) {
        return this.b.add(t);
    }

    public boolean b(T t) {
        return this.b.remove(t);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return hVar.a.equals(this.a) && hVar.b.equals(this.b);
    }

    @Override // dc0.a
    public Collection<T> getItems() {
        return this.b;
    }

    @Override // dc0.a
    public LatLng getPosition() {
        return this.a;
    }

    @Override // dc0.a
    public int getSize() {
        return this.b.size();
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.a + ", mItems.size=" + this.b.size() + '}';
    }
}
