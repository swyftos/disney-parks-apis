package p072x6;

import com.google.android.gms.maps.model.CameraPosition;
import java.util.Collection;
import java.util.Set;
import p068w6.a;
import p068w6.b;

/* JADX INFO: compiled from: ScreenBasedAlgorithmAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class f<T extends b> extends a<T> implements e<T> {
    private b<T> b;

    public f(b<T> bVar) {
        this.b = bVar;
    }

    @Override // p072x6.b
    public Collection<T> a() {
        return this.b.a();
    }

    @Override // p072x6.b
    public boolean c(Collection<T> collection) {
        return this.b.c(collection);
    }

    @Override // p072x6.b
    public void d() {
        this.b.d();
    }

    @Override // p072x6.e
    public boolean e() {
        return false;
    }

    @Override // p072x6.b
    public Set<? extends a<T>> f(float f) {
        return this.b.f(f);
    }

    @Override // p072x6.b
    public int g() {
        return this.b.g();
    }

    @Override // p072x6.e
    public void b(CameraPosition cameraPosition) {
    }
}
