package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bv1 implements LensesComponent.Builder {
    public final kc4 a = new kc4();
    public wh0 b;
    public bd4 c;
    public bd4 d;
    public bd4 e;
    public wj3 f;
    public Boolean g;
    public cs1 h;
    public Map i;
    public AtomicReference j;

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder attachWidgetsTo(ViewStub viewStub) {
        this.a.b = viewStub;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent build() {
        this.j = new AtomicReference(this.a);
        vi0.b(yc4.class, this.b);
        vi0.b(bd4.class, this.c);
        vi0.b(bd4.class, this.d);
        vi0.b(bd4.class, this.e);
        vi0.b(wj3.class, this.f);
        vi0.b(Boolean.class, this.g);
        vi0.b(Map.class, this.i);
        vi0.b(AtomicReference.class, this.j);
        return new wg0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureCache(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.h = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureCarousel(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.d = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureHints(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.e = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureHttpHandler(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.i = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureLoadingOverlay(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.f = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureMediaPicker(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.g = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder configureProcessor(Consumer consumer) {
        vc0.j(consumer, "withConfiguration");
        kc4 kc4Var = this.a;
        kc4Var.getClass();
        kc4Var.c = consumer;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder dispatchTouchEventsTo(View view) {
        this.a.a = view;
        return this;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.Builder
    public final LensesComponent.Builder remoteApiServiceFactory(LensesComponent.RemoteApiService.Factory factory) {
        vc0.j(factory, "value");
        this.a.j.add(factory);
        return this;
    }
}
