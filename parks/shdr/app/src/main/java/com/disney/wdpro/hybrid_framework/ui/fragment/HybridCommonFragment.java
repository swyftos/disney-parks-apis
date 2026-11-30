package com.disney.wdpro.hybrid_framework.ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment;", "Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridWebViewFragment;", "<init>", "()V", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridCommonFragment extends HybridWebViewFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/hybrid_framework/ui/fragment/HybridCommonFragment;", "url", "", "isHideCloseButton", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HybridCommonFragment newInstance(String url, boolean isHideCloseButton) {
            Bundle bundle = new Bundle();
            bundle.putString("KEY_OF_WEB_VIEW_URL", url);
            bundle.putBoolean("KEY_IS_HIDE_CLOSE_BUTTON", isHideCloseButton);
            HybridCommonFragment hybridCommonFragment = new HybridCommonFragment();
            hybridCommonFragment.setArguments(bundle);
            return hybridCommonFragment;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }
}
