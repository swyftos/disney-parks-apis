package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class x {
    public static boolean a(MotionEvent motionEvent, int i6) {
        return (motionEvent.getSource() & i6) == i6;
    }
}
