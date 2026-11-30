package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u00 implements fc2, Consumer {
    public final Consumer a;

    public u00(Consumer consumer) {
        this.a = consumer;
    }

    @Override // com.snap.camerakit.internal.fc2
    public final void a(fw fwVar) {
        accept(fwVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void accept(Throwable th) {
        Throwable libraryLoading;
        vc0.j(th, "throwable");
        if (th instanceof q72) {
            libraryLoading = new ImageProcessor.b.a(th.getMessage(), th);
        } else if (!(th instanceof fw)) {
            if (th instanceof LinkageError ? true : th instanceof UnsatisfiedLinkError) {
                libraryLoading = new LensesComponent.Processor.Failure.LibraryLoading(th);
            }
            this.a.accept(th);
        } else {
            nu5 nu5Var = ((fw) th).a;
            String str = nu5Var.e;
            if (str == null) {
                str = nu5Var.d;
            }
            libraryLoading = str != null ? new LensesComponent.Processor.Failure.Lens(str, th) : new LensesComponent.Processor.Failure.Internal(th);
        }
        th = libraryLoading;
        this.a.accept(th);
    }
}
