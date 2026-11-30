package i30;

import java.util.ArrayList;
import java.util.List;
import vd0.s;
import vd0.t;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class f implements t {
    private List<s> possibleResultPoints = new ArrayList();
    private vd0.o reader;

    public f(vd0.o oVar) {
        this.reader = oVar;
    }

    public void a(s sVar) {
        this.possibleResultPoints.add(sVar);
    }

    protected vd0.q b(vd0.c cVar) {
        this.possibleResultPoints.clear();
        try {
            vd0.k kVar = this.reader;
            return kVar instanceof vd0.k ? kVar.d(cVar) : kVar.b(cVar);
        } catch (Exception unused) {
            return null;
        } finally {
            this.reader.reset();
        }
    }

    public vd0.q c(vd0.j jVar) {
        return b(e(jVar));
    }

    public List<s> d() {
        return new ArrayList(this.possibleResultPoints);
    }

    protected vd0.c e(vd0.j jVar) {
        return new vd0.c(new ce0.m(jVar));
    }
}
