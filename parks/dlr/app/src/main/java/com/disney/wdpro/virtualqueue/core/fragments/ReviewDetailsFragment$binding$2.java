package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentReviewDetailsBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ReviewDetailsFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentReviewDetailsBinding> {
    public static final ReviewDetailsFragment$binding$2 INSTANCE = new ReviewDetailsFragment$binding$2();

    ReviewDetailsFragment$binding$2() {
        super(1, VqFragmentReviewDetailsBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentReviewDetailsBinding;", 0);
    }

    public final VqFragmentReviewDetailsBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentReviewDetailsBinding.bind(view);
    }
}
