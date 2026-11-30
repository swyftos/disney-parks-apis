package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ARPlusLensFragment$setUpCaptureListener$1$onStart$1 extends FunctionReferenceImpl implements Function1<File, Unit> {
    ARPlusLensFragment$setUpCaptureListener$1$onStart$1(Object obj) {
        super(1, obj, ARPlusLensFragment.class, "captureVideo", "captureVideo(Ljava/io/File;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((File) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(File file) {
        Intrinsics.checkNotNullParameter(file, "p0");
        ((ARPlusLensFragment) ((CallableReference) this).receiver).captureVideo(file);
    }
}
