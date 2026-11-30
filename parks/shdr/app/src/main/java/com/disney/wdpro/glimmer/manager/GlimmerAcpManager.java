package com.disney.wdpro.glimmer.manager;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.glimmer.R$drawable;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GlimmerBasic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GlimmerAcpManager {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GlimmerAcpManager with() {
            return new GlimmerAcpManager(null);
        }
    }

    private GlimmerAcpManager() {
    }

    public /* synthetic */ GlimmerAcpManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void showLoadingView(ACPUtils acpUtils, ImageView loadingImageView) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(loadingImageView, "loadingImageView");
        GlimmerBasic glimmerBasic = acpUtils.getGlimmerBasic();
        if (glimmerBasic != null) {
            Glide.with(loadingImageView.getContext()).asGif().load(glimmerBasic.getLoadingImage()).placeholder(R$drawable.glimmer_loading).into(loadingImageView);
        }
    }
}
