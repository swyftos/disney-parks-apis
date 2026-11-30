package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentCreatePartyBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CreatePartyFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentCreatePartyBinding> {
    public static final CreatePartyFragment$binding$2 INSTANCE = new CreatePartyFragment$binding$2();

    CreatePartyFragment$binding$2() {
        super(1, FragmentCreatePartyBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", 0);
    }

    public final FragmentCreatePartyBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentCreatePartyBinding.bind(view);
    }
}
