package androidx.appcompat.widget;

import android.graphics.Rect;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface FitWindowsViewGroup {

    public interface OnFitSystemWindowsListener {
        void onFitSystemWindows(Rect r1);
    }

    void setOnFitSystemWindowsListener(OnFitSystemWindowsListener r1);
}
