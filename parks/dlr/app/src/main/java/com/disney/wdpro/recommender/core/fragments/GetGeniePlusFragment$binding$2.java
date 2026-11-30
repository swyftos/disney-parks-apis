package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentGetGeniePlusBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class GetGeniePlusFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentGetGeniePlusBinding> {
    public static final GetGeniePlusFragment$binding$2 INSTANCE = new GetGeniePlusFragment$binding$2();

    GetGeniePlusFragment$binding$2() {
        super(1, FragmentGetGeniePlusBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentGetGeniePlusBinding;", 0);
    }

    public final FragmentGetGeniePlusBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentGetGeniePlusBinding.bind(view);
    }
}
