package p087r2;

import A2.g;
import B2.a;
import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends a<p106v2.l, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p106v2.l f19715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f19716j;

    public l(List<a<p106v2.l>> list) {
        super(list);
        this.f19715i = new p106v2.l();
        this.f19716j = new Path();
    }

    @Override // p087r2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(a<p106v2.l> aVar, float f5) {
        this.f19715i.c(aVar.f210b, aVar.f211c, f5);
        g.i(this.f19715i, this.f19716j);
        return this.f19716j;
    }
}
