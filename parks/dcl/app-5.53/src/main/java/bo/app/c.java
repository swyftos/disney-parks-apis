package bo.app;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class c extends k3 {
    public c(List list) {
        super(list);
    }

    @Override // bo.app.c2
    public boolean a(u2 u2Var) {
        Iterator it = this.b.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!((c2) it.next()).a(u2Var)) {
                return false;
            }
            z = true;
        }
        return z;
    }
}
