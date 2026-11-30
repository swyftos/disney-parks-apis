package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.meicam.sdk.NvsLiveWindowExt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CutSameBaseFragmentVideoBinding implements ViewBinding {
    public final ImageView fragmentBaseButton;
    public final NvsLiveWindowExt fragmentBaseLiveWindow;
    public final FrameLayout fragmentBaseParent;
    private final FrameLayout rootView;

    private CutSameBaseFragmentVideoBinding(FrameLayout frameLayout, ImageView imageView, NvsLiveWindowExt nvsLiveWindowExt, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.fragmentBaseButton = imageView;
        this.fragmentBaseLiveWindow = nvsLiveWindowExt;
        this.fragmentBaseParent = frameLayout2;
    }

    public static CutSameBaseFragmentVideoBinding bind(View view) {
        int i = R.id.fragment_base_button;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.fragment_base_live_window;
            NvsLiveWindowExt nvsLiveWindowExt = (NvsLiveWindowExt) ViewBindings.findChildViewById(view, i);
            if (nvsLiveWindowExt != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                return new CutSameBaseFragmentVideoBinding(frameLayout, imageView, nvsLiveWindowExt, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CutSameBaseFragmentVideoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CutSameBaseFragmentVideoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cut_same_base_fragment_video, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
