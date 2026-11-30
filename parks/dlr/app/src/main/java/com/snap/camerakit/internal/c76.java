package com.snap.camerakit.internal;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c76 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public c76(Handler handler) {
        this.a = handler;
    }

    public static ix5 a() {
        ix5 ix5Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                ix5Var = arrayList.isEmpty() ? new ix5() : (ix5) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ix5Var;
    }

    public final ix5 b(int i, Object obj) {
        ix5 ix5VarA = a();
        ix5VarA.a = this.a.obtainMessage(i, obj);
        return ix5VarA;
    }
}
