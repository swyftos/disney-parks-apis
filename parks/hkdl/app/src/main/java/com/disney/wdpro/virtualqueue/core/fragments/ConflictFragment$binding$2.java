package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentConflictBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ConflictFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentConflictBinding> {
    public static final ConflictFragment$binding$2 INSTANCE = new ConflictFragment$binding$2();

    ConflictFragment$binding$2() {
        super(1, VqFragmentConflictBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConflictBinding;", 0);
    }

    public final VqFragmentConflictBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentConflictBinding.bind(view);
    }
}
