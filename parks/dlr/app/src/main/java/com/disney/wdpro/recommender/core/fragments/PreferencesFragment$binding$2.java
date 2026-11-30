package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentPreferencesBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PreferencesFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentPreferencesBinding> {
    public static final PreferencesFragment$binding$2 INSTANCE = new PreferencesFragment$binding$2();

    PreferencesFragment$binding$2() {
        super(1, FragmentPreferencesBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentPreferencesBinding;", 0);
    }

    public final FragmentPreferencesBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentPreferencesBinding.bind(view);
    }
}
