package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.LottieLoaderFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LottieLoaderFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, LottieLoaderFragmentBinding> {
    public static final LottieLoaderFragment$binding$2 INSTANCE = new LottieLoaderFragment$binding$2();

    LottieLoaderFragment$binding$2() {
        super(1, LottieLoaderFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", 0);
    }

    public final LottieLoaderFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return LottieLoaderFragmentBinding.bind(view);
    }
}
