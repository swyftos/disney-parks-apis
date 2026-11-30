package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentJamBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class JAMFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentJamBinding> {
    public static final JAMFragment$binding$2 INSTANCE = new JAMFragment$binding$2();

    JAMFragment$binding$2() {
        super(1, FragmentJamBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentJamBinding;", 0);
    }

    public final FragmentJamBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentJamBinding.bind(view);
    }
}
