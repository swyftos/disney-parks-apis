package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqCommonBarcodePeekviewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PeekViewModalFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqCommonBarcodePeekviewBinding> {
    public static final PeekViewModalFragment$binding$2 INSTANCE = new PeekViewModalFragment$binding$2();

    PeekViewModalFragment$binding$2() {
        super(1, VqCommonBarcodePeekviewBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqCommonBarcodePeekviewBinding;", 0);
    }

    public final VqCommonBarcodePeekviewBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqCommonBarcodePeekviewBinding.bind(view);
    }
}
