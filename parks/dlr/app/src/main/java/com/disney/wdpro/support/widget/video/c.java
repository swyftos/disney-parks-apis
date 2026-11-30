package com.disney.wdpro.support.widget.video;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001)B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/widget/video/c;", "Landroid/view/View$OnTouchListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/widget/video/b;", "touchDelegate", "Lcom/disney/wdpro/support/widget/video/j;", "swipeToCloseHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/widget/video/b;Lcom/disney/wdpro/support/widget/video/j;)V", "Landroid/view/View;", "view", "Landroid/view/MotionEvent;", "event", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "onDown", "(Landroid/view/MotionEvent;)Z", "onDoubleTap", "Landroid/content/Context;", "Lcom/disney/wdpro/support/widget/video/b;", "Lcom/disney/wdpro/support/widget/video/j;", "isTapInProgress", "Z", "", "actionDownAt", "J", "actionUpAt", "", "downAtY", "Ljava/lang/Float;", "didMove", "swipeThreshold", "F", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/view/GestureDetector;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {
    private static final long CLICK_THRESHOLD_IN_MS = 200;
    private long actionDownAt;
    private long actionUpAt;

    @NotNull
    private final Context context;
    private boolean didMove;

    @Nullable
    private Float downAtY;

    @NotNull
    private GestureDetector gestureDetector;
    private boolean isTapInProgress;
    private float swipeThreshold;

    @NotNull
    private final j swipeToCloseHelper;

    @NotNull
    private final b touchDelegate;
    public static final int $stable = 8;

    public c(@NotNull Context context, @NotNull b bVar, @NotNull j jVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "touchDelegate");
        Intrinsics.checkNotNullParameter(jVar, "swipeToCloseHelper");
        this.context = context;
        this.touchDelegate = bVar;
        this.swipeToCloseHelper = jVar;
        this.swipeThreshold = 20.0f;
        this.gestureDetector = new GestureDetector(context, this);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.touchDelegate.a();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View view, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.gestureDetector.onTouchEvent(event);
        int action = event.getAction();
        if (action == 0) {
            this.actionDownAt = System.currentTimeMillis();
            this.isTapInProgress = true;
            this.downAtY = Float.valueOf(event.getRawY());
            this.swipeToCloseHelper.k(event);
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
                    this.swipeToCloseHelper.l(event);
                }
            }
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.actionUpAt = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.actionDownAt;
        this.isTapInProgress = false;
        if (this.didMove) {
            this.swipeToCloseHelper.m(event);
            this.didMove = false;
        } else if (j < CLICK_THRESHOLD_IN_MS) {
            this.touchDelegate.onClick();
        }
        return true;
    }
}
