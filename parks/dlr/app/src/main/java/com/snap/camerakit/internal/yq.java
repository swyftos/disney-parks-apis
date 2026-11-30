package com.snap.camerakit.internal;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Callable;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yq implements pq2 {
    public final /* synthetic */ be3 a;
    public final /* synthetic */ wz1 b;

    public yq(be3 be3Var, wz1 wz1Var) {
        this.a = be3Var;
        this.b = wz1Var;
    }

    public static final u92 a(wz1 wz1Var, be3 be3Var, z33 z33Var) throws IllegalAccessException, IOException, InvocationTargetException {
        u92 u92Var;
        vc0.j(wz1Var, "this$0");
        vc0.j(be3Var, "$resolvable");
        vc0.j(z33Var, "$content");
        vm4 vm4VarA = wz1Var.b.a(be3Var.d);
        fu0.a.a("HttpResourceResolver", "Cache key [" + be3Var.d + "] reader: [" + vm4VarA + ']', new Object[0]);
        if (vm4VarA == null) {
            return null;
        }
        String str = z33Var.b;
        if (str != null) {
            try {
                InputStream inputStream = vm4VarA.d;
                BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, ConstantsKt.DEFAULT_BUFFER_SIZE);
                try {
                    int i = un3.a;
                    t84 t84Var = new t84(xc3.a, bufferedInputStream);
                    while (t84Var.read(new byte[ConstantsKt.DEFAULT_BUFFER_SIZE]) != -1) {
                    }
                    String strC = fd.d.c((byte[]) t84Var.a.a().b.clone());
                    wd0.a(bufferedInputStream, null);
                    wd0.a(vm4VarA, null);
                    if (vc0.f(strC, str)) {
                        u92Var = u92.a;
                    } else {
                        r90 r90Var = fu0.a;
                        StringBuilder sb = new StringBuilder("Checksum [");
                        sb.append(strC);
                        sb.append("] for cache key [");
                        sb.append(be3Var.d);
                        sb.append("] does not match expected checksum [");
                        r90Var.f("HttpResourceResolver", vd5.a(sb, z33Var.b, ']'), new Object[0]);
                        in3 in3Var = wz1Var.n;
                        vc0.i(strC, "computedHash");
                        in3Var.a(new h6(z33Var, strC));
                        u92Var = null;
                    }
                    if (u92Var != null) {
                        return u92Var;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wd0.a(bufferedInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    wd0.a(vm4VarA, th3);
                    throw th4;
                }
            }
        }
        vm4VarA.close();
        return null;
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at2 a(final z33 z33Var) {
        vc0.j(z33Var, "content");
        final wz1 wz1Var = this.b;
        final be3 be3Var = this.a;
        ko5 ko5VarA = rp.a(new Callable() { // from class: com.snap.camerakit.internal.xq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return yq.a(wz1Var, be3Var, z33Var);
            }
        });
        String str = this.a.d;
        return ko5VarA.e(this.b.d.i);
    }
}
