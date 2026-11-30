package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentJoinVqBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class JoinVirtualQueueFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentJoinVqBinding> {
    public static final JoinVirtualQueueFragment$binding$2 INSTANCE = new JoinVirtualQueueFragment$binding$2();

    JoinVirtualQueueFragment$binding$2() {
        super(1, FragmentJoinVqBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", 0);
    }

    public final FragmentJoinVqBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentJoinVqBinding.bind(view);
    }
}
