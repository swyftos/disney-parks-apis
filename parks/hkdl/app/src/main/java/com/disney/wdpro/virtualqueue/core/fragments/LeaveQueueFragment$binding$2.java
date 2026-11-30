package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentLeaveQueueBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LeaveQueueFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentLeaveQueueBinding> {
    public static final LeaveQueueFragment$binding$2 INSTANCE = new LeaveQueueFragment$binding$2();

    LeaveQueueFragment$binding$2() {
        super(1, VqFragmentLeaveQueueBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentLeaveQueueBinding;", 0);
    }

    public final VqFragmentLeaveQueueBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentLeaveQueueBinding.bind(view);
    }
}
