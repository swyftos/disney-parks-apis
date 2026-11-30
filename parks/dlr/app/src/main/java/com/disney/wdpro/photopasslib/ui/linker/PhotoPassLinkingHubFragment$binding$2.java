package com.disney.wdpro.photopasslib.ui.linker;

import android.view.View;
import com.disney.wdpro.photopasslib.databinding.FragmentLinkingHubTabsBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PhotoPassLinkingHubFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentLinkingHubTabsBinding> {
    public static final PhotoPassLinkingHubFragment$binding$2 INSTANCE = new PhotoPassLinkingHubFragment$binding$2();

    PhotoPassLinkingHubFragment$binding$2() {
        super(1, FragmentLinkingHubTabsBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/photopasslib/databinding/FragmentLinkingHubTabsBinding;", 0);
    }

    public final FragmentLinkingHubTabsBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentLinkingHubTabsBinding.bind(view);
    }
}
