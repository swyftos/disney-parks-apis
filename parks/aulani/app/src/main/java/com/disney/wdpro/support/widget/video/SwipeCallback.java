package com.disney.wdpro.support.widget.video;

import kotlin.Metadata;

/* JADX INFO: compiled from: SwipeToCloseHelper.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/widget/video/SwipeCallback;", "", "onLandscapeActive", "", "onSwipeCancelled", "", "onSwipeCompleted", "onSwipeStarted", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SwipeCallback {
    boolean onLandscapeActive();

    void onSwipeCancelled();

    void onSwipeCompleted();

    void onSwipeStarted();
}
