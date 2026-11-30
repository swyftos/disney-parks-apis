package ge;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class r implements n0<Integer> {
    public static final r a = new r();

    private r() {
    }

    @Override // ge.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer a(he.c cVar, float f) throws IOException {
        return Integer.valueOf(Math.round(s.g(cVar) * f));
    }
}
