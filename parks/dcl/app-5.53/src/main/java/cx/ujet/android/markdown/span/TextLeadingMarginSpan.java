package cx.ujet.android.markdown.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import cx.ujet.android.markdown.UjetMarkdown;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLeadingMarginSpan.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJh\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcx/ujet/android/markdown/span/TextLeadingMarginSpan;", "Landroid/text/style/LeadingMarginSpan;", "indentation", "", FeatureFlag.PROPERTIES_TYPE_STRING, "", "isTextCentered", "", "(ILjava/lang/String;Z)V", "leadingMargin", "", "drawLeadingMargin", "", "canvas", "Landroid/graphics/Canvas;", "paint", "Landroid/graphics/Paint;", "x", "dir", "top", "baseline", "bottom", "text", "", "start", "end", "first", "l", "Landroid/text/Layout;", "getLeadingMargin", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTextLeadingMarginSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLeadingMarginSpan.kt\ncx/ujet/android/markdown/span/TextLeadingMarginSpan\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,79:1\n429#2:80\n502#2,5:81\n*S KotlinDebug\n*F\n+ 1 TextLeadingMarginSpan.kt\ncx/ujet/android/markdown/span/TextLeadingMarginSpan\n*L\n38#1:80\n38#1:81,5\n*E\n"})
public final class TextLeadingMarginSpan implements LeadingMarginSpan {
    private final int indentation;
    private final boolean isTextCentered;
    private float leadingMargin;
    private final String string;

    public TextLeadingMarginSpan(int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, FeatureFlag.PROPERTIES_TYPE_STRING);
        this.indentation = i;
        this.string = str;
        this.isTextCentered = z;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int x, int dir, int top, int baseline, int bottom, CharSequence text, int start, int end, boolean first, Layout l) throws IOException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(l, "l");
        boolean z = text instanceof Spanned;
        Spanned spanned = z ? (Spanned) text : null;
        Integer numValueOf = spanned != null ? Integer.valueOf(spanned.getSpanStart(this)) : null;
        boolean z2 = numValueOf != null && numValueOf.intValue() == start;
        float fMeasureText = paint.measureText("•");
        String str = this.string;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
        boolean z3 = string.length() > 0;
        int i2 = (int) (4 * fMeasureText);
        if (z2) {
            float f = baseline;
            int i3 = this.indentation;
            float f2 = i2 * i3;
            float f3 = i3 > 0 ? (i3 * fMeasureText) + f2 : f2;
            this.leadingMargin = f2 + ((z3 ? (string.length() * 2) + 1 : 2) * fMeasureText);
            if (this.isTextCentered) {
                Spanned spanned2 = z ? (Spanned) text : null;
                CharSequence charSequenceSubSequence = spanned2 != null ? spanned2.subSequence(start, end) : null;
                float length2 = fMeasureText * (this.string.length() + (charSequenceSubSequence != null ? charSequenceSubSequence.length() : 0));
                UjetMarkdown ujetMarkdown = UjetMarkdown.INSTANCE;
                if (ujetMarkdown.getCenterPositionAdditionalWidth() == 0.0f) {
                    ujetMarkdown.setCenterPositionAdditionalWidth(length2);
                }
                float width = (canvas.getWidth() - ujetMarkdown.getCenterPositionAdditionalWidth()) / 2;
                this.leadingMargin += width;
                f3 += width;
            } else {
                UjetMarkdown.INSTANCE.setCenterPositionAdditionalWidth(0.0f);
            }
            canvas.drawText(this.string, f3, f, paint);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean first) {
        return (int) this.leadingMargin;
    }
}
