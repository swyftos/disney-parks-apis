package p255t6;

import com.google.android.gms.maps.model.CameraPosition;
import java.util.Collection;
import java.util.Set;
import p242s6.a;
import p242s6.b;

/* JADX INFO: compiled from: ScreenBasedAlgorithmAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f<T extends b> extends a<T> implements e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b<T> f51895b;

    public f(b<T> bVar) {
        this.f51895b = bVar;
    }

    @Override // p255t6.b
    public Collection<T> a() {
        return this.f51895b.a();
    }

    @Override // p255t6.b
    public boolean c(Collection<T> collection) {
        return this.f51895b.c(collection);
    }

    @Override // p255t6.b
    public void d() {
        this.f51895b.d();
    }

    @Override // p255t6.e
    public boolean e() {
        return false;
    }

    @Override // p255t6.b
    public Set<? extends a<T>> f(float f10) {
        return this.f51895b.f(f10);
    }

    @Override // p255t6.b
    public int g() {
        return this.f51895b.g();
    }

    @Override // p255t6.e
    public void b(CameraPosition cameraPosition) {
    }
}
