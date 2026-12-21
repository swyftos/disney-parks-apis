package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.R$id;
import com.disney.wdpro.ma.support.assets.R$layout;
import com.disney.wdpro.support.widget.video.VideoDisneyView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaSimpleVideoViewBinding implements ViewBinding {
    public final VideoDisneyView disneyVideoView;
    private final View rootView;

    private MaSimpleVideoViewBinding(View view, VideoDisneyView videoDisneyView) {
        this.rootView = view;
        this.disneyVideoView = videoDisneyView;
    }

    public static MaSimpleVideoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.ma_simple_video_view, viewGroup);
        return bind(viewGroup);
    }

    public static MaSimpleVideoViewBinding bind(View view) {
        int i = R$id.disneyVideoView;
        VideoDisneyView videoDisneyViewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (videoDisneyViewFindChildViewById != null) {
            return new MaSimpleVideoViewBinding(view, videoDisneyViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
