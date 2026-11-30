package r4;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class b {

    static class a {
        static Spanned a(String str, int i6) {
            return Html.fromHtml(str, i6);
        }

        static Spanned b(String str, int i6, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i6, imageGetter, tagHandler);
        }
    }

    public static Spanned a(String str, int i6) {
        return a.a(str, i6);
    }

    public static Spanned b(String str, int i6, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        return a.b(str, i6, imageGetter, tagHandler);
    }
}
