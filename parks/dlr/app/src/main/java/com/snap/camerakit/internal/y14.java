package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y14 implements LensesComponent.Audio, qo2, hx {
    public final in3 a = new in3();
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicReference c = new AtomicReference();

    public y14(nj1 nj1Var) {
        nj1Var.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.x14
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                y14.c(this.a);
            }
        }));
    }

    public static final void c(y14 y14Var) {
        vc0.j(y14Var, "this$0");
        y14Var.c.set(null);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        Consumer consumer = (Consumer) this.c.getAndSet(null);
        if (consumer != null) {
            consumer.accept(bool);
        }
        return u92.a;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Audio
    public final void adjust(LensesComponent.Audio.Adjustment adjustment, Consumer consumer) {
        vc0.j(adjustment, "adjustment");
        vc0.j(consumer, "callback");
        if (adjustment.equals(LensesComponent.Audio.Adjustment.Volume.Mute.INSTANCE)) {
            if (!this.b.compareAndSet(false, true)) {
                consumer.accept(Boolean.TRUE);
                return;
            }
            Consumer consumer2 = (Consumer) this.c.getAndSet(consumer);
            if (consumer2 != null) {
                consumer2.accept(Boolean.FALSE);
            }
            this.a.a(Boolean.TRUE);
            return;
        }
        if (adjustment.equals(LensesComponent.Audio.Adjustment.Volume.UnMute.INSTANCE)) {
            if (!this.b.compareAndSet(true, false)) {
                consumer.accept(Boolean.TRUE);
                return;
            }
            Consumer consumer3 = (Consumer) this.c.getAndSet(consumer);
            if (consumer3 != null) {
                consumer3.accept(Boolean.FALSE);
            }
            this.a.a(Boolean.FALSE);
        }
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        this.a.d(ik3Var);
    }
}
