package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class w {
    public static boolean a(MotionEvent motionEvent, int i6) {
        return (motionEvent.getSource() & i6) == i6;
    }
}
