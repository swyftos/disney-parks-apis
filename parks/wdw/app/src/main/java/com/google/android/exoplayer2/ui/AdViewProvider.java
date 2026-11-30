package com.google.android.exoplayer2.ui;

import android.view.ViewGroup;
import com.google.common.collect.y0;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public interface AdViewProvider {
    default List<AdOverlayInfo> getAdOverlayInfos() {
        return y0.x();
    }

    ViewGroup getAdViewGroup();
}
