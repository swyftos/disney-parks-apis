package p087r2;

import B2.a;
import java.util.List;
import p106v2.c;

/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d extends f<c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f19703i;

    public d(List<a<c>> list) {
        super(list);
        c cVar = list.get(0).f210b;
        int iC = cVar != null ? cVar.c() : 0;
        this.f19703i = new c(new float[iC], new int[iC]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p087r2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c i(a<c> aVar, float f5) {
        this.f19703i.d(aVar.f210b, aVar.f211c, f5);
        return this.f19703i;
    }
}
