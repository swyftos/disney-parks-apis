package bo.app;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class w3 extends k3 {
    public w3(List list) {
        super(list);
    }

    @Override // bo.app.c2
    public boolean a(u2 u2Var) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((c2) it.next()).a(u2Var)) {
                return true;
            }
        }
        return false;
    }
}
