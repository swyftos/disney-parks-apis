package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.mmdp.R;
import io.flutter.embedding.android.FlutterView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpFragmentMediaReadinessBinding implements a {
    public final FlutterView mediaReadinessFlutterView;
    private final FlutterView rootView;

    private MmdpFragmentMediaReadinessBinding(FlutterView flutterView, FlutterView flutterView2) {
        this.rootView = flutterView;
        this.mediaReadinessFlutterView = flutterView2;
    }

    public static MmdpFragmentMediaReadinessBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FlutterView flutterView = (FlutterView) view;
        return new MmdpFragmentMediaReadinessBinding(flutterView, flutterView);
    }

    public static MmdpFragmentMediaReadinessBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpFragmentMediaReadinessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_fragment_media_readiness, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FlutterView getRoot() {
        return this.rootView;
    }
}
