package p212q2;

import A2.a;
import android.graphics.Path;
import java.util.List;
import p329z2.g;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l extends a<p264u2.l, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p264u2.l f50312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f50313j;

    public l(List<a<p264u2.l>> list) {
        super(list);
        this.f50312i = new p264u2.l();
        this.f50313j = new Path();
    }

    @Override // p212q2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(a<p264u2.l> aVar, float f10) {
        this.f50312i.c(aVar.f104b, aVar.f105c, f10);
        g.i(this.f50312i, this.f50313j);
        return this.f50313j;
    }
}
