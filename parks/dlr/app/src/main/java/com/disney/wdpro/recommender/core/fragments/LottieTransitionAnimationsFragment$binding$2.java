package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.LottieTransitionAnimationsFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LottieTransitionAnimationsFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, LottieTransitionAnimationsFragmentBinding> {
    public static final LottieTransitionAnimationsFragment$binding$2 INSTANCE = new LottieTransitionAnimationsFragment$binding$2();

    LottieTransitionAnimationsFragment$binding$2() {
        super(1, LottieTransitionAnimationsFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieTransitionAnimationsFragmentBinding;", 0);
    }

    public final LottieTransitionAnimationsFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return LottieTransitionAnimationsFragmentBinding.bind(view);
    }
}
