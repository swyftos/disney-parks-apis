package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.LottieProgressStarBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LottieTransitionAnimationsFragment$progressStarBinding$2 extends FunctionReferenceImpl implements Function1<View, LottieProgressStarBinding> {
    public static final LottieTransitionAnimationsFragment$progressStarBinding$2 INSTANCE = new LottieTransitionAnimationsFragment$progressStarBinding$2();

    LottieTransitionAnimationsFragment$progressStarBinding$2() {
        super(1, LottieProgressStarBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieProgressStarBinding;", 0);
    }

    public final LottieProgressStarBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return LottieProgressStarBinding.bind(view);
    }
}
