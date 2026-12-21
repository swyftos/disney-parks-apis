package com.disney.wdpro.photopassdownloads.ui;

import android.view.View;
import com.disney.wdpro.photopassdownloads.databinding.FragmentDclDownloadsBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclDownloadsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DclDownloadsFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentDclDownloadsBinding> {
    public static final DclDownloadsFragment$binding$2 INSTANCE = new DclDownloadsFragment$binding$2();

    DclDownloadsFragment$binding$2() {
        super(1, FragmentDclDownloadsBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopassdownloads/databinding/FragmentDclDownloadsBinding;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final FragmentDclDownloadsBinding invoke(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return FragmentDclDownloadsBinding.bind(p0);
    }
}
