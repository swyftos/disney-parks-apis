package ne;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class r implements n0<Integer> {
    public static final r a = new r();

    private r() {
    }

    @Override // ne.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(oe.c cVar, float f) throws IOException {
        return Integer.valueOf(Math.round(s.g(cVar) * f));
    }
}
