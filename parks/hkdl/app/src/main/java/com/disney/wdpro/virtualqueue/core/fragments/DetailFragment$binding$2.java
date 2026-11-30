package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentDetailBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DetailFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentDetailBinding> {
    public static final DetailFragment$binding$2 INSTANCE = new DetailFragment$binding$2();

    DetailFragment$binding$2() {
        super(1, VqFragmentDetailBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentDetailBinding;", 0);
    }

    public final VqFragmentDetailBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentDetailBinding.bind(view);
    }
}
