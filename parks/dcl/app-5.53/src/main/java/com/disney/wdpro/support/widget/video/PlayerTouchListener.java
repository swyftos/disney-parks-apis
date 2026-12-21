package com.disney.wdpro.support.widget.video;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerTouchListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/widget/video/PlayerTouchListener;", "Landroid/view/View$OnTouchListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "context", "Landroid/content/Context;", "touchDelegate", "Lcom/disney/wdpro/support/widget/video/PlayerTouchDelegate;", "swipeToCloseHelper", "Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;", "(Landroid/content/Context;Lcom/disney/wdpro/support/widget/video/PlayerTouchDelegate;Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;)V", "actionDownAt", "", "actionUpAt", "didMove", "", "downAtY", "", "Ljava/lang/Float;", "gestureDetector", "Landroid/view/GestureDetector;", "isTapInProgress", "swipeThreshold", "onDoubleTap", "e", "Landroid/view/MotionEvent;", "onDown", "onTouch", "view", "Landroid/view/View;", "event", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PlayerTouchListener extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {
    private long actionDownAt;
    private long actionUpAt;
    private final Context context;
    private boolean didMove;
    private Float downAtY;
    private GestureDetector gestureDetector;
    private boolean isTapInProgress;
    private float swipeThreshold;
    private final SwipeToCloseHelper swipeToCloseHelper;
    private final PlayerTouchDelegate touchDelegate;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    public PlayerTouchListener(Context context, PlayerTouchDelegate playerTouchDelegate, SwipeToCloseHelper swipeToCloseHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playerTouchDelegate, "touchDelegate");
        Intrinsics.checkNotNullParameter(swipeToCloseHelper, "swipeToCloseHelper");
        this.context = context;
        this.touchDelegate = playerTouchDelegate;
        this.swipeToCloseHelper = swipeToCloseHelper;
        this.swipeThreshold = 20.0f;
        this.gestureDetector = new GestureDetector(context, this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.gestureDetector.onTouchEvent(event);
        int action = event.getAction();
        if (action == 0) {
            this.actionDownAt = System.currentTimeMillis();
            this.isTapInProgress = true;
            this.downAtY = Float.valueOf(event.getRawY());
            this.swipeToCloseHelper.onActionDown(event);
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            Float f = this.downAtY;
            if (f != null) {
                if (event.getRawY() - f.floatValue() > this.swipeThreshold) {
                    this.didMove = true;
                    this.swipeToCloseHelper.onActionMove(event);
                }
            }
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.actionUpAt = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.actionDownAt;
        this.isTapInProgress = false;
        if (this.didMove) {
            this.swipeToCloseHelper.onActionUp(event);
            this.didMove = false;
        } else if (j < 200) {
            this.touchDelegate.onClick();
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.touchDelegate.onDoubleTap();
        return true;
    }
}
