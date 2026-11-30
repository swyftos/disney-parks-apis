package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class v {

    static class a {
        static MenuItem a(MenuItem menuItem, char c6, int i6) {
            return menuItem.setAlphabeticShortcut(c6, i6);
        }

        static MenuItem b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        static MenuItem c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        static MenuItem d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        static MenuItem e(MenuItem menuItem, char c6, int i6) {
            return menuItem.setNumericShortcut(c6, i6);
        }

        static MenuItem f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    public static MenuItem a(MenuItem menuItem, b bVar) {
        return menuItem instanceof p4.b ? ((p4.b) menuItem).b(bVar) : menuItem;
    }

    public static void b(MenuItem menuItem, char c6, int i6) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setAlphabeticShortcut(c6, i6);
        } else {
            a.a(menuItem, c6, i6);
        }
    }

    public static void c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setContentDescription(charSequence);
        } else {
            a.b(menuItem, charSequence);
        }
    }

    public static void d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setIconTintList(colorStateList);
        } else {
            a.c(menuItem, colorStateList);
        }
    }

    public static void e(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setIconTintMode(mode);
        } else {
            a.d(menuItem, mode);
        }
    }

    public static void f(MenuItem menuItem, char c6, int i6) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setNumericShortcut(c6, i6);
        } else {
            a.e(menuItem, c6, i6);
        }
    }

    public static void g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof p4.b) {
            ((p4.b) menuItem).setTooltipText(charSequence);
        } else {
            a.f(menuItem, charSequence);
        }
    }
}
