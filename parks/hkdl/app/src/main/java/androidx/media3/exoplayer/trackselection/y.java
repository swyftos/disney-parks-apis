package androidx.media3.exoplayer.trackselection;

import f6.i0;
import java.util.Objects;
import x5.h0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y {
    public final int a;
    public final i0[] b;
    public final r[] c;
    public final h0 d;
    public final Object e;

    public y(i0[] i0VarArr, r[] rVarArr, h0 h0Var, Object obj) {
        com.google.common.base.p.d(i0VarArr.length == rVarArr.length);
        this.b = i0VarArr;
        this.c = (r[]) rVarArr.clone();
        this.d = h0Var;
        this.e = obj;
        this.a = i0VarArr.length;
    }

    public boolean a(y yVar) {
        if (yVar == null || yVar.c.length != this.c.length) {
            return false;
        }
        for (int i = 0; i < this.c.length; i++) {
            if (!b(yVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(y yVar, int i) {
        return yVar != null && Objects.equals(this.b[i], yVar.b[i]) && Objects.equals(this.c[i], yVar.c[i]);
    }

    public boolean c(int i) {
        return this.b[i] != null;
    }
}
