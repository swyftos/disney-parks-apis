package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentUnavailableBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ErrorFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentUnavailableBinding> {
    public static final ErrorFragment$binding$2 INSTANCE = new ErrorFragment$binding$2();

    ErrorFragment$binding$2() {
        super(1, FragmentUnavailableBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentUnavailableBinding;", 0);
    }

    public final FragmentUnavailableBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentUnavailableBinding.bind(view);
    }
}
