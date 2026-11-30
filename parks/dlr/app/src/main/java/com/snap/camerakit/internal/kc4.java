package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kc4 {
    public View a;
    public ViewStub b;
    public Consumer c = new Consumer() { // from class: com.snap.camerakit.internal.dc4
        public final void accept(Object obj) {
            kc4.g((LensesComponent.Processor.Configuration) obj);
        }
    };
    public Consumer d = new Consumer() { // from class: com.snap.camerakit.internal.ec4
        public final void accept(Object obj) {
            kc4.b((LensesComponent.Carousel.Configuration) obj);
        }
    };
    public Consumer e = new Consumer() { // from class: com.snap.camerakit.internal.fc4
        public final void accept(Object obj) {
            kc4.c((LensesComponent.Hints.Configuration) obj);
        }
    };
    public Consumer f = new Consumer() { // from class: com.snap.camerakit.internal.gc4
        public final void accept(Object obj) {
            kc4.e((LensesComponent.LoadingOverlay.Configuration) obj);
        }
    };
    public Consumer g = new Consumer() { // from class: com.snap.camerakit.internal.hc4
        public final void accept(Object obj) {
            kc4.f((LensesComponent.MediaPicker.Configuration) obj);
        }
    };
    public Consumer h = new Consumer() { // from class: com.snap.camerakit.internal.ic4
        public final void accept(Object obj) {
            kc4.a((LensesComponent.Cache.Configuration) obj);
        }
    };
    public Consumer i = new Consumer() { // from class: com.snap.camerakit.internal.jc4
        public final void accept(Object obj) {
            kc4.d((LensesComponent.HttpHandler.Configuration) obj);
        }
    };
    public final LinkedHashSet j = new LinkedHashSet();

    public static final void a(LensesComponent.Cache.Configuration configuration) {
    }

    public static final void b(LensesComponent.Carousel.Configuration configuration) {
    }

    public static final void c(LensesComponent.Hints.Configuration configuration) {
    }

    public static final void d(LensesComponent.HttpHandler.Configuration configuration) {
    }

    public static final void e(LensesComponent.LoadingOverlay.Configuration configuration) {
    }

    public static final void f(LensesComponent.MediaPicker.Configuration configuration) {
    }

    public static final void g(LensesComponent.Processor.Configuration configuration) {
    }
}
