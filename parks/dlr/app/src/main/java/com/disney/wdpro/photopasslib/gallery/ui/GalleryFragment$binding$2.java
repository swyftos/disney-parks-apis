package com.disney.wdpro.photopasslib.gallery.ui;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.GalleryFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GalleryFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, GalleryFragmentBinding> {
    public static final GalleryFragment$binding$2 INSTANCE = new GalleryFragment$binding$2();

    GalleryFragment$binding$2() {
        super(1, GalleryFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/GalleryFragmentBinding;", 0);
    }

    public final GalleryFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return GalleryFragmentBinding.bind(view);
    }
}
