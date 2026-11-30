package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ARPlusLensFragment$setUpCaptureListener$1$onEnd$1 extends FunctionReferenceImpl implements Function1<Bitmap, Unit> {
    ARPlusLensFragment$setUpCaptureListener$1$onEnd$1(Object obj) {
        super(1, obj, ARPlusLensFragment.class, "captureImage", "captureImage(Landroid/graphics/Bitmap;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Bitmap) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "p0");
        ((ARPlusLensFragment) ((CallableReference) this).receiver).captureImage(bitmap);
    }
}
