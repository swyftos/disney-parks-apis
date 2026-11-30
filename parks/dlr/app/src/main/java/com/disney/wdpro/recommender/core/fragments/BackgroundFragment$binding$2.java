package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentBackgroundBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BackgroundFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentBackgroundBinding> {
    public static final BackgroundFragment$binding$2 INSTANCE = new BackgroundFragment$binding$2();

    BackgroundFragment$binding$2() {
        super(1, FragmentBackgroundBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentBackgroundBinding;", 0);
    }

    public final FragmentBackgroundBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentBackgroundBinding.bind(view);
    }
}
