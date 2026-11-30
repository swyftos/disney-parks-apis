package e7;

import android.graphics.Point;
import android.os.SystemClock;
import b7.l1;
import com.google.common.collect.v0;
import e6.e0;
import e6.h0;
import h6.q0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class w {
    public static h0 a(u.a aVar, v[] vVarArr) {
        List[] listArr = new List[vVarArr.length];
        for (int i = 0; i < vVarArr.length; i++) {
            v vVar = vVarArr[i];
            listArr[i] = vVar != null ? v0.z(vVar) : v0.y();
        }
        return b(aVar, listArr);
    }

    public static h0 b(u.a aVar, List<? extends v>[] listArr) {
        boolean z;
        v0.a aVar2 = new v0.a();
        for (int i = 0; i < aVar.d(); i++) {
            l1 l1VarF = aVar.f(i);
            List<? extends v> list = listArr[i];
            for (int i2 = 0; i2 < l1VarF.a; i2++) {
                e0 e0VarB = l1VarF.b(i2);
                boolean z2 = aVar.a(i, i2, false) != 0;
                int i3 = e0VarB.a;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < e0VarB.a; i4++) {
                    iArr[i4] = aVar.g(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        v vVar = list.get(i5);
                        if (vVar.getTrackGroup().equals(e0VarB) && vVar.indexOf(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                aVar2.i(new h0.a(e0VarB, z2, iArr, zArr));
            }
        }
        l1 l1VarH = aVar.h();
        for (int i10 = 0; i10 < l1VarH.a; i10++) {
            e0 e0VarB2 = l1VarH.b(i10);
            int[] iArr2 = new int[e0VarB2.a];
            Arrays.fill(iArr2, 0);
            aVar2.i(new h0.a(e0VarB2, false, iArr2, new boolean[e0VarB2.a]));
        }
        return new h0(aVar2.m());
    }

    public static f7.k.a c(r rVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = rVar.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (rVar.a(i2, jElapsedRealtime)) {
                i++;
            }
        }
        return new f7.k.a(1, 0, length, i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point d(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            if ((i3 > i4) == (i > i2)) {
                i2 = i;
                i = i2;
            }
        } else {
            i2 = i;
            i = i2;
        }
        int i5 = i3 * i;
        int i10 = i4 * i2;
        return i5 >= i10 ? new Point(i2, q0.k(i10, i3)) : new Point(q0.k(i5, i4), i);
    }
}
