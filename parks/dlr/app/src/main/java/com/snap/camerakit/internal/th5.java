package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class th5 implements LensesComponent.Preferences {
    public final zh0 a;
    public final nj1 b;

    public th5(zh0 zh0Var, nj1 nj1Var) {
        vc0.j(zh0Var, "persistenceRepository");
        this.a = zh0Var;
        this.b = nj1Var;
    }

    public static final void a(Consumer consumer) {
        vc0.j(consumer, "$callback");
        consumer.accept(Boolean.TRUE);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Preferences
    public final void clear(final Consumer consumer) {
        vc0.j(consumer, "callback");
        if (this.b.b) {
            consumer.accept(Boolean.FALSE);
        } else {
            this.b.a(((lv) this.a).b().g(new jz4() { // from class: com.snap.camerakit.internal.sh5
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    th5.a(consumer);
                }
            }, new v75(consumer)));
        }
    }
}
