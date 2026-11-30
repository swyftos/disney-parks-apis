package com.snap.camerakit.internal;

import java.io.File;
import java.io.FilenameFilter;
import java.net.URLEncoder;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cu0 implements hc {
    public final y54 a;
    public final Object b;
    public final et4 c;
    public final bd4 d;

    public cu0(final yu3 yu3Var, sl3 sl3Var, i42 i42Var, a5 a5Var, gs5 gs5Var, r8 r8Var, r8 r8Var2, y54 y54Var) {
        vc0.j(gs5Var, "responseTransformer");
        vc0.j(r8Var, "realTimeClock");
        vc0.j(r8Var2, "systemClock");
        this.a = y54Var;
        this.b = w24.a(zy4.NONE, l4.b);
        this.c = new et4(new v76(this));
        ae2 ae2VarN = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.au0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return cu0.c(yu3Var);
            }
        }).A(new vo(this, a5Var, sl3Var, i42Var)).n(gs5Var.a());
        ae2VarN.getClass();
        bd4 bd4VarV0 = new rq0(new vj5(ae2VarN)).v0(new kz(a5Var, this));
        bi biVar = bi.a;
        this.d = bd4.E(bd4.j0(biVar), bd4VarV0.n0(biVar).e(o90.a)).r0().A0();
    }

    public static final wb4 c(hc hcVar) {
        vc0.j(hcVar, "$channelProvider");
        m53 m53Var = (m53) hcVar.a();
        rp3 rp3Var = cy4.a;
        return new wb4(m53Var);
    }

    public static final boolean f(String str, File file, String str2) {
        vc0.j(str, "$cacheFileName");
        vc0.i(str2, "name");
        return rn.r(str2, "configs_", false) && !str2.equals(str);
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    public final void d(aj3 aj3Var) {
        File[] fileArrListFiles;
        try {
            final String str = "configs_" + URLEncoder.encode(aj3Var.e, hn0.a.name());
            File file = new File((File) this.c.getValue(), str);
            rp3 rp3Var = (rp3) this.b.getValue();
            vc0.i(rp3Var, "cofTargetingMethod");
            mz3.i(rp3Var, file, aj3Var, new oj0(this));
            if (file.exists() && file.length() > 0 && (fileArrListFiles = ((File) this.c.getValue()).listFiles(new FilenameFilter() { // from class: com.snap.camerakit.internal.bu0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str2) {
                    return cu0.f(str, file2, str2);
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
            fu0.a.a("GrpcCofConfigurationMapProvider", "Wrote [" + file.length() + "] bytes into " + file, new Object[0]);
        } catch (Exception e) {
            fu0.a.b("GrpcCofConfigurationMapProvider", e, "Exception while trying to write response to a file.", new Object[0]);
        }
    }
}
