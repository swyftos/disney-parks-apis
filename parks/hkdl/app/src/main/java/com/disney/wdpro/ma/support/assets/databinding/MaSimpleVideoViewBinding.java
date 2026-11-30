package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.assets.R;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MaSimpleVideoViewBinding implements a {
    public final VideoDisneyView disneyVideoView;
    private final View rootView;

    private MaSimpleVideoViewBinding(View view, VideoDisneyView videoDisneyView) {
        this.rootView = view;
        this.disneyVideoView = videoDisneyView;
    }

    public static MaSimpleVideoViewBinding bind(View view) {
        int i = R.id.disneyVideoView;
        VideoDisneyView videoDisneyViewA = b.a(view, i);
        if (videoDisneyViewA != null) {
            return new MaSimpleVideoViewBinding(view, videoDisneyViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaSimpleVideoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_simple_video_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
