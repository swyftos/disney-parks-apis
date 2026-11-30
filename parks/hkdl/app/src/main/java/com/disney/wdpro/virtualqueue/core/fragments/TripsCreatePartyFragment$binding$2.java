package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentCreatePartyBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class TripsCreatePartyFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentCreatePartyBinding> {
    public static final TripsCreatePartyFragment$binding$2 INSTANCE = new TripsCreatePartyFragment$binding$2();

    TripsCreatePartyFragment$binding$2() {
        super(1, VqFragmentCreatePartyBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", 0);
    }

    public final VqFragmentCreatePartyBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentCreatePartyBinding.bind(view);
    }
}
