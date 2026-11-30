package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.core.util.ObjectsCompat;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class DisplayCutoutCompat {
    private final DisplayCutout mDisplayCutout;

    static class Api28Impl {
        private Api28Impl() {
        }

        static DisplayCutout createDisplayCutout(Rect r1, List<Rect> r2) {
            return new DisplayCutout(r1, r2);
        }

        static int getSafeInsetTop(DisplayCutout r0) {
            return r0.getSafeInsetTop();
        }

        static int getSafeInsetBottom(DisplayCutout r0) {
            return r0.getSafeInsetBottom();
        }

        static int getSafeInsetLeft(DisplayCutout r0) {
            return r0.getSafeInsetLeft();
        }

        static int getSafeInsetRight(DisplayCutout r0) {
            return r0.getSafeInsetRight();
        }

        static List<Rect> getBoundingRects(DisplayCutout r0) {
            return r0.getBoundingRects();
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r6, Rect r7, Rect r8, Rect r9, Rect r10) {
            return new DisplayCutout(r6, r7, r8, r9, r10);
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r7, Rect r8, Rect r9, Rect r10, Rect r11, Insets r12) {
            return new DisplayCutout(r7, r8, r9, r10, r11, r12);
        }

        static Insets getWaterfallInsets(DisplayCutout r0) {
            return r0.getWaterfallInsets();
        }
    }

    static class Api31Impl {
        private Api31Impl() {
        }

        static Path getCutoutPath(DisplayCutout r0) {
            return r0.getCutoutPath();
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static DisplayCutout createDisplayCutout(Insets r1, Rect r2, Rect r3, Rect r4, Rect r5, Insets r6, Path r7) {
            DisplayCutout.Builder r8 = new DisplayCutout.Builder().setSafeInsets(r1).setWaterfallInsets(r6);
            if (r2 == null) goto L5;
            r8.setBoundingRectLeft(r2);
        L5:
            if (r3 == null) goto L7;
            r8.setBoundingRectTop(r3);
        L7:
            if (r4 == null) goto L9;
            r8.setBoundingRectRight(r4);
        L9:
            if (r5 == null) goto L11;
            r8.setBoundingRectBottom(r5);
        L11:
            if (r7 == null) goto L14;
            r8.setCutoutPath(r7);
        L14:
            return r8.build();
        }
    }

    public DisplayCutoutCompat(Rect r1, List<Rect> r2) {
        this(Api28Impl.createDisplayCutout(r1, r2));
    }

    public DisplayCutoutCompat(androidx.core.graphics.Insets r8, Rect r9, Rect r10, Rect r11, Rect r12, androidx.core.graphics.Insets r13) {
        this(constructDisplayCutout(r8, r9, r10, r11, r12, r13, null));
    }

    public DisplayCutoutCompat(androidx.core.graphics.Insets r1, Rect r2, Rect r3, Rect r4, Rect r5, androidx.core.graphics.Insets r6, Path r7) {
        this(constructDisplayCutout(r1, r2, r3, r4, r5, r6, r7));
    }

    private static DisplayCutout constructDisplayCutout(androidx.core.graphics.Insets r2, Rect r3, Rect r4, Rect r5, Rect r6, androidx.core.graphics.Insets r7, Path r8) {
        if (Build.VERSION.SDK_INT < 33) goto L7;
        return Api33Impl.createDisplayCutout(r2.toPlatformInsets(), r3, r4, r5, r6, r7.toPlatformInsets(), r8);
    L7:
        return Api30Impl.createDisplayCutout(r2.toPlatformInsets(), r3, r4, r5, r6, r7.toPlatformInsets());
    }

    private DisplayCutoutCompat(DisplayCutout r1) {
        this.mDisplayCutout = r1;
    }

    public int getSafeInsetTop() {
        return Api28Impl.getSafeInsetTop(this.mDisplayCutout);
    }

    public int getSafeInsetBottom() {
        return Api28Impl.getSafeInsetBottom(this.mDisplayCutout);
    }

    public int getSafeInsetLeft() {
        return Api28Impl.getSafeInsetLeft(this.mDisplayCutout);
    }

    public int getSafeInsetRight() {
        return Api28Impl.getSafeInsetRight(this.mDisplayCutout);
    }

    public List<Rect> getBoundingRects() {
        return Api28Impl.getBoundingRects(this.mDisplayCutout);
    }

    public androidx.core.graphics.Insets getWaterfallInsets() {
        return androidx.core.graphics.Insets.toCompatInsets(Api30Impl.getWaterfallInsets(this.mDisplayCutout));
    }

    public Path getCutoutPath() {
        return Api31Impl.getCutoutPath(this.mDisplayCutout);
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L10;
        return false;
    L10:
        return ObjectsCompat.equals(this.mDisplayCutout, ((DisplayCutoutCompat) r3).mDisplayCutout);
    }

    public int hashCode() {
        DisplayCutout r0 = this.mDisplayCutout;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.mDisplayCutout + "}";
    }

    static DisplayCutoutCompat wrap(DisplayCutout r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new DisplayCutoutCompat(r1);
    }

    DisplayCutout unwrap() {
        return this.mDisplayCutout;
    }
}
