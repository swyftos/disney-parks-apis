package p132k0;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;

/* JADX INFO: compiled from: HtmlCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"InlinedApi"})
public final class b {

    /* JADX INFO: compiled from: HtmlCompat.java */
    static class a {
        static Spanned a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }
    }

    public static Spanned a(String str, int i10) {
        return a.a(str, i10);
    }
}
