package apptentive.com.android.feedback.utils;

import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HtmlWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/utils/HtmlWrapper;", "", "()V", "linkifiedHTMLString", "Landroid/text/Spanned;", "source", "", "toHTMLString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HtmlWrapper {
    public static final HtmlWrapper INSTANCE = new HtmlWrapper();

    private HtmlWrapper() {
    }

    public final Spanned toHTMLString(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Spanned spannedFromHtml = Html.fromHtml(source, 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(source, Html.FROM_HTML_MODE_COMPACT)");
        return spannedFromHtml;
    }

    public final Spanned linkifiedHTMLString(String source) {
        if (source == null || source.length() == 0) {
            return null;
        }
        Spanned hTMLString = toHTMLString(source);
        URLSpan[] uRLSpanArr = (URLSpan[]) hTMLString.getSpans(0, hTMLString.length(), URLSpan.class);
        SpannableString spannableString = new SpannableString(hTMLString);
        Linkify.addLinks(spannableString, 7);
        if (uRLSpanArr != null) {
            for (URLSpan uRLSpan : uRLSpanArr) {
                int spanStart = hTMLString.getSpanStart(uRLSpan);
                int spanEnd = hTMLString.getSpanEnd(uRLSpan);
                if (spanStart >= 0 && spanEnd >= 0) {
                    spannableString.setSpan(uRLSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return spannableString;
    }
}
