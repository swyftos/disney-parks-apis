package xd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class e extends g<de.d> {
    private final de.d i;

    public e(List<je.a<de.d>> list) {
        super(list);
        int iMax = 0;
        for (int i = 0; i < list.size(); i++) {
            de.d dVar = list.get(i).b;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.f());
            }
        }
        this.i = new de.d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // xd.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public de.d i(je.a<de.d> aVar, float f) {
        this.i.g(aVar.b, aVar.c, f);
        return this.i;
    }
}
