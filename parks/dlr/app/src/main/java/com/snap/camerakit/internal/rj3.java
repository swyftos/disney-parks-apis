package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rj3 {
    public static final Consumer a = new Consumer() { // from class: com.snap.camerakit.internal.oj3
        public final void accept(Object obj) {
            rj3.c(obj);
        }
    };

    public static final Consumer a(final Consumer... consumerArr) {
        return new Consumer() { // from class: com.snap.camerakit.internal.qj3
            public final void accept(Object obj) {
                rj3.d(consumerArr, obj);
            }
        };
    }

    public static final mo2 b(final mo2... mo2VarArr) {
        return new mo2() { // from class: com.snap.camerakit.internal.pj3
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                rj3.e(mo2VarArr, obj);
            }
        };
    }

    public static final void c(Object obj) {
    }

    public static final void d(Consumer[] consumerArr, Object obj) {
        vc0.j(consumerArr, "$consumers");
        for (Consumer consumer : consumerArr) {
            consumer.accept(obj);
        }
    }

    public static final void e(mo2[] mo2VarArr, Object obj) {
        vc0.j(mo2VarArr, "$consumers");
        vc0.j(obj, "value");
        for (mo2 mo2Var : mo2VarArr) {
            mo2Var.accept(obj);
        }
    }
}
