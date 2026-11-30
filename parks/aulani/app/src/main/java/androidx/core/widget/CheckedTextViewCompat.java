package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class CheckedTextViewCompat {

    private static class Api21Impl {
        private Api21Impl() {
        }

        static void setCheckMarkTintList(CheckedTextView r0, ColorStateList r1) {
            r0.setCheckMarkTintList(r1);
        }

        static ColorStateList getCheckMarkTintList(CheckedTextView r0) {
            return r0.getCheckMarkTintList();
        }

        static void setCheckMarkTintMode(CheckedTextView r0, PorterDuff.Mode r1) {
            r0.setCheckMarkTintMode(r1);
        }

        static PorterDuff.Mode getCheckMarkTintMode(CheckedTextView r0) {
            return r0.getCheckMarkTintMode();
        }
    }

    private CheckedTextViewCompat() {
    }

    public static void setCheckMarkTintList(CheckedTextView r0, ColorStateList r1) {
        Api21Impl.setCheckMarkTintList(r0, r1);
    }

    public static ColorStateList getCheckMarkTintList(CheckedTextView r0) {
        return Api21Impl.getCheckMarkTintList(r0);
    }

    public static void setCheckMarkTintMode(CheckedTextView r0, PorterDuff.Mode r1) {
        Api21Impl.setCheckMarkTintMode(r0, r1);
    }

    public static PorterDuff.Mode getCheckMarkTintMode(CheckedTextView r0) {
        return Api21Impl.getCheckMarkTintMode(r0);
    }

    @ReplaceWith(expression = "textView.getCheckMarkDrawable()")
    @Deprecated
    public static Drawable getCheckMarkDrawable(CheckedTextView r0) {
        return r0.getCheckMarkDrawable();
    }
}
