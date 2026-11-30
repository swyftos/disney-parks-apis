package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kz implements pq2 {
    public final /* synthetic */ a5 a;
    public final /* synthetic */ cu0 b;

    public kz(a5 a5Var, cu0 cu0Var) {
        this.a = a5Var;
        this.b = cu0Var;
    }

    public static final u92 a(cu0 cu0Var, aj3 aj3Var) {
        vc0.j(cu0Var, "this$0");
        vc0.j(aj3Var, "$response");
        cu0Var.d(aj3Var);
        return u92.a;
    }

    public static final Map c(aj3 aj3Var) {
        Object objValueOf;
        vc0.j(aj3Var, "$response");
        c42[] c42VarArr = aj3Var.d;
        vc0.i(c42VarArr, "configResults");
        ArrayList arrayList = new ArrayList();
        for (c42 c42Var : c42VarArr) {
            ra4 ra4Var = c42Var.e;
            y56 y56Var = null;
            if (ra4Var != null) {
                int i = ra4Var.c;
                if (i != 9) {
                    switch (i) {
                        case 1:
                            objValueOf = Integer.valueOf(i == 1 ? ((Integer) ra4Var.d).intValue() : 0);
                            break;
                        case 2:
                            objValueOf = Long.valueOf(i == 2 ? ((Long) ra4Var.d).longValue() : 0L);
                            break;
                        case 3:
                            objValueOf = Float.valueOf(i == 3 ? ((Float) ra4Var.d).floatValue() : 0.0f);
                            break;
                        case 4:
                            objValueOf = Boolean.valueOf(i == 4 ? ((Boolean) ra4Var.d).booleanValue() : false);
                            break;
                        case 5:
                            objValueOf = i == 5 ? (String) ra4Var.d : Utils.Str.EMPTY_STRING;
                            break;
                        case 6:
                            objValueOf = (i == 6 ? (x95) ra4Var.d : null).e;
                            break;
                        default:
                            objValueOf = null;
                            break;
                    }
                } else {
                    objValueOf = Double.valueOf(i == 9 ? ((Double) ra4Var.d).doubleValue() : 0.0d);
                }
                if (objValueOf != null) {
                    y56Var = new y56(c42Var.d, objValueOf);
                }
            }
            if (y56Var != null) {
                arrayList.add(y56Var);
            }
        }
        Map mapC = i45.c(arrayList);
        fu0.a.a("GrpcCofConfigurationMapProvider", "Got configs map of size [" + mapC.size() + ']', new Object[0]);
        return mapC;
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final qo2 a(y56 y56Var) {
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        final aj3 aj3Var = (aj3) y56Var.a;
        boolean zBooleanValue = ((Boolean) y56Var.b).booleanValue();
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("Got merged configs ");
        sb.append(aj3Var.e);
        sb.append(" of size [");
        r90Var.a("GrpcCofConfigurationMapProvider", uh0.a(sb, aj3Var.d.length, ']'), new Object[0]);
        u34 u34VarS = bd4.s(new Callable() { // from class: com.snap.camerakit.internal.iz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return kz.c(aj3Var);
            }
        });
        a5 a5Var = this.a;
        final cu0 cu0Var = this.b;
        return zBooleanValue ? u34VarS.t(ep4.d(new Callable() { // from class: com.snap.camerakit.internal.jz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return kz.a(cu0Var, aj3Var);
            }
        }).k(a5Var.i)) : u34VarS;
    }
}
