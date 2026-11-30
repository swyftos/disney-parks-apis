package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentWelcomeBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WelcomeFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentWelcomeBinding> {
    public static final WelcomeFragment$binding$2 INSTANCE = new WelcomeFragment$binding$2();

    WelcomeFragment$binding$2() {
        super(1, FragmentWelcomeBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", 0);
    }

    public final FragmentWelcomeBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentWelcomeBinding.bind(view);
    }
}
