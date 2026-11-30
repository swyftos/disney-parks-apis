package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderHomeMediaStoryFragmentBinding implements a {
    public final ComposeView mobileOrderMediaStory;
    private final ConstraintLayout rootView;

    private MobileOrderHomeMediaStoryFragmentBinding(ConstraintLayout constraintLayout, ComposeView composeView) {
        this.rootView = constraintLayout;
        this.mobileOrderMediaStory = composeView;
    }

    public static MobileOrderHomeMediaStoryFragmentBinding bind(View view) {
        int i = R.id.mobile_order_media_story;
        ComposeView composeViewA = b.a(view, i);
        if (composeViewA != null) {
            return new MobileOrderHomeMediaStoryFragmentBinding((ConstraintLayout) view, composeViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MobileOrderHomeMediaStoryFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderHomeMediaStoryFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_home_media_story_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
