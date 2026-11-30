package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentSelectQueueBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class SelectQueueFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentSelectQueueBinding> {
    public static final SelectQueueFragment$binding$2 INSTANCE = new SelectQueueFragment$binding$2();

    SelectQueueFragment$binding$2() {
        super(1, VqFragmentSelectQueueBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentSelectQueueBinding;", 0);
    }

    public final VqFragmentSelectQueueBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentSelectQueueBinding.bind(view);
    }
}
