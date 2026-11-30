package com.google.maps.android.clustering.algo;

import com.google.android.gms.maps.model.CameraPosition;
import dc0.b;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class g<T extends dc0.b> extends a<T> implements f<T> {
    private b<T> a;

    public g(b<T> bVar) {
        this.a = bVar;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean a(T t) {
        return this.a.a(t);
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean b(T t) {
        return this.a.b(t);
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean c(Collection<T> collection) {
        return this.a.c(collection);
    }

    @Override // com.google.maps.android.clustering.algo.b
    public int d() {
        return this.a.d();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public boolean e(Collection<T> collection) {
        return this.a.e(collection);
    }

    @Override // com.google.maps.android.clustering.algo.b
    public void f() {
        this.a.f();
    }

    @Override // com.google.maps.android.clustering.algo.f
    public boolean g() {
        return false;
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Collection<T> getItems() {
        return this.a.getItems();
    }

    @Override // com.google.maps.android.clustering.algo.b
    public Set<? extends dc0.a<T>> h(float f) {
        return this.a.h(f);
    }

    @Override // com.google.maps.android.clustering.algo.f
    public void onCameraChange(CameraPosition cameraPosition) {
    }
}
