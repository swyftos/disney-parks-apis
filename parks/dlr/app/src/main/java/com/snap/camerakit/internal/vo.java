package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.File;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vo implements pq2 {
    public final /* synthetic */ cu0 a;
    public final /* synthetic */ a5 b;
    public final /* synthetic */ sl3 c;
    public final /* synthetic */ i42 d;

    public vo(cu0 cu0Var, a5 a5Var, sl3 sl3Var, i42 i42Var) {
        this.a = cu0Var;
        this.b = a5Var;
        this.c = sl3Var;
        this.d = i42Var;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    public static final aj3 b(File file, cu0 cu0Var) {
        aj3 aj3Var;
        c42[] c42VarArr;
        vc0.j(cu0Var, "this$0");
        Integer numValueOf = null;
        if (file != null) {
            rp3 rp3Var = (rp3) cu0Var.b.getValue();
            vc0.i(rp3Var, "cofTargetingMethod");
            aj3Var = (aj3) mz3.h(rp3Var, file);
        } else {
            aj3Var = null;
        }
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("Got cached configs ");
        sb.append(aj3Var != null ? aj3Var.e : null);
        sb.append(" of size [");
        if (aj3Var != null && (c42VarArr = aj3Var.d) != null) {
            numValueOf = Integer.valueOf(c42VarArr.length);
        }
        sb.append(numValueOf);
        sb.append(']');
        r90Var.a("GrpcCofConfigurationMapProvider", sb.toString(), new Object[0]);
        return aj3Var == null ? new aj3() : aj3Var;
    }

    public static final void c(cu0 cu0Var, File file, wb4 wb4Var, sl3 sl3Var, i42 i42Var, mt3 mt3Var) throws UnsupportedEncodingException {
        String strDecode;
        vc0.j(cu0Var, "this$0");
        vc0.j(wb4Var, "$stub");
        vc0.j(sl3Var, "$libraryInfo");
        vc0.j(i42Var, "$applicationInfo");
        vc0.j(mt3Var, "emitter");
        try {
            ec6 ec6Var = ec6.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = ec6Var.a(timeUnit);
            String str = Utils.Str.EMPTY_STRING;
            if (file != null) {
                String name = file.getName();
                vc0.i(name, "name");
                strDecode = URLDecoder.decode(rn.h(name, "configs_", Utils.Str.EMPTY_STRING), hn0.a.name());
            } else {
                strDecode = null;
            }
            if (strDecode != null) {
                str = strDecode;
            }
            z73 z73Var = new z73();
            z73Var.f = new int[]{65, 64, n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER};
            z73Var.J = (int) 321;
            int i = z73Var.c;
            z73Var.o = true;
            z73Var.e = str;
            z73Var.M = i42Var.p;
            z73Var.c = 402653313 | i;
            aj3 aj3Var = (aj3) w14.c(wb4Var.a, cy4.k(), wb4Var.b, z73Var);
            long jA2 = ec6Var.a(timeUnit) - jA;
            fu0.a.a("GrpcCofConfigurationMapProvider", "Got remote configs " + aj3Var.e + " of size [" + aj3Var.d.length + "] in [" + jA2 + "ms]", new Object[0]);
            mt3Var.a(aj3Var);
        } catch (rv3 e) {
            fu0.a.d("GrpcCofConfigurationMapProvider", e, "Failure while getting configs due to: " + e.getMessage(), new Object[0]);
            mt3Var.a(new aj3());
            ((hq4) mt3Var).f(e);
        }
    }

    public static final boolean d(File file, String str) {
        vc0.i(str, "name");
        return rn.r(str, "configs_", false);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final x93 a(final wb4 wb4Var) {
        File file;
        vc0.j(wb4Var, "stub");
        File[] fileArrListFiles = ((File) this.a.c.getValue()).listFiles(new FilenameFilter() { // from class: com.snap.camerakit.internal.so
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return vo.d(file2, str);
            }
        });
        if (fileArrListFiles == null) {
            file = null;
            break;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                file = null;
                break;
            }
            file = fileArrListFiles[i];
            if (file.exists() && file.length() > 0) {
                break;
            }
            i++;
        }
        final File file2 = file;
        final cu0 cu0Var = this.a;
        final sl3 sl3Var = this.c;
        final i42 i42Var = this.d;
        ok3 ok3VarS = ae2.c(new u01() { // from class: com.snap.camerakit.internal.to
            @Override // com.snap.camerakit.internal.u01
            public final void a(mt3 mt3Var) throws UnsupportedEncodingException {
                vo.c(cu0Var, file2, wb4Var, sl3Var, i42Var, mt3Var);
            }
        }, sv3.LATEST).s(this.b.j);
        final cu0 cu0Var2 = this.a;
        ok3 ok3VarS2 = ae2.i(new Callable() { // from class: com.snap.camerakit.internal.uo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return vo.b(file2, cu0Var2);
            }
        }).s(this.b.i);
        ok3VarS.getClass();
        px pxVar = new px(ke.a);
        int i2 = ae2.a;
        mx3[] mx3VarArr = {ok3VarS, ok3VarS2};
        s81.a(i2, "bufferSize");
        return new x93(mx3VarArr, pxVar, i2);
    }
}
