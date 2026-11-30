package w4;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f22738a = new String[0];

    /* JADX INFO: renamed from: w4.a$a, reason: collision with other inner class name */
    private static class C0296a {
        static void a(EditorInfo editorInfo, CharSequence charSequence, int i6) {
            editorInfo.setInitialSurroundingSubText(charSequence, i6);
        }
    }

    private static class b {
        static void a(EditorInfo editorInfo, boolean z6) {
            editorInfo.setStylusHandwritingEnabled(z6);
        }
    }

    private static boolean a(CharSequence charSequence, int i6, int i7) {
        if (i7 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i6));
        }
        if (i7 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i6));
    }

    private static boolean b(int i6) {
        int i7 = i6 & 4095;
        return i7 == 129 || i7 == 225 || i7 == 18;
    }

    public static void c(EditorInfo editorInfo, String[] strArr) {
        editorInfo.contentMimeTypes = strArr;
    }

    public static void d(EditorInfo editorInfo, CharSequence charSequence, int i6) {
        j.j(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            C0296a.a(editorInfo, charSequence, i6);
            return;
        }
        int i7 = editorInfo.initialSelStart;
        int i8 = editorInfo.initialSelEnd;
        int i9 = i7 > i8 ? i8 - i6 : i7 - i6;
        int i10 = i7 > i8 ? i7 - i6 : i8 - i6;
        int length = charSequence.length();
        if (i6 < 0 || i9 < 0 || i10 > length) {
            g(editorInfo, null, 0, 0);
            return;
        }
        if (b(editorInfo.inputType)) {
            g(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            g(editorInfo, charSequence, i9, i10);
        } else {
            h(editorInfo, charSequence, i9, i10);
        }
    }

    public static void e(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0296a.a(editorInfo, charSequence, 0);
        } else {
            d(editorInfo, charSequence, 0);
        }
    }

    public static void f(EditorInfo editorInfo, boolean z6) {
        if (Build.VERSION.SDK_INT >= 35) {
            b.a(editorInfo, z6);
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z6);
    }

    private static void g(EditorInfo editorInfo, CharSequence charSequence, int i6, int i7) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i6);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i7);
    }

    private static void h(EditorInfo editorInfo, CharSequence charSequence, int i6, int i7) {
        int i8 = i7 - i6;
        int i9 = i8 > 1024 ? 0 : i8;
        int i10 = 2048 - i9;
        int iMin = Math.min(charSequence.length() - i7, i10 - Math.min(i6, (int) (((double) i10) * 0.8d)));
        int iMin2 = Math.min(i6, i10 - iMin);
        int i11 = i6 - iMin2;
        if (a(charSequence, i11, 0)) {
            i11++;
            iMin2--;
        }
        if (a(charSequence, (i7 + iMin) - 1, 1)) {
            iMin--;
        }
        g(editorInfo, i9 != i8 ? TextUtils.concat(charSequence.subSequence(i11, i11 + iMin2), charSequence.subSequence(i7, iMin + i7)) : charSequence.subSequence(i11, iMin2 + i9 + iMin + i11), iMin2, i9 + iMin2);
    }
}
