package com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.FragmentArPlusExploreLensBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ARPlusExploreLensFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentArPlusExploreLensBinding> {
    public static final ARPlusExploreLensFragment$binding$2 INSTANCE = new ARPlusExploreLensFragment$binding$2();

    ARPlusExploreLensFragment$binding$2() {
        super(1, FragmentArPlusExploreLensBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusExploreLensBinding;", 0);
    }

    public final FragmentArPlusExploreLensBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentArPlusExploreLensBinding.bind(view);
    }
}
