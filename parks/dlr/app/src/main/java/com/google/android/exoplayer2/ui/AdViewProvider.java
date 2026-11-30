package com.google.android.exoplayer2.ui;

import android.view.ViewGroup;
import com.google.common.collect.v0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        return v0.y();
    }

    ViewGroup getAdViewGroup();
}
