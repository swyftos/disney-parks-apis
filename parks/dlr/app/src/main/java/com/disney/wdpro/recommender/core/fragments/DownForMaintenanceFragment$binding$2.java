package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentMaintenanceBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DownForMaintenanceFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentMaintenanceBinding> {
    public static final DownForMaintenanceFragment$binding$2 INSTANCE = new DownForMaintenanceFragment$binding$2();

    DownForMaintenanceFragment$binding$2() {
        super(1, FragmentMaintenanceBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentMaintenanceBinding;", 0);
    }

    public final FragmentMaintenanceBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentMaintenanceBinding.bind(view);
    }
}
