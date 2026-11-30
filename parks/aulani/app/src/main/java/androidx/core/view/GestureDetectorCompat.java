package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public final class GestureDetectorCompat {
    private final GestureDetector mDetector;

    public GestureDetectorCompat(Context r2, GestureDetector.OnGestureListener r3) {
        this(r2, r3, null);
    }

    public GestureDetectorCompat(Context r2, GestureDetector.OnGestureListener r3, Handler r4) {
        this.mDetector = new GestureDetector(r2, r3, r4);
    }

    public boolean isLongpressEnabled() {
        return this.mDetector.isLongpressEnabled();
    }

    public boolean onTouchEvent(MotionEvent r1) {
        return this.mDetector.onTouchEvent(r1);
    }

    public void setIsLongpressEnabled(boolean r1) {
        this.mDetector.setIsLongpressEnabled(r1);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener r1) {
        this.mDetector.setOnDoubleTapListener(r1);
    }
}
