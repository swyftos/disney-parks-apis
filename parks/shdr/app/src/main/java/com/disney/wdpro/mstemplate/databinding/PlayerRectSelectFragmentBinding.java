package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.RectSelectView;
import com.meicam.sdk.NvsLiveWindow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PlayerRectSelectFragmentBinding implements ViewBinding {
    public final NvsLiveWindow fragmentBaseLiveWindow;
    public final RelativeLayout fragmentBaseParent;
    public final RectSelectView rectSelector;
    private final RelativeLayout rootView;

    private PlayerRectSelectFragmentBinding(RelativeLayout relativeLayout, NvsLiveWindow nvsLiveWindow, RelativeLayout relativeLayout2, RectSelectView rectSelectView) {
        this.rootView = relativeLayout;
        this.fragmentBaseLiveWindow = nvsLiveWindow;
        this.fragmentBaseParent = relativeLayout2;
        this.rectSelector = rectSelectView;
    }

    public static PlayerRectSelectFragmentBinding bind(View view) {
        int i = R.id.fragment_base_live_window;
        NvsLiveWindow nvsLiveWindow = (NvsLiveWindow) ViewBindings.findChildViewById(view, i);
        if (nvsLiveWindow != null) {
            i = R.id.fragment_base_parent;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null) {
                i = R.id.rect_selector;
                RectSelectView rectSelectView = (RectSelectView) ViewBindings.findChildViewById(view, i);
                if (rectSelectView != null) {
                    return new PlayerRectSelectFragmentBinding((RelativeLayout) view, nvsLiveWindow, relativeLayout, rectSelectView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PlayerRectSelectFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PlayerRectSelectFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.player_rect_select_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
