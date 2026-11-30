package androidx.core.view.insets;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class SystemBarStateMonitor {
    private final ArrayList<Callback> mCallbacks;
    private int mColorHint;
    private final View mDetector;
    private Insets mInsets;
    private Insets mInsetsIgnoringVisibility;

    interface Callback {
        void onAnimationEnd();

        void onAnimationProgress(int r1, Insets r2, RectF r3);

        void onAnimationStart();

        void onColorHintChanged(int r1);

        void onInsetsChanged(Insets r1, Insets r2);
    }

    static /* synthetic */ int access$000(SystemBarStateMonitor r0) {
        return r0.mColorHint;
    }

    static /* synthetic */ int access$002(SystemBarStateMonitor r0, int r1) {
        r0.mColorHint = r1;
        return r1;
    }

    static /* synthetic */ ArrayList access$100(SystemBarStateMonitor r0) {
        return r0.mCallbacks;
    }

    static /* synthetic */ Insets access$200(SystemBarStateMonitor r0, WindowInsetsCompat r1) {
        return r0.getInsets(r1);
    }

    SystemBarStateMonitor(final ViewGroup r4) {
        this.mCallbacks = new ArrayList();
        this.mInsets = Insets.NONE;
        this.mInsetsIgnoringVisibility = Insets.NONE;
        Drawable r0 = r4.getBackground();
        final int r2 = 0;
        if ((r0 instanceof ColorDrawable) == false) goto L5;
        int r1 = ((ColorDrawable) r0).getColor();
    L6:
        this.mColorHint = r1;
        final Context r3 = r4.getContext();
        View r5 = new AnonymousClass1(this, r3, r4);
        this.mDetector = r5;
        r5.setWillNotDraw(true);
        ViewCompat.setOnApplyWindowInsetsListener(r5, new SystemBarStateMonitor$$ExternalSyntheticLambda0(this));
        ViewCompat.setWindowInsetsAnimationCallback(r5, new AnonymousClass2(this, r2));
        r4.addView(r5, 0);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    /* JADX INFO: renamed from: lambda$new$0$androidx-core-view-insets-SystemBarStateMonitor, reason: not valid java name */
    /* synthetic */ WindowInsetsCompat m2608lambda$new$0$androidxcoreviewinsetsSystemBarStateMonitor(View r4, WindowInsetsCompat r5) {
        Insets r6 = getInsets(r5);
        Insets r0 = getInsetsIgnoringVisibility(r5);
        if (r6.equals(this.mInsets) == true) goto L5;
    L6:
        this.mInsets = r6;
        this.mInsetsIgnoringVisibility = r0;
        int r1 = this.mCallbacks.size() - 1;
    L7:
        if (r1 < 0) goto L9;
        this.mCallbacks.get(r1).onInsetsChanged(r6, r0);
        r1 = r1 - 1;
    L9:
        return r5;
    L5:
        if (r0.equals(this.mInsetsIgnoringVisibility) == true) goto L9;
        goto L6
    }

    private Insets getInsets(WindowInsetsCompat r2) {
        return Insets.min(r2.getInsets(WindowInsetsCompat.Type.systemBars()), r2.getInsets(WindowInsetsCompat.Type.tappableElement()));
    }

    private Insets getInsetsIgnoringVisibility(WindowInsetsCompat r2) {
        return Insets.min(r2.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars()), r2.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.tappableElement()));
    }

    void addCallback(Callback r3) {
        if (this.mCallbacks.contains(r3) == false) goto L5;
        return;
    L5:
        this.mCallbacks.add(r3);
        r3.onInsetsChanged(this.mInsets, this.mInsetsIgnoringVisibility);
        r3.onColorHintChanged(this.mColorHint);
    }

    void removeCallback(Callback r1) {
        this.mCallbacks.remove(r1);
    }

    boolean hasCallback() {
        return !this.mCallbacks.isEmpty();
    }

    void detachFromWindow() {
        this.mDetector.post(new SystemBarStateMonitor$$ExternalSyntheticLambda1(this));
    }

    /* JADX INFO: renamed from: lambda$detachFromWindow$1$androidx-core-view-insets-SystemBarStateMonitor, reason: not valid java name */
    /* synthetic */ void m2607xf3edbe07() {
        ViewParent r0 = this.mDetector.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L6;
        ((ViewGroup) r0).removeView(this.mDetector);
        return;
    }
}
