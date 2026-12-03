package p057l0;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;

/* JADX INFO: compiled from: HtmlCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class b {

    /* JADX INFO: compiled from: HtmlCompat.java */
    static class a {
        static Spanned a(String str, int i5) {
            return Html.fromHtml(str, i5);
        }
    }

    public static Spanned a(String str, int i5) {
        return a.a(str, i5);
    }
}
