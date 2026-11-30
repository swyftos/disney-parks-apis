package com.disney.wdpro.photopasslib.ui.linker.manual;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.PhotoPassIdManualEntryViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PhotoPassIdManualEntryFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, PhotoPassIdManualEntryViewBinding> {
    public static final PhotoPassIdManualEntryFragment$binding$2 INSTANCE = new PhotoPassIdManualEntryFragment$binding$2();

    PhotoPassIdManualEntryFragment$binding$2() {
        super(1, PhotoPassIdManualEntryViewBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/PhotoPassIdManualEntryViewBinding;", 0);
    }

    public final PhotoPassIdManualEntryViewBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return PhotoPassIdManualEntryViewBinding.bind(view);
    }
}
