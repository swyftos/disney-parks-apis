package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class FragmentMaCancelPartyBinding implements a {
    public final HyperionButton maBtnChoosePartyCancel;
    public final FrameLayout maButtonContainer;
    public final MotionLayout maCancelMotionLayout;
    public final RecyclerView maRecyclerContainer;
    private final MotionLayout rootView;

    private FragmentMaCancelPartyBinding(MotionLayout motionLayout, HyperionButton hyperionButton, FrameLayout frameLayout, MotionLayout motionLayout2, RecyclerView recyclerView) {
        this.rootView = motionLayout;
        this.maBtnChoosePartyCancel = hyperionButton;
        this.maButtonContainer = frameLayout;
        this.maCancelMotionLayout = motionLayout2;
        this.maRecyclerContainer = recyclerView;
    }

    public static FragmentMaCancelPartyBinding bind(View view) {
        int i = R.id.ma_btn_choose_party_cancel;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.ma_button_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                MotionLayout motionLayout = (MotionLayout) view;
                i = R.id.ma_recycler_container;
                RecyclerView recyclerViewA = b.a(view, i);
                if (recyclerViewA != null) {
                    return new FragmentMaCancelPartyBinding(motionLayout, hyperionButtonA, frameLayout, motionLayout, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMaCancelPartyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMaCancelPartyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ma_cancel_party, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MotionLayout getRoot() {
        return this.rootView;
    }
}
