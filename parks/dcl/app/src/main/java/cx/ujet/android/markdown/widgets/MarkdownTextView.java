package cx.ujet.android.markdown.widgets;

import android.content.Context;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import cx.ujet.android.markdown.UjetMarkdown;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.xdatavalidation.packet.ValidateElement;

/* JADX INFO: compiled from: MarkdownTextView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0019¨\u0006\u001a"}, d2 = {"Lcx/ujet/android/markdown/widgets/MarkdownTextView;", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adjustTextIntoTextView", "", "htmlConvertedString", "Landroid/text/Spanned;", "getPatternMatcher", "Ljava/util/regex/Matcher;", "defaultText", "", ValidateElement.RegexValidateElement.METHOD, "getUpdatedWidth", "longestText", "maxCharWidth", "", "setHtml", "content", "isTextCentered", "", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownTextView.kt\ncx/ujet/android/markdown/widgets/MarkdownTextView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,99:1\n1963#2,14:100\n1#3:114\n1099#4,3:115\n*S KotlinDebug\n*F\n+ 1 MarkdownTextView.kt\ncx/ujet/android/markdown/widgets/MarkdownTextView\n*L\n72#1:100,14\n83#1:115,3\n*E\n"})
public final class MarkdownTextView extends TextView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MarkdownTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MarkdownTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MarkdownTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public final void setHtml(String content, String defaultText, boolean isTextCentered) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        UjetMarkdown ujetMarkdown = UjetMarkdown.INSTANCE;
        Spanned htmlConvertedString = ujetMarkdown.getHtmlConvertedString(content, isTextCentered);
        if (!getPatternMatcher(defaultText, "<script[^>]*>(.|\\s)*?</script>").find()) {
            if (getPatternMatcher(defaultText, "\\d+\\.?").find()) {
                if (getPatternMatcher(defaultText, "(?m)^(\\d+)\\.\\s+").find()) {
                    if (!StringsKt.isBlank(htmlConvertedString)) {
                        defaultText = htmlConvertedString;
                    }
                } else {
                    defaultText = ujetMarkdown.normalizeNumberWithEscapedDot(defaultText);
                }
            } else if (!StringsKt.isBlank(htmlConvertedString)) {
                defaultText = htmlConvertedString;
            }
        }
        setText(defaultText);
        if (htmlConvertedString.length() > 0) {
            adjustTextIntoTextView(htmlConvertedString);
        }
    }

    private final Matcher getPatternMatcher(String defaultText, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(defaultText);
        Intrinsics.checkNotNullExpressionValue(matcher, "compile(regex).matcher(defaultText)");
        return matcher;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Iterator, kotlin.collections.IntIterator] */
    private final void adjustTextIntoTextView(Spanned htmlConvertedString) {
        Object obj;
        Iterator it = StringsKt.split$default((CharSequence) StringsKt.replace$default(htmlConvertedString.toString(), "\t", "    ", false, 4, (Object) null), new String[]{"\n"}, false, 0, 6, (Object) null).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int length = ((String) next).length();
                do {
                    Object next2 = it.next();
                    int length2 = ((String) next2).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            return;
        }
        String strReplace$default = StringsKt.replace$default(str, "    ", "\t", false, 4, (Object) null);
        if (strReplace$default.length() > 0) {
            if (strReplace$default.length() == 0) {
                throw new NoSuchElementException();
            }
            float fMeasureText = getPaint().measureText(String.valueOf(strReplace$default.charAt(0)));
            ?? it2 = new IntRange(1, StringsKt.getLastIndex(strReplace$default)).iterator();
            while (it2.hasNext()) {
                fMeasureText = Math.max(fMeasureText, getPaint().measureText(String.valueOf(strReplace$default.charAt(it2.nextInt()))));
            }
            setWidth(getUpdatedWidth(strReplace$default, fMeasureText));
        }
    }

    private final int getUpdatedWidth(String longestText, float maxCharWidth) {
        int i = 0;
        for (int i2 = 0; i2 < longestText.length(); i2++) {
            if (longestText.charAt(i2) == '\t') {
                i++;
            }
        }
        return ((int) (i >= 1 ? i * getPaint().measureText("1.") * 4 : TypedValue.applyDimension(1, 60.0f, getContext().getResources().getDisplayMetrics()))) + ((int) (maxCharWidth * StringsKt.trim((CharSequence) longestText).toString().length()));
    }
}
