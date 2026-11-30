package com.disney.wdpro.glimmer.action.actions;

import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.glimmer.action.model.VideoPlayModel;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PlayVideoAction implements GlimmerAction {
    @Override // com.disney.wdpro.glimmer.action.GlimmerAction
    public void onAction(String str, GlimmerListener listener) {
        String url;
        Intrinsics.checkNotNullParameter(listener, "listener");
        VideoPlayModel videoPlayModel = (VideoPlayModel) new Gson().fromJson(str, VideoPlayModel.class);
        if (videoPlayModel == null || (url = videoPlayModel.getUrl()) == null || url.length() == 0) {
            return;
        }
        String url2 = videoPlayModel.getUrl();
        Boolean needControl = videoPlayModel.getNeedControl();
        Intrinsics.checkNotNull(needControl);
        listener.playVideo(url2, needControl.booleanValue());
    }
}
