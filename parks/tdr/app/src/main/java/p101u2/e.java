package p101u2;

import B2.a;
import android.graphics.PointF;
import java.util.List;
import p087r2.i;
import p087r2.j;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<PointF>> f20246a;

    public e(List<a<PointF>> list) {
        this.f20246a = list;
    }

    @Override // p101u2.m
    public p087r2.a<PointF, PointF> a() {
        return this.f20246a.get(0).h() ? new j(this.f20246a) : new i(this.f20246a);
    }

    @Override // p101u2.m
    public List<a<PointF>> b() {
        return this.f20246a;
    }

    @Override // p101u2.m
    public boolean isStatic() {
        return this.f20246a.size() == 1 && this.f20246a.get(0).h();
    }
}
