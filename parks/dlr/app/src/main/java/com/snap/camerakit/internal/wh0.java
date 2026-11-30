package com.snap.camerakit.internal;

import com.snap.camerakit.Session;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wh0 implements Session, yc4, wr1 {
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final z30 a = new z30("Session", "close", false);
    public final et4 b = new et4(new y70(this));

    static {
        ud0.b = uo0.a;
        ud0.d = vy0.a;
        ud0.c = t81.a;
        ud0.e = wi1.a;
    }

    public final void close() {
        fu0.a.a("DefaultSession", "close", new Object[0]);
        h11 h11Var = (h11) this;
        ((nj1) h11Var.l.get()).c();
        ((yq5) h11Var.G.get()).a.c();
        ((AtomicReference) h11Var.F0.get()).set(null);
        ((AtomicReference) h11Var.G0.get()).set(null);
        h11Var.f.set(null);
        this.a.d = null;
    }

    public final void finalize() {
        this.a.c();
    }

    public final ek0.b getAdjustments() {
        ek0.b bVar = (ek0.b) ((AtomicReference) ((h11) this).G0.get()).get();
        return bVar == null ? ek0.b.b.a : bVar;
    }

    public final LensesComponent getLenses() {
        LensesComponent lensesComponent = (LensesComponent) ((AtomicReference) ((h11) this).F0.get()).get();
        return lensesComponent == null ? LensesComponent.Noop.INSTANCE : lensesComponent;
    }

    public final Session.Processor getProcessor() {
        return (Session.Processor) this.b.getValue();
    }
}
