package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yz3 implements Consumer {
    public final cs1 a;
    public final cs1 b;

    public yz3(cs1 cs1Var, cs1 cs1Var2) {
        vc0.j(cs1Var, "operationMetricEventReporter");
        vc0.j(cs1Var2, "businessMetricEventReporter");
        this.a = cs1Var;
        this.b = cs1Var2;
    }

    public final void accept(Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        vc0.j(th, "error");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        if (th instanceof dk0.u) {
            str = "unauthorized";
        } else if (th instanceof ImageProcessor.b.a) {
            str = "graphics_failure";
        } else if (th instanceof LensesComponent.Processor.Failure.Lens) {
            str = "lens_error";
        } else if (th instanceof LensesComponent.Processor.Failure.Internal) {
            str = "internal_error";
        } else {
            str = th instanceof LensesComponent.Processor.Failure.LibraryLoading ? "library_loading" : "unexpected";
        }
        String id = th instanceof LensesComponent.Processor.Failure.Lens ? ((LensesComponent.Processor.Failure.Lens) th).getId() : null;
        cs1 cs1Var = this.a;
        String strConcat = "handled_exception.".concat(str);
        vc0.j(strConcat, "name");
        cs1Var.a(new ur4(strConcat, jConvert, 1L));
        this.b.a(new zj0(jConvert, str, id, th.getMessage()));
    }
}
