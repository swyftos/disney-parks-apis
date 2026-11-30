package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentConfirmationBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class VirtualQueueConfirmationFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentConfirmationBinding> {
    public static final VirtualQueueConfirmationFragment$binding$2 INSTANCE = new VirtualQueueConfirmationFragment$binding$2();

    VirtualQueueConfirmationFragment$binding$2() {
        super(1, VqFragmentConfirmationBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConfirmationBinding;", 0);
    }

    public final VqFragmentConfirmationBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentConfirmationBinding.bind(view);
    }
}
