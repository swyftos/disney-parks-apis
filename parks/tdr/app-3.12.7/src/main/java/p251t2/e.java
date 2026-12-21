package p251t2;

import A2.a;
import android.graphics.PointF;
import java.util.List;
import p212q2.i;
import p212q2.j;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<PointF>> f51798a;

    public e(List<a<PointF>> list) {
        this.f51798a = list;
    }

    @Override // p251t2.m
    public p212q2.a<PointF, PointF> a() {
        return this.f51798a.get(0).h() ? new j(this.f51798a) : new i(this.f51798a);
    }

    @Override // p251t2.m
    public List<a<PointF>> b() {
        return this.f51798a;
    }

    @Override // p251t2.m
    public boolean isStatic() {
        return this.f51798a.size() == 1 && this.f51798a.get(0).h();
    }
}
