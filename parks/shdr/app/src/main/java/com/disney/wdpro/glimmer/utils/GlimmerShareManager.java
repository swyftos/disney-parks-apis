package com.disney.wdpro.glimmer.utils;

import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.support.acp.ACPUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerShareManager {
    public static final Companion Companion = new Companion(null);
    private static volatile GlimmerShareManager instance;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GlimmerShareManager getInstance() {
            GlimmerShareManager glimmerShareManager;
            GlimmerShareManager glimmerShareManager2 = GlimmerShareManager.instance;
            if (glimmerShareManager2 != null) {
                return glimmerShareManager2;
            }
            synchronized (this) {
                glimmerShareManager = GlimmerShareManager.instance;
                if (glimmerShareManager == null) {
                    glimmerShareManager = new GlimmerShareManager();
                    GlimmerShareManager.instance = glimmerShareManager;
                }
            }
            return glimmerShareManager;
        }
    }

    public final void showSharePage(FragmentActivity activity, ACPUtils acpUtils, ShareDataModel shareDataModel, ShareUIUtils.ShareUICallbackInterface callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(shareDataModel, "shareDataModel");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        ShareUIUtils.showShareBitmapDialogFragment(activity, shareDataModel, acpUtils, callbacks);
    }
}
