package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jg5 implements hx, fr3 {
    public final ou4 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public jg5(ou4 ou4Var) {
        this.a = ou4Var;
    }

    public static final byte[] d(jg5 jg5Var, tb0 tb0Var) {
        byte[] bytes;
        vc0.j(jg5Var, "this$0");
        vc0.j(tb0Var, "$lensId");
        LensesComponent.Lens.LaunchData launchData = (LensesComponent.Lens.LaunchData) jg5Var.b.get(tb0Var.a);
        if (launchData != null) {
            if (launchData instanceof j65) {
                String strB = jg5Var.a.b(((j65) launchData).a);
                if (strB != null) {
                    bytes = strB.getBytes(hn0.a);
                    vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
                } else {
                    bytes = x84.a;
                }
            } else {
                if (!(launchData instanceof LensesComponent.Lens.LaunchData.Empty)) {
                    throw new IllegalArgumentException("Unsupported LaunchData: [" + ez1.b(launchData.getClass()) + ']');
                }
                bytes = dq5.a;
            }
            if (bytes != null) {
                return bytes;
            }
        }
        return x84.a;
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final dk3 a(final tb0 tb0Var) {
        vc0.j(tb0Var, "lensId");
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.ig5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return jg5.d(this.a, tb0Var);
            }
        });
    }
}
