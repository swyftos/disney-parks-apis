package com.disney.wdpro.photopasslib.ar_plus.lens.presentation;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.FragmentArPlusRestrictionsBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ARPlusRestrictionsFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentArPlusRestrictionsBinding> {
    public static final ARPlusRestrictionsFragment$binding$2 INSTANCE = new ARPlusRestrictionsFragment$binding$2();

    ARPlusRestrictionsFragment$binding$2() {
        super(1, FragmentArPlusRestrictionsBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/FragmentArPlusRestrictionsBinding;", 0);
    }

    public final FragmentArPlusRestrictionsBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentArPlusRestrictionsBinding.bind(view);
    }
}
