package p101u2;

import android.graphics.PointF;
import java.util.List;
import p087r2.a;
import p087r2.m;

/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f20248b;

    public i(b bVar, b bVar2) {
        this.f20247a = bVar;
        this.f20248b = bVar2;
    }

    @Override // p101u2.m
    public a<PointF, PointF> a() {
        return new m(this.f20247a.a(), this.f20248b.a());
    }

    @Override // p101u2.m
    public List<B2.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p101u2.m
    public boolean isStatic() {
        return this.f20247a.isStatic() && this.f20248b.isStatic();
    }
}
