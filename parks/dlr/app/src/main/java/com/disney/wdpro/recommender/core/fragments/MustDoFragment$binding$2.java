package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentMustDosBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MustDoFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentMustDosBinding> {
    public static final MustDoFragment$binding$2 INSTANCE = new MustDoFragment$binding$2();

    MustDoFragment$binding$2() {
        super(1, FragmentMustDosBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentMustDosBinding;", 0);
    }

    public final FragmentMustDosBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentMustDosBinding.bind(view);
    }
}
