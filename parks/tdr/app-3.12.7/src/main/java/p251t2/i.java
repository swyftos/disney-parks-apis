package p251t2;

import android.graphics.PointF;
import java.util.List;
import p212q2.a;
import p212q2.m;

/* JADX INFO: compiled from: AnimatableSplitDimensionPathValue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f51799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f51800b;

    public i(b bVar, b bVar2) {
        this.f51799a = bVar;
        this.f51800b = bVar2;
    }

    @Override // p251t2.m
    public a<PointF, PointF> a() {
        return new m(this.f51799a.a(), this.f51800b.a());
    }

    @Override // p251t2.m
    public List<A2.a<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p251t2.m
    public boolean isStatic() {
        return this.f51799a.isStatic() && this.f51800b.isStatic();
    }
}
