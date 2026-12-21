package p212q2;

import A2.a;
import java.util.List;
import p264u2.c;

/* JADX INFO: compiled from: GradientColorKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d extends f<c> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f50300i;

    public d(List<a<c>> list) {
        super(list);
        c cVar = list.get(0).f104b;
        int iC = cVar != null ? cVar.c() : 0;
        this.f50300i = new c(new float[iC], new int[iC]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p212q2.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c i(a<c> aVar, float f10) {
        this.f50300i.d(aVar.f104b, aVar.f105c, f10);
        return this.f50300i;
    }
}
