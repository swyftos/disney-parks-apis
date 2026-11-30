package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentRedeemBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class RedeemFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentRedeemBinding> {
    public static final RedeemFragment$binding$2 INSTANCE = new RedeemFragment$binding$2();

    RedeemFragment$binding$2() {
        super(1, VqFragmentRedeemBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentRedeemBinding;", 0);
    }

    public final VqFragmentRedeemBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentRedeemBinding.bind(view);
    }
}
