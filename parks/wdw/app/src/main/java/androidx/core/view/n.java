package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GestureDetector f7291a;

    public n(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f7291a.onTouchEvent(motionEvent);
    }

    public n(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f7291a = new GestureDetector(context, onGestureListener, handler);
    }
}
