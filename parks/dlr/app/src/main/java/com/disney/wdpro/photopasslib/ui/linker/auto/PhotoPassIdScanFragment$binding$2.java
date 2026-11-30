package com.disney.wdpro.photopasslib.ui.linker.auto;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.PhotoPassIdAutoScanBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PhotoPassIdScanFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, PhotoPassIdAutoScanBinding> {
    public static final PhotoPassIdScanFragment$binding$2 INSTANCE = new PhotoPassIdScanFragment$binding$2();

    PhotoPassIdScanFragment$binding$2() {
        super(1, PhotoPassIdAutoScanBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdAutoScanBinding;", 0);
    }

    public final PhotoPassIdAutoScanBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return PhotoPassIdAutoScanBinding.bind(view);
    }
}
