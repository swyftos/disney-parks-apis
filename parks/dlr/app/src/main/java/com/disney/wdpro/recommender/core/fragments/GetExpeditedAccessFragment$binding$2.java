package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentGetExpeditedAccessBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GetExpeditedAccessFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentGetExpeditedAccessBinding> {
    public static final GetExpeditedAccessFragment$binding$2 INSTANCE = new GetExpeditedAccessFragment$binding$2();

    GetExpeditedAccessFragment$binding$2() {
        super(1, FragmentGetExpeditedAccessBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentGetExpeditedAccessBinding;", 0);
    }

    public final FragmentGetExpeditedAccessBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentGetExpeditedAccessBinding.bind(view);
    }
}
