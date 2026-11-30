package ee;

import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class e extends g<ke.d> {
    private final ke.d i;

    public e(List<qe.a<ke.d>> list) {
        super(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            ke.d dVar = list.get(i).b;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.f());
            }
        }
        this.i = new ke.d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // ee.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ke.d i(qe.a<ke.d> aVar, float f) {
        this.i.g(aVar.b, aVar.c, f);
        return this.i;
    }
}
