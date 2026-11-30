package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.R$id;
import com.disney.wdpro.ma.support.assets.R$layout;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class MaSimpleVideoViewBinding implements ViewBinding {
    public final VideoDisneyView disneyVideoView;
    private final View rootView;

    private MaSimpleVideoViewBinding(View view, VideoDisneyView videoDisneyView) {
        this.rootView = view;
        this.disneyVideoView = videoDisneyView;
    }

    public static MaSimpleVideoViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(Message.Thread.PARENT_ATTRIBUTE_NAME);
        }
        layoutInflater.inflate(R$layout.ma_simple_video_view, viewGroup);
        return bind(viewGroup);
    }

    public static MaSimpleVideoViewBinding bind(View view) {
        int i = R$id.disneyVideoView;
        VideoDisneyView videoDisneyView = (VideoDisneyView) ViewBindings.findChildViewById(view, i);
        if (videoDisneyView != null) {
            return new MaSimpleVideoViewBinding(view, videoDisneyView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
