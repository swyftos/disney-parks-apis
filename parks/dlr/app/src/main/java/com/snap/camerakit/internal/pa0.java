package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa0 extends ne2 {
    public final /* synthetic */ io3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa0(ee eeVar, io3 io3Var) {
        super(eeVar.c);
        this.b = io3Var;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        List list;
        io3 io3Var = this.b;
        if (io3.d) {
            io3Var.getClass();
        } else if (io3Var.b) {
            throw new AssertionError();
        }
        List arrayList = new ArrayList();
        while (true) {
            synchronized (io3Var) {
                try {
                    if (io3Var.c.isEmpty()) {
                        io3Var.c = null;
                        io3Var.b = true;
                        return;
                    } else {
                        list = io3Var.c;
                        io3Var.c = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list.clear();
            arrayList = list;
        }
    }
}
